"""Relatório do laboratório. Apenas a biblioteca padrão do Python 3 é necessária."""
import argparse
import csv
import json
import math
import statistics as st
from collections import defaultdict
from pathlib import Path

def percentile(seq, q):
    return sorted(seq)[max(0, math.ceil(len(seq)*q) - 1)]

def load(folder, heat, seconds, cycles):
    grouped = defaultdict(lambda: {'frames': [], 'ticks': [], 'heap': [], 'rx': [], 'tx': [], 'gc': [], 'focus': []})
    previous = None
    resolution = set()
    for stream, key in [('frames','frame_ns'), ('ticks','tick_ns')]:
        with (folder / (stream + '.csv')).open(encoding='utf-8') as f:
            for row in csv.DictReader(f):
                t = float(row['seconds']) - heat
                if not 0 <= t < cycles * seconds:
                    continue
                if row.get('paused') == '1':
                    raise ValueError('Cliente pausado durante a coleta')
                idx = int(t / seconds) + 1
                n = int(row['count'])
                group = grouped[idx, n]
                group[stream].append(int(row[key]) / 1e6)
                if row.get('used_heap'):
                    group['heap'].append(int(row['used_heap'])/2**20)
                    group['gc'].append(int(row['gc_ms']))
                if row.get("thread_cpu_ns"):
                    current=(idx,n,int(row["thread_cpu_ns"]),int(row["thread_allocated_bytes"]),len(group["ticks"]))
                    if previous and previous[:2]==current[:2]:
                        dt=current[4]-previous[4]
                        for index,field in [(2,"cpu_ns"),(3,"allocated")]:
                            if previous[index]>=0 and current[index]>=previous[index] and dt>0:
                                group.setdefault(field,[]).append((current[index]-previous[index])/dt)
                    previous=current
                if row.get('width'):
                    resolution.add((int(row['width']), int(row['height'])))
                    group['rx'].append(float(row['rx_avg']))
                    group['tx'].append(float(row['tx_avg']))
                if 'focused' in row:
                    group['focus'].append(int(row['focused']))
    if len(resolution) != 1:
        raise ValueError('Resolução variável')
    if set(grouped) != {(i,n) for i in range(1,cycles+1) for n in (10,50,100,200)}:
        raise ValueError('Coleta incompleta')
    result = []
    for (i,n), g in sorted(grouped.items()):
        f, m = g['frames'], g['ticks']
        # Cada fase troca no primeiro tick de um segundo inteiro.
        a, b = {10:(0,1), 50:(1,3), 100:(3,4), 200:(4,5)}[n]
        duration = math.ceil(b * seconds / 5) - math.ceil(a * seconds / 5)
        if not f or not m or abs(sum(f)/1000-duration)>max(1,duration*0.05):
            raise ValueError(f'Confirmar duração da amostra {i=} {n=}: {sum(f)/1000:.2f} s')
        result.append(dict(cycle=i, count=n, frames=len(f), ticks=len(m), fps=1000/st.mean(f),
                frame95=percentile(f,.95),frame99=percentile(f,.99),mspt=st.mean(m),
                mspt95=percentile(m,.95),mspt99=percentile(m,.99), tps=len(m)/duration,
                slow_ticks=sum(ms>50 for ms in m),heap_mib=st.median(g['heap']),
                gc_ms=max(g['gc'])-min(g['gc']),focus=st.mean(g['focus']),
                rx=st.mean(g['rx']),tx=st.mean(g['tx'])))
        for field,dest,scale in [("cpu_ns","cpu_ms_tick",1e6),("allocated","alloc_kib_tick",1024)]:
            if g.get(field):
                result[-1][dest]=st.mean(g[field])/scale
    return resolution.pop(),result

def main():
    parser=argparse.ArgumentParser()
    parser.add_argument('folder', type=Path)
    parser.add_argument('--quick',action='store_true')
    parser.add_argument('--regression',action='store_true')
    args=parser.parse_args()
    params = (12,24,1) if args.quick else (60,100,3) if args.regression else (120,300,3)
    out = {}
    for target in ['base','mod']:
        res, rows = load(args.folder/target/'telemetry', *params)
        out[target]=dict(resolution=res,measurements=rows)
    if out['base']['resolution'] != out['mod']['resolution']:
        raise ValueError("Resoluções diferentes")
    out['summary']={}
    for n in (10,50,100,200):
        stats={}
        for target in ['base','mod']:
            rows=[r for r in out[target]['measurements'] if r['count']==n]
            stats[target]={key:round(st.median(r[key] for r in rows),5) for key in rows[0] if key not in ('cycle','count')}
            for key in ['fps','mspt']:
                stats[target][key+'_range']=[round(fun(r[key] for r in rows),5) for fun in (min,max)]
        for key in ['fps','mspt']:
            stats[key+'_pct']=round(100*(stats['mod'][key]/stats['base'][key]-1),2)
        out['summary'][n]=stats
        print(n,stats['base']['fps'],stats['mod']['fps'],stats['fps_pct'],stats['base']['mspt'],stats['mod']['mspt'],stats['mspt_pct'])
    (args.folder/'summary.json').write_text(json.dumps(out,indent=2),encoding='utf-8')

if __name__=='__main__':
    main()

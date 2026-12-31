"""Desenha a textura original da sela no layout de cubos de SaddleModel. Python 3, sem bibliotecas externas."""
from pathlib import Path
import struct
import zlib

# Couro curtido, tecido vermelho, lã crua e ferro polido, da sombra até a luz.
colors = {
    "0": "30191a", "1": "502521", "2": "713123", "3": "914225",
    "4": "ac582e", "5": "c47240", "6": "e19658", "7": "f1b879",
    "a": "531e20", "b": "83232a", "c": "aa3030", "d": "cc4834", "e": "e26442",
    "k": "92624a", "w": "d4ac78", "v": "f3d69e", "u": "fff0c2",
    "i": "37333a", "j": "655c5c", "m": "948989", "n": "c6bdb1", "o": "f6f0d8",
}
pixels = [["." for _ in range(64)] for _ in range(64)]


def tile(x, y, rows):
    for j, row in enumerate(rows):
        for i, shade in enumerate(row):
            pixels[y+j][x+i] = shade


def box(u, v, w, h, d, side, end, lid, under="1"):
    # Duas faces horizontais e a fita de quatro faces verticais no padrão de ModelPart.
    def patch(x, y, a, b, pattern):
        if isinstance(pattern, str):
            pattern = [pattern*a]*b
        tile(x, y, pattern)

    patch(u+d, v, w, d, lid)
    patch(u+d+w, v, w, d, under)
    patch(u, v+d, d, h, side)
    patch(u+d, v+d, w, h, end)
    patch(u+d+w, v+d, d, h, [r[::-1] for r in side] if isinstance(side, list) else side)
    patch(u+2*d+w, v+d, w, h, end)


# A orla de lã continua sobre as duas dobras da manta.
box(0, 0, 14, 1, 12, ["vwcdddccdcwv"], ["vwvcddcddcdvwv"], [
    "wvvvvvvuvvvvvw",
    "vdedcddcddedcv",
    "vdbbbbbbbbbbcv",
    "wcbcccdccccbcw",
    "vcbdcccdccdbdv",
    "vcbccdccdccbcv",
    "vdbcccdccccbdv",
    "wcbccccdcccbcw",
    "vcbdcccdccdbdv",
    "vcbbbbbbbbbbcv",
    "vdccddcdccdddv",
    "wvvuvvvvvvvuvw",
], "k")
box(0, 26, 1, 6, 12, [
    "vcbbbbbbbbcv",
    "wccbbbbbbccw",
    "vdccbbbbccdv",
    "wcvccbbccvcw",
    "vcdecddcedcv",
    "kwvvwvvwvvwk",
], ["v","w","v","w","v","k"], "w", "k")

# Assento com pesponto nas bordas e trechos de desgaste no centro.
box(0, 14, 12, 1, 10, ["2344544432"], ["123444544321"], [
    "123344443321",
    "245555555542",
    "361222222163",
    "452544444254",
    "372455454273",
    "452545554254",
    "372444454273",
    "361222222163",
    "245555555542",
    "123344443321",
])
box(27, 26, 1, 1, 10, ["2456545642"], "3", ["3","5","4","6","4","5","4","6","5","3"])
box(27, 39, 1, 4, 8, [
    "25533552",
    "4n4224n4",
    "35522553",
    "13422431",
], ["4","3","3","2"], "5")
box(27, 52, 1, 1, 6, ["132331"], "2", "3")
box(0, 45, 10, 1, 2, ["34"], ["2233333322"], ["6655555566","4544444454"])
box(0, 49, 6, 1, 2, ["45"], ["344443"], ["676667","555455"])
box(0, 53, 8, 1, 2, ["45"], ["34433443"], ["54555545","67666676"])
box(0, 57, 2, 1, 2, ["43"], ["44"], ["65","56"])
# Correias, fivelas e estribos.
strap = ["42","32","21","31","42","31","22"]
box(46, 14, 1, 7, 2, strap, list("3221221"), "4")
box(46, 40, 1, 5, 2, strap[:4]+["22"], list("32212"), "4")
box(53, 14, 1, 2, 3, ["ono","m1n"], ["n","j"], "n", "i")
box(50, 26, 1, 1, 4, ["mnon"], "m", ["m","o","n","m"], "j")
box(50, 32, 1, 2, 1, ["n","m"], ["m","j"], "n", "j")


def chunk(tag, data):
    return struct.pack(">I", len(data)) + tag + data + struct.pack(">I", zlib.crc32(tag+data))


def write_texture():
    palette = {key: bytes.fromhex(value+"ff") for key, value in colors.items()}
    palette["."] = bytes(4)
    raw = b"".join(bytes(1)+b"".join(palette[c] for c in row) for row in pixels)
    path = Path(__file__).resolve().parents[1]/"src/main/resources/assets/wildbonds/textures/entity/saddle.png"
    path.parent.mkdir(parents=True, exist_ok=True)
    header = struct.pack(">IIBBBBB", 64, 64, 8, 6, 0, 0, 0)
    path.write_bytes(bytes.fromhex("89504e470d0a1a0a")+chunk(b"IHDR",header)
                     +chunk(b"IDAT",zlib.compress(raw,9))+chunk(b"IEND",b""))


if __name__ == "__main__":
    write_texture()

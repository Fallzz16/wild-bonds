package dev.wildbonds.profile;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.*;

/** Matriz independente dos datapacks, auditada com o Yarn 1.21.1. */
public final class Baseline {
    public record Entry(String mode, String reason, String yarnClass, int seats) {
        public boolean mob() { return !mode.equals("-"); }
    }
    public static final Map<String,Entry> TYPES = read();
    private static Map<String,Entry> read() {
        var result = new TreeMap<String,Entry>();
        var stream = Objects.requireNonNull(Baseline.class.getResourceAsStream("/wildbonds/catalog.tsv"));
        try (var in = new BufferedReader(new InputStreamReader(stream, StandardCharsets.UTF_8))) {
            for (String row; (row = in.readLine()) != null;) {
                String[] col = row.split("\t", -1);
                if (col.length != 5 || result.put("minecraft:" + col[0],
                        new Entry(col[1], col[2], col[3], Integer.parseInt(col[4]))) != null)
                    throw new IllegalStateException("Entrada duplicada ou inválida na matriz");
            }
        } catch (IOException e) { throw new UncheckedIOException(e); }
        if (result.size() != 130 || result.values().stream().filter(Entry::mob).count() != 82)
            throw new IllegalStateException("Matriz incompleta");
        return Collections.unmodifiableMap(result);
    }
    private Baseline() {}
}

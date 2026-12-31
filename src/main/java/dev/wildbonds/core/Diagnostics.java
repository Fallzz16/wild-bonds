package dev.wildbonds.core;

import com.google.gson.*;
import java.nio.file.*;
import java.io.IOException;
import java.util.Set;

/** Configuração restritiva. Ausência de arquivo não exige gravar nada no servidor. */
record Diagnostics(boolean commands, boolean export) {
    static Diagnostics load(Path file) {
        if (!Files.exists(file)) return new Diagnostics(true, false);
        try {
            if (Files.size(file) > 4096) throw new IOException("Arquivo grande demais");
            var obj = JsonParser.parseString(Files.readString(file)).getAsJsonObject();
            if (!obj.keySet().equals(Set.of("commands", "export")) ||
                    !obj.getAsJsonPrimitive("commands").isBoolean() ||
                    !obj.getAsJsonPrimitive("export").isBoolean())
                throw new IOException("Esperados somente commands e export booleanos");
            return new Diagnostics(obj.get("commands").getAsBoolean(), obj.get("export").getAsBoolean());
        } catch (IOException | RuntimeException ex) {
            WildBonds.LOG.error("Configuração inválida. Diagnósticos desativados.", ex);
            return new Diagnostics(false, false);
        }
    }
}

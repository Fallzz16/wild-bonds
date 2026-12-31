package dev.wildbonds.profile;

import com.google.gson.GsonBuilder;
import dev.wildbonds.api.SpeciesProfile;
import net.minecraft.registry.Registries;
import java.io.*;
import java.nio.file.*;
import java.util.*;

public record Catalog(List<Row> rows, List<String> issues) {
    public record Row(String id, String status, String classification, String reason,
                      String mappedType, boolean present, SpeciesProfile profile) {}

    public static Catalog inspect(ProfileSet profiles) {
        var actual = new TreeSet<String>();
        Registries.ENTITY_TYPE.getIds().forEach(id -> actual.add(id.toString()));
        return compare(actual, profiles);
    }
    public static Catalog compare(Set<String> actual, ProfileSet profiles) {
        var ids = new TreeSet<>(actual);
        ids.addAll(Baseline.TYPES.keySet());
        var result = new ArrayList<Row>();
        var issues = new ArrayList<String>();
        for (var id : ids) {
            var rule = Baseline.TYPES.get(id);
            var profile = profiles.profiles().get(id);
            boolean present = actual.contains(id);
            String status, reason;
            if (!present) {
                status = "BLOCKED"; reason = "Ausente no registro real";
            } else if (rule == null) {
                status = "BLOCKED";
                reason = id.startsWith("minecraft:") ? "Tipo Vanilla inesperado" : "Integração externa não validada";
            } else if (rule.mob() != (profile != null)) {
                status = "BLOCKED"; reason = "Divergência entre perfil e classificação";
            } else {
                status = profile == null ? "EXCLUDED" : profile.status();
                reason = rule.reason();
            }
            if (status.equals("BLOCKED")) issues.add(id + " — " + reason);
            result.add(new Row(id, status, rule == null ? "?" : rule.mode(), reason,
                    rule == null ? "" : rule.yarnClass(), present, profile));
        }
        return new Catalog(List.copyOf(result), List.copyOf(issues));
    }

    public void export(Path out) throws IOException {
        Files.createDirectories(out);
        var md = new StringBuilder("# Wild Bonds · Inventário do registro 1.21.1\n\n")
            .append("O estado indica o plano completo da espécie. Veja BOND_CATALOG.md para os vínculos disponíveis.\n\n")
            .append("| ID | Tipo Yarn de referência | Modo | Estado | Motivo | Presente |\n|---|---|---|---|---|---|\n");
        var csv = new StringBuilder("id,yarn_reference,mode,status,reason,present\n");
        for (var r : rows) {
            String line = String.join("|", r.id, r.mappedType, r.classification, r.status, r.reason,
                    Boolean.toString(r.present));
            md.append("|").append(line).append("|\n");
            csv.append(line.replace('|', ',')).append('\n');
        }
        md.append("\nDivergências detectadas — ").append(issues.size()).append("\n");
        for (var issue : issues) md.append("\n- ").append(issue);
        Files.writeString(out.resolve("MOB_CATALOG.md"), md);
        Files.writeString(out.resolve("mob_coverage.csv"), csv);
        Files.writeString(out.resolve("mob_catalog.json"), new GsonBuilder().setPrettyPrinting()
                .disableHtmlEscaping().create().toJson(this) + "\n");
    }
}

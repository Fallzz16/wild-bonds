package dev.wildbonds.profile;

import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import dev.wildbonds.api.SpeciesProfile;
import java.io.*;
import java.util.*;

/** Esquema fechado. Rejeita também chaves repetidas e coerções como "1" para 1. */
public final class ProfileReader {
    private static final Set<String> TEXT = Set.of("entity", "mode", "seat_plan",
            "care_plan", "role_plan", "creation_plan");
    private static void require(boolean condition, String message) throws IOException {
        if (!condition) throw new IOException(message);
    }
    public static SpeciesProfile read(Reader source) throws IOException {
        var fields = new HashMap<String,String>();
        var json = new JsonReader(source);
        json.setLenient(false);
        require(json.peek() == JsonToken.BEGIN_OBJECT, "Esperado um objeto JSON");
        json.beginObject();
        while (json.hasNext()) {
            String key = json.nextName();
            require(!fields.containsKey(key), "Chave repetida: " + key);
            if (TEXT.contains(key)) {
                require(json.peek() == JsonToken.STRING, "Texto esperado em " + key);
                String value = json.nextString();
                require(!value.isBlank() && value.length() <= 512 &&
                        value.chars().noneMatch(Character::isISOControl), "Texto inválido em " + key);
                fields.put(key, value);
            } else if (key.equals("requires_validation")) {
                require(json.peek() == JsonToken.BOOLEAN, "Booleano esperado");
                fields.put(key, Boolean.toString(json.nextBoolean()));
            } else if (key.equals("schema_version") || key.equals("seat_limit")) {
                require(json.peek() == JsonToken.NUMBER, "Inteiro esperado em " + key);
                String value = json.nextString();
                require(value.matches("[0-9]{1,4}"), "Inteiro inválido em " + key);
                fields.put(key, value);
            } else throw new IOException("Campo desconhecido: " + key);
        }
        json.endObject();
        require(json.peek() == JsonToken.END_DOCUMENT && fields.size() == 9, "Esquema incompleto ou dados extras");
        int version = Integer.parseInt(fields.get("schema_version"));
        require(version == SpeciesProfile.SCHEMA, "Versão de perfil incompatível");
        String id = fields.get("entity");
        var ref = Baseline.TYPES.get(id);
        require(ref != null && ref.mob(), "Entidade desconhecida ou inelegível: " + id);
        require(ref.mode().equals(fields.get("mode")), "Modalidade protegida: " + id);
        int seats = Integer.parseInt(fields.get("seat_limit"));
        require(seats == ref.seats(), "Limite diferente do plano: " + id);
        boolean candidate = Boolean.parseBoolean(fields.get("requires_validation"));
        require(candidate == fields.get("seat_plan").contains("?"), "Candidatura inconsistente: " + id);
        return new SpeciesProfile(version, id, ref.mode(), seats, candidate, fields.get("seat_plan"),
                fields.get("care_plan"), fields.get("role_plan"), fields.get("creation_plan"));
    }
    private ProfileReader() {}
}

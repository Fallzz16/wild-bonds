package dev.wildbonds.api;

/** Metadados de planejamento. Nenhum campo concede capacidades de jogo. */
public record SpeciesProfile(int schemaVersion, String entity, String mode, int seatLimit,
                             boolean requiresValidation, String seatPlan, String carePlan,
                             String rolePlan, String creationPlan) {
    public static final int SCHEMA = 1;
    public String status() { return "X".equals(mode) ? "EXCLUDED" : "PROPOSED"; }
    public String translationKey() { return "entity." + entity.replace(':', '.'); }
}

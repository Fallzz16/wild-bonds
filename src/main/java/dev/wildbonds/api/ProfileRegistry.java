package dev.wildbonds.api;

import java.util.Map;

public interface ProfileRegistry {
    /** O mapa e seus valores são imutáveis. Reobter após recarga. */
    Map<String, SpeciesProfile> profiles();
    String checksum();
}

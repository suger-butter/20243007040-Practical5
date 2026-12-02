package edu.example.practicalfive;

import java.util.Locale;

/** Shared validation and canonicalization for municipality names. */
public final class TextProcessor {
    public static final String EXTRA_MUNICIPALITY = "edu.example.practicalfive.MUNICIPALITY";
    private TextProcessor() { }

    /** Returns a canonical municipality name, or null when the value is unsupported. */
    public static String processMunicipality(String municipality) {
        if (municipality == null || municipality.trim().isEmpty()) return null;
        switch (municipality.trim().toLowerCase(Locale.ROOT)) {
            case "beijing": return "Beijing";
            case "shanghai": return "Shanghai";
            case "tianjin": return "Tianjin";
            case "chongqing": return "Chongqing";
            default: return null;
        }
    }
}

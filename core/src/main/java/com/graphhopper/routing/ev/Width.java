package com.graphhopper.routing.ev;

public class Width {
    public static final String KEY = "width";

    /**
     * Road width in metres with centimetre resolution, up to 40.95 m. Only used for display: the MVT
     * routing-graph layer shows every encoded value in its popup, so the width behind the ridesharing
     * speed model is visible per edge.
     */
    public static DecimalEncodedValue create() {
        return new DecimalEncodedValueImpl(KEY, 12, 0.01, false);
    }
}

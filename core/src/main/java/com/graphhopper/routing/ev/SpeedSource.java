package com.graphhopper.routing.ev;

/**
 * Which OSM tag decided the ridesharing speed of an edge: {@code speed:ridesharingbike} (1),
 * {@code maxspeed} (2) or the width-derived speed (3). Only used for display in the MVT
 * routing-graph popup, so the speed of a road can be traced back to its source.
 */
public class SpeedSource {
    public static final String KEY = "speed_source";

    public static final int SPEED_TAG = 1;
    public static final int MAXSPEED = 2;
    public static final int WIDTH = 3;

    public static IntEncodedValue create() {
        return new IntEncodedValueImpl(KEY, 2, false);
    }
}

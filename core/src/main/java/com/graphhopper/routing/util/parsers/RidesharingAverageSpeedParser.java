/*
 *  Licensed to GraphHopper GmbH under one or more contributor
 *  license agreements. See the NOTICE file distributed with this work for
 *  additional information regarding copyright ownership.
 *
 *  GraphHopper GmbH licenses this file to you under the Apache License,
 *  Version 2.0 (the "License"); you may not use this file except in
 *  compliance with the License. You may obtain a copy of the License at
 *
 *       http://www.apache.org/licenses/LICENSE-2.0
 *
 *  Unless required by applicable law or agreed to in writing, software
 *  distributed under the License is distributed on an "AS IS" BASIS,
 *  WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *  See the License for the specific language governing permissions and
 *  limitations under the License.
 */
package com.graphhopper.routing.util.parsers;

import com.graphhopper.reader.ReaderWay;
import com.graphhopper.routing.util.FerrySpeedCalculator;
import com.graphhopper.routing.ev.DecimalEncodedValue;
import com.graphhopper.routing.ev.EdgeIntAccess;
import com.graphhopper.routing.ev.EncodedValueLookup;
import com.graphhopper.routing.ev.IntEncodedValue;
import com.graphhopper.routing.ev.MaxSpeed;
import com.graphhopper.routing.ev.SpeedSource;
import com.graphhopper.routing.ev.VehicleSpeed;

/**
 * Car speeds, except that a parseable road width replaces the highway-type default with
 * {@code 10 * width_m} km/h, capped at 90. Ported from the GH 2.4 ridesharing encoder
 * (SPEED_PER_METRE / WIDTH_SPEED_LIMIT) into a GH 12 TagParser. Width outranks the bad-surface cap
 * (an unpaved 4.75 m road keeps 47.5 km/h, not 30) but never {@code maxspeed}: that stays the
 * authority, see {@link CarAverageSpeedParser#applyMaxSpeed}.
 */
public class RidesharingAverageSpeedParser extends CarAverageSpeedParser {

    /**
     * speed in km/h per metre of road width.
     */
    private static final double SPEED_PER_METRE = 10.0;
    /**
     * upper bound for the width-derived speed, in km/h.
     */
    private static final double WIDTH_SPEED_LIMIT = 90.0;
    /**
     * lower bound, equal to the smallest representable speed of a factor-2 speed encoded value.
     */
    private static final double WIDTH_SPEED_MIN = 2.0;

    private final IntEncodedValue speedSourceEnc;

    public RidesharingAverageSpeedParser(EncodedValueLookup lookup) {
        this(lookup.getDecimalEncodedValue(VehicleSpeed.key("ridesharing")), lookup.getIntEncodedValue(SpeedSource.KEY));
    }

    public RidesharingAverageSpeedParser(DecimalEncodedValue speedEnc, IntEncodedValue speedSourceEnc) {
        super(speedEnc);
        this.speedSourceEnc = speedSourceEnc;
    }

    /**
     * Same as the car encoder, plus the width-band ladder applied to the width-derived speed, and the
     * {@link SpeedSource} flag saying which tag decided the speed.
     */
    @Override
    public void handleWayTags(int edgeId, EdgeIntAccess edgeIntAccess, ReaderWay way) {
        if (FerrySpeedCalculator.isFerry(way))
            return;
        double speed = applyBadSurfaceSpeed(way, getSpeed(way));
        speedSourceEnc.setInt(false, edgeId, edgeIntAccess, speedSource(way));
        setSpeed(false, edgeId, edgeIntAccess, applyMaxSpeed(way, speed, false));
        setSpeed(true, edgeId, edgeIntAccess, applyMaxSpeed(way, speed, true));
    }

    public static int speedSource(ReaderWay way) {
        double tagSpeed = OSMMaxSpeedParser.parseMaxspeedString(way.getTag("speed:ridesharingbike"));
        if (tagSpeed != MaxSpeed.MAXSPEED_MISSING && tagSpeed != OSMMaxSpeedParser.MAXSPEED_NONE)
            return SpeedSource.SPEED_TAG;
        return OSMMaxSpeedParser.parseMaxSpeed(way, false) != MaxSpeed.MAXSPEED_MISSING
                ? SpeedSource.MAXSPEED : SpeedSource.WIDTH;
    }

    @Override
    protected double getSpeed(ReaderWay way) {
        return Math.min(WIDTH_SPEED_LIMIT, Math.max(WIDTH_SPEED_MIN, SPEED_PER_METRE * WidthParser.parseWidth(way)));
    }

    @Override
    protected double applyMaxSpeed(ReaderWay way, double speed, boolean bwd) {
        // speed:ridesharingbike, then maxspeed, then the width-derived speed
        double wideSpeed = OSMMaxSpeedParser.parseMaxspeedString(way.getTag("speed:ridesharingbike"));
        if (wideSpeed != MaxSpeed.MAXSPEED_MISSING && wideSpeed != OSMMaxSpeedParser.MAXSPEED_NONE)
            return Math.min(50, wideSpeed);
        return super.applyMaxSpeed(way, speed, bwd);
    }

    /**
     * The per-way {@code speed:ridesharingbike} tag is authoritative, so the width-band ladder is
     * applied here (import time) instead of in the custom model, where it used to clamp the tag.
     */
    @Override
    protected double applyBadSurfaceSpeed(ReaderWay way, double speed) {
        double tagSpeed = OSMMaxSpeedParser.parseMaxspeedString(way.getTag("speed:ridesharingbike"));
        if (tagSpeed != MaxSpeed.MAXSPEED_MISSING && tagSpeed != OSMMaxSpeedParser.MAXSPEED_NONE)
            return speed;
        double width = WidthParser.parseWidth(way);
        double limit = width < 3 ? 10 : width < 6 ? 20 : width < 9 ? 30 : 40;
        return Math.min(speed, limit);
    }
}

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
import com.graphhopper.routing.ev.ArrayEdgeIntAccess;
import com.graphhopper.routing.ev.DecimalEncodedValue;
import com.graphhopper.routing.ev.DefaultImportRegistry;
import com.graphhopper.routing.ev.EdgeIntAccess;
import com.graphhopper.routing.ev.EncodedValue;
import com.graphhopper.routing.ev.IntEncodedValue;
import com.graphhopper.routing.ev.SpeedSource;
import com.graphhopper.routing.ev.VehicleSpeed;
import com.graphhopper.routing.ev.Width;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class RidesharingAverageSpeedParserTest {

    private DecimalEncodedValue speedEnc;
    private IntEncodedValue speedSourceEnc;
    private RidesharingAverageSpeedParser parser;

    @BeforeEach
    void setup() {
        speedEnc = VehicleSpeed.create("ridesharing", 7, 2, true);
        speedEnc.init(new EncodedValue.InitializerConfig());
        speedSourceEnc = SpeedSource.create();
        speedSourceEnc.init(new EncodedValue.InitializerConfig());
        parser = new RidesharingAverageSpeedParser(speedEnc, speedSourceEnc);
    }

    private double speedOf(ReaderWay way) {
        EdgeIntAccess access = new ArrayEdgeIntAccess(1);
        parser.handleWayTags(0, access, way, null);
        return speedEnc.getDecimal(false, 0, access);
    }

    @Test
    void speedSourceNamesTheDecidingTag() {
        assertEquals(SpeedSource.SPEED_TAG, RidesharingAverageSpeedParser.speedSource(way("residential", "speed:ridesharingbike", "35")));
        assertEquals(SpeedSource.MAXSPEED, RidesharingAverageSpeedParser.speedSource(way("residential", "maxspeed", "20")));
        assertEquals(SpeedSource.WIDTH, RidesharingAverageSpeedParser.speedSource(way("residential", "width", "7")));
        // the tag outranks maxspeed and width
        ReaderWay all = way("residential", "width", "7");
        all.setTag("maxspeed", "20");
        all.setTag("speed:ridesharingbike", "35");
        assertEquals(SpeedSource.SPEED_TAG, RidesharingAverageSpeedParser.speedSource(all));
    }

    private static ReaderWay way(String highway, String key, String value) {
        ReaderWay way = new ReaderWay(1);
        way.setTag("highway", highway);
        if (key != null)
            way.setTag(key, value);
        return way;
    }

    @Test
    void speedRidesharingbikeBeatsMaxspeedBeatsWidth() {
        ReaderWay way = way("residential", "width", "2");// floors at 4 m -> 40 on the 3-6 m band
        assertEquals(20.0, speedOf(way), 0.01);
        way.setTag("maxspeed", "30");
        assertEquals(28.0, speedOf(way), 0.01);// maxspeed (27 on the grid) outranks the width speed
        way.setTag("speed:ridesharingbike", "16");
        assertEquals(16.0, speedOf(way), 0.01);// the tag outranks maxspeed
        way.setTag("speed:ridesharingbike", "35");
        assertEquals(36.0, speedOf(way), 0.01);// the tag is not clamped by the width bands
        way.setTag("speed:ridesharingbike", "30 mph");
        assertEquals(48.0, speedOf(way), 0.01);
    }

    @Test
    void widthTimesTen() {
        // raw speed is 70, but the width bands cap it: 3-6 m -> 20, 6-9 m -> 30, 9 m+ -> 40
        assertEquals(30.0, speedOf(way("primary", "width", "7")), 0.01);
        // 3.5 m is floored to 4 m and lands in the 3-6 m band -> 20 km/h
        assertEquals(20.0, speedOf(way("primary", "width", "3.5 m")), 0.01);
    }

    @Test
    void laneWidthsAreSummedThenHalvedForTwoWay() {
        // 13 m of lanes, two-way -> 6.5 m -> 65, stored as 66
        assertEquals(30.0, speedOf(way("secondary", "width:lanes", "3.25|3.25|3.25|3.25")), 0.01);
    }

    @Test
    void laneWidthsAreNotHalvedForOneWay() {
        ReaderWay way = way("secondary", "width:lanes", "3.25|3.25|3.25|3.25");
        way.setTag("oneway", "yes");
        assertEquals(40.0, speedOf(way), 0.01);// 13 m, band-capped at 40
        way.setTag("oneway", "-1");
        assertEquals(40.0, speedOf(way), 0.01);
    }

    @Test
    void widthIsDividedByLanesAboveFourMetres() {
        ReaderWay way = way("primary", "width", "12");
        way.setTag("lanes", "3");
        // 12 / 3 = 4 m -> 3-6 m band -> 20 km/h
        assertEquals(20.0, speedOf(way), 0.01);
        // 3 m is below the floor even with lanes -> 4 m -> 20 km/h
        assertEquals(20.0, speedOf(way("primary", "width", "3")), 0.01);
        // invalid lanes is treated as absent: 12 m -> 120 km/h raw, band-capped at 40
        assertEquals(40.0, speedOf(way("primary", "width", "12")), 0.01);
    }

    @Test
    void computedWidthReachesThePopupEncodedValue() {
        DecimalEncodedValue widthEnc = Width.create();
        widthEnc.init(new EncodedValue.InitializerConfig());
        EdgeIntAccess access = new ArrayEdgeIntAccess(1);
        ReaderWay way = way("secondary", "width:lanes", "3.25|3.25|3.25|3.25");
        new WidthParser(widthEnc).handleWayTags(0, access, way, null);
        assertEquals(6.5, widthEnc.getDecimal(false, 0, access), 0.001);
    }

    @Test
    void clampedAt90() {
        // 40 m would be 400 raw; the 90 clamp applies before the bands, then the 9 m+ band caps it
        // at 40. Any raw width above 9 m therefore never exceeds 40 either way.
        assertEquals(40.0, speedOf(way("motorway", "width", "40")), 0.01);
        assertEquals(40.0, speedOf(way("motorway", "width", "100")), 0.01);
    }

    @Test
    void ridesharingbikeTagIsCappedAt50() {
        ReaderWay way = way("residential", "width", "2");// width band alone would give 20
        way.setTag("speed:ridesharingbike", "80");
        // 80 is re-capped at 50; the speed EV has a factor-2 grid, so 50 stores exactly
        assertEquals(50.0, speedOf(way), 0.01);
    }

    @Test
    void defaultsTo2mWithoutWidth() {
        // 2 m raw -> 20, band-capped to 10 by the <3 m band
        assertEquals(10.0, speedOf(way("residential", null, null)), 0.01);
        assertEquals(10.0, speedOf(way("tertiary", "width", "wide")), 0.01);
    }

    @Test
    void maxSpeedBeatsWidth() {
        ReaderWay way = way("primary", "width", "6.25");
        way.setTag("maxspeed", "30");
        // maxspeed 30 * 0.9 = 27 -> 28 on the grid, not the width's 62
        assertEquals(28.0, speedOf(way), 0.01);
    }

    @Test
    void widthBeatsBadSurface() {
        ReaderWay way = way("secondary", "width", "4.75");
        way.setTag("surface", "unpaved");
        // width band 3-6 m -> 20; the 30 km/h bad-surface cap must not win
        assertEquals(20.0, speedOf(way), 0.01);
    }

    @Test
    void maxSpeedStillCapsWithoutWidth() {
        ReaderWay way = way("primary", null, null);
        way.setTag("maxspeed", "30");
        // maxspeed 30 * 0.9 = 27, stored as 28 on the 2 km/h grid
        assertEquals(28.0, speedOf(way), 0.01);
    }

    @Test
    void widthEncodedValueForThePopup() {
        DecimalEncodedValue widthEnc = Width.create();
        widthEnc.init(new EncodedValue.InitializerConfig());
        EdgeIntAccess access = new ArrayEdgeIntAccess(1);
        new WidthParser(widthEnc).handleWayTags(0, access, way("primary", "width", "6.25"), null);
        // centimetre grid, so the popup shows exactly the OSM width
        assertEquals(6.25, widthEnc.getDecimal(false, 0, access), 0.001);
    }

    @Test
    void registeredInDefaultImportRegistry() {
        assertNotNull(new DefaultImportRegistry().createImportUnit(VehicleSpeed.key("ridesharing")));
        assertEquals("ridesharing_average_speed", new RidesharingAverageSpeedParser(speedEnc, speedSourceEnc).getName());
    }
}

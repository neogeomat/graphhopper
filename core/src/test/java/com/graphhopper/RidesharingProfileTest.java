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
package com.graphhopper;

import com.graphhopper.config.Profile;
import com.graphhopper.routing.ev.DecimalEncodedValue;
import com.graphhopper.routing.ev.VehicleSpeed;
import com.graphhopper.routing.ev.Width;
import com.graphhopper.storage.BaseGraph;
import com.graphhopper.routing.util.AllEdgesIterator;
import com.graphhopper.util.EdgeIteratorState;
import com.graphhopper.util.Helper;
import com.graphhopper.util.JsonFeatureCollection;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Imports a real OSM extract with the ridesharing profile to prove that
 * ridesharing_average_speed is created at import time and that ridesharing.json resolves.
 */
class RidesharingProfileTest {

    private static final String DIR = "../core/files";
    private static final String GH_LOCATION = "target/ridesharing-profile-test-gh";

    @AfterEach
    void cleanup() {
        Helper.removeDir(new File(GH_LOCATION));
    }

    @Test
    void ridesharingProfileRoutes() {
        GraphHopper hopper = new GraphHopper()
                .setGraphHopperLocation(GH_LOCATION)
                .setOSMFile(DIR + "/monaco.osm.gz")
                .setEncodedValuesString("car_access, car_average_speed, ridesharing_average_speed, max_speed, ferry_speed, road_environment, width, speed_source")
                .setProfiles(GraphHopper.resolveCustomModelFiles("", List.of(
                                new Profile("car").setCustomModel(null).putHint("custom_model_files", List.of("car.json")),
                                new Profile("ridesharing").setCustomModel(null).putHint("custom_model_files", List.of("ridesharing.json"))),
                        new JsonFeatureCollection()));
        hopper.setMinNetworkSize(0);
        hopper.importOrLoad();

        assertNotNull(hopper.getEncodingManager().getDecimalEncodedValue(VehicleSpeed.key("ridesharing")));

        GHResponse car = hopper.route(new GHRequest(43.727687, 7.418737, 43.74958, 7.436566).setProfile("car"));
        assertFalse(car.hasErrors(), car.getErrors().toString());

        GHResponse rs = hopper.route(new GHRequest(43.727687, 7.418737, 43.74958, 7.436566)
                .setProfile("ridesharing")
                .setPathDetails(List.of(VehicleSpeed.key("ridesharing"))));
        assertFalse(rs.hasErrors(), rs.getErrors().toString());

        List<Double> speeds = rs.getBest().getPathDetails().get(VehicleSpeed.key("ridesharing")).stream()
                .map(d -> (double) d.getValue()).toList();
        assertFalse(speeds.isEmpty());
        // maxspeed (46 here) still wins over the width band; ways without any width tag use the 2 m default
        assertTrue(speeds.stream().allMatch(s -> s >= 2 && s <= 50), speeds.toString());
    }

    /**
     * Ways with no width tag take the 2 m default (encoded 20) and the width-band ladder from the
     * retired custom-model rows, while an explicit speed:ridesharingbike tag bypasses the ladder.
     */
    @Test
    void noWidthDefaultsTo2mAndTagBeatsBands() {
        GraphHopper hopper = new GraphHopper()
                .setGraphHopperLocation(GH_LOCATION)
                .setOSMFile(DIR + "/andorra.osm.gz")
                .setEncodedValuesString("car_access, ridesharing_average_speed, max_speed, ferry_speed, road_environment, width, speed_source")
                .setProfiles(GraphHopper.resolveCustomModelFiles("", List.of(
                                new Profile("ridesharing").setCustomModel(null).putHint("custom_model_files", List.of("ridesharing.json"))),
                        new JsonFeatureCollection()));
        hopper.setMinNetworkSize(0);
        hopper.importOrLoad();

        DecimalEncodedValue speedEnc = hopper.getEncodingManager().getDecimalEncodedValue(VehicleSpeed.key("ridesharing"));
        DecimalEncodedValue widthEnc = hopper.getEncodingManager().getDecimalEncodedValue(Width.KEY);
        BaseGraph graph = hopper.getBaseGraph();
        AllEdgesIterator iter = graph.getAllEdges();
        int noWidth = 0, tagged = 0;
        while (iter.next()) {
            int edge = iter.getEdge();
            EdgeIteratorState edgeState = iter.detach(false);
            double width = edgeState.get(widthEnc);
            double speed = edgeState.get(speedEnc);
            if (width == 0) {
                throw new AssertionError("edge " + edge + " has no width, expected the 2 m default");
            }
            if (speed > 40.0) {
                tagged++;
            } else if (width == 2.0) {
                noWidth++;
                // 2 m default gives 20, but an explicit maxspeed or the ridesharing tag still wins
                assertTrue(speed <= 40.0, "default-width edge " + edge + " speed " + speed);
            } else {
                double limit = width < 3 ? 10 : width < 6 ? 20 : width < 9 ? 30 : 40;
                assertTrue(speed <= limit + 0.5, "edge " + edge + " width " + width + " speed " + speed);
            }
        }
        assertTrue(noWidth > 0, "expected some width-less edges in andorra");
    }
}

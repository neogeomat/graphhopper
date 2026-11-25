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
package com.graphhopper.jackson;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.graphhopper.util.Helper;
import com.graphhopper.util.Instruction;
import com.graphhopper.util.InstructionList;

import java.io.IOException;
import java.util.*;

import static com.graphhopper.util.Parameters.Details.STREET_NAME;

public class InstructionListSerializer extends JsonSerializer<InstructionList> {
    @Override
    public void serialize(InstructionList instructions, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
        List<Map<String, Object>> instrList = new ArrayList<>(instructions.size());
        int pointsIndex = 0;
        for (Instruction instruction : instructions) {
            Map<String, Object> instrJson = new HashMap<>();
            instrList.add(instrJson);

            instrJson.put("text", Helper.firstBig(instruction.getTurnDescription(instructions.getTr())) + distanceSpeedTime(instruction));

            instrJson.put(STREET_NAME, instruction.getName());
            instrJson.put("time", instruction.getTime());
            instrJson.put("distance", Helper.round(instruction.getDistance(), 3));
            instrJson.put("sign", instruction.getSign());
            instrJson.putAll(instruction.getExtraInfoJSON());

            int tmpIndex = pointsIndex + instruction.getLength();
            instrJson.put("interval", Arrays.asList(pointsIndex, tmpIndex));
            pointsIndex = tmpIndex;

        }
        jsonGenerator.writeObject(instrList);
    }

    // Fork: turn text carries distance, speed and time, e.g. "Turn left onto X (1.2 km, 25 km/h, 3 min)".
    // ponytail: added in the serializer, not Instruction.getTurnDescription, so GPX and fixture-based
    // assertions stay as they are. Move into Instruction if the navigate/GPX output ever needs it too.
    static String distanceSpeedTime(Instruction instruction) {
        double dist = instruction.getDistance();
        long timeMs = instruction.getTime();
        if (dist <= 0 || timeMs <= 0)
            return "";
        int seconds = (int) Math.max(1, Math.round(timeMs / 1000.0));
        String distStr = dist < 1000 ? Math.round(dist) + " m" : String.format(Locale.US, "%.1f km", dist / 1000);
        String speedStr = Math.round(dist * 3.6 / timeMs * 1000) + " km/h";
        String timeStr;
        if (seconds < 60)
            timeStr = seconds + " s";
        else if (seconds < 3600)
            timeStr = (seconds / 60) + " min";
        else
            timeStr = (seconds / 3600) + " h " + (seconds % 3600 / 60) + " min";
        return " (" + distStr + ", " + speedStr + ", " + timeStr + ")";
    }
}

package com.graphhopper.routing.util.parsers;

import com.graphhopper.reader.ReaderWay;
import com.graphhopper.routing.ev.DecimalEncodedValue;
import com.graphhopper.routing.ev.EdgeIntAccess;
import com.graphhopper.storage.IntsRef;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Stores the OSM road width in metres so it shows up in the routing-graph (MVT) popup. The same parse
 * feeds {@link RidesharingAverageSpeedParser}, so the displayed width is exactly the one that became a speed.
 */
public class WidthParser implements TagParser {

    // ponytail: metric only, imperial (5'8") width tags are rare and were dropped from the port
    private static final Pattern METRES = Pattern.compile("(\\d+(?:\\.\\d+)?)\\s*(?:m|meter|metre|meters|metres)?");

    private final DecimalEncodedValue widthEnc;

    public WidthParser(DecimalEncodedValue widthEnc) {
        this.widthEnc = widthEnc;
    }

    @Override
    public void handleWayTags(int edgeId, EdgeIntAccess edgeIntAccess, ReaderWay way, IntsRef relationFlags) {
        Double width = parseWidth(way);
        if (width != null)
            widthEnc.setDecimal(false, edgeId, edgeIntAccess, Math.min(width, widthEnc.getMaxStorableDecimal()));
    }

    private static final double MIN_WIDTH = 4.0;
    /** Width assumed when a way carries no width tag at all, so the encoded speed is 2 m * 10 km/h. */
    public static final double DEFAULT_WIDTH = 2.0;

    /**
     * Effective per-direction width in metres: {@code width:lanes} summed (halved unless oneway),
     * else {@code width} floored at 4 m and divided by {@code lanes} when above 4 m, else
     * {@link #DEFAULT_WIDTH} when no width tag parses at all.
     */
    public static Double parseWidth(ReaderWay way) {
        String laneWidths = way.getTag("width:lanes");
        if (laneWidths != null) {
            double total = 0;
            int count = 0;
            for (String part : laneWidths.split("[|/]")) {
                Double value = parseMetres(part);
                if (value == null)
                    return DEFAULT_WIDTH;
                total += value;
                count++;
            }
            if (count == 0 || total <= 0)
                return DEFAULT_WIDTH;
            return way.hasTag("oneway", AbstractAccessParser.ONEWAYS) ? total : total / 2;
        }
        Double width = parseMetres(way.getTag("width"));
        if (width == null)
            return DEFAULT_WIDTH;
        int lanes = parseLanes(way.getTag("lanes"));
        if (lanes > 1 && width > MIN_WIDTH)
            return width / lanes;
        return Math.max(width, MIN_WIDTH);
    }

    private static Double parseMetres(String raw) {
        if (raw == null)
            return null;
        Matcher m = METRES.matcher(raw.trim());
        return m.matches() ? Double.parseDouble(m.group(1)) : null;
    }

    // ponytail: OSM "lanes" ranges like "2;3" are rare; treated as no lanes tag
    private static int parseLanes(String raw) {
        if (raw == null)
            return -1;
        try {
            int lanes = Integer.parseInt(raw.trim());
            return lanes >= 1 ? lanes : -1;
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}

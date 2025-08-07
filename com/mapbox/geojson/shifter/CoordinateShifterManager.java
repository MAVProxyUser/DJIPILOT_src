package com.mapbox.geojson.shifter;

import com.mapbox.geojson.Point;
import java.util.List;

public final class CoordinateShifterManager {
    private static final CoordinateShifter DEFAULT;
    private static volatile CoordinateShifter coordinateShifter;

    static {
    }

    public static CoordinateShifter getCoordinateShifter() {
    }

    public static boolean isUsingDefaultShifter() {
        return CoordinateShifterManager.coordinateShifter == CoordinateShifterManager.DEFAULT;
    }

    public static void setCoordinateShifter(CoordinateShifter coordinateShifter0) {
        if(coordinateShifter0 == null) {
            coordinateShifter0 = CoordinateShifterManager.DEFAULT;
        }
        CoordinateShifterManager.coordinateShifter = coordinateShifter0;
    }

    class com.mapbox.geojson.shifter.CoordinateShifterManager.1 implements CoordinateShifter {
        @Override  // com.mapbox.geojson.shifter.CoordinateShifter
        public List shiftLonLat(double f, double f1) {
        }

        @Override  // com.mapbox.geojson.shifter.CoordinateShifter
        public List shiftLonLatAlt(double f, double f1, double f2) {
        }

        @Override  // com.mapbox.geojson.shifter.CoordinateShifter
        public List unshiftPoint(Point point0) {
            return point0.coordinates();
        }

        @Override  // com.mapbox.geojson.shifter.CoordinateShifter
        public List unshiftPoint(List list0) {
            return list0;
        }
    }

}


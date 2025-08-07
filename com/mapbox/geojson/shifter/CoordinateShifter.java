package com.mapbox.geojson.shifter;

import com.mapbox.geojson.Point;
import java.util.List;

public interface CoordinateShifter {
    List shiftLonLat(double arg1, double arg2);

    List shiftLonLatAlt(double arg1, double arg2, double arg3);

    List unshiftPoint(Point arg1);

    List unshiftPoint(List arg1);
}


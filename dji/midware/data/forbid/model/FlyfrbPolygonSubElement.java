package dji.midware.data.forbid.model;

import java.util.List;

public class FlyfrbPolygonSubElement {
    public int area_id;
    public int area_level;
    public int country;
    public long end_at;
    public int height;
    public int id;
    public long lat;
    public long lng;
    private List mConvertedPoints;
    public byte[] points;
    public int radius;
    public int shape;
    public long start_at;
    public int sub_area_id;

    private void convertPoints() {
    }

    public List getConvertedPoints() {
    }

    public double getLatWithFactor() {
        return ((double)this.lat) / 1000000.0;
    }

    public double getLngWithFactor() {
    }
}


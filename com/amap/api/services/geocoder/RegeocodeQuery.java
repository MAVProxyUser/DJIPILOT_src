package com.amap.api.services.geocoder;

import com.amap.api.services.core.LatLonPoint;

public class RegeocodeQuery {
    private LatLonPoint a;
    private float b;
    private String c;
    private String d;

    public RegeocodeQuery(LatLonPoint latLonPoint0, float f, String s) {
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 == null) {
            return false;
        }
        if(this.getClass() != object0.getClass()) {
            return false;
        }
        String s = this.c;
        if(s == null) {
            if(((RegeocodeQuery)object0).c != null) {
                return false;
            }
        }
        else if(!s.equals(((RegeocodeQuery)object0).c)) {
            return false;
        }
        LatLonPoint latLonPoint0 = this.a;
        if(latLonPoint0 == null) {
            if(((RegeocodeQuery)object0).a != null) {
                return false;
            }
        }
        else if(!latLonPoint0.equals(((RegeocodeQuery)object0).a)) {
            return false;
        }
        return Float.floatToIntBits(this.b) == Float.floatToIntBits(((RegeocodeQuery)object0).b);
    }

    public String getLatLonType() {
        return this.c;
    }

    public String getPoiType() {
    }

    public LatLonPoint getPoint() {
        return this.a;
    }

    public float getRadius() {
    }

    @Override
    public int hashCode() {
    }

    public void setLatLonType(String s) {
    }

    public void setPoiType(String s) {
    }

    public void setPoint(LatLonPoint latLonPoint0) {
    }

    public void setRadius(float f) {
    }
}


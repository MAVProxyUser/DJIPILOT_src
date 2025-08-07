package com.amap.api.services.geocoder;

public class GeocodeQuery {
    private String a;
    private String b;

    public GeocodeQuery(String s, String s1) {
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
        String s = this.b;
        if(s == null) {
            if(((GeocodeQuery)object0).b != null) {
                return false;
            }
        }
        else if(!s.equals(((GeocodeQuery)object0).b)) {
            return false;
        }
        String s1 = this.a;
        return s1 == null ? ((GeocodeQuery)object0).a == null : s1.equals(((GeocodeQuery)object0).a);
    }

    public String getCity() {
    }

    public String getLocationName() {
    }

    @Override
    public int hashCode() {
    }

    public void setCity(String s) {
        this.b = s;
    }

    public void setLocationName(String s) {
    }
}


package com.amap.api.services.busline;

public class BusStationQuery implements Cloneable {
    private String a;
    private String b;
    private int c;
    private int d;

    public BusStationQuery(String s, String s1) {
    }

    private boolean a() {
    }

    public BusStationQuery clone() {
    }

    @Override
    public Object clone() throws CloneNotSupportedException {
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
            if(((BusStationQuery)object0).b != null) {
                return false;
            }
        }
        else if(!s.equals(((BusStationQuery)object0).b)) {
            return false;
        }
        if(this.d != ((BusStationQuery)object0).d) {
            return false;
        }
        if(this.c != ((BusStationQuery)object0).c) {
            return false;
        }
        String s1 = this.a;
        return s1 == null ? ((BusStationQuery)object0).a == null : s1.equals(((BusStationQuery)object0).a);
    }

    public String getCity() {
    }

    public int getPageNumber() {
    }

    public int getPageSize() {
        return this.c;
    }

    public String getQueryString() {
    }

    @Override
    public int hashCode() {
    }

    public void setCity(String s) {
    }

    public void setPageNumber(int v) {
    }

    public void setPageSize(int v) {
    }

    public void setQueryString(String s) {
    }

    public boolean weakEquals(BusStationQuery busStationQuery0) {
        if(this == busStationQuery0) {
            return true;
        }
        if(busStationQuery0 == null) {
            return false;
        }
        String s = this.b;
        if(s == null) {
            if(busStationQuery0.b != null) {
                return false;
            }
        }
        else if(!s.equals(busStationQuery0.b)) {
            return false;
        }
        if(this.c != busStationQuery0.c) {
            return false;
        }
        String s1 = this.a;
        return s1 == null ? busStationQuery0.a == null : s1.equals(busStationQuery0.a);
    }
}


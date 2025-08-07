package com.amap.api.services.busline;

public class BusLineQuery implements Cloneable {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class SearchType extends Enum {
        public static final enum SearchType BY_LINE_ID;
        public static final enum SearchType BY_LINE_NAME;
        private static final SearchType[] a;

        static {
        }

        private SearchType(String s, int v) {
        }

        public static SearchType valueOf(String s) {
            return (SearchType)Enum.valueOf(SearchType.class, s);
        }

        public static SearchType[] values() {
        }
    }

    private String a;
    private String b;
    private int c;
    private int d;
    private SearchType e;

    public BusLineQuery(String s, SearchType busLineQuery$SearchType0, String s1) {
    }

    public BusLineQuery clone() {
    }

    @Override
    public Object clone() throws CloneNotSupportedException {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public SearchType getCategory() {
    }

    public String getCity() {
    }

    public int getPageNumber() {
    }

    public int getPageSize() {
    }

    public String getQueryString() {
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = (((((this.e == null ? 0 : this.e.hashCode()) + 0x1F) * 0x1F + (this.b == null ? 0 : this.b.hashCode())) * 0x1F + this.d) * 0x1F + this.c) * 0x1F;
        String s = this.a;
        if(s != null) {
            v = s.hashCode();
        }
        return v1 + v;
    }

    public void setCategory(SearchType busLineQuery$SearchType0) {
    }

    public void setCity(String s) {
    }

    public void setPageNumber(int v) {
    }

    public void setPageSize(int v) {
        this.c = v;
    }

    public void setQueryString(String s) {
        this.a = s;
    }

    public boolean weakEquals(BusLineQuery busLineQuery0) {
    }
}


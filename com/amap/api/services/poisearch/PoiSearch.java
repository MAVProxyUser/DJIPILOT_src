package com.amap.api.services.poisearch;

import android.content.Context;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.LatLonPoint;
import com.amap.api.services.core.PoiItem;
import com.amap.api.services.interfaces.IPoiSearch;
import java.util.List;

public class PoiSearch {
    public interface OnPoiSearchListener {
        void onPoiItemSearched(PoiItem arg1, int arg2);

        void onPoiSearched(PoiResult arg1, int arg2);
    }

    public static class Query implements Cloneable {
        private String a;
        private String b;
        private String c;
        private int d;
        private int e;
        private String f;
        private boolean g;
        private boolean h;
        private String i;
        private boolean j;
        private LatLonPoint k;

        public Query(String s, String s1) {
        }

        public Query(String s, String s1, String s2) {
        }

        private String a() {
            return "";
        }

        public Query clone() {
        }

        @Override
        public Object clone() throws CloneNotSupportedException {
            return this.clone();
        }

        @Override
        public boolean equals(Object object0) {
        }

        public String getBuilding() {
            return this.i;
        }

        public String getCategory() {
        }

        public String getCity() {
        }

        public boolean getCityLimit() {
        }

        public LatLonPoint getLocation() {
        }

        public int getPageNum() {
            return this.d;
        }

        public int getPageSize() {
        }

        protected String getQueryLanguage() {
        }

        public String getQueryString() {
        }

        @Override
        public int hashCode() {
        }

        public boolean isDistanceSort() {
        }

        public boolean isRequireSubPois() {
        }

        public boolean queryEquals(Query poiSearch$Query0) {
        }

        public void requireSubPois(boolean z) {
            this.h = z;
        }

        public void setBuilding(String s) {
        }

        public void setCityLimit(boolean z) {
        }

        public void setDistanceSort(boolean z) {
            this.j = z;
        }

        public void setLocation(LatLonPoint latLonPoint0) {
        }

        public void setPageNum(int v) {
        }

        public void setPageSize(int v) {
        }

        public void setQueryLanguage(String s) {
        }
    }

    public static class SearchBound implements Cloneable {
        public static final String BOUND_SHAPE;
        public static final String ELLIPSE_SHAPE;
        public static final String POLYGON_SHAPE;
        public static final String RECTANGLE_SHAPE;
        private LatLonPoint a;
        private LatLonPoint b;
        private int c;
        private LatLonPoint d;
        private String e;
        private boolean f;
        private List g;

        public SearchBound(LatLonPoint latLonPoint0, int v) {
        }

        public SearchBound(LatLonPoint latLonPoint0, int v, boolean z) {
        }

        public SearchBound(LatLonPoint latLonPoint0, LatLonPoint latLonPoint1) {
            this.c = 3000;
            this.f = true;
            this.e = "Rectangle";
            this.a(latLonPoint0, latLonPoint1);
        }

        private SearchBound(LatLonPoint latLonPoint0, LatLonPoint latLonPoint1, int v, LatLonPoint latLonPoint2, String s, List list0, boolean z) {
        }

        public SearchBound(List list0) {
        }

        private void a(LatLonPoint latLonPoint0, LatLonPoint latLonPoint1) {
        }

        public SearchBound clone() {
        }

        @Override
        public Object clone() throws CloneNotSupportedException {
        }

        @Override
        public boolean equals(Object object0) {
        }

        public LatLonPoint getCenter() {
        }

        public LatLonPoint getLowerLeft() {
        }

        public List getPolyGonList() {
        }

        public int getRange() {
            return this.c;
        }

        public String getShape() {
            return this.e;
        }

        public LatLonPoint getUpperRight() {
            return this.b;
        }

        @Override
        public int hashCode() {
            int v = 0;
            int v1 = this.f ? 0x4CF : 0x4D5;
            int v2 = (((((((this.d == null ? 0 : this.d.hashCode()) + 0x1F) * 0x1F + v1) * 0x1F + (this.a == null ? 0 : this.a.hashCode())) * 0x1F + (this.b == null ? 0 : this.b.hashCode())) * 0x1F + (this.g == null ? 0 : this.g.hashCode())) * 0x1F + this.c) * 0x1F;
            String s = this.e;
            if(s != null) {
                v = s.hashCode();
            }
            return v2 + v;
        }

        public boolean isDistanceSort() {
        }
    }

    public static final String CHINESE;
    public static final String ENGLISH;
    private IPoiSearch a;

    public PoiSearch(Context context0, Query poiSearch$Query0) {
    }

    static boolean a(String s, String s1) {
    }

    private static boolean b(String s, String s1) {
    }

    public SearchBound getBound() {
    }

    public String getLanguage() {
    }

    public Query getQuery() {
    }

    public PoiResult searchPOI() throws AMapException {
    }

    public void searchPOIAsyn() {
    }

    public PoiItem searchPOIId(String s) throws AMapException {
    }

    public void searchPOIIdAsyn(String s) {
    }

    public void setBound(SearchBound poiSearch$SearchBound0) {
    }

    public void setLanguage(String s) {
    }

    public void setOnPoiSearchListener(OnPoiSearchListener poiSearch$OnPoiSearchListener0) {
    }

    public void setQuery(Query poiSearch$Query0) {
        IPoiSearch iPoiSearch0 = this.a;
        if(iPoiSearch0 != null) {
            iPoiSearch0.setQuery(poiSearch$Query0);
        }
    }
}


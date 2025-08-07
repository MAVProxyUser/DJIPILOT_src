package com.amap.api.services.cloud;

import android.content.Context;
import com.amap.api.services.a.aa;
import com.amap.api.services.a.j;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.LatLonPoint;
import com.amap.api.services.interfaces.ICloudSearch;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class CloudSearch {
    public interface OnCloudSearchListener {
        void onCloudItemDetailSearched(CloudItemDetail arg1, int arg2);

        void onCloudSearched(CloudResult arg1, int arg2);
    }

    public static class Query implements Cloneable {
        private String a;
        private int b;
        private int c;
        private String d;
        private SearchBound e;
        private Sortingrules f;
        private ArrayList g;
        private HashMap h;

        private Query() {
        }

        public Query(String s, String s1, SearchBound cloudSearch$SearchBound0) throws AMapException {
            this.b = 1;
            this.c = 20;
            this.g = new ArrayList();
            this.h = new HashMap();
            if(!j.a(s) && cloudSearch$SearchBound0 != null) {
                this.d = s;
                this.a = s1;
                this.e = cloudSearch$SearchBound0;
                return;
            }
            throw new AMapException("无效的参数 - IllegalArgumentException");
        }

        private ArrayList a() {
        }

        private boolean a(SearchBound cloudSearch$SearchBound0, SearchBound cloudSearch$SearchBound1) {
            if(cloudSearch$SearchBound0 == null && cloudSearch$SearchBound1 == null) {
                return true;
            }
            return cloudSearch$SearchBound0 == null || cloudSearch$SearchBound1 == null ? false : cloudSearch$SearchBound0.equals(cloudSearch$SearchBound1);
        }

        private boolean a(Sortingrules cloudSearch$Sortingrules0, Sortingrules cloudSearch$Sortingrules1) {
        }

        public void addFilterNum(String s, String s1, String s2) {
            aa aa0 = new aa(s, s1, s2);
            this.g.add(aa0);
        }

        public void addFilterString(String s, String s1) {
        }

        private HashMap b() {
        }

        public Query clone() {
        }

        @Override
        public Object clone() throws CloneNotSupportedException {
        }

        @Override
        public boolean equals(Object object0) {
        }

        public SearchBound getBound() {
        }

        public String getFilterNumString() {
        }

        public String getFilterString() {
        }

        public int getPageNum() {
        }

        public int getPageSize() {
            return this.c;
        }

        public String getQueryString() {
        }

        public Sortingrules getSortingrules() {
        }

        public String getTableID() {
        }

        @Override
        public int hashCode() {
        }

        public boolean queryEquals(Query cloudSearch$Query0) {
            if(cloudSearch$Query0 == null) {
                return false;
            }
            return cloudSearch$Query0 == this ? true : (CloudSearch.b(cloudSearch$Query0.a, this.a)) && (CloudSearch.b(cloudSearch$Query0.getTableID(), this.getTableID())) && (CloudSearch.b(cloudSearch$Query0.getFilterString(), this.getFilterString())) && (CloudSearch.b(cloudSearch$Query0.getFilterNumString(), this.getFilterNumString())) && cloudSearch$Query0.c == this.c && (this.a(cloudSearch$Query0.getBound(), this.getBound())) && (this.a(cloudSearch$Query0.getSortingrules(), this.getSortingrules()));
        }

        public void setBound(SearchBound cloudSearch$SearchBound0) {
        }

        public void setPageNum(int v) {
        }

        public void setPageSize(int v) {
        }

        public void setSortingrules(Sortingrules cloudSearch$Sortingrules0) {
        }

        public void setTableID(String s) {
            this.d = s;
        }
    }

    public static class SearchBound implements Cloneable {
        public static final String BOUND_SHAPE;
        public static final String LOCAL_SHAPE;
        public static final String POLYGON_SHAPE;
        public static final String RECTANGLE_SHAPE;
        private LatLonPoint a;
        private LatLonPoint b;
        private int c;
        private LatLonPoint d;
        private String e;
        private List f;
        private String g;

        public SearchBound(LatLonPoint latLonPoint0, int v) {
        }

        public SearchBound(LatLonPoint latLonPoint0, LatLonPoint latLonPoint1) {
        }

        public SearchBound(String s) {
        }

        public SearchBound(List list0) {
        }

        private List a() {
        }

        private boolean a(LatLonPoint latLonPoint0, LatLonPoint latLonPoint1) {
        }

        private boolean a(List list0, List list1) {
        }

        public SearchBound clone() {
        }

        @Override
        public Object clone() throws CloneNotSupportedException {
            return this.clone();
        }

        @Override
        public boolean equals(Object object0) {
        }

        public LatLonPoint getCenter() {
        }

        public String getCity() {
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
        }
    }

    public static class Sortingrules {
        public static final int DISTANCE;
        public static final int WEIGHT;
        private int a;
        private String b;
        private boolean c;

        public Sortingrules(int v) {
        }

        public Sortingrules(String s, boolean z) {
        }

        @Override
        public boolean equals(Object object0) {
        }

        @Override
        public int hashCode() {
        }

        @Override
        public String toString() {
            if(j.a(this.b)) {
                int v = this.a;
                if(v == 0) {
                    return "_weight";
                }
                return v == 1 ? "_distance" : "";
            }
            return this.c ? this.b + ":" + 1 : this.b + ":" + 0;
        }
    }

    private ICloudSearch a;

    public CloudSearch(Context context0) {
    }

    private static boolean b(String s, String s1) {
    }

    public void searchCloudAsyn(Query cloudSearch$Query0) {
    }

    public void searchCloudDetailAsyn(String s, String s1) {
    }

    public void setOnCloudSearchListener(OnCloudSearchListener cloudSearch$OnCloudSearchListener0) {
        ICloudSearch iCloudSearch0 = this.a;
        if(iCloudSearch0 != null) {
            iCloudSearch0.setOnCloudSearchListener(cloudSearch$OnCloudSearchListener0);
        }
    }
}


package com.amap.api.services.route;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import com.amap.api.services.a.at;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.LatLonPoint;
import com.amap.api.services.interfaces.IDistanceSearch;
import java.util.List;

public class DistanceSearch {
    public static class DistanceQuery implements Parcelable, Cloneable {
        public static final Parcelable.Creator CREATOR;
        private int a;
        private List b;
        private LatLonPoint c;

        static {
            DistanceQuery.CREATOR = new Parcelable.Creator() {
                public DistanceQuery a(Parcel parcel0) {
                }

                public DistanceQuery[] a(int v) {
                }

                @Override  // android.os.Parcelable$Creator
                public Object createFromParcel(Parcel parcel0) {
                }

                @Override  // android.os.Parcelable$Creator
                public Object[] newArray(int v) {
                }
            };
        }

        public DistanceQuery() {
        }

        protected DistanceQuery(Parcel parcel0) {
        }

        public void addOrigins(LatLonPoint[] arr_latLonPoint) {
        }

        public DistanceQuery clone() {
        }

        @Override
        public Object clone() throws CloneNotSupportedException {
        }

        @Override  // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public LatLonPoint getDestination() {
        }

        public List getOrigins() {
        }

        public int getType() {
        }

        public void setDestination(LatLonPoint latLonPoint0) {
        }

        public void setOrigins(List list0) {
        }

        public void setType(int v) {
        }

        @Override  // android.os.Parcelable
        public void writeToParcel(Parcel parcel0, int v) {
        }
    }

    public interface OnDistanceSearchListener {
        void onDistanceSearched(DistanceResult arg1, int arg2);
    }

    public static final int TYPE_DISTANCE;
    public static final int TYPE_DRIVING_DISTANCE;
    private IDistanceSearch a;

    public DistanceSearch(Context context0) {
        if(this.a == null) {
            try {
                this.a = new at(context0);
            }
            catch(Exception exception0) {
                exception0.printStackTrace();
            }
            return;
        }
    }

    public DistanceResult calculateRouteDistance(DistanceQuery distanceSearch$DistanceQuery0) throws AMapException {
    }

    public void calculateRouteDistanceAsyn(DistanceQuery distanceSearch$DistanceQuery0) {
    }

    public void setDistanceSearchListener(OnDistanceSearchListener distanceSearch$OnDistanceSearchListener0) {
    }
}


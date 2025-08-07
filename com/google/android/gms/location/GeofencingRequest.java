package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.ArrayList;
import java.util.List;

public class GeofencingRequest extends AbstractSafeParcelable {
    public static final class Builder {
        private String tag;
        private final List zzap;
        private int zzaq;

        public Builder() {
            this.zzap = new ArrayList();
            this.zzaq = 5;
            this.tag = "";
        }

        public final Builder addGeofence(Geofence geofence0) {
        }

        public final Builder addGeofences(List list0) {
        }

        public final GeofencingRequest build() {
        }

        public final Builder setInitialTrigger(int v) {
            this.zzaq = v & 7;
            return this;
        }
    }

    public static final Parcelable.Creator CREATOR;
    public static final int INITIAL_TRIGGER_DWELL;
    public static final int INITIAL_TRIGGER_ENTER;
    public static final int INITIAL_TRIGGER_EXIT;
    private final String tag;
    private final List zzap;
    private final int zzaq;

    static {
    }

    GeofencingRequest(List list0, int v, String s) {
    }

    public List getGeofences() {
        List list0 = new ArrayList();
        list0.addAll(this.zzap);
        return list0;
    }

    public int getInitialTrigger() {
    }

    @Override
    public String toString() {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }
}


package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public final class LocationSettingsRequest extends AbstractSafeParcelable {
    public static final class Builder {
        private boolean zzbh;
        private boolean zzbi;
        private zzae zzbj;
        private final ArrayList zzbk;

        public final Builder addAllLocationRequests(Collection collection0) {
            for(Object object0: collection0) {
                LocationRequest locationRequest0 = (LocationRequest)object0;
                if(locationRequest0 == null) {
                    continue;
                }
                this.zzbk.add(locationRequest0);
            }
            return this;
        }

        public final Builder addLocationRequest(LocationRequest locationRequest0) {
        }

        public final LocationSettingsRequest build() {
        }

        public final Builder setAlwaysShow(boolean z) {
        }

        public final Builder setNeedBle(boolean z) {
        }
    }

    public static final Parcelable.Creator CREATOR;
    private final List zzbg;
    private final boolean zzbh;
    private final boolean zzbi;
    private zzae zzbj;

    static {
        LocationSettingsRequest.CREATOR = new zzag();
    }

    LocationSettingsRequest(List list0, boolean z, boolean z1, zzae zzae0) {
        this.zzbg = list0;
        this.zzbh = z;
        this.zzbi = z1;
        this.zzbj = zzae0;
    }

    @Override  // android.os.Parcelable
    public final void writeToParcel(Parcel parcel0, int v) {
    }
}


package com.google.android.gms.internal.location;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.location.zzr;
import com.google.android.gms.location.zzs;

public final class zzo extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR;
    private int zzcg;
    private zzm zzch;
    private zzr zzci;
    private zzaj zzcj;

    static {
    }

    zzo(int v, zzm zzm0, IBinder iBinder0, IBinder iBinder1) {
        this.zzcg = v;
        this.zzch = zzm0;
        zzaj zzaj0 = null;
        this.zzci = iBinder0 == null ? null : zzs.zza(iBinder0);
        if(iBinder1 != null) {
            IInterface iInterface0 = iBinder1.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
            zzaj0 = (iInterface0 instanceof zzaj) ? ((zzaj)iInterface0) : new zzal(iBinder1);
        }
        this.zzcj = zzaj0;
    }

    @Override  // android.os.Parcelable
    public final void writeToParcel(Parcel parcel0, int v) {
    }
}


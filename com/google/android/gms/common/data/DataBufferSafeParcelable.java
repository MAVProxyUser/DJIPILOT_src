package com.google.android.gms.common.data;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

public class DataBufferSafeParcelable extends AbstractDataBuffer {
    private static final String[] zalo;
    private final Parcelable.Creator zalp;

    static {
    }

    public DataBufferSafeParcelable(DataHolder dataHolder0, Parcelable.Creator parcelable$Creator0) {
    }

    public static void addValue(Builder dataHolder$Builder0, SafeParcelable safeParcelable0) {
    }

    public static Builder buildDataHolder() {
    }

    public SafeParcelable get(int v) {
        byte[] arr_b = this.mDataHolder.getByteArray("data", v, this.mDataHolder.getWindowIndex(v));
        Parcel parcel0 = Parcel.obtain();
        parcel0.unmarshall(arr_b, 0, arr_b.length);
        parcel0.setDataPosition(0);
        SafeParcelable safeParcelable0 = (SafeParcelable)this.zalp.createFromParcel(parcel0);
        parcel0.recycle();
        return safeParcelable0;
    }

    @Override  // com.google.android.gms.common.data.AbstractDataBuffer
    public Object get(int v) {
    }
}


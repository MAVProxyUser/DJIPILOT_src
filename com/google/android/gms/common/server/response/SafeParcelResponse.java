package com.google.android.gms.common.server.response;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Map;

public class SafeParcelResponse extends FastSafeParcelableJsonResponse {
    public static final Parcelable.Creator CREATOR;
    private final String mClassName;
    private final int zalf;
    private final zak zapz;
    private final Parcel zarb;
    private final int zarc;
    private int zard;
    private int zare;

    static {
    }

    SafeParcelResponse(int v, Parcel parcel0, zak zak0) {
    }

    private SafeParcelResponse(SafeParcelable safeParcelable0, zak zak0, String s) {
        this.zalf = 1;
        this.zarb = Parcel.obtain();
        safeParcelable0.writeToParcel(this.zarb, 0);
        this.zarc = 1;
        this.zapz = (zak)Preconditions.checkNotNull(zak0);
        this.mClassName = (String)Preconditions.checkNotNull(s);
        this.zard = 2;
    }

    public SafeParcelResponse(zak zak0, String s) {
        this.zalf = 1;
        this.zarb = Parcel.obtain();
        this.zarc = 0;
        this.zapz = (zak)Preconditions.checkNotNull(zak0);
        this.mClassName = (String)Preconditions.checkNotNull(s);
        this.zard = 0;
    }

    @Override  // com.google.android.gms.common.server.response.FastJsonResponse
    public void addConcreteTypeArrayInternal(Field fastJsonResponse$Field0, String s, ArrayList arrayList0) {
    }

    @Override  // com.google.android.gms.common.server.response.FastJsonResponse
    public void addConcreteTypeInternal(Field fastJsonResponse$Field0, String s, FastJsonResponse fastJsonResponse0) {
    }

    public static SafeParcelResponse from(FastJsonResponse fastJsonResponse0) {
    }

    @Override  // com.google.android.gms.common.server.response.FastJsonResponse
    public Map getFieldMappings() {
    }

    @Override  // com.google.android.gms.common.server.response.FastSafeParcelableJsonResponse
    public Object getValueObject(String s) {
    }

    @Override  // com.google.android.gms.common.server.response.FastSafeParcelableJsonResponse
    public boolean isPrimitiveFieldSet(String s) {
        throw new UnsupportedOperationException("Converting to JSON does not require this method.");
    }

    @Override  // com.google.android.gms.common.server.response.FastJsonResponse
    protected void setBooleanInternal(Field fastJsonResponse$Field0, String s, boolean z) {
    }

    @Override  // com.google.android.gms.common.server.response.FastJsonResponse
    protected void setDecodedBytesInternal(Field fastJsonResponse$Field0, String s, byte[] arr_b) {
    }

    @Override  // com.google.android.gms.common.server.response.FastJsonResponse
    protected void setIntegerInternal(Field fastJsonResponse$Field0, String s, int v) {
    }

    @Override  // com.google.android.gms.common.server.response.FastJsonResponse
    protected void setLongInternal(Field fastJsonResponse$Field0, String s, long v) {
        this.zab(fastJsonResponse$Field0);
        int v1 = fastJsonResponse$Field0.getSafeParcelableFieldId();
        SafeParcelWriter.writeLong(this.zarb, v1, v);
    }

    @Override  // com.google.android.gms.common.server.response.FastJsonResponse
    protected void setStringInternal(Field fastJsonResponse$Field0, String s, String s1) {
        this.zab(fastJsonResponse$Field0);
        SafeParcelWriter.writeString(this.zarb, fastJsonResponse$Field0.getSafeParcelableFieldId(), s1, true);
    }

    @Override  // com.google.android.gms.common.server.response.FastJsonResponse
    protected void setStringsInternal(Field fastJsonResponse$Field0, String s, ArrayList arrayList0) {
    }

    @Override  // com.google.android.gms.common.server.response.FastJsonResponse
    public String toString() {
        Preconditions.checkNotNull(this.zapz, "Cannot convert to JSON on client side.");
        Parcel parcel0 = this.zacu();
        parcel0.setDataPosition(0);
        StringBuilder stringBuilder0 = new StringBuilder(100);
        this.zaa(stringBuilder0, this.zapz.zai(this.mClassName), parcel0);
        return stringBuilder0.toString();
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        zak zak0;
        int v1 = SafeParcelWriter.beginObjectHeader(parcel0);
        SafeParcelWriter.writeInt(parcel0, 1, this.zalf);
        SafeParcelWriter.writeParcel(parcel0, 2, this.zacu(), false);
        int v2 = this.zarc;
        switch(v2) {
            case 0: {
                zak0 = null;
                SafeParcelWriter.writeParcelable(parcel0, 3, zak0, v, false);
                SafeParcelWriter.finishObjectHeader(parcel0, v1);
                return;
            }
            case 1: {
                zak0 = this.zapz;
                SafeParcelWriter.writeParcelable(parcel0, 3, zak0, v, false);
                SafeParcelWriter.finishObjectHeader(parcel0, v1);
                return;
            }
            case 2: {
                zak0 = this.zapz;
                SafeParcelWriter.writeParcelable(parcel0, 3, zak0, v, false);
                SafeParcelWriter.finishObjectHeader(parcel0, v1);
                return;
            }
            default: {
                throw new IllegalStateException("Invalid creation type: " + v2);
            }
        }
    }

    private static void zaa(zak zak0, FastJsonResponse fastJsonResponse0) {
    }

    private static void zaa(StringBuilder stringBuilder0, int v, Object object0) {
    }

    private final void zaa(StringBuilder stringBuilder0, Map map0, Parcel parcel0) {
    }

    @Override  // com.google.android.gms.common.server.response.FastJsonResponse
    protected final void zaa(Field fastJsonResponse$Field0, String s, double f) {
    }

    @Override  // com.google.android.gms.common.server.response.FastJsonResponse
    protected final void zaa(Field fastJsonResponse$Field0, String s, float f) {
        this.zab(fastJsonResponse$Field0);
        SafeParcelWriter.writeFloat(this.zarb, fastJsonResponse$Field0.getSafeParcelableFieldId(), f);
    }

    @Override  // com.google.android.gms.common.server.response.FastJsonResponse
    protected final void zaa(Field fastJsonResponse$Field0, String s, BigDecimal bigDecimal0) {
        this.zab(fastJsonResponse$Field0);
        SafeParcelWriter.writeBigDecimal(this.zarb, fastJsonResponse$Field0.getSafeParcelableFieldId(), bigDecimal0, true);
    }

    @Override  // com.google.android.gms.common.server.response.FastJsonResponse
    protected final void zaa(Field fastJsonResponse$Field0, String s, BigInteger bigInteger0) {
    }

    @Override  // com.google.android.gms.common.server.response.FastJsonResponse
    protected final void zaa(Field fastJsonResponse$Field0, String s, ArrayList arrayList0) {
        this.zab(fastJsonResponse$Field0);
        int v = arrayList0.size();
        int[] arr_v = new int[v];
        for(int v1 = 0; v1 < v; ++v1) {
            arr_v[v1] = (int)(((Integer)arrayList0.get(v1)));
        }
        SafeParcelWriter.writeIntArray(this.zarb, fastJsonResponse$Field0.getSafeParcelableFieldId(), arr_v, true);
    }

    @Override  // com.google.android.gms.common.server.response.FastJsonResponse
    protected final void zaa(Field fastJsonResponse$Field0, String s, Map map0) {
    }

    private final void zab(Field fastJsonResponse$Field0) {
    }

    private final void zab(StringBuilder stringBuilder0, Field fastJsonResponse$Field0, Object object0) {
    }

    @Override  // com.google.android.gms.common.server.response.FastJsonResponse
    protected final void zab(Field fastJsonResponse$Field0, String s, ArrayList arrayList0) {
        this.zab(fastJsonResponse$Field0);
        int v = arrayList0.size();
        BigInteger[] arr_bigInteger = new BigInteger[v];
        for(int v1 = 0; v1 < v; ++v1) {
            arr_bigInteger[v1] = (BigInteger)arrayList0.get(v1);
        }
        SafeParcelWriter.writeBigIntegerArray(this.zarb, fastJsonResponse$Field0.getSafeParcelableFieldId(), arr_bigInteger, true);
    }

    @Override  // com.google.android.gms.common.server.response.FastJsonResponse
    protected final void zac(Field fastJsonResponse$Field0, String s, ArrayList arrayList0) {
    }

    private final Parcel zacu() {
    }

    @Override  // com.google.android.gms.common.server.response.FastJsonResponse
    protected final void zad(Field fastJsonResponse$Field0, String s, ArrayList arrayList0) {
        this.zab(fastJsonResponse$Field0);
        int v = arrayList0.size();
        float[] arr_f = new float[v];
        for(int v1 = 0; v1 < v; ++v1) {
            arr_f[v1] = (float)(((Float)arrayList0.get(v1)));
        }
        SafeParcelWriter.writeFloatArray(this.zarb, fastJsonResponse$Field0.getSafeParcelableFieldId(), arr_f, true);
    }

    @Override  // com.google.android.gms.common.server.response.FastJsonResponse
    protected final void zae(Field fastJsonResponse$Field0, String s, ArrayList arrayList0) {
    }

    @Override  // com.google.android.gms.common.server.response.FastJsonResponse
    protected final void zaf(Field fastJsonResponse$Field0, String s, ArrayList arrayList0) {
    }

    @Override  // com.google.android.gms.common.server.response.FastJsonResponse
    protected final void zag(Field fastJsonResponse$Field0, String s, ArrayList arrayList0) {
    }
}


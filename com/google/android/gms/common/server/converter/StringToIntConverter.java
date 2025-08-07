package com.google.android.gms.common.server.converter;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.util.SparseArray;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.server.response.FastJsonResponse.FieldConverter;
import java.util.ArrayList;
import java.util.HashMap;

public final class StringToIntConverter extends AbstractSafeParcelable implements FieldConverter {
    public static final class zaa extends AbstractSafeParcelable {
        public static final Parcelable.Creator CREATOR;
        private final int versionCode;
        final String zapp;
        final int zapq;

        static {
            zaa.CREATOR = new zad();
        }

        zaa(int v, String s, int v1) {
        }

        zaa(String s, int v) {
        }

        @Override  // android.os.Parcelable
        public final void writeToParcel(Parcel parcel0, int v) {
            int v1 = SafeParcelWriter.beginObjectHeader(parcel0);
            SafeParcelWriter.writeInt(parcel0, 1, this.versionCode);
            SafeParcelWriter.writeString(parcel0, 2, this.zapp, false);
            SafeParcelWriter.writeInt(parcel0, 3, this.zapq);
            SafeParcelWriter.finishObjectHeader(parcel0, v1);
        }
    }

    public static final Parcelable.Creator CREATOR;
    private final int zalf;
    private final HashMap zapm;
    private final SparseArray zapn;
    private final ArrayList zapo;

    static {
    }

    public StringToIntConverter() {
    }

    StringToIntConverter(int v, ArrayList arrayList0) {
    }

    public final StringToIntConverter add(String s, int v) {
    }

    @Override  // com.google.android.gms.common.server.response.FastJsonResponse$FieldConverter
    public final Object convert(Object object0) {
        Object object1 = (Integer)this.zapm.get(((String)object0));
        return object1 == null ? ((Integer)this.zapm.get("gms_unknown")) : object1;
    }

    @Override  // com.google.android.gms.common.server.response.FastJsonResponse$FieldConverter
    public final Object convertBack(Object object0) {
        Object object1 = (String)this.zapn.get(((Integer)object0).intValue());
        return object1 == null && (this.zapm.containsKey("gms_unknown")) ? "gms_unknown" : object1;
    }

    @Override  // android.os.Parcelable
    public final void writeToParcel(Parcel parcel0, int v) {
    }

    @Override  // com.google.android.gms.common.server.response.FastJsonResponse$FieldConverter
    public final int zacj() {
    }

    @Override  // com.google.android.gms.common.server.response.FastJsonResponse$FieldConverter
    public final int zack() {
    }
}


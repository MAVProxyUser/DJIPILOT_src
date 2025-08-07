package com.google.android.gms.common.internal.safeparcel;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable.Creator;
import com.google.android.gms.common.util.Base64Utils;
import java.util.ArrayList;

public final class SafeParcelableSerializer {
    public static SafeParcelable deserializeFromBytes(byte[] arr_b, Parcelable.Creator parcelable$Creator0) {
    }

    public static SafeParcelable deserializeFromIntentExtra(Intent intent0, String s, Parcelable.Creator parcelable$Creator0) {
    }

    public static SafeParcelable deserializeFromString(String s, Parcelable.Creator parcelable$Creator0) {
        return SafeParcelableSerializer.deserializeFromBytes(Base64Utils.decodeUrlSafe(s), parcelable$Creator0);
    }

    public static ArrayList deserializeIterableFromBundle(Bundle bundle0, String s, Parcelable.Creator parcelable$Creator0) {
    }

    public static ArrayList deserializeIterableFromIntentExtra(Intent intent0, String s, Parcelable.Creator parcelable$Creator0) {
        ArrayList arrayList0 = (ArrayList)intent0.getSerializableExtra(s);
        if(arrayList0 == null) {
            return null;
        }
        ArrayList arrayList1 = new ArrayList(arrayList0.size());
        int v = arrayList0.size();
        int v1 = 0;
        while(v1 < v) {
            Object object0 = arrayList0.get(v1);
            ++v1;
            arrayList1.add(SafeParcelableSerializer.deserializeFromBytes(((byte[])object0), parcelable$Creator0));
        }
        return arrayList1;
    }

    public static void serializeIterableToBundle(Iterable iterable0, Bundle bundle0, String s) {
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: iterable0) {
            arrayList0.add(SafeParcelableSerializer.serializeToBytes(((SafeParcelable)object0)));
        }
        bundle0.putSerializable(s, arrayList0);
    }

    public static void serializeIterableToIntentExtra(Iterable iterable0, Intent intent0, String s) {
    }

    public static byte[] serializeToBytes(SafeParcelable safeParcelable0) {
    }

    public static void serializeToIntentExtra(SafeParcelable safeParcelable0, Intent intent0, String s) {
        intent0.putExtra(s, SafeParcelableSerializer.serializeToBytes(safeParcelable0));
    }

    public static String serializeToString(SafeParcelable safeParcelable0) {
    }
}


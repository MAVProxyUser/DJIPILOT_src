package com.google.android.gms.common.internal.safeparcel;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import android.util.SparseLongArray;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.List;

public class SafeParcelWriter {
    public static int beginObjectHeader(Parcel parcel0) {
    }

    public static void finishObjectHeader(Parcel parcel0, int v) {
    }

    public static void writeBigDecimal(Parcel parcel0, int v, BigDecimal bigDecimal0, boolean z) {
    }

    public static void writeBigDecimalArray(Parcel parcel0, int v, BigDecimal[] arr_bigDecimal, boolean z) {
    }

    public static void writeBigInteger(Parcel parcel0, int v, BigInteger bigInteger0, boolean z) {
    }

    public static void writeBigIntegerArray(Parcel parcel0, int v, BigInteger[] arr_bigInteger, boolean z) {
    }

    public static void writeBoolean(Parcel parcel0, int v, boolean z) {
    }

    public static void writeBooleanArray(Parcel parcel0, int v, boolean[] arr_z, boolean z) {
    }

    public static void writeBooleanList(Parcel parcel0, int v, List list0, boolean z) {
    }

    public static void writeBooleanObject(Parcel parcel0, int v, Boolean boolean0, boolean z) {
    }

    public static void writeBundle(Parcel parcel0, int v, Bundle bundle0, boolean z) {
    }

    public static void writeByte(Parcel parcel0, int v, byte b) {
    }

    public static void writeByteArray(Parcel parcel0, int v, byte[] arr_b, boolean z) {
    }

    public static void writeByteArrayArray(Parcel parcel0, int v, byte[][] arr2_b, boolean z) {
    }

    public static void writeByteArraySparseArray(Parcel parcel0, int v, SparseArray sparseArray0, boolean z) {
    }

    public static void writeChar(Parcel parcel0, int v, char c) {
    }

    public static void writeCharArray(Parcel parcel0, int v, char[] arr_c, boolean z) {
    }

    public static void writeDouble(Parcel parcel0, int v, double f) {
    }

    public static void writeDoubleArray(Parcel parcel0, int v, double[] arr_f, boolean z) {
    }

    public static void writeDoubleList(Parcel parcel0, int v, List list0, boolean z) {
    }

    public static void writeDoubleObject(Parcel parcel0, int v, Double double0, boolean z) {
    }

    public static void writeDoubleSparseArray(Parcel parcel0, int v, SparseArray sparseArray0, boolean z) {
    }

    public static void writeFloat(Parcel parcel0, int v, float f) {
    }

    public static void writeFloatArray(Parcel parcel0, int v, float[] arr_f, boolean z) {
    }

    public static void writeFloatList(Parcel parcel0, int v, List list0, boolean z) {
    }

    public static void writeFloatObject(Parcel parcel0, int v, Float float0, boolean z) {
        if(float0 == null) {
            if(z) {
                SafeParcelWriter.zzb(parcel0, v, 0);
            }
            return;
        }
        SafeParcelWriter.zzb(parcel0, v, 4);
        parcel0.writeFloat(float0.floatValue());
    }

    public static void writeFloatSparseArray(Parcel parcel0, int v, SparseArray sparseArray0, boolean z) {
        if(sparseArray0 == null) {
            if(z) {
                SafeParcelWriter.zzb(parcel0, v, 0);
            }
            return;
        }
        int v2 = SafeParcelWriter.zza(parcel0, v);
        int v3 = sparseArray0.size();
        parcel0.writeInt(v3);
        for(int v1 = 0; v1 < v3; ++v1) {
            parcel0.writeInt(sparseArray0.keyAt(v1));
            parcel0.writeFloat(((Float)sparseArray0.valueAt(v1)).floatValue());
        }
        SafeParcelWriter.zzb(parcel0, v2);
    }

    public static void writeIBinder(Parcel parcel0, int v, IBinder iBinder0, boolean z) {
    }

    public static void writeIBinderArray(Parcel parcel0, int v, IBinder[] arr_iBinder, boolean z) {
    }

    public static void writeIBinderList(Parcel parcel0, int v, List list0, boolean z) {
    }

    public static void writeIBinderSparseArray(Parcel parcel0, int v, SparseArray sparseArray0, boolean z) {
    }

    public static void writeInt(Parcel parcel0, int v, int v1) {
    }

    public static void writeIntArray(Parcel parcel0, int v, int[] arr_v, boolean z) {
    }

    public static void writeIntegerList(Parcel parcel0, int v, List list0, boolean z) {
    }

    public static void writeIntegerObject(Parcel parcel0, int v, Integer integer0, boolean z) {
    }

    public static void writeList(Parcel parcel0, int v, List list0, boolean z) {
    }

    public static void writeLong(Parcel parcel0, int v, long v1) {
    }

    public static void writeLongArray(Parcel parcel0, int v, long[] arr_v, boolean z) {
    }

    public static void writeLongList(Parcel parcel0, int v, List list0, boolean z) {
        if(list0 == null) {
            if(z) {
                SafeParcelWriter.zzb(parcel0, v, 0);
            }
            return;
        }
        int v2 = SafeParcelWriter.zza(parcel0, v);
        int v3 = list0.size();
        parcel0.writeInt(v3);
        for(int v1 = 0; v1 < v3; ++v1) {
            parcel0.writeLong(((Long)list0.get(v1)).longValue());
        }
        SafeParcelWriter.zzb(parcel0, v2);
    }

    public static void writeLongObject(Parcel parcel0, int v, Long long0, boolean z) {
    }

    public static void writeParcel(Parcel parcel0, int v, Parcel parcel1, boolean z) {
        if(parcel1 == null) {
            if(z) {
                SafeParcelWriter.zzb(parcel0, v, 0);
            }
            return;
        }
        int v1 = SafeParcelWriter.zza(parcel0, v);
        parcel0.appendFrom(parcel1, 0, parcel1.dataSize());
        SafeParcelWriter.zzb(parcel0, v1);
    }

    public static void writeParcelArray(Parcel parcel0, int v, Parcel[] arr_parcel, boolean z) {
    }

    public static void writeParcelList(Parcel parcel0, int v, List list0, boolean z) {
        if(list0 == null) {
            if(z) {
                SafeParcelWriter.zzb(parcel0, v, 0);
            }
            return;
        }
        int v1 = SafeParcelWriter.zza(parcel0, v);
        int v2 = list0.size();
        parcel0.writeInt(v2);
        for(int v3 = 0; v3 < v2; ++v3) {
            Parcel parcel1 = (Parcel)list0.get(v3);
            if(parcel1 == null) {
                parcel0.writeInt(0);
            }
            else {
                parcel0.writeInt(parcel1.dataSize());
                parcel0.appendFrom(parcel1, 0, parcel1.dataSize());
            }
        }
        SafeParcelWriter.zzb(parcel0, v1);
    }

    public static void writeParcelSparseArray(Parcel parcel0, int v, SparseArray sparseArray0, boolean z) {
    }

    public static void writeParcelable(Parcel parcel0, int v, Parcelable parcelable0, int v1, boolean z) {
    }

    public static void writeShort(Parcel parcel0, int v, short v1) {
    }

    public static void writeSparseBooleanArray(Parcel parcel0, int v, SparseBooleanArray sparseBooleanArray0, boolean z) {
    }

    public static void writeSparseIntArray(Parcel parcel0, int v, SparseIntArray sparseIntArray0, boolean z) {
    }

    public static void writeSparseLongArray(Parcel parcel0, int v, SparseLongArray sparseLongArray0, boolean z) {
        if(sparseLongArray0 == null) {
            if(z) {
                SafeParcelWriter.zzb(parcel0, v, 0);
            }
            return;
        }
        int v2 = SafeParcelWriter.zza(parcel0, v);
        int v3 = sparseLongArray0.size();
        parcel0.writeInt(v3);
        for(int v1 = 0; v1 < v3; ++v1) {
            parcel0.writeInt(sparseLongArray0.keyAt(v1));
            parcel0.writeLong(sparseLongArray0.valueAt(v1));
        }
        SafeParcelWriter.zzb(parcel0, v2);
    }

    public static void writeString(Parcel parcel0, int v, String s, boolean z) {
    }

    public static void writeStringArray(Parcel parcel0, int v, String[] arr_s, boolean z) {
    }

    public static void writeStringList(Parcel parcel0, int v, List list0, boolean z) {
    }

    public static void writeStringSparseArray(Parcel parcel0, int v, SparseArray sparseArray0, boolean z) {
    }

    public static void writeTypedArray(Parcel parcel0, int v, Parcelable[] arr_parcelable, int v1, boolean z) {
    }

    public static void writeTypedList(Parcel parcel0, int v, List list0, boolean z) {
    }

    public static void writeTypedSparseArray(Parcel parcel0, int v, SparseArray sparseArray0, boolean z) {
        if(sparseArray0 == null) {
            if(z) {
                SafeParcelWriter.zzb(parcel0, v, 0);
            }
            return;
        }
        int v1 = SafeParcelWriter.zza(parcel0, v);
        int v2 = sparseArray0.size();
        parcel0.writeInt(v2);
        for(int v3 = 0; v3 < v2; ++v3) {
            parcel0.writeInt(sparseArray0.keyAt(v3));
            Parcelable parcelable0 = (Parcelable)sparseArray0.valueAt(v3);
            if(parcelable0 == null) {
                parcel0.writeInt(0);
            }
            else {
                SafeParcelWriter.zza(parcel0, parcelable0, 0);
            }
        }
        SafeParcelWriter.zzb(parcel0, v1);
    }

    private static int zza(Parcel parcel0, int v) {
    }

    private static void zza(Parcel parcel0, Parcelable parcelable0, int v) {
    }

    private static void zzb(Parcel parcel0, int v) {
    }

    private static void zzb(Parcel parcel0, int v, int v1) {
    }
}


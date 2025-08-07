package com.google.android.gms.common.internal.safeparcel;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import android.util.SparseLongArray;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;

public class SafeParcelReader {
    public static class ParseException extends RuntimeException {
        public ParseException(String s, Parcel parcel0) {
        }
    }

    public static BigDecimal createBigDecimal(Parcel parcel0, int v) {
    }

    public static BigDecimal[] createBigDecimalArray(Parcel parcel0, int v) {
        int v1 = SafeParcelReader.readSize(parcel0, v);
        int v2 = parcel0.dataPosition();
        if(v1 == 0) {
            return null;
        }
        int v3 = parcel0.readInt();
        BigDecimal[] arr_bigDecimal = new BigDecimal[v3];
        for(int v4 = 0; v4 < v3; ++v4) {
            byte[] arr_b = parcel0.createByteArray();
            int v5 = parcel0.readInt();
            arr_bigDecimal[v4] = new BigDecimal(new BigInteger(arr_b), v5);
        }
        parcel0.setDataPosition(v2 + v1);
        return arr_bigDecimal;
    }

    public static BigInteger createBigInteger(Parcel parcel0, int v) {
    }

    public static BigInteger[] createBigIntegerArray(Parcel parcel0, int v) {
    }

    public static boolean[] createBooleanArray(Parcel parcel0, int v) {
    }

    public static ArrayList createBooleanList(Parcel parcel0, int v) {
    }

    public static Bundle createBundle(Parcel parcel0, int v) {
    }

    public static byte[] createByteArray(Parcel parcel0, int v) {
    }

    public static byte[][] createByteArrayArray(Parcel parcel0, int v) {
    }

    public static SparseArray createByteArraySparseArray(Parcel parcel0, int v) {
    }

    public static char[] createCharArray(Parcel parcel0, int v) {
        int v1 = SafeParcelReader.readSize(parcel0, v);
        int v2 = parcel0.dataPosition();
        if(v1 == 0) {
            return null;
        }
        char[] arr_c = parcel0.createCharArray();
        parcel0.setDataPosition(v2 + v1);
        return arr_c;
    }

    public static double[] createDoubleArray(Parcel parcel0, int v) {
    }

    public static ArrayList createDoubleList(Parcel parcel0, int v) {
    }

    public static SparseArray createDoubleSparseArray(Parcel parcel0, int v) {
    }

    public static float[] createFloatArray(Parcel parcel0, int v) {
    }

    public static ArrayList createFloatList(Parcel parcel0, int v) {
    }

    public static SparseArray createFloatSparseArray(Parcel parcel0, int v) {
    }

    public static IBinder[] createIBinderArray(Parcel parcel0, int v) {
    }

    public static ArrayList createIBinderList(Parcel parcel0, int v) {
    }

    public static SparseArray createIBinderSparseArray(Parcel parcel0, int v) {
        int v1 = SafeParcelReader.readSize(parcel0, v);
        int v2 = parcel0.dataPosition();
        if(v1 == 0) {
            return null;
        }
        int v3 = parcel0.readInt();
        SparseArray sparseArray0 = new SparseArray(v3);
        for(int v4 = 0; v4 < v3; ++v4) {
            sparseArray0.append(parcel0.readInt(), parcel0.readStrongBinder());
        }
        parcel0.setDataPosition(v2 + v1);
        return sparseArray0;
    }

    public static int[] createIntArray(Parcel parcel0, int v) {
    }

    public static ArrayList createIntegerList(Parcel parcel0, int v) {
    }

    public static long[] createLongArray(Parcel parcel0, int v) {
    }

    public static ArrayList createLongList(Parcel parcel0, int v) {
    }

    public static Parcel createParcel(Parcel parcel0, int v) {
    }

    public static Parcel[] createParcelArray(Parcel parcel0, int v) {
    }

    public static ArrayList createParcelList(Parcel parcel0, int v) {
    }

    public static SparseArray createParcelSparseArray(Parcel parcel0, int v) {
        int v1 = SafeParcelReader.readSize(parcel0, v);
        int v2 = parcel0.dataPosition();
        if(v1 == 0) {
            return null;
        }
        int v3 = parcel0.readInt();
        SparseArray sparseArray0 = new SparseArray();
        for(int v4 = 0; v4 < v3; ++v4) {
            int v5 = parcel0.readInt();
            int v6 = parcel0.readInt();
            if(v6 == 0) {
                sparseArray0.append(v5, null);
            }
            else {
                int v7 = parcel0.dataPosition();
                Parcel parcel1 = Parcel.obtain();
                parcel1.appendFrom(parcel0, v7, v6);
                sparseArray0.append(v5, parcel1);
                parcel0.setDataPosition(v7 + v6);
            }
        }
        parcel0.setDataPosition(v2 + v1);
        return sparseArray0;
    }

    public static Parcelable createParcelable(Parcel parcel0, int v, Parcelable.Creator parcelable$Creator0) {
        int v1 = SafeParcelReader.readSize(parcel0, v);
        int v2 = parcel0.dataPosition();
        if(v1 == 0) {
            return null;
        }
        Parcelable parcelable0 = (Parcelable)parcelable$Creator0.createFromParcel(parcel0);
        parcel0.setDataPosition(v2 + v1);
        return parcelable0;
    }

    public static SparseBooleanArray createSparseBooleanArray(Parcel parcel0, int v) {
    }

    public static SparseIntArray createSparseIntArray(Parcel parcel0, int v) {
        int v1 = SafeParcelReader.readSize(parcel0, v);
        int v2 = parcel0.dataPosition();
        if(v1 == 0) {
            return null;
        }
        SparseIntArray sparseIntArray0 = new SparseIntArray();
        int v3 = parcel0.readInt();
        for(int v4 = 0; v4 < v3; ++v4) {
            sparseIntArray0.append(parcel0.readInt(), parcel0.readInt());
        }
        parcel0.setDataPosition(v2 + v1);
        return sparseIntArray0;
    }

    public static SparseLongArray createSparseLongArray(Parcel parcel0, int v) {
    }

    public static String createString(Parcel parcel0, int v) {
        int v1 = SafeParcelReader.readSize(parcel0, v);
        int v2 = parcel0.dataPosition();
        if(v1 == 0) {
            return null;
        }
        String s = parcel0.readString();
        parcel0.setDataPosition(v2 + v1);
        return s;
    }

    public static String[] createStringArray(Parcel parcel0, int v) {
        int v1 = SafeParcelReader.readSize(parcel0, v);
        int v2 = parcel0.dataPosition();
        if(v1 == 0) {
            return null;
        }
        String[] arr_s = parcel0.createStringArray();
        parcel0.setDataPosition(v2 + v1);
        return arr_s;
    }

    public static ArrayList createStringList(Parcel parcel0, int v) {
    }

    public static SparseArray createStringSparseArray(Parcel parcel0, int v) {
        int v1 = SafeParcelReader.readSize(parcel0, v);
        int v2 = parcel0.dataPosition();
        if(v1 == 0) {
            return null;
        }
        SparseArray sparseArray0 = new SparseArray();
        int v3 = parcel0.readInt();
        for(int v4 = 0; v4 < v3; ++v4) {
            sparseArray0.append(parcel0.readInt(), parcel0.readString());
        }
        parcel0.setDataPosition(v2 + v1);
        return sparseArray0;
    }

    public static Object[] createTypedArray(Parcel parcel0, int v, Parcelable.Creator parcelable$Creator0) {
        int v1 = SafeParcelReader.readSize(parcel0, v);
        int v2 = parcel0.dataPosition();
        if(v1 == 0) {
            return null;
        }
        Object[] arr_object = parcel0.createTypedArray(parcelable$Creator0);
        parcel0.setDataPosition(v2 + v1);
        return arr_object;
    }

    public static ArrayList createTypedList(Parcel parcel0, int v, Parcelable.Creator parcelable$Creator0) {
        int v1 = SafeParcelReader.readSize(parcel0, v);
        int v2 = parcel0.dataPosition();
        if(v1 == 0) {
            return null;
        }
        ArrayList arrayList0 = parcel0.createTypedArrayList(parcelable$Creator0);
        parcel0.setDataPosition(v2 + v1);
        return arrayList0;
    }

    public static SparseArray createTypedSparseArray(Parcel parcel0, int v, Parcelable.Creator parcelable$Creator0) {
    }

    public static void ensureAtEnd(Parcel parcel0, int v) {
    }

    public static int getFieldId(int v) {
    }

    public static boolean readBoolean(Parcel parcel0, int v) {
    }

    public static Boolean readBooleanObject(Parcel parcel0, int v) {
    }

    public static byte readByte(Parcel parcel0, int v) {
    }

    public static char readChar(Parcel parcel0, int v) {
    }

    public static double readDouble(Parcel parcel0, int v) {
    }

    public static Double readDoubleObject(Parcel parcel0, int v) {
    }

    public static float readFloat(Parcel parcel0, int v) {
    }

    public static Float readFloatObject(Parcel parcel0, int v) {
    }

    public static int readHeader(Parcel parcel0) {
    }

    public static IBinder readIBinder(Parcel parcel0, int v) {
    }

    public static int readInt(Parcel parcel0, int v) {
    }

    public static Integer readIntegerObject(Parcel parcel0, int v) {
    }

    public static void readList(Parcel parcel0, int v, List list0, ClassLoader classLoader0) {
    }

    public static long readLong(Parcel parcel0, int v) {
    }

    public static Long readLongObject(Parcel parcel0, int v) {
    }

    public static short readShort(Parcel parcel0, int v) {
    }

    public static int readSize(Parcel parcel0, int v) {
    }

    public static void skipUnknownField(Parcel parcel0, int v) {
    }

    public static int validateObjectHeader(Parcel parcel0) {
    }

    private static void zza(Parcel parcel0, int v, int v1) {
    }

    private static void zza(Parcel parcel0, int v, int v1, int v2) {
    }
}


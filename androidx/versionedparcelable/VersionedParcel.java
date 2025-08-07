package androidx.versionedparcelable;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseBooleanArray;
import androidx.collection.ArrayMap;
import androidx.collection.ArraySet;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;
import java.io.Serializable;
import java.lang.reflect.Method;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;

public abstract class VersionedParcel {
    public static class ParcelException extends RuntimeException {
        public ParcelException(Throwable throwable0) {
        }
    }

    private static final String TAG;
    private static final int TYPE_FLOAT;
    private static final int TYPE_INTEGER;
    private static final int TYPE_STRING;
    private static final int aTR;
    private static final int aTS;
    private static final int aTT;
    private static final int aTU;
    private static final int aTV;
    private static final int aTW;
    private static final int aTX;
    private static final int aTY;
    private static final int aTZ;
    private static final int aUa;
    private static final int aUb;
    private static final int aUc;
    protected final ArrayMap aUd;
    protected final ArrayMap aUe;
    protected final ArrayMap aUf;

    public VersionedParcel(ArrayMap arrayMap0, ArrayMap arrayMap1, ArrayMap arrayMap2) {
    }

    private Method Illllllllllllllllll(String s) throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException {
    }

    private int Kkkkkk(Object object0) {
    }

    protected abstract void Kkkkkkkkkkk(CharSequence arg1);

    public void Sss(int v, int v1) {
        this.cu(v1);
        this.writeInt(v);
    }

    private Class Wwwwwwwwwwww(Class class0) throws ClassNotFoundException {
    }

    private Method Wwwwwwwwwwwww(Class class0) throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException {
    }

    public String Wwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, boolean z1) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v) {
        this.cu(v);
        this.writeString(s);
    }

    protected Object[] Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Object[] arr_object) {
    }

    private Exception Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, String s) {
    }

    public Object[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object[] arr_object, int v) {
    }

    private Exception Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, String s) {
    }

    public float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, int v) {
        return this.ct(v) ? this.readFloat() : f;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object[] arr_object, int v) {
    }

    public SparseBooleanArray Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SparseBooleanArray sparseBooleanArray0, int v) {
    }

    public List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, int v) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, int v) {
    }

    private Collection Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Collection collection0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VersionedParcelable versionedParcelable0) {
    }

    public long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, int v1) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SparseBooleanArray sparseBooleanArray0, int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, int v) {
    }

    public byte[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, int v) {
    }

    public int[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Collection collection0) {
    }

    public byte Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte b, int v) {
    }

    public double Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double f, int v) {
    }

    public Bundle Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Bundle bundle0, int v) {
        return this.ct(v) ? this.readBundle() : bundle0;
    }

    public IBinder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IBinder iBinder0, int v) {
    }

    public Size Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Size size0, int v) {
    }

    public SizeF Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SizeF sizeF0, int v) {
    }

    public VersionedParcelable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VersionedParcelable versionedParcelable0, int v) {
        return this.ct(v) ? this.rm() : versionedParcelable0;
    }

    public CharSequence Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, int v) {
    }

    public Exception Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Exception exception0, int v) {
    }

    public Map Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Map map0, int v) {
    }

    public Set Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Set set0, int v) {
        return this.ct(v) ? ((Set)this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new ArraySet())) : set0;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, int v1) {
    }

    protected abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Parcelable arg1);

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VersionedParcelable versionedParcelable0) {
        if(versionedParcelable0 == null) {
            this.writeString(null);
            return;
        }
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(versionedParcelable0);
        VersionedParcel versionedParcel0 = this.rd();
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(versionedParcelable0, versionedParcel0);
        versionedParcel0.rc();
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, int v) {
    }

    public char[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(char[] arr_c, int v) {
    }

    public double[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double[] arr_f, int v) {
    }

    public float[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float[] arr_f, int v) {
    }

    public long[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long[] arr_v, int v) {
        return this.ct(v) ? this.ri() : arr_v;
    }

    public boolean[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean[] arr_z, int v) {
        return this.ct(v) ? this.rg() : arr_z;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Collection collection0, int v) {
    }

    public Parcelable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Parcelable parcelable0, int v) {
    }

    protected VersionedParcelable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, VersionedParcel versionedParcel0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte b, int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double f, int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Bundle bundle0, int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IBinder iBinder0, int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IInterface iInterface0, int v) {
        this.cu(v);
        this.writeStrongInterface(iInterface0);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Size size0, int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SizeF sizeF0, int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VersionedParcelable versionedParcelable0, int v) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VersionedParcelable versionedParcelable0, VersionedParcel versionedParcel0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Serializable serializable0, int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Exception exception0, int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Map map0, int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Set set0, int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, int v, int v1, int v2) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(char[] arr_c, int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double[] arr_f, int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float[] arr_f, int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long[] arr_v, int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean[] arr_z, int v) {
    }

    protected abstract boolean ct(int arg1);

    protected abstract void cu(int arg1);

    protected static Throwable getRootCause(Throwable throwable0) {
    }

    public boolean rb() {
        return false;
    }

    protected abstract void rc();

    protected abstract VersionedParcel rd();

    protected abstract CharSequence re();

    protected abstract boolean readBoolean();

    protected abstract Bundle readBundle();

    protected abstract byte[] readByteArray();

    protected abstract double readDouble();

    protected abstract float readFloat();

    protected abstract int readInt();

    public int readInt(int v, int v1) {
    }

    protected abstract long readLong();

    protected Serializable readSerializable() {
        String s = this.readString();
        if(s == null) {
            return null;
        }
        ByteArrayInputStream byteArrayInputStream0 = new ByteArrayInputStream(this.readByteArray());
        try {
            return (Serializable)new ObjectInputStream(byteArrayInputStream0) {
                final VersionedParcel aUg;

                @Override
                protected Class resolveClass(ObjectStreamClass objectStreamClass0) throws IOException, ClassNotFoundException {
                }
            }.readObject();
        }
        catch(IOException iOException0) {
            throw new RuntimeException("VersionedParcelable encountered IOException reading a Serializable object (name = " + s + ")", iOException0);
        }
        catch(ClassNotFoundException classNotFoundException0) {
            throw new RuntimeException("VersionedParcelable encountered ClassNotFoundException reading a Serializable object (name = " + s + ")", classNotFoundException0);
        }
    }

    protected abstract String readString();

    protected abstract IBinder readStrongBinder();

    protected abstract Parcelable rf();

    protected boolean[] rg() {
    }

    protected int[] rh() {
        int v = this.readInt();
        if(v < 0) {
            return null;
        }
        int[] arr_v = new int[v];
        for(int v1 = 0; v1 < v; ++v1) {
            arr_v[v1] = this.readInt();
        }
        return arr_v;
    }

    protected long[] ri() {
    }

    protected float[] rj() {
    }

    protected double[] rk() {
    }

    private int rl() {
    }

    protected VersionedParcelable rm() {
    }

    protected void writeArray(Object[] arr_object) {
        if(arr_object == null) {
            this.writeInt(-1);
            return;
        }
        this.writeInt(arr_object.length);
        if(arr_object.length > 0) {
            int v = 0;
            int v1 = this.Kkkkkk(arr_object[0]);
            this.writeInt(v1);
            switch(v1) {
                case 1: {
                    while(true) {
                        if(v >= arr_object.length) {
                            return;
                        }
                        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((VersionedParcelable)arr_object[v]));
                        ++v;
                    }
                }
                case 2: {
                    while(true) {
                        if(v >= arr_object.length) {
                            return;
                        }
                        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((Parcelable)arr_object[v]));
                        ++v;
                    }
                }
                case 3: {
                    while(true) {
                        if(v >= arr_object.length) {
                            return;
                        }
                        this.writeSerializable(((Serializable)arr_object[v]));
                        ++v;
                    }
                }
                case 4: {
                    while(true) {
                        if(v >= arr_object.length) {
                            return;
                        }
                        this.writeString(((String)arr_object[v]));
                        ++v;
                    }
                }
                case 5: {
                    while(true) {
                        if(v >= arr_object.length) {
                            return;
                        }
                        this.writeStrongBinder(((IBinder)arr_object[v]));
                        ++v;
                    }
                }
                default: {
                    return;
                }
            }
        }
    }

    protected abstract void writeBoolean(boolean arg1);

    protected void writeBooleanArray(boolean[] arr_z) {
    }

    protected abstract void writeBundle(Bundle arg1);

    protected abstract void writeByteArray(byte[] arg1);

    protected abstract void writeByteArray(byte[] arg1, int arg2, int arg3);

    protected abstract void writeDouble(double arg1);

    protected void writeDoubleArray(double[] arr_f) {
        if(arr_f == null) {
            this.writeInt(-1);
        }
        else {
            this.writeInt(arr_f.length);
            for(int v = 0; v < arr_f.length; ++v) {
                this.writeDouble(arr_f[v]);
            }
        }
    }

    protected abstract void writeFloat(float arg1);

    protected void writeFloatArray(float[] arr_f) {
    }

    protected abstract void writeInt(int arg1);

    protected void writeIntArray(int[] arr_v) {
        if(arr_v == null) {
            this.writeInt(-1);
        }
        else {
            this.writeInt(arr_v.length);
            for(int v = 0; v < arr_v.length; ++v) {
                this.writeInt(arr_v[v]);
            }
        }
    }

    protected abstract void writeLong(long arg1);

    protected void writeLongArray(long[] arr_v) {
    }

    protected void writeNoException() {
        this.writeInt(0);
    }

    public void writeParcelable(Parcelable parcelable0, int v) {
        this.cu(v);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(parcelable0);
    }

    private void writeSerializable(Serializable serializable0) {
    }

    protected abstract void writeString(String arg1);

    protected abstract void writeStrongBinder(IBinder arg1);

    protected abstract void writeStrongInterface(IInterface arg1);
}


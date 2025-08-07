package androidx.versionedparcelable;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcelable;
import androidx.collection.ArrayMap;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.util.Set;

class VersionedParcelStream extends VersionedParcel {
    static class FieldBuffer {
        final ByteArrayOutputStream aUF;
        final DataOutputStream aUG;
        private final DataOutputStream aUH;
        private final int aUm;

        FieldBuffer(int v, DataOutputStream dataOutputStream0) {
        }

        void rn() throws IOException {
        }
    }

    private static final int TYPE_BOOLEAN;
    private static final int TYPE_FLOAT;
    private static final int TYPE_LONG;
    private static final int TYPE_NULL;
    private static final int TYPE_STRING;
    private static final Charset UTF_16;
    private DataOutputStream aUA;
    private FieldBuffer aUB;
    private boolean aUC;
    int aUD;
    private int aUm;
    private static final int aUn;
    private static final int aUo;
    private static final int aUp;
    private static final int aUq;
    private static final int aUr;
    private static final int aUs;
    private static final int aUt;
    private static final int aUu;
    private static final int aUv;
    private static final int aUw;
    private final DataInputStream aUx;
    private final DataOutputStream aUy;
    private DataInputStream aUz;
    int mCount;

    static {
        VersionedParcelStream.UTF_16 = Charset.forName("UTF-16");
    }

    public VersionedParcelStream(InputStream inputStream0, OutputStream outputStream0) {
    }

    private VersionedParcelStream(InputStream inputStream0, OutputStream outputStream0, ArrayMap arrayMap0, ArrayMap arrayMap1, ArrayMap arrayMap2) {

        class androidx.versionedparcelable.VersionedParcelStream.1 extends FilterInputStream {
            final VersionedParcelStream aUE;

            androidx.versionedparcelable.VersionedParcelStream.1(InputStream inputStream0) {
                VersionedParcelStream.this = versionedParcelStream0;
                super(inputStream0);
            }

            @Override
            public int read() throws IOException {
            }

            @Override
            public int read(byte[] arr_b, int v, int v1) throws IOException {
            }

            @Override
            public long skip(long v) throws IOException {
            }
        }

    }

    @Override  // androidx.versionedparcelable.VersionedParcel
    protected void Kkkkkkkkkkk(CharSequence charSequence0) {
    }

    @Override  // androidx.versionedparcelable.VersionedParcel
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, boolean z1) {
    }

    @Override  // androidx.versionedparcelable.VersionedParcel
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Parcelable parcelable0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, String s, Bundle bundle0) {
    }

    @Override  // androidx.versionedparcelable.VersionedParcel
    public boolean ct(int v) {
    }

    @Override  // androidx.versionedparcelable.VersionedParcel
    public void cu(int v) {
    }

    @Override  // androidx.versionedparcelable.VersionedParcel
    public boolean rb() {
        return true;
    }

    @Override  // androidx.versionedparcelable.VersionedParcel
    public void rc() {
    }

    @Override  // androidx.versionedparcelable.VersionedParcel
    protected VersionedParcel rd() {
    }

    @Override  // androidx.versionedparcelable.VersionedParcel
    protected CharSequence re() {
        return null;
    }

    @Override  // androidx.versionedparcelable.VersionedParcel
    public boolean readBoolean() {
        try {
            return this.aUz.readBoolean();
        }
        catch(IOException iOException0) {
            throw new ParcelException(iOException0);
        }
    }

    @Override  // androidx.versionedparcelable.VersionedParcel
    public Bundle readBundle() {
        int v = this.readInt();
        if(v < 0) {
            return null;
        }
        Bundle bundle0 = new Bundle();
        for(int v1 = 0; v1 < v; ++v1) {
            String s = this.readString();
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.readInt(), s, bundle0);
        }
        return bundle0;
    }

    @Override  // androidx.versionedparcelable.VersionedParcel
    public byte[] readByteArray() {
    }

    @Override  // androidx.versionedparcelable.VersionedParcel
    public double readDouble() {
    }

    @Override  // androidx.versionedparcelable.VersionedParcel
    public float readFloat() {
    }

    @Override  // androidx.versionedparcelable.VersionedParcel
    public int readInt() {
        try {
            return this.aUz.readInt();
        }
        catch(IOException iOException0) {
            throw new ParcelException(iOException0);
        }
    }

    @Override  // androidx.versionedparcelable.VersionedParcel
    public long readLong() {
    }

    @Override  // androidx.versionedparcelable.VersionedParcel
    public String readString() {
    }

    @Override  // androidx.versionedparcelable.VersionedParcel
    public IBinder readStrongBinder() {
    }

    @Override  // androidx.versionedparcelable.VersionedParcel
    public Parcelable rf() {
    }

    @Override  // androidx.versionedparcelable.VersionedParcel
    public void writeBoolean(boolean z) {
    }

    @Override  // androidx.versionedparcelable.VersionedParcel
    public void writeBundle(Bundle bundle0) {
        if(bundle0 == null) {
            goto label_9;
        }
        try {
            Set set0 = bundle0.keySet();
            this.aUA.writeInt(set0.size());
            for(Object object0: set0) {
                this.writeString(((String)object0));
                this.writeObject(bundle0.get(((String)object0)));
                continue;
            label_9:
                this.aUA.writeInt(-1);
                return;
            }
        }
        catch(IOException iOException0) {
            throw new ParcelException(iOException0);
        }
    }

    @Override  // androidx.versionedparcelable.VersionedParcel
    public void writeByteArray(byte[] arr_b) {
    }

    @Override  // androidx.versionedparcelable.VersionedParcel
    public void writeByteArray(byte[] arr_b, int v, int v1) {
    }

    @Override  // androidx.versionedparcelable.VersionedParcel
    public void writeDouble(double f) {
        try {
            this.aUA.writeDouble(f);
            return;
        }
        catch(IOException iOException0) {
            throw new ParcelException(iOException0);
        }
    }

    @Override  // androidx.versionedparcelable.VersionedParcel
    public void writeFloat(float f) {
        try {
            this.aUA.writeFloat(f);
            return;
        }
        catch(IOException iOException0) {
            throw new ParcelException(iOException0);
        }
    }

    @Override  // androidx.versionedparcelable.VersionedParcel
    public void writeInt(int v) {
    }

    @Override  // androidx.versionedparcelable.VersionedParcel
    public void writeLong(long v) {
    }

    private void writeObject(Object object0) {
        if(object0 == null) {
            this.writeInt(0);
            return;
        }
        if((object0 instanceof Bundle)) {
            this.writeInt(1);
            this.writeBundle(((Bundle)object0));
            return;
        }
        if((object0 instanceof String)) {
            this.writeInt(3);
            this.writeString(((String)object0));
            return;
        }
        if((object0 instanceof String[])) {
            this.writeInt(4);
            this.writeArray(((String[])object0));
            return;
        }
        if((object0 instanceof Boolean)) {
            this.writeInt(5);
            this.writeBoolean(((Boolean)object0).booleanValue());
            return;
        }
        if((object0 instanceof boolean[])) {
            this.writeInt(6);
            this.writeBooleanArray(((boolean[])object0));
            return;
        }
        if((object0 instanceof Double)) {
            this.writeInt(7);
            this.writeDouble(((Double)object0).doubleValue());
            return;
        }
        if((object0 instanceof double[])) {
            this.writeInt(8);
            this.writeDoubleArray(((double[])object0));
            return;
        }
        if((object0 instanceof Integer)) {
            this.writeInt(9);
            this.writeInt(((Integer)object0).intValue());
            return;
        }
        if((object0 instanceof int[])) {
            this.writeInt(10);
            this.writeIntArray(((int[])object0));
            return;
        }
        if((object0 instanceof Long)) {
            this.writeInt(11);
            this.writeLong(((Long)object0).longValue());
            return;
        }
        if((object0 instanceof long[])) {
            this.writeInt(12);
            this.writeLongArray(((long[])object0));
            return;
        }
        if((object0 instanceof Float)) {
            this.writeInt(13);
            this.writeFloat(((Float)object0).floatValue());
            return;
        }
        if((object0 instanceof float[])) {
            this.writeInt(14);
            this.writeFloatArray(((float[])object0));
            return;
        }
        throw new IllegalArgumentException("Unsupported type " + object0.getClass());
    }

    @Override  // androidx.versionedparcelable.VersionedParcel
    public void writeString(String s) {
    }

    @Override  // androidx.versionedparcelable.VersionedParcel
    public void writeStrongBinder(IBinder iBinder0) {
    }

    @Override  // androidx.versionedparcelable.VersionedParcel
    public void writeStrongInterface(IInterface iInterface0) {
    }
}


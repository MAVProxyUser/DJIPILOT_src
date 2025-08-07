package androidx.versionedparcelable;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseIntArray;
import androidx.collection.ArrayMap;

class VersionedParcelParcel extends VersionedParcel {
    private static final boolean DEBUG;
    private static final String TAG;
    private final SparseIntArray aUh;
    private final Parcel aUi;
    private final String aUj;
    private int aUk;
    private int aUl;
    private int aUm;
    private final int qa;
    private final int wb;

    VersionedParcelParcel(Parcel parcel0) {
    }

    private VersionedParcelParcel(Parcel parcel0, int v, int v1, String s, ArrayMap arrayMap0, ArrayMap arrayMap1, ArrayMap arrayMap2) {
    }

    @Override  // androidx.versionedparcelable.VersionedParcel
    protected void Kkkkkkkkkkk(CharSequence charSequence0) {
    }

    @Override  // androidx.versionedparcelable.VersionedParcel
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Parcelable parcelable0) {
    }

    @Override  // androidx.versionedparcelable.VersionedParcel
    public boolean ct(int v) {
    }

    @Override  // androidx.versionedparcelable.VersionedParcel
    public void cu(int v) {
        this.rc();
        this.aUk = v;
        int v1 = this.aUi.dataPosition();
        this.aUh.put(v, v1);
        this.writeInt(0);
        this.writeInt(v);
    }

    @Override  // androidx.versionedparcelable.VersionedParcel
    public void rc() {
    }

    @Override  // androidx.versionedparcelable.VersionedParcel
    protected VersionedParcel rd() {
    }

    @Override  // androidx.versionedparcelable.VersionedParcel
    protected CharSequence re() {
    }

    @Override  // androidx.versionedparcelable.VersionedParcel
    public boolean readBoolean() {
    }

    @Override  // androidx.versionedparcelable.VersionedParcel
    public Bundle readBundle() {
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
        return this.aUi.readInt();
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
        this.aUi.writeInt(((int)z));
    }

    @Override  // androidx.versionedparcelable.VersionedParcel
    public void writeBundle(Bundle bundle0) {
    }

    @Override  // androidx.versionedparcelable.VersionedParcel
    public void writeByteArray(byte[] arr_b) {
    }

    @Override  // androidx.versionedparcelable.VersionedParcel
    public void writeByteArray(byte[] arr_b, int v, int v1) {
    }

    @Override  // androidx.versionedparcelable.VersionedParcel
    public void writeDouble(double f) {
    }

    @Override  // androidx.versionedparcelable.VersionedParcel
    public void writeFloat(float f) {
    }

    @Override  // androidx.versionedparcelable.VersionedParcel
    public void writeInt(int v) {
    }

    @Override  // androidx.versionedparcelable.VersionedParcel
    public void writeLong(long v) {
        this.aUi.writeLong(v);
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


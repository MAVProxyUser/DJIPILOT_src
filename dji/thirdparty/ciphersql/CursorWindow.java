package dji.thirdparty.ciphersql;

import android.database.CharArrayBuffer;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;

public class CursorWindow extends android.database.CursorWindow implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private int mStartPos;
    private long nWindow;

    static {
    }

    public CursorWindow(Parcel parcel0, int v) {
    }

    public CursorWindow(boolean z) {
        super(z);
        this.mStartPos = 0;
        this.native_init(z);
    }

    @Override  // android.database.CursorWindow
    public boolean allocRow() {
    }

    private native boolean allocRow_native() {
    }

    @Override  // android.database.CursorWindow
    public void clear() {
    }

    @Override  // android.database.sqlite.SQLiteClosable
    public void close() {
    }

    private native void close_native() {
    }

    @Override  // android.database.CursorWindow
    public void copyStringToBuffer(int v, int v1, CharArrayBuffer charArrayBuffer0) {
        if(charArrayBuffer0 != null) {
            if(charArrayBuffer0.data == null) {
                charArrayBuffer0.data = new char[0x40];
            }
            this.acquireReference();
            try {
                char[] arr_c = this.copyStringToBuffer_native(v - this.mStartPos, v1, charArrayBuffer0.data.length, charArrayBuffer0);
                if(arr_c != null) {
                    charArrayBuffer0.data = arr_c;
                }
            }
            catch(Throwable throwable0) {
                this.releaseReference();
                throw throwable0;
            }
            this.releaseReference();
            return;
        }
        throw new IllegalArgumentException("CharArrayBuffer should not be null");
    }

    private native char[] copyStringToBuffer_native(int arg1, int arg2, int arg3, CharArrayBuffer arg4) {
    }

    @Override  // android.database.CursorWindow, android.os.Parcelable
    public int describeContents() {
    }

    @Override  // android.database.CursorWindow
    protected void finalize() {
    }

    @Override  // android.database.CursorWindow
    public void freeLastRow() {
    }

    private native void freeLastRow_native() {
    }

    @Override  // android.database.CursorWindow
    public byte[] getBlob(int v, int v1) {
    }

    private native byte[] getBlob_native(int arg1, int arg2) {
    }

    @Override  // android.database.CursorWindow
    public double getDouble(int v, int v1) {
    }

    private native double getDouble_native(int arg1, int arg2) {
    }

    @Override  // android.database.CursorWindow
    public float getFloat(int v, int v1) {
    }

    @Override  // android.database.CursorWindow
    public int getInt(int v, int v1) {
    }

    @Override  // android.database.CursorWindow
    public long getLong(int v, int v1) {
    }

    private native long getLong_native(int arg1, int arg2) {
    }

    @Override  // android.database.CursorWindow
    public int getNumRows() {
    }

    private native int getNumRows_native() {
    }

    @Override  // android.database.CursorWindow
    public short getShort(int v, int v1) {
    }

    @Override  // android.database.CursorWindow
    public int getStartPosition() {
    }

    @Override  // android.database.CursorWindow
    public String getString(int v, int v1) {
    }

    private native String getString_native(int arg1, int arg2) {
    }

    @Override  // android.database.CursorWindow
    public int getType(int v, int v1) {
    }

    private native int getType_native(int arg1, int arg2) {
    }

    @Override  // android.database.CursorWindow
    public boolean isBlob(int v, int v1) {
        boolean z;
        this.acquireReference();
        try {
            z = this.isBlob_native(v - this.mStartPos, v1);
        }
        catch(Throwable throwable0) {
            this.releaseReference();
            throw throwable0;
        }
        this.releaseReference();
        return z;
    }

    private native boolean isBlob_native(int arg1, int arg2) {
    }

    @Override  // android.database.CursorWindow
    public boolean isFloat(int v, int v1) {
    }

    private native boolean isFloat_native(int arg1, int arg2) {
    }

    private native boolean isInteger_native(int arg1, int arg2) {
    }

    @Override  // android.database.CursorWindow
    public boolean isLong(int v, int v1) {
        boolean z;
        this.acquireReference();
        try {
            z = this.isInteger_native(v - this.mStartPos, v1);
        }
        catch(Throwable throwable0) {
            this.releaseReference();
            throw throwable0;
        }
        this.releaseReference();
        return z;
    }

    @Override  // android.database.CursorWindow
    public boolean isNull(int v, int v1) {
    }

    private native boolean isNull_native(int arg1, int arg2) {
    }

    @Override  // android.database.CursorWindow
    public boolean isString(int v, int v1) {
    }

    private native boolean isString_native(int arg1, int arg2) {
    }

    private native void native_clear() {
    }

    private native IBinder native_getBinder() {
    }

    private native void native_init(IBinder arg1) {
    }

    private native void native_init(boolean arg1) {
    }

    public static CursorWindow newFromParcel(Parcel parcel0) {
    }

    @Override  // android.database.CursorWindow
    protected void onAllReferencesReleased() {
    }

    @Override  // android.database.CursorWindow
    public boolean putBlob(byte[] arr_b, int v, int v1) {
        boolean z;
        this.acquireReference();
        try {
            z = this.putBlob_native(arr_b, v - this.mStartPos, v1);
        }
        catch(Throwable throwable0) {
            this.releaseReference();
            throw throwable0;
        }
        this.releaseReference();
        return z;
    }

    private native boolean putBlob_native(byte[] arg1, int arg2, int arg3) {
    }

    @Override  // android.database.CursorWindow
    public boolean putDouble(double f, int v, int v1) {
    }

    private native boolean putDouble_native(double arg1, int arg2, int arg3) {
    }

    @Override  // android.database.CursorWindow
    public boolean putLong(long v, int v1, int v2) {
        boolean z;
        this.acquireReference();
        try {
            z = this.putLong_native(v, v1 - this.mStartPos, v2);
        }
        catch(Throwable throwable0) {
            this.releaseReference();
            throw throwable0;
        }
        this.releaseReference();
        return z;
    }

    private native boolean putLong_native(long arg1, int arg2, int arg3) {
    }

    @Override  // android.database.CursorWindow
    public boolean putNull(int v, int v1) {
    }

    private native boolean putNull_native(int arg1, int arg2) {
    }

    @Override  // android.database.CursorWindow
    public boolean putString(String s, int v, int v1) {
        boolean z;
        this.acquireReference();
        try {
            z = this.putString_native(s, v - this.mStartPos, v1);
        }
        catch(Throwable throwable0) {
            this.releaseReference();
            throw throwable0;
        }
        this.releaseReference();
        return z;
    }

    private native boolean putString_native(String arg1, int arg2, int arg3) {
    }

    @Override  // android.database.CursorWindow
    public boolean setNumColumns(int v) {
    }

    private native boolean setNumColumns_native(int arg1) {
    }

    @Override  // android.database.CursorWindow
    public void setStartPosition(int v) {
        this.mStartPos = v;
    }

    @Override  // android.database.CursorWindow, android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }

    final class dji.thirdparty.ciphersql.CursorWindow.1 implements Parcelable.Creator {
        public CursorWindow createFromParcel(Parcel parcel0) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
        }

        public CursorWindow[] newArray(int v) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
        }
    }

}


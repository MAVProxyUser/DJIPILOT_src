package com.google.android.gms.common.data;

import android.content.ContentValues;
import android.database.CharArrayBuffer;
import android.database.Cursor;
import android.database.CursorWindow;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.util.Log;
import com.google.android.gms.common.internal.Asserts;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.sqlite.CursorWrapper;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.HashMap;

public final class DataHolder extends AbstractSafeParcelable implements Closeable {
    public static class Builder {
        private final String[] zalq;
        private final ArrayList zalz;
        private final String zama;
        private final HashMap zamb;
        private boolean zamc;
        private String zamd;

        private Builder(String[] arr_s, String s) {
        }

        Builder(String[] arr_s, String s, zab zab0) {
            this(arr_s, null);
        }

        public DataHolder build(int v) {
            return new DataHolder(this, v, null, null);
        }

        public DataHolder build(int v, Bundle bundle0) {
        }

        public Builder withRow(ContentValues contentValues0) {
        }

        static String[] zaa(Builder dataHolder$Builder0) {
        }

        public Builder zaa(HashMap hashMap0) {
            int v;
            Asserts.checkNotNull(hashMap0);
            String s = this.zama;
            if(s == null) {
                v = -1;
            }
            else {
                Object object0 = hashMap0.get(s);
                if(object0 == null) {
                    v = -1;
                }
                else {
                    Integer integer0 = (Integer)this.zamb.get(object0);
                    if(integer0 == null) {
                        this.zamb.put(object0, Integer.valueOf(this.zalz.size()));
                        v = -1;
                    }
                    else {
                        v = (int)integer0;
                    }
                }
            }
            if(v == -1) {
                this.zalz.add(hashMap0);
            }
            else {
                this.zalz.remove(v);
                this.zalz.add(v, hashMap0);
            }
            this.zamc = false;
            return this;
        }

        static ArrayList zab(Builder dataHolder$Builder0) {
        }
    }

    public static final class zaa extends RuntimeException {
        public zaa(String s) {
        }
    }

    public static final Parcelable.Creator CREATOR;
    private boolean mClosed;
    private final int zalf;
    private final String[] zalq;
    private Bundle zalr;
    private final CursorWindow[] zals;
    private final int zalt;
    private final Bundle zalu;
    private int[] zalv;
    private int zalw;
    private boolean zalx;
    private static final Builder zaly;

    static {
    }

    DataHolder(int v, String[] arr_s, CursorWindow[] arr_cursorWindow, int v1, Bundle bundle0) {
        this.mClosed = false;
        this.zalx = true;
        this.zalf = v;
        this.zalq = arr_s;
        this.zals = arr_cursorWindow;
        this.zalt = v1;
        this.zalu = bundle0;
    }

    public DataHolder(Cursor cursor0, int v, Bundle bundle0) {
    }

    private DataHolder(Builder dataHolder$Builder0, int v, Bundle bundle0) {
    }

    private DataHolder(Builder dataHolder$Builder0, int v, Bundle bundle0, int v1) {
    }

    DataHolder(Builder dataHolder$Builder0, int v, Bundle bundle0, int v1, zab zab0) {
        this(dataHolder$Builder0, v, bundle0, -1);
    }

    DataHolder(Builder dataHolder$Builder0, int v, Bundle bundle0, zab zab0) {
    }

    private DataHolder(CursorWrapper cursorWrapper0, int v, Bundle bundle0) {
    }

    public DataHolder(String[] arr_s, CursorWindow[] arr_cursorWindow, int v, Bundle bundle0) {
    }

    public static Builder builder(String[] arr_s) {
    }

    @Override
    public final void close() {
    }

    public static DataHolder empty(int v) {
        return new DataHolder(DataHolder.zaly, v, null);
    }

    @Override
    protected final void finalize() throws Throwable {
        try {
            if((this.zalx) && this.zals.length > 0 && !this.isClosed()) {
                this.close();
                Log.e("DataBuffer", "Internal data leak within a DataBuffer object detected!  Be sure to explicitly call release() on all DataBuffer extending objects when you are done with them. (internal object: " + this.toString() + ")");
            }
        }
        catch(Throwable throwable0) {
            super.finalize();
            throw throwable0;
        }
        super.finalize();
    }

    public final boolean getBoolean(String s, int v, int v1) {
    }

    public final byte[] getByteArray(String s, int v, int v1) {
    }

    public final int getCount() {
    }

    public final int getInteger(String s, int v, int v1) {
    }

    public final long getLong(String s, int v, int v1) {
    }

    public final Bundle getMetadata() {
    }

    public final int getStatusCode() {
    }

    public final String getString(String s, int v, int v1) {
    }

    public final int getWindowIndex(int v) {
    }

    public final boolean hasColumn(String s) {
    }

    public final boolean hasNull(String s, int v, int v1) {
    }

    public final boolean isClosed() {
    }

    @Override  // android.os.Parcelable
    public final void writeToParcel(Parcel parcel0, int v) {
    }

    private final void zaa(String s, int v) {
    }

    private static CursorWindow[] zaa(Builder dataHolder$Builder0, int v) {
    }

    private static CursorWindow[] zaa(CursorWrapper cursorWrapper0) {
        int v3;
        int v2;
        int v1;
        ArrayList arrayList0 = new ArrayList();
        try {
            int v = cursorWrapper0.getCount();
            CursorWindow cursorWindow0 = cursorWrapper0.getWindow();
            if(cursorWindow0 != null && cursorWindow0.getStartPosition() == 0) {
                cursorWindow0.acquireReference();
                cursorWrapper0.setWindow(null);
                arrayList0.add(cursorWindow0);
                v1 = cursorWindow0.getNumRows();
            }
            else {
                v1 = 0;
            }
            while(true) {
            label_10:
                if(v1 >= v || !cursorWrapper0.moveToPosition(v1)) {
                    goto label_29;
                }
                CursorWindow cursorWindow1 = cursorWrapper0.getWindow();
                if(cursorWindow1 == null) {
                    cursorWindow1 = new CursorWindow(false);
                    cursorWindow1.setStartPosition(v1);
                    cursorWrapper0.fillWindow(v1, cursorWindow1);
                }
                else {
                    cursorWindow1.acquireReference();
                    cursorWrapper0.setWindow(null);
                }
                if(cursorWindow1.getNumRows() == 0) {
                    goto label_29;
                }
                arrayList0.add(cursorWindow1);
                v2 = cursorWindow1.getStartPosition();
                v3 = cursorWindow1.getNumRows();
                break;
            }
        }
        catch(Throwable throwable0) {
            cursorWrapper0.close();
            throw throwable0;
        }
        v1 = v2 + v3;
        goto label_10;
    label_29:
        cursorWrapper0.close();
        return (CursorWindow[])arrayList0.toArray(new CursorWindow[arrayList0.size()]);
    }

    public final float zaa(String s, int v, int v1) {
    }

    public final void zaa(String s, int v, int v1, CharArrayBuffer charArrayBuffer0) {
    }

    public final double zab(String s, int v, int v1) {
    }

    public final void zaca() {
    }
}


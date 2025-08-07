package com.google.android.gms.common.data;

import android.database.CharArrayBuffer;
import android.net.Uri;

public class DataBufferRef {
    protected final DataHolder mDataHolder;
    protected int mDataRow;
    private int zaln;

    public DataBufferRef(DataHolder dataHolder0, int v) {
    }

    protected void copyToBuffer(String s, CharArrayBuffer charArrayBuffer0) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    protected boolean getBoolean(String s) {
    }

    protected byte[] getByteArray(String s) {
    }

    protected int getDataRow() {
        return this.mDataRow;
    }

    protected double getDouble(String s) {
        return this.mDataHolder.zab(s, this.mDataRow, this.zaln);
    }

    protected float getFloat(String s) {
    }

    protected int getInteger(String s) {
    }

    protected long getLong(String s) {
    }

    protected String getString(String s) {
        return this.mDataHolder.getString(s, this.mDataRow, this.zaln);
    }

    public boolean hasColumn(String s) {
    }

    protected boolean hasNull(String s) {
        return this.mDataHolder.hasNull(s, this.mDataRow, this.zaln);
    }

    @Override
    public int hashCode() {
    }

    public boolean isDataValid() {
    }

    protected Uri parseUri(String s) {
    }

    protected final void zag(int v) {
    }
}


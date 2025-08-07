package org.greenrobot.greendao.internal;

import android.content.ContentResolver;
import android.database.CharArrayBuffer;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.CursorWindow;
import android.database.DataSetObserver;
import android.net.Uri;
import android.os.Bundle;

public final class FastCursor implements Cursor {
    private final int count;
    private int position;
    private final CursorWindow window;

    public FastCursor(CursorWindow cursorWindow0) {
    }

    @Override  // android.database.Cursor
    public void close() {
    }

    @Override  // android.database.Cursor
    public void copyStringToBuffer(int v, CharArrayBuffer charArrayBuffer0) {
    }

    @Override  // android.database.Cursor
    public void deactivate() {
    }

    @Override  // android.database.Cursor
    public byte[] getBlob(int v) {
    }

    @Override  // android.database.Cursor
    public int getColumnCount() {
    }

    @Override  // android.database.Cursor
    public int getColumnIndex(String s) {
    }

    @Override  // android.database.Cursor
    public int getColumnIndexOrThrow(String s) throws IllegalArgumentException {
    }

    @Override  // android.database.Cursor
    public String getColumnName(int v) {
    }

    @Override  // android.database.Cursor
    public String[] getColumnNames() {
        throw new UnsupportedOperationException();
    }

    @Override  // android.database.Cursor
    public int getCount() {
    }

    @Override  // android.database.Cursor
    public double getDouble(int v) {
    }

    @Override  // android.database.Cursor
    public Bundle getExtras() {
    }

    @Override  // android.database.Cursor
    public float getFloat(int v) {
    }

    @Override  // android.database.Cursor
    public int getInt(int v) {
    }

    @Override  // android.database.Cursor
    public long getLong(int v) {
    }

    @Override  // android.database.Cursor
    public Uri getNotificationUri() {
    }

    @Override  // android.database.Cursor
    public int getPosition() {
    }

    @Override  // android.database.Cursor
    public short getShort(int v) {
    }

    @Override  // android.database.Cursor
    public String getString(int v) {
        return this.window.getString(this.position, v);
    }

    @Override  // android.database.Cursor
    public int getType(int v) {
    }

    @Override  // android.database.Cursor
    public boolean getWantsAllOnMoveCalls() {
        throw new UnsupportedOperationException();
    }

    @Override  // android.database.Cursor
    public boolean isAfterLast() {
    }

    @Override  // android.database.Cursor
    public boolean isBeforeFirst() {
    }

    @Override  // android.database.Cursor
    public boolean isClosed() {
        throw new UnsupportedOperationException();
    }

    @Override  // android.database.Cursor
    public boolean isFirst() {
    }

    @Override  // android.database.Cursor
    public boolean isLast() {
    }

    @Override  // android.database.Cursor
    public boolean isNull(int v) {
    }

    @Override  // android.database.Cursor
    public boolean move(int v) {
    }

    @Override  // android.database.Cursor
    public boolean moveToFirst() {
        this.position = 0;
        return this.count > 0;
    }

    @Override  // android.database.Cursor
    public boolean moveToLast() {
    }

    @Override  // android.database.Cursor
    public boolean moveToNext() {
    }

    @Override  // android.database.Cursor
    public boolean moveToPosition(int v) {
        if(v >= 0 && v < this.count) {
            this.position = v;
            return true;
        }
        return false;
    }

    @Override  // android.database.Cursor
    public boolean moveToPrevious() {
    }

    @Override  // android.database.Cursor
    public void registerContentObserver(ContentObserver contentObserver0) {
        throw new UnsupportedOperationException();
    }

    @Override  // android.database.Cursor
    public void registerDataSetObserver(DataSetObserver dataSetObserver0) {
        throw new UnsupportedOperationException();
    }

    @Override  // android.database.Cursor
    public boolean requery() {
    }

    @Override  // android.database.Cursor
    public Bundle respond(Bundle bundle0) {
    }

    @Override  // android.database.Cursor
    public void setNotificationUri(ContentResolver contentResolver0, Uri uri0) {
        throw new UnsupportedOperationException();
    }

    @Override  // android.database.Cursor
    public void unregisterContentObserver(ContentObserver contentObserver0) {
    }

    @Override  // android.database.Cursor
    public void unregisterDataSetObserver(DataSetObserver dataSetObserver0) {
    }
}


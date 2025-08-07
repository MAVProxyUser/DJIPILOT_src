package com.google.android.gms.common.sqlite;

import android.database.AbstractWindowedCursor;
import android.database.CrossProcessCursor;
import android.database.Cursor;
import android.database.CursorWindow;

public class CursorWrapper extends android.database.CursorWrapper implements CrossProcessCursor {
    private AbstractWindowedCursor zzez;

    public CursorWrapper(Cursor cursor0) {
    }

    @Override  // android.database.CrossProcessCursor
    public void fillWindow(int v, CursorWindow cursorWindow0) {
    }

    @Override  // android.database.CrossProcessCursor
    public CursorWindow getWindow() {
    }

    @Override  // android.database.CursorWrapper
    public Cursor getWrappedCursor() {
    }

    @Override  // android.database.CrossProcessCursor
    public boolean onMove(int v, int v1) {
        return this.zzez.onMove(v, v1);
    }

    public void setWindow(CursorWindow cursorWindow0) {
    }
}


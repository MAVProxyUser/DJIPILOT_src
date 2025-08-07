package dji.thirdparty.ciphersql;

import android.database.CharArrayBuffer;
import java.util.HashMap;

public abstract class AbstractWindowedCursor extends AbstractCursor {
    public CursorWindow mWindow;

    @Override  // dji.thirdparty.ciphersql.AbstractCursor
    protected void checkPosition() {
    }

    @Override  // dji.thirdparty.ciphersql.AbstractCursor
    public void copyStringToBuffer(int v, CharArrayBuffer charArrayBuffer0) {
    }

    @Override  // dji.thirdparty.ciphersql.AbstractCursor
    public byte[] getBlob(int v) {
    }

    @Override  // dji.thirdparty.ciphersql.AbstractCursor
    public double getDouble(int v) {
        this.checkPosition();
        HashMap hashMap0 = this.mUpdatedRows;
        synchronized(hashMap0) {
            if(this.isFieldUpdated(v)) {
                return ((Number)this.getUpdatedField(v)).doubleValue();
            }
        }
        return this.mWindow.getDouble(this.mPos, v);
    }

    @Override  // dji.thirdparty.ciphersql.AbstractCursor
    public float getFloat(int v) {
    }

    @Override  // dji.thirdparty.ciphersql.AbstractCursor
    public int getInt(int v) {
    }

    @Override  // dji.thirdparty.ciphersql.AbstractCursor
    public long getLong(int v) {
    }

    @Override  // dji.thirdparty.ciphersql.AbstractCursor
    public short getShort(int v) {
    }

    @Override  // dji.thirdparty.ciphersql.AbstractCursor
    public String getString(int v) {
    }

    @Override  // dji.thirdparty.ciphersql.AbstractCursor
    public int getType(int v) {
    }

    @Override  // dji.thirdparty.ciphersql.AbstractCursor
    public android.database.CursorWindow getWindow() {
        return this.getWindow();
    }

    @Override  // dji.thirdparty.ciphersql.AbstractCursor
    public CursorWindow getWindow() {
    }

    public boolean hasWindow() {
        return this.mWindow != null;
    }

    public boolean isBlob(int v) {
    }

    public boolean isFloat(int v) {
    }

    public boolean isLong(int v) {
    }

    @Override  // dji.thirdparty.ciphersql.AbstractCursor
    public boolean isNull(int v) {
    }

    public boolean isString(int v) {
        this.checkPosition();
        HashMap hashMap0 = this.mUpdatedRows;
        synchronized(hashMap0) {
            if(this.isFieldUpdated(v)) {
                Object object0 = this.getUpdatedField(v);
                return object0 == null || ((object0 instanceof String));
            }
        }
        return this.mWindow.isString(this.mPos, v);
    }

    public void setWindow(CursorWindow cursorWindow0) {
    }
}


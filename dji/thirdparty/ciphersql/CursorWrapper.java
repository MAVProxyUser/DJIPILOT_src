package dji.thirdparty.ciphersql;

public class CursorWrapper extends android.database.CursorWrapper implements Cursor {
    private final Cursor mCursor;

    public CursorWrapper(Cursor cursor0) {
        super(cursor0);
        this.mCursor = cursor0;
    }

    @Override  // android.database.CursorWrapper, dji.thirdparty.ciphersql.Cursor
    public int getType(int v) {
    }

    @Override  // android.database.CursorWrapper
    public android.database.Cursor getWrappedCursor() {
        return this.getWrappedCursor();
    }

    public Cursor getWrappedCursor() {
    }
}


package dji.thirdparty.ciphersql;

import android.database.CrossProcessCursor;
import android.database.CursorWindow;

public class CrossProcessCursorWrapper extends CursorWrapper implements CrossProcessCursor {
    public CrossProcessCursorWrapper(Cursor cursor0) {
    }

    @Override  // android.database.CrossProcessCursor
    public void fillWindow(int v, CursorWindow cursorWindow0) {
    }

    @Override  // android.database.CrossProcessCursor
    public CursorWindow getWindow() {
        return null;
    }

    @Override  // android.database.CrossProcessCursor
    public boolean onMove(int v, int v1) {
    }
}


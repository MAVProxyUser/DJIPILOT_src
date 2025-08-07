package org.greenrobot.greendao;

import android.database.Cursor;
import java.util.List;
import org.greenrobot.greendao.internal.TableStatements;

public final class InternalQueryDaoAccess {
    private final AbstractDao dao;

    public InternalQueryDaoAccess(AbstractDao abstractDao0) {
    }

    public static TableStatements getStatements(AbstractDao abstractDao0) {
        return abstractDao0.getStatements();
    }

    public TableStatements getStatements() {
        return this.dao.getStatements();
    }

    public List loadAllAndCloseCursor(Cursor cursor0) {
    }

    public Object loadCurrent(Cursor cursor0, int v, boolean z) {
    }

    public Object loadUniqueAndCloseCursor(Cursor cursor0) {
        return this.dao.loadUniqueAndCloseCursor(cursor0);
    }
}


package com.dji.diagnostic.db.dao;

import java.util.Map;
import org.greenrobot.greendao.AbstractDaoSession;
import org.greenrobot.greendao.database.Database;
import org.greenrobot.greendao.identityscope.IdentityScopeType;
import org.greenrobot.greendao.internal.DaoConfig;

public class DaoSession extends AbstractDaoSession {
    private final DaoConfig bWi;
    private final DaoConfig bWj;
    private final DaoConfig bWk;
    private final DaoConfig bWl;
    private final DaoConfig bWm;
    private final DaoConfig bWn;
    private final TableFaqEntityDao bWo;
    private final TableHmsEntityDao bWp;
    private final TableLogRecordEntityDao bWq;
    private final TableModuleEntityDao bWr;
    private final TableTypeEntityDao bWs;
    private final TableVersionEntityDao bWt;

    public DaoSession(Database database0, IdentityScopeType identityScopeType0, Map map0) {
    }

    public TableFaqEntityDao Nr() {
        return this.bWo;
    }

    public TableHmsEntityDao Ns() {
    }

    public TableLogRecordEntityDao Nt() {
    }

    public TableModuleEntityDao Nu() {
    }

    public TableTypeEntityDao Nv() {
    }

    public TableVersionEntityDao Nw() {
    }

    public void clear() {
    }
}


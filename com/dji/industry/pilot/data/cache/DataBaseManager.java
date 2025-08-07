package com.dji.industry.pilot.data.cache;

import android.content.Context;
import com.dji.industry.pilot.data.cache.dao.DaoMaster;
import com.dji.industry.pilot.data.cache.dao.DaoSession;

public class DataBaseManager {
    static final class SingletonHolder {
        private static DataBaseManager cCL;

        static {
            SingletonHolder.cCL = new DataBaseManager();
        }

        static DataBaseManager Vp() {
        }
    }

    private static volatile boolean INITIALIZED;
    private static final boolean cCF;
    private static final String cCG;
    private static final String cCH;
    private static final String cCI;
    private DaoMaster cCJ;
    private DaoSession cCK;

    static {
    }

    public DaoSession Vo() {
    }

    public static DataBaseManager getInstance() {
    }

    public void initialize(Context context0) {
    }
}


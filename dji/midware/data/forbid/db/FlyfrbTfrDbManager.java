package dji.midware.data.forbid.db;

import android.content.Context;
import dji.thirdparty.afinal.FinalCipherDb;
import dji.thirdparty.afinal.FinalDb;

public class FlyfrbTfrDbManager extends FlyfrbBaseDbManager {
    private static final String ENCRYPTED_TFR_DB_NAME;
    private static final String FORBID_TFR_DB_AC;
    private static final String TFR_DB_ALIAS;
    private static final int TFR_DB_VERSION;
    private static final String TFR_DB_VERSION_KEY;
    private static FlyfrbTfrDbManager instance;

    static {
    }

    private FlyfrbTfrDbManager(Context context0) {
    }

    private void createDb() {
        this.mFlyfrbDb = FinalCipherDb.create(this.mContext.getApplicationContext(), null, "dji.nfztfr.confumix", false, 1, "QtYU8tZSvYNhgg9UjNYQJhIovT6YS6LyTyp7hNc5Os6y4U3dU6tvo01wJg7GAxaQ", null);
    }

    @Override  // dji.midware.data.forbid.db.FlyfrbBaseDbManager
    protected FinalDb getDb() {
    }

    @Override  // dji.midware.data.forbid.db.FlyfrbBaseDbManager
    protected String getDbAccessAlias() {
    }

    public static FlyfrbTfrDbManager getInstance() {
    }

    public static void init(Context context0) {
    }
}


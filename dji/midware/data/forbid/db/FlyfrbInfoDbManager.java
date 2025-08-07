package dji.midware.data.forbid.db;

import android.content.Context;
import dji.thirdparty.afinal.FinalDb;

public class FlyfrbInfoDbManager extends FlyfrbBaseDbManager {
    private static final String ENCRYPT_FLYFORBID_INFO_DB_NAME;
    private static final int FLYFORBID_INFO_DB_VER;
    private static final String FLYFRB_INFO_DB_ALIAS;
    private static final String FORBID_INFO_DB_AC;
    private static final int FORBID_INFO_DB_VER;
    private static final String KEY_CUR_INFO_DB_VERSION;
    private static FlyfrbInfoDbManager instance;

    static {
    }

    private FlyfrbInfoDbManager(Context context0) {
    }

    private void createDb() {
    }

    @Override  // dji.midware.data.forbid.db.FlyfrbBaseDbManager
    protected FinalDb getDb() {
    }

    @Override  // dji.midware.data.forbid.db.FlyfrbBaseDbManager
    public String getDbAccessAlias() {
    }

    public static FlyfrbInfoDbManager getInstance() {
    }

    public static void init(Context context0) {
    }
}


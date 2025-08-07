package dji.midware.data.forbid.db;

import android.content.Context;
import android.util.Log;
import com.dji.mapkit.core.models.DJILatLng;
import dji.log.DJILog;
import dji.midware.data.forbid.model.FlyForbidElementAirMap;
import dji.midware.data.forbid.util.FlyforbidUtils;
import dji.midware.data.forbid.util.NFZLogUtil;
import dji.midware.util.DjiSharedPreferencesManager;
import dji.thirdparty.afinal.FinalCipherDb.DbUpdateListener;
import dji.thirdparty.afinal.FinalCipherDb;
import dji.thirdparty.afinal.FinalDb;
import dji.thirdparty.ciphersql.database.SQLiteDatabase;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class FlyforbidDbManager extends FlyfrbBaseDbManager {
    private static final String BASIC_STATIC_DB_ALIAS;
    private static final String BASIC_STATIC_DB_NAME;
    private static final String BASIC_STATIC_DB_SIGNATURE_NAME;
    public static final int DB_VERSION_NFZ;
    private static final int DB_VERSION_NFZ_FOR_APP;
    private static final String ENCRYPTED_BASIC_STATIC_DB_NAME;
    public static final String KEY_CUR_APP_NFZ_DB_VERSION;
    public static final String KEY_FORCE_UG_APP_CIRCLE_DATA;
    public static final String KEY_FORCE_UG_APP_CIRCLE_DATA_VERIFY_FAIL;
    private static final String OLD_CIRCLE_DB_AC;
    private List basicStaticDbCache;
    private DbUpdateListener dbUpdateListener;
    private static FlyforbidDbManager instance;
    private List mDatabaseAirMapList;

    static {
    }

    private FlyforbidDbManager(Context context0) {
    }

    private void bubbleSortForAirmapDatas(ArrayList arrayList0, ArrayList arrayList1) {
        int v = arrayList1.size();
        for(int v1 = 1; v1 != 0; v1 = v3) {
            int v3 = 0;
            for(int v2 = 0; v2 != v - 1; ++v2) {
                if((((double)(((Double)arrayList1.get(v2)))) > ((double)(((Double)arrayList1.get(v2 + 1)))))) {
                    double f = (double)(((Double)arrayList1.get(v2)));
                    arrayList1.set(v2, arrayList1.get(v2 + 1));
                    arrayList1.set(v2 + 1, Double.valueOf(f));
                    FlyForbidElementAirMap flyForbidElementAirMap0 = (FlyForbidElementAirMap)arrayList0.get(v2);
                    arrayList0.set(v2, arrayList0.get(v2 + 1));
                    arrayList0.set(v2 + 1, flyForbidElementAirMap0);
                    v3 = 1;
                }
            }
        }
    }

    private boolean copyDataBaseCompat(String s, String s1) {
        return new File(FlyforbidDbManager.FLYFORBID_DB_INTERNAL_PATH).exists() ? FlyforbidUtils.copyDatabaseFromPath((FlyforbidDbManager.FLYFORBID_DB_INTERNAL_PATH + s1), s) : FlyforbidUtils.copyDatabaseFromAsset(this.mContext, s, FlyforbidDbManager.FLYFORBID_DB_INTERNAL_PATH.substring(FlyforbidDbManager.INTERNAL_ASSET_PATH.length()) + s1);
    }

    private void copyTestDbData() {
    }

    public boolean dbFileExists() {
    }

    @Override  // dji.midware.data.forbid.db.FlyfrbBaseDbManager
    protected FinalDb getDb() {
        if(this.mFlyfrbDb == null) {
            File file0 = this.mContext.getDatabasePath("dji.nfzdb2.confumix");
            if(DjiSharedPreferencesManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mContext, "key_cur_app_nfz_db_version", -1) != 8 || !file0.exists() || !this.verifyDbSignature()) {
                this.mContext.getDatabasePath("dji.nfzdb2.confumix").delete();
                DjiSharedPreferencesManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mContext, "key_cur_app_nfz_db_version", -1);
                int v = this.copyDataBaseCompat(file0.getPath(), "dji.nfzdb2.confumix") & this.copyDataBaseCompat(this.mContext.getDatabasePath("dji.nfzdb2.sig").getPath(), "dji.nfzdb2.sig");
                if(v != 0) {
                    DjiSharedPreferencesManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mContext, "key_cur_app_nfz_db_version", 8);
                }
                Log.e("nfz", "copy db file success: " + ((boolean)v));
                this.copyTestDbData();
            }
            this.dbUpdateListener = new DbUpdateListener() {
                @Override  // dji.thirdparty.afinal.FinalCipherDb$DbUpdateListener
                public void onDowngrade(SQLiteDatabase sQLiteDatabase0, int v, int v1) {
                }

                @Override  // dji.thirdparty.afinal.FinalCipherDb$DbUpdateListener
                public void onUpgrade(SQLiteDatabase sQLiteDatabase0, int v, int v1) {
                }
            };
            this.mFlyfrbDb = FinalCipherDb.create(this.mContext.getApplicationContext(), null, "dji.nfzdb2.confumix", false, 1, "1815fa2aa57026296da2c70dcb899dd2c48af1f28e58f42fecf63f915b2a49d0", this.dbUpdateListener);
            this.getVersionModel();
            if(this.mFlyfrbDb != null) {
                NFZLogUtil.savedLOGD(("circle db create success " + this.getDbVersion() + " " + this.getDataTimestamp()));
            }
        }
        return this.mFlyfrbDb;
    }

    @Override  // dji.midware.data.forbid.db.FlyfrbBaseDbManager
    public String getDbAccessAlias() {
    }

    private static float getDistance(DJILatLng dJILatLng0, DJILatLng dJILatLng1) {
    }

    public static FlyforbidDbManager getInstance() {
    }

    List getNearFlyForbidAreaAirMap(double f, double f1) {
    }

    public List getNearbyFlyForbidAreas(double f, double f1) {
        return this.getNearbyFlyforbidNFZ(f, f1);
    }

    List getNearbyFlyforbidNFZ(double f, double f1) {
    }

    private void getVersionModel() {
    }

    public static void init(Context context0) {
    }

    public boolean replaceDbFile(String s) {
        int v;
        File file0 = this.mContext.getDatabasePath("dji.nfzdb2.confumix");
        File file1 = this.mContext.getDatabasePath("dji.nfzdb2.sig");
        String s1 = file0.getParent();
        FlyforbidUtils.unZipFolder(s, s1);
        this.lock.lock();
        try {
            v = new File(s1 + "/data.db").renameTo(file0);
            goto label_10;
        }
        catch(Exception exception0) {
            v = 0;
            goto label_15;
            try {
            label_10:
                v &= new File(s1 + "/data.sig").renameTo(file1);
                this.mFlyfrbDb.reopen();
            }
            catch(Exception exception0) {
                try {
                label_15:
                    NFZLogUtil.savedLOGD(("circle db replaceDbFile exception: " + exception0.getMessage()));
                }
                catch(Throwable throwable0) {
                    this.lock.unlock();
                    throw throwable0;
                }
            }
            catch(Throwable throwable0) {
                this.lock.unlock();
                throw throwable0;
            }
        }
        catch(Throwable throwable0) {
            this.lock.unlock();
            throw throwable0;
        }
        this.lock.unlock();
        this.getVersionModel();
        DjiSharedPreferencesManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mContext, "key_cur_app_nfz_db_version", 8);
        NFZLogUtil.LOGD(("old db version after upgrade: " + this.getDbVersion()));
        DJILog.d("DatabaseUpdate", "basic version after upgrade: " + this.getDbVersion(), new Object[0]);
        return v != 0;
    }

    public boolean verifyDbSignature() {
    }
}


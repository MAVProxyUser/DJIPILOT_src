package dji.midware.data.forbid.db;

import android.content.Context;
import dji.midware.data.forbid.DJIFlyForbidController.FlyforbidDataSourceType;
import dji.midware.data.forbid.model.FlyfrbPolygonDbVersionModel;
import dji.midware.data.forbid.util.FlyforbidUtils;
import dji.midware.util.DJIEventBusUtil;
import dji.thirdparty.afinal.FinalDb;
import dji.thirdparty.afinal.db.table.TableInfo;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class FlyfrbPolygonMainDbManager extends FlyfrbBaseDbManager {
    public static final int DB_VERSION_NFZ;
    private static final String DEFAULT_DB_VERSION;
    public static final String DJI_GO_PRECISE_STATIC_DB_NAME;
    private static final String DJI_GO_PRECISE_STATIC_DB_VERSION_KEY;
    private static final String POLYGON_DB_AC;
    private static final String PRECISE_STATIC_DB_ALIAS;
    private static final int PRECISE_STATIC_DB_VERSION;
    private static FlyfrbPolygonMainDbManager instance;
    private List preciseStaticDbCache;

    static {
    }

    private FlyfrbPolygonMainDbManager(Context context0) {
        super(context0);
        this.preciseStaticDbCache = new ArrayList();
    }

    private boolean copyDatabaseCompat(String s) {
        return new File("nullflysafe/").exists() ? FlyforbidUtils.copyDatabaseFromPath("nullflysafe/flysafe_areas_djigo_confumix.db", s) : FlyforbidUtils.copyDatabaseFromAsset(this.mContext, s, "nullflysafe/".substring(FlyfrbPolygonMainDbManager.INTERNAL_ASSET_PATH.length()) + "flysafe_areas_djigo_confumix.db");
    }

    private void copyTestDbData(String s) {
    }

    @Override  // dji.midware.data.forbid.db.FlyfrbBaseDbManager
    protected FinalDb getDb() {
    }

    @Override  // dji.midware.data.forbid.db.FlyfrbBaseDbManager
    public String getDbAccessAlias() {
    }

    @Override  // dji.midware.data.forbid.db.FlyfrbBaseDbManager
    public String getDbVersion() {
        return this.mDbVersionModel == null ? "0.0.0.0" : this.mDbVersionModel.version;
    }

    private void getDbVersionAndSendEvent() {
        TableInfo.resetCheckState(FlyfrbPolygonDbVersionModel.class);
        List list0 = this.mFlyfrbDb.findAll(FlyfrbPolygonDbVersionModel.class);
        if(list0 != null && list0.size() > 0) {
            this.mDbVersionModel = (FlyfrbPolygonDbVersionModel)list0.get(0);
            FlyfrbDbInfoEvent flyfrbBaseDbManager$FlyfrbDbInfoEvent0 = new FlyfrbDbInfoEvent();
            flyfrbBaseDbManager$FlyfrbDbInfoEvent0.mDbType = FlyforbidDataSourceType.POLYGON_APP;
            flyfrbBaseDbManager$FlyfrbDbInfoEvent0.mDataTimeStamp = this.mDbVersionModel.data_timestamp;
            flyfrbBaseDbManager$FlyfrbDbInfoEvent0.mDbVersion = this.mDbVersionModel.version;
            DJIEventBusUtil.getDefault().post(flyfrbBaseDbManager$FlyfrbDbInfoEvent0);
        }
    }

    public static FlyfrbPolygonMainDbManager getInstance() {
    }

    public List getNearbyFlyForbidAreas(double f, double f1) {
    }

    public static void init(Context context0) {
    }

    public boolean replaceDbFile(String s, String s1) {
    }
}


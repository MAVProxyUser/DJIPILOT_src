package dji.midware.data.forbid;

import android.content.Context;
import com.dji.mapkit.core.models.DJILatLng;
import dji.flyforbid.reflect.FlyForbidInjectManager;
import dji.flyforbid.reflect.FlyForbidToP3Injectable;
import dji.log.DJILog;
import dji.log.DJILogHelper;
import dji.midware.data.forbid.db.FlyforbidDbManager;
import dji.midware.data.forbid.db.FlyfrbInfoDbManager;
import dji.midware.data.forbid.db.FlyfrbPolygonMainDbManager;
import dji.midware.data.forbid.db.FlyfrbTfrDbManager;
import dji.midware.data.forbid.model.FlyForbidElement;
import dji.midware.data.forbid.model.FlyfrbCompatElement;
import dji.midware.data.forbid.model.FlyfrbPolygonMainElement;
import dji.midware.data.forbid.model.FlyfrbTfrElement;
import dji.midware.data.forbid.model.PolygonTfrArea;
import dji.midware.data.forbid.util.NFZLogUtil;
import dji.midware.data.model.P3.DataFlycGetPushForbidStatus;
import dji.midware.data.model.P3.DataFlycGetPushUnlimitState;
import dji.midware.data.model.P3.DataOsdGetPushCommon;
import dji.midware.util.DJIEventBusUtil;
import dji.midware.util.DjiSharedPreferencesManager;
import dji.pilot.flyforbid.ChinaAirportWarnManager.AirportWarningAreaTakeoffState;
import dji.pilot.flyforbid.FlyfrbTipEventManager;
import dji.pilot.flyforbid.sdk.SDKFlyZoneWarningState;
import java.util.ArrayList;
import java.util.List;

public final class DJIFlyForbidController {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class CheckingDataState extends Enum {
        private static final CheckingDataState[] $VALUES;
        public static final enum CheckingDataState CHECKING;
        public static final enum CheckingDataState FINISHED;

        static {
        }

        private CheckingDataState(String s, int v) {
            super(s, v);
        }

        public static CheckingDataState valueOf(String s) {
        }

        public static CheckingDataState[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class FlyforbidDataSourceType extends Enum {
        private static final FlyforbidDataSourceType[] $VALUES;
        public static final enum FlyforbidDataSourceType AIRMAP;
        public static final enum FlyforbidDataSourceType CIRCLE_OLD_APP;
        public static final enum FlyforbidDataSourceType DJI;
        public static final enum FlyforbidDataSourceType POLYGON_1860;
        public static final enum FlyforbidDataSourceType POLYGON_APP;

        static {
        }

        private FlyforbidDataSourceType(String s, int v) {
        }

        public static FlyforbidDataSourceType valueOf(String s) {
            return (FlyforbidDataSourceType)Enum.valueOf(FlyforbidDataSourceType.class, s);
        }

        public static FlyforbidDataSourceType[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class FlyfrbDatabaseInitEvent extends Enum {
        private static final FlyfrbDatabaseInitEvent[] $VALUES;
        public static final enum FlyfrbDatabaseInitEvent TRUE;

        static {
        }

        private FlyfrbDatabaseInitEvent(String s, int v) {
        }

        public static FlyfrbDatabaseInitEvent valueOf(String s) {
        }

        public static FlyfrbDatabaseInitEvent[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class RefreshFlyfrbDataState extends Enum {
        private static final RefreshFlyfrbDataState[] $VALUES;
        public static final enum RefreshFlyfrbDataState NONE;
        public static final enum RefreshFlyfrbDataState READ_FROM_CACHE;
        public static final enum RefreshFlyfrbDataState REFRESH_CACHE;

        static {
        }

        private RefreshFlyfrbDataState(String s, int v) {
        }

        public static RefreshFlyfrbDataState valueOf(String s) {
        }

        public static RefreshFlyfrbDataState[] values() {
            return (RefreshFlyfrbDataState[])RefreshFlyfrbDataState.$VALUES.clone();
        }
    }

    public static final String AIRMAP_DATA_SOURCE;
    public static final String DEFAULT_RECORD_EMAIL;
    public static final String DJI_DATA_SOURCE;
    private static final int EXPIRATE_TIME_LAST_AIRPORT_WARNING_STATE;
    private static final String KEY_AIRPORT_WARNING_STATE;
    public static final String KEY_CUR_USE_GEO_SYSTEM;
    public static final String KEY_DJI_SERVER_TIME;
    public static final String KEY_FLY_FORBID_DATA_SOURCE;
    private static final String KEY_LAST_TIME_SAVED_AIRPORT_WARNING_STATE;
    private boolean checkAirportWrnTakeoffState;
    public static final int dbversion;
    private static DJIFlyForbidController instance;
    boolean isCheckingRemovedList;
    private boolean isFlyfrbDataBaseLoaded;
    private boolean isMotorUpForAirportWrn;
    boolean isSDKLogic;
    private FlyForbidElement lastStrongWarningArea;
    private static AirportWarningAreaTakeoffState mAirportWarningAreaTakeoffState;
    private static volatile List mCheckResultList;
    private List mCompleteAreasNearBy;
    private Context mContext;
    private FlyForbidElement mCurForbidArea;
    private List mCurSWAreasAround;
    private List mCurUnlockableAreasAround;
    private FlyForbidElement mCurWarningArea;
    private DJIWarningAreaState mCurWarningState;
    private List mFlyfrbPolygonSubElements;
    private List mHaveRemovedList;
    private FlyForbidToP3Injectable mInjectableToP3;
    private double mLastCheckedLat;
    private double mLastCheckedLng;
    private List mStrongWarningAreaList;
    private List mStrongWarningUnlockedList;
    private List mWarningAreaList;

    static {
    }

    public DJIFlyForbidController(Context context0) {
        this.isFlyfrbDataBaseLoaded = false;
        this.mCompleteAreasNearBy = new ArrayList();
        this.mFlyfrbPolygonSubElements = new ArrayList();
        this.mCurWarningState = DJIWarningAreaState.None;
        this.mLastCheckedLat = 0.0;
        this.mLastCheckedLng = 0.0;
        this.mInjectableToP3 = FlyForbidInjectManager.cRX();
        this.isCheckingRemovedList = false;
        this.isSDKLogic = false;
        this.checkAirportWrnTakeoffState = false;
        this.isMotorUpForAirportWrn = true;
        this.mCurUnlockableAreasAround = new ArrayList();
        this.mCurSWAreasAround = new ArrayList();
        this.mContext = context0.getApplicationContext();
        this.mWarningAreaList = new ArrayList();
        this.mStrongWarningAreaList = new ArrayList();
        Thread thread0 = new Thread(new Runnable() {
            @Override
            public void run() {
            }
        });
        thread0.setName("Flyfrb Load Thread");
        thread0.start();
        this.mHaveRemovedList = new ArrayList();
        this.mStrongWarningUnlockedList = new ArrayList();
        this.initAirportWarnState();
        DJIEventBusUtil.register(this);
    }

    static boolean access$002(DJIFlyForbidController dJIFlyForbidController0, boolean z) {
    }

    public int checkAreaNumAround(double f, double f1) {
    }

    public List checkNearFlyForbidArea(double f, double f1) {
    }

    public List checkNearFlyfrbAreaOpReloadDb(double f, double f1, RefreshFlyfrbDataState dJIFlyForbidController$RefreshFlyfrbDataState0) {
        if(dJIFlyForbidController$RefreshFlyfrbDataState0 == RefreshFlyfrbDataState.REFRESH_CACHE) {
            this.resetDbRefreshFlag();
        }
        if(dJIFlyForbidController$RefreshFlyfrbDataState0 == RefreshFlyfrbDataState.READ_FROM_CACHE) {
            this.mLastCheckedLat = 0.0;
            this.mLastCheckedLng = 0.0;
        }
        return this.checkNearFlyForbidArea(f, f1);
    }

    public int checkSWAreasAround(double f, double f1) {
        this.mCurSWAreasAround.clear();
        if(DJIFlyForbidController.mCheckResultList == null || (DJIFlyForbidController.mCheckResultList.isEmpty())) {
            this.checkNearFlyForbidArea(f, f1);
        }
        if(DJIFlyForbidController.mCheckResultList == null) {
            return 0;
        }
        int v = DJIFlyForbidController.mCheckResultList.size() - 1;
        int v1 = 0;
        while(v >= 0) {
            FlyForbidElement flyForbidElement0 = (FlyForbidElement)DJIFlyForbidController.mCheckResultList.get(v);
            if(flyForbidElement0.level == LevelType.STRONG_WARNING.value() && ((((double)this.getDistance(f, f1, flyForbidElement0.lat, flyForbidElement0.lng)) < ((double)flyForbidElement0.radius) + 5000.0))) {
                NFZLogUtil.LOGD(("" + flyForbidElement0.area_id));
                this.mCurSWAreasAround.add(flyForbidElement0);
                ++v1;
            }
            --v;
        }
        return v1;
    }

    // String Decryptor: 4 succeeded, 0 failed
    private long currentTimeSencs() {
    }

    private void filtUnlockedItemFromCheckList() {
    }

    public FlyForbidElement findAreaByCoordinate(double f, double f1, int v) {
    }

    public FlyForbidElement findAreaById(int v) {
        List list0 = FlyfrbPolygonMainDbManager.getInstance().findAllByWhere(FlyfrbPolygonMainElement.class, "area_id=" + v);
        if(list0 == null || (list0.isEmpty())) {
            list0 = FlyfrbTfrDbManager.getInstance().findAllByWhere(PolygonTfrArea.class, "area_id=" + v);
        }
        if(list0 == null || (list0.isEmpty())) {
            list0 = FlyforbidDbManager.getInstance().findAllByWhere(FlyfrbCompatElement.class, "area_id=" + v);
        }
        if(list0 == null || (list0.isEmpty())) {
            list0 = FlyfrbTfrDbManager.getInstance().findAllByWhere(FlyfrbTfrElement.class, "area_id=" + v);
        }
        return list0 == null || (list0.isEmpty()) ? null : ((FlyForbidElement)list0.get(0));
    }

    private List generateCheckList(double f, double f1) {
    }

    public static AirportWarningAreaTakeoffState getAirportWarningAreaTakeoffState() {
    }

    public List getCanUnlockAreaInside() {
        List list0 = new ArrayList();
        if(!FlyfrbTipEventManager.dKP()) {
            return list0;
        }
        for(Object object0: DataFlycGetPushForbidStatus.getInstance().getNewNfzDescs()) {
            NewNfzDesc newNfzDesc0 = (NewNfzDesc)object0;
            if(!newNfzDesc0.isAuthZone) {
                continue;
            }
            FlyForbidElement flyForbidElement0 = this.findAreaById(newNfzDesc0.mAreaId);
            if(flyForbidElement0 == null) {
                continue;
            }
            list0.add(flyForbidElement0);
        }
        return list0;
    }

    public static List getCheckResult() {
    }

    public FlyForbidElement getCurForbidArea() {
    }

    public List getCurSWAreasAround() {
    }

    public List getCurUnlockableAreasAround() {
    }

    public FlyForbidElement getCurWarningArea() {
    }

    public static String getDataSource(Context context0) {
        return DjiSharedPreferencesManager.Wwwwwww(context0, "key_fly_forbid_data_source", "dji");
    }

    public static float getDistance(DJILatLng dJILatLng0, DJILatLng dJILatLng1) {
    }

    public float getDistance(double f, double f1, double f2, double f3) {
    }

    public List getFlyForbidElementsByIds(ArrayList arrayList0) {
    }

    public List getFlyfrbPolygonSubElements() {
    }

    public List getHaveRemovedList() {
    }

    public static DJIFlyForbidController getInstance() {
    }

    public static DJIFlyForbidController getInstance(Context context0) {
    }

    public FlyForbidElement getLastStrongWarningArea() {
    }

    public List getUnlimitAreaRecordElementsFromDataBase(String s, String s1) {
        if(this.isCheckingRemovedList) {
            return this.mHaveRemovedList;
        }
        this.mHaveRemovedList.clear();
        NFZLogUtil.LOGD(("**into refreshRemovedList user_id: " + s));
        FlyfrbInfoDbManager flyfrbInfoDbManager0 = FlyfrbInfoDbManager.getInstance();
        this.mHaveRemovedList = flyfrbInfoDbManager0.findAll(UnlimitAreaRecordElement.class);
        for(int v = this.mHaveRemovedList.size() - 1; v >= 0; --v) {
            UnlimitAreaRecordElement unlimitAreaRecordElement0 = (UnlimitAreaRecordElement)this.mHaveRemovedList.get(v);
            if(unlimitAreaRecordElement0.user_id != null && !unlimitAreaRecordElement0.user_id.equals(s)) {
                this.mHaveRemovedList.remove(v);
            }
            else if(!(unlimitAreaRecordElement0.flycsn.length() < 10 ? unlimitAreaRecordElement0.flycsn : unlimitAreaRecordElement0.flycsn.substring(0, 10)).equals((s1.length() < 10 ? s1 : s1.substring(0, 10)))) {
                this.mHaveRemovedList.remove(v);
            }
            else if(unlimitAreaRecordElement0.begin_at > 0x65F9FE30L || unlimitAreaRecordElement0.end_at < 0x65F9FE30L) {
                flyfrbInfoDbManager0.delete(unlimitAreaRecordElement0);
                this.mHaveRemovedList.remove(v);
            }
        }
        return this.mHaveRemovedList;
    }

    public void handleAirportWarningState() {
        DataFlycGetPushForbidStatus dataFlycGetPushForbidStatus0 = DataFlycGetPushForbidStatus.getInstance();
        if(!dataFlycGetPushForbidStatus0.isGetted() && (this.mInjectableToP3 != null && (this.mInjectableToP3.cSa()))) {
            NFZLogUtil.savedLOGD("handleAirportWarningState forbidStatus not got return!!");
            return;
        }
        if((this.checkAirportWrnTakeoffState) && !dataFlycGetPushForbidStatus0.has1860Db()) {
            DJILog.d("HeightLimit", "mCurWarningArea： " + this.mCurWarningArea, new Object[0]);
            AirportWarningAreaTakeoffState chinaAirportWarnManager$AirportWarningAreaTakeoffState0 = AirportWarningAreaTakeoffState.OUTSIDE;
            if(this.mCurWarningState == DJIWarningAreaState.InnerLimit && this.mCurWarningArea.level == 0 && this.mCurWarningArea.type == 0 && this.mCurWarningArea.country == 0x9C) {
                DJILog.d("HeightLimit", "change to INSIDE", new Object[0]);
                chinaAirportWarnManager$AirportWarningAreaTakeoffState0 = AirportWarningAreaTakeoffState.INSIDE;
                DJIEventBusUtil.getDefault().post(SDKFlyZoneWarningState.IN_WARNING_ZONE_WITH_HEIGHT_LIMITATION);
            }
            if(chinaAirportWarnManager$AirportWarningAreaTakeoffState0 != DJIFlyForbidController.mAirportWarningAreaTakeoffState) {
                DJILog.d("HeightLimit", "post mAirportWarningAreaTakeoffState: " + DJIFlyForbidController.mAirportWarningAreaTakeoffState, new Object[0]);
                if(DataFlycGetPushUnlimitState.getInstance().getUnlimitAreasEnabled() != 1) {
                    DJIFlyForbidController.mAirportWarningAreaTakeoffState = chinaAirportWarnManager$AirportWarningAreaTakeoffState0;
                    DJIEventBusUtil.getDefault().post(DJIFlyForbidController.mAirportWarningAreaTakeoffState);
                    DjiSharedPreferencesManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mContext, "key_airport_warning_state", DJIFlyForbidController.mAirportWarningAreaTakeoffState.getValue());
                    DjiSharedPreferencesManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mContext, "key_last_time_saved_airport_warning_state", System.currentTimeMillis());
                }
            }
            this.checkAirportWrnTakeoffState = false;
            return;
        }
        DJILog.d("HeightLimit", "!checkAirportWrnTakeoffState", new Object[0]);
    }

    public DJIWarningAreaState handleWarningArea(double f, double f1) {
    }

    private void initAirportWarnState() {
    }

    public boolean isFlyfrbDataBaseLoaded() {
    }

    public boolean isInStrongWarningArea(double f, double f1) {
    }

    public boolean isIntersectSegForbidAreas(List list0) {
    }

    public void onEvent3BackgroundThread(NfzAccountEvent nfzAccountEvent0) {
    }

    public void onEvent3BackgroundThread(DataOsdGetPushCommon dataOsdGetPushCommon0) {
    }

    public void onUnlockAreaChanged() {
    }

    public void refreshDatabase() {
    }

    public void refreshRemovedList(String s, String s1) {
        if("".equals(s1)) {
            return;
        }
        this.isCheckingRemovedList = true;
        this.mHaveRemovedList.clear();
        NFZLogUtil.LOGD(("**into refreshRemovedList user_id: " + s + " flycsn: " + s1));
        FlyfrbInfoDbManager flyfrbInfoDbManager0 = FlyfrbInfoDbManager.getInstance();
        this.mHaveRemovedList = flyfrbInfoDbManager0.findAll(UnlimitAreaRecordElement.class);
        if(this.mHaveRemovedList != null && !this.mHaveRemovedList.isEmpty()) {
            int v = this.mHaveRemovedList.size() - 1;
            while(v >= 0) {
                UnlimitAreaRecordElement unlimitAreaRecordElement0 = (UnlimitAreaRecordElement)this.mHaveRemovedList.get(v);
                NFZLogUtil.LOGD(("**into refreshRemovedList id: " + unlimitAreaRecordElement0.user_id + "sn: " + unlimitAreaRecordElement0.flycsn + "Nsn: " + s1));
                if(this.isSDKLogic) {
                    if((unlimitAreaRecordElement0.is_offline_unlocked) && unlimitAreaRecordElement0.user_id != null && !unlimitAreaRecordElement0.user_id.equals(s)) {
                        this.mHaveRemovedList.remove(v);
                        goto label_25;
                    }
                label_19:
                    if(!(unlimitAreaRecordElement0.flycsn.length() < 10 ? unlimitAreaRecordElement0.flycsn : unlimitAreaRecordElement0.flycsn.substring(0, 10)).equals((s1.length() < 10 ? s1 : s1.substring(0, 10)))) {
                        this.mHaveRemovedList.remove(v);
                    }
                    else if(unlimitAreaRecordElement0.begin_at > 0x65FA006FL || unlimitAreaRecordElement0.end_at < 0x65FA006FL) {
                        flyfrbInfoDbManager0.delete(unlimitAreaRecordElement0);
                        this.mHaveRemovedList.remove(v);
                    }
                }
                else {
                    if(!unlimitAreaRecordElement0.is_offline_unlocked || (unlimitAreaRecordElement0.user_id.equals(s))) {
                        goto label_19;
                    }
                    this.mHaveRemovedList.remove(v);
                }
            label_25:
                --v;
            }
            this.isCheckingRemovedList = false;
            return;
        }
        this.isCheckingRemovedList = false;
    }

    private void refreshSWUnlockedList(String s) {
    }

    public void refreshUnlockList(String s, String s1) {
        this.refreshRemovedList(s, s1);
        this.refreshSWUnlockedList(s1);
        this.mLastCheckedLat = 0.0;
        this.mLastCheckedLng = 0.0;
    }

    public void removeArrayFromCheckResult(List list0, String s, String s1) {
    }

    public List removeItemFromCheckResult(double f, double f1) {
        List list0 = new ArrayList();
        List list1 = new ArrayList();
        if(DJIFlyForbidController.mCheckResultList == null || (DJIFlyForbidController.mCheckResultList.isEmpty())) {
            this.checkNearFlyForbidArea(f, f1);
        }
        int v = 0;
        Object object0 = null;
        if(DJIFlyForbidController.mCheckResultList != null) {
            int v1 = DJIFlyForbidController.mCheckResultList.size() - 1;
            Object object1 = null;
            int v2 = 0;
            float f2 = 3.402823E+38f;
            while(v1 >= 0) {
                FlyForbidElement flyForbidElement0 = (FlyForbidElement)DJIFlyForbidController.mCheckResultList.get(v1);
                if(flyForbidElement0.level == LevelType.CAN_UNLIMIT.value()) {
                    float f3 = this.getDistance(f, f1, flyForbidElement0.lat, flyForbidElement0.lng);
                    if((f3 < ((float)flyForbidElement0.radius))) {
                        v2 = 1;
                    }
                    if((((double)f3) < ((double)flyForbidElement0.radius) + 2000.0)) {
                        ((ArrayList)list0).add(flyForbidElement0);
                        DJILogHelper.getInstance().LOGD("nfz", "remove inner id: " + flyForbidElement0.area_id, false, true);
                    }
                    if((Math.abs(f3 - ((float)flyForbidElement0.radius)) < f2)) {
                        f2 = Math.abs(f3 - ((float)flyForbidElement0.radius));
                        object1 = flyForbidElement0;
                    }
                }
                --v1;
            }
            if(!((ArrayList)list0).isEmpty()) {
                DJILogHelper.getInstance().LOGD("nfz", "remove size: " + ((ArrayList)list0).size(), false, true);
            }
            v = v2;
            object0 = object1;
        }
        if(object0 != null) {
            ((ArrayList)list1).add(object0);
        }
        return v == 0 ? list1 : list0;
    }

    public boolean replaceDbFile(String s, FlyforbidDataSourceType dJIFlyForbidController$FlyforbidDataSourceType0) {
    }

    public boolean replaceSDKDbFile(String s) {
        boolean z = FlyfrbPolygonMainDbManager.getInstance().replaceDbFile("flysafe_areas_djisdk.db", s);
        if(z) {
            DJILog.d("DatabaseUpdate", "replaceSDKDbFile successfully!!", new Object[0]);
            this.refreshDatabase();
        }
        return z;
    }

    private void resetDbRefreshFlag() {
    }

    public void setSDKLogic(boolean z) {
        this.isSDKLogic = z;
    }

    public void unlockSWArea(double f, double f1, String s) {
    }

    public static boolean useLicenseUnlock() {
    }
}


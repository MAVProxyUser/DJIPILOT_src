package dji.midware.data.forbid.db;

import android.content.Context;
import com.dji.mapkit.core.models.DJILatLng;
import dji.midware.data.forbid.DJIFlyForbidController.FlyforbidDataSourceType;
import dji.midware.data.forbid.model.FlyfrbPolygonDbVersionModel;
import dji.thirdparty.afinal.FinalDb;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;

public abstract class FlyfrbBaseDbManager {
    public static class FlyfrbDbInfoEvent {
        public long mDataTimeStamp;
        public FlyforbidDataSourceType mDbType;
        public String mDbVersion;

    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class UseAliasType extends Enum {
        private static final UseAliasType[] $VALUES;
        public static final enum UseAliasType APP_LOCAL;
        public static final enum UseAliasType SYSTEM_GENERATE;
        public static final enum UseAliasType UNINIT;
        private int value;

        static {
        }

        private UseAliasType(String s, int v, int v1) {
        }

        public int getValue() {
            return this.value;
        }

        public static UseAliasType valueOf(String s) {
            return (UseAliasType)Enum.valueOf(UseAliasType.class, s);
        }

        public static UseAliasType[] values() {
        }
    }

    private static final String ANDROID_KEY_STORE;
    protected static final String FLYFORBID_DB_AC;
    public static final String FLYFORBID_DB_INTERNAL_PATH;
    public static final String FLYFORBID_DB_SUB_PATH;
    public static final String INTERNAL_ASSET_PATH;
    protected static final String KEY_DB_USE_ALIAS_TYPE;
    protected static final String SDCARD_DB_PATH_NAME;
    private boolean isDbInitialized;
    protected ReentrantLock lock;
    protected Context mContext;
    protected FlyfrbPolygonDbVersionModel mDbVersionModel;
    protected FinalDb mFlyfrbDb;
    protected UseAliasType mUseAliasType;
    protected DJILatLng refreshDbLastPosition;
    protected boolean shouldRefreshDb;

    static {
    }

    FlyfrbBaseDbManager(Context context0) {
    }

    private void clearNullField(Object object0) {
    }

    protected boolean dbAliasExists() {
    }

    public void delete(Object object0) {
    }

    public void deleteAll(Class class0) {
    }

    public void deleteByWhere(Class class0, String s) {
    }

    public List findAll(Class class0) {
        List list1;
        List list0 = new ArrayList();
        if(!this.isDbInitialized) {
            return list0;
        }
        this.lock.lock();
        try {
            list1 = this.getDb().findAll(class0);
        }
        catch(Throwable throwable0) {
            this.lock.unlock();
            throw throwable0;
        }
        this.lock.unlock();
        return list1;
    }

    public List findAllByWhere(Class class0, String s) {
    }

    protected List getDataAround(Class class0, double f, double f1) {
    }

    protected List getDataAroundWithFactor(Class class0, double f, double f1, float f2) {
    }

    public long getDataTimestamp() {
    }

    protected abstract FinalDb getDb();

    protected abstract String getDbAccessAlias();

    protected String getDbAliasAc() {
    }

    public String getDbVersion() {
    }

    public int getTableCount(Class class0) {
    }

    public void insertOrReplace(Object object0, Class class0, String s) {
    }

    public void loadDataBase() {
    }

    public boolean rereadDbByAlias() {
    }

    public void save(Object object0) {
    }

    public void saveManyTransactions(List list0) {
    }

    public void saveManyTransctionsByWhere(List list0, String s) {
        Field field0;
        if(list0 != null && list0.size() != 0 && s != null && !"".equals(s)) {
            Object object0 = list0.get(0);
            this.clearNullField(object0);
            try {
                field0 = object0.getClass().getField(s);
            }
            catch(NoSuchFieldException noSuchFieldException0) {
                noSuchFieldException0.printStackTrace();
                throw new RuntimeException("can not find the field name: " + s);
            }
            if(field0 == null) {
                return;
            }
            field0.setAccessible(true);
            FinalDb finalDb0 = this.getDb();
            this.lock.lock();
            try {
                finalDb0.saveManyByWhereStart(object0, s);
                for(Object object1: list0) {
                    this.clearNullField(object1);
                    try {
                        finalDb0.saveManyStepByWhere(object1, "" + field0.get(object1));
                    }
                    catch(IllegalAccessException illegalAccessException0) {
                        illegalAccessException0.printStackTrace();
                    }
                }
                finalDb0.saveManyEndByWhere();
            }
            catch(Throwable throwable0) {
                this.lock.unlock();
                throw throwable0;
            }
            this.lock.unlock();
            return;
        }
    }

    public void setShouldRefreshDatabase(boolean z) {
    }

    public void update(Object object0, String s) {
    }
}


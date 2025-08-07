package dji.thirdparty.afinal;

import android.content.ContentValues;
import android.content.Context;
import dji.thirdparty.afinal.db.sqlite.CursorUtils;
import dji.thirdparty.afinal.db.sqlite.DbModel;
import dji.thirdparty.afinal.db.sqlite.OneToManyLazyLoader;
import dji.thirdparty.afinal.db.sqlite.SqlBuilder;
import dji.thirdparty.afinal.db.sqlite.SqlInfo;
import dji.thirdparty.afinal.db.table.OneToMany;
import dji.thirdparty.afinal.db.table.TableInfo;
import dji.thirdparty.afinal.exception.DbException;
import dji.thirdparty.ciphersql.Cursor;
import dji.thirdparty.ciphersql.database.SQLiteDatabase;
import dji.thirdparty.ciphersql.database.SQLiteOpenHelper;
import dji.thirdparty.ciphersql.database.SQLiteStatement;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;

public class FinalCipherDb extends FinalDb {
    public static class DaoConfig {
        private DbUpdateListener dbUpdateListener;
        private int dbVersion;
        private boolean debug;
        private Context mContext;
        private String mDbName;
        private String pwdKey;
        private String targetDirectory;

        public DaoConfig() {
            this.mContext = null;
            this.mDbName = "dji.db";
            this.dbVersion = 1;
            this.debug = true;
            this.pwdKey = "";
        }

        static String access$000(DaoConfig finalCipherDb$DaoConfig0) {
        }

        public Context getContext() {
            return this.mContext;
        }

        public String getDbName() {
        }

        public DbUpdateListener getDbUpdateListener() {
        }

        public int getDbVersion() {
        }

        public String getTargetDirectory() {
        }

        public boolean isDebug() {
        }

        public void setContext(Context context0) {
        }

        public void setDbName(String s) {
            this.mDbName = s;
        }

        public void setDbUpdateListener(DbUpdateListener finalCipherDb$DbUpdateListener0) {
        }

        public void setDbVersion(int v) {
            this.dbVersion = v;
        }

        public void setDebug(boolean z) {
        }

        public void setPwdKey(String s) {
        }

        public void setTargetDirectory(String s) {
        }
    }

    public interface DbUpdateListener {
        void onDowngrade(SQLiteDatabase arg1, int arg2, int arg3);

        void onUpgrade(SQLiteDatabase arg1, int arg2, int arg3);
    }

    class SqliteDbHelper extends SQLiteOpenHelper {
        private DbUpdateListener mDbUpdateListener;

        public SqliteDbHelper(FinalCipherDb finalCipherDb0, Context context0, String s, int v, DbUpdateListener finalCipherDb$DbUpdateListener0) {
        }

        @Override  // dji.thirdparty.ciphersql.database.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase0) {
        }

        @Override  // dji.thirdparty.ciphersql.database.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sQLiteDatabase0, int v, int v1) {
            DbUpdateListener finalCipherDb$DbUpdateListener0 = this.mDbUpdateListener;
            if(finalCipherDb$DbUpdateListener0 != null) {
                finalCipherDb$DbUpdateListener0.onUpgrade(sQLiteDatabase0, v, v1);
                return;
            }
            FinalCipherDb.this.db = sQLiteDatabase0;
            FinalCipherDb.this.dropDb();
        }
    }

    private static final String TAG;
    private DaoConfig config;
    private static HashMap daoMap;
    private SQLiteDatabase db;
    private SQLiteStatement statement;
    private String statementKey;
    private SQLiteStatement statementWhere;
    private TableInfo tableInfo;

    static {
        FinalCipherDb.daoMap = new HashMap();
    }

    private FinalCipherDb(DaoConfig finalCipherDb$DaoConfig0) {
    }

    @Override  // dji.thirdparty.afinal.FinalDb
    public TableInfo checkTableExist(Class class0) {
    }

    public static FinalCipherDb create(Context context0) {
    }

    public static FinalCipherDb create(Context context0, String s) {
    }

    public static FinalCipherDb create(Context context0, String s, String s1) {
    }

    public static FinalCipherDb create(Context context0, String s, String s1, boolean z) {
    }

    public static FinalCipherDb create(Context context0, String s, String s1, boolean z, int v, DbUpdateListener finalCipherDb$DbUpdateListener0) {
    }

    public static FinalCipherDb create(Context context0, String s, String s1, boolean z, int v, String s2, DbUpdateListener finalCipherDb$DbUpdateListener0) {
        DaoConfig finalCipherDb$DaoConfig0 = new DaoConfig();
        finalCipherDb$DaoConfig0.setContext(context0);
        finalCipherDb$DaoConfig0.setTargetDirectory(s);
        finalCipherDb$DaoConfig0.setDbName(s1);
        finalCipherDb$DaoConfig0.setDebug(z);
        finalCipherDb$DaoConfig0.setDbVersion(v);
        finalCipherDb$DaoConfig0.setPwdKey(s2);
        finalCipherDb$DaoConfig0.setDbUpdateListener(finalCipherDb$DbUpdateListener0);
        return FinalCipherDb.create(finalCipherDb$DaoConfig0);
    }

    public static FinalCipherDb create(Context context0, String s, boolean z) {
        DaoConfig finalCipherDb$DaoConfig0 = new DaoConfig();
        finalCipherDb$DaoConfig0.setContext(context0);
        finalCipherDb$DaoConfig0.setDbName(s);
        finalCipherDb$DaoConfig0.setDebug(z);
        return FinalCipherDb.create(finalCipherDb$DaoConfig0);
    }

    public static FinalCipherDb create(Context context0, String s, boolean z, int v, DbUpdateListener finalCipherDb$DbUpdateListener0) {
    }

    public static FinalCipherDb create(Context context0, boolean z) {
    }

    public static FinalCipherDb create(DaoConfig finalCipherDb$DaoConfig0) {
    }

    private SQLiteDatabase createDbFileOnSDCard(String s, String s1, int v, DbUpdateListener finalCipherDb$DbUpdateListener0) {
    }

    private void debugSql(String s) {
    }

    @Override  // dji.thirdparty.afinal.FinalDb
    public void delete(Object object0) {
    }

    @Override  // dji.thirdparty.afinal.FinalDb
    public void deleteAll(Class class0) {
    }

    @Override  // dji.thirdparty.afinal.FinalDb
    public void deleteById(Class class0, Object object0) {
    }

    @Override  // dji.thirdparty.afinal.FinalDb
    public void deleteByWhere(Class class0, String s) {
    }

    @Override  // dji.thirdparty.afinal.FinalDb
    public void dropDb() {
    }

    @Override  // dji.thirdparty.afinal.FinalDb
    public void dropTable(Class class0) {
    }

    private void exeSqlInfo(SqlInfo sqlInfo0) {
    }

    @Override  // dji.thirdparty.afinal.FinalDb
    public List findAll(Class class0) {
        this.checkTableExist(class0);
        return this.findAllBySql(class0, SqlBuilder.getSelectSQL(class0));
    }

    @Override  // dji.thirdparty.afinal.FinalDb
    public List findAll(Class class0, String s) {
    }

    @Override  // dji.thirdparty.afinal.FinalDb
    public List findAll(Class class0, String s, String s1) {
    }

    private List findAllBySql(Class class0, String s) {
    }

    @Override  // dji.thirdparty.afinal.FinalDb
    public List findAllByWhere(Class class0, String s) {
        this.checkTableExist(class0);
        return this.findAllBySql(class0, SqlBuilder.getSelectSQLByWhere(class0, s));
    }

    @Override  // dji.thirdparty.afinal.FinalDb
    public List findAllByWhere(Class class0, String s, String s1) {
    }

    @Override  // dji.thirdparty.afinal.FinalDb
    public Object findById(Object object0, Class class0) {
    }

    @Override  // dji.thirdparty.afinal.FinalDb
    public DbModel findDbModelBySQL(String s) {
    }

    @Override  // dji.thirdparty.afinal.FinalDb
    public List findDbModelListBySQL(String s) {
        this.debugSql(s);
        Cursor cursor0 = this.db.rawQuery(s, null);
        List list0 = new ArrayList();
        try {
            while(cursor0.moveToNext()) {
                list0.add(CursorUtils.getDbModel(cursor0));
            }
        }
        catch(Exception exception0) {
            try {
                exception0.printStackTrace();
            }
            catch(Throwable throwable0) {
                cursor0.close();
                throw throwable0;
            }
        }
        catch(Throwable throwable0) {
            cursor0.close();
            throw throwable0;
        }
        cursor0.close();
        return list0;
    }

    @Override  // dji.thirdparty.afinal.FinalDb
    public Object findWithManyToOneById(Object object0, Class class0) {
        this.checkTableExist(class0);
        String s = SqlBuilder.getSelectSQL(class0, object0);
        this.debugSql(s);
        DbModel dbModel0 = this.findDbModelBySQL(s);
        return dbModel0 == null ? null : this.loadManyToOne(dbModel0, CursorUtils.dbModel2Entity(dbModel0, class0), class0, new Class[0]);
    }

    @Override  // dji.thirdparty.afinal.FinalDb
    public Object findWithManyToOneById(Object object0, Class class0, Class[] arr_class) {
        this.checkTableExist(class0);
        String s = SqlBuilder.getSelectSQL(class0, object0);
        this.debugSql(s);
        DbModel dbModel0 = this.findDbModelBySQL(s);
        return dbModel0 == null ? null : this.loadManyToOne(dbModel0, CursorUtils.dbModel2Entity(dbModel0, class0), class0, arr_class);
    }

    @Override  // dji.thirdparty.afinal.FinalDb
    public Object findWithOneToManyById(Object object0, Class class0) {
        this.checkTableExist(class0);
        String s = SqlBuilder.getSelectSQL(class0, object0);
        this.debugSql(s);
        DbModel dbModel0 = this.findDbModelBySQL(s);
        return dbModel0 == null ? null : this.loadOneToMany(CursorUtils.dbModel2Entity(dbModel0, class0), class0, new Class[0]);
    }

    @Override  // dji.thirdparty.afinal.FinalDb
    public Object findWithOneToManyById(Object object0, Class class0, Class[] arr_class) {
        this.checkTableExist(class0);
        String s = SqlBuilder.getSelectSQL(class0, object0);
        this.debugSql(s);
        DbModel dbModel0 = this.findDbModelBySQL(s);
        return dbModel0 == null ? null : this.loadOneToMany(CursorUtils.dbModel2Entity(dbModel0, class0), class0, arr_class);
    }

    private SQLiteDatabase generateDb(DaoConfig finalCipherDb$DaoConfig0) {
        if(finalCipherDb$DaoConfig0 != null) {
            if(finalCipherDb$DaoConfig0.getContext() != null) {
                return finalCipherDb$DaoConfig0.getTargetDirectory() == null || finalCipherDb$DaoConfig0.getTargetDirectory().trim().length() <= 0 ? new SqliteDbHelper(this, finalCipherDb$DaoConfig0.getContext().getApplicationContext(), finalCipherDb$DaoConfig0.getDbName(), finalCipherDb$DaoConfig0.getDbVersion(), finalCipherDb$DaoConfig0.getDbUpdateListener()).getWritableDatabase(DaoConfig.access$000(finalCipherDb$DaoConfig0)) : this.createDbFileOnSDCard(finalCipherDb$DaoConfig0.getTargetDirectory(), finalCipherDb$DaoConfig0.getDbName(), finalCipherDb$DaoConfig0.getDbVersion(), finalCipherDb$DaoConfig0.getDbUpdateListener());
            }
            throw new DbException("android context is null");
        }
        throw new DbException("daoConfig is null");
    }

    private static FinalCipherDb getInstance(DaoConfig finalCipherDb$DaoConfig0) {
    }

    private void insertContentValues(List list0, ContentValues contentValues0) {
    }

    @Override  // dji.thirdparty.afinal.FinalDb
    public Object loadManyToOne(DbModel dbModel0, Object object0, Class class0, Class[] arr_class) {
    }

    @Override  // dji.thirdparty.afinal.FinalDb
    public Object loadOneToMany(Object object0, Class class0, Class[] arr_class) {
        if(object0 != null) {
            try {
                Collection collection0 = TableInfo.get(class0).oneToManyMap.values();
                Object object1 = TableInfo.get(class0).getId().getValue(object0);
                for(Object object2: collection0) {
                    OneToMany oneToMany0 = (OneToMany)object2;
                    int v = 0;
                    int v1 = 1;
                    int v2 = arr_class == null || arr_class.length == 0 ? 1 : 0;
                    while(v < arr_class.length) {
                        if(oneToMany0.getOneClass() == arr_class[v]) {
                            goto label_15;
                        }
                        ++v;
                    }
                    v1 = v2;
                label_15:
                    if(v1 == 0) {
                        continue;
                    }
                    List list0 = this.findAllByWhere(oneToMany0.getOneClass(), oneToMany0.getColumn() + "=" + object1);
                    if(list0 == null) {
                        continue;
                    }
                    if(oneToMany0.getDataType() == OneToManyLazyLoader.class) {
                        ((OneToManyLazyLoader)oneToMany0.getValue(object0)).setList(list0);
                        continue;
                    }
                    oneToMany0.setValue(object0, list0);
                }
            }
            catch(Exception exception0) {
                exception0.printStackTrace();
            }
        }
        return object0;
    }

    @Override  // dji.thirdparty.afinal.FinalDb
    public void reopen() {
        SQLiteDatabase sQLiteDatabase0 = this.db == null ? null : this.db;
        this.db = this.generateDb(this.config);
        if(sQLiteDatabase0 != null && this.db != null) {
            sQLiteDatabase0.close();
        }
        for(Object object0: TableInfo.getTableInfoMap().values()) {
            ((TableInfo)object0).setCheckDatabese(false);
        }
    }

    @Override  // dji.thirdparty.afinal.FinalDb
    public void save(Object object0) {
        this.checkTableExist(object0.getClass());
        this.exeSqlInfo(SqlBuilder.buildInsertSql(object0));
    }

    @Override  // dji.thirdparty.afinal.FinalDb
    public boolean saveBindId(Object object0) {
    }

    @Override  // dji.thirdparty.afinal.FinalDb
    public void saveManyByWhereStart(Object object0, String s) {
    }

    @Override  // dji.thirdparty.afinal.FinalDb
    public void saveManyEnd() {
    }

    @Override  // dji.thirdparty.afinal.FinalDb
    public void saveManyEndByWhere() {
    }

    @Override  // dji.thirdparty.afinal.FinalDb
    public void saveManyStart(Object object0) {
    }

    @Override  // dji.thirdparty.afinal.FinalDb
    public void saveManyStep(Object object0) {
    }

    @Override  // dji.thirdparty.afinal.FinalDb
    public void saveManyStepByWhere(Object object0, String s) {
    }

    private void sqlcipherStatementBindAllStrings(SQLiteStatement sQLiteStatement0, String[] arr_s) {
    }

    private boolean tableIsExist(TableInfo tableInfo0) {
    }

    @Override  // dji.thirdparty.afinal.FinalDb
    public void update(Object object0) {
    }

    @Override  // dji.thirdparty.afinal.FinalDb
    public void update(Object object0, String s) {
    }
}


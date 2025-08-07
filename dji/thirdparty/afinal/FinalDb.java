package dji.thirdparty.afinal;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.database.sqlite.SQLiteStatement;
import android.util.Log;
import dji.thirdparty.afinal.db.sqlite.DbModel;
import dji.thirdparty.afinal.db.sqlite.OneToManyLazyLoader;
import dji.thirdparty.afinal.db.sqlite.SqlBuilder;
import dji.thirdparty.afinal.db.sqlite.SqlInfo;
import dji.thirdparty.afinal.db.table.OneToMany;
import dji.thirdparty.afinal.db.table.TableInfo;
import dji.thirdparty.afinal.exception.DbException;
import java.io.File;
import java.io.IOException;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;

public class FinalDb {
    public static class DaoConfig {
        private DbUpdateListener dbUpdateListener;
        private int dbVersion;
        private boolean debug;
        private Context mContext;
        private String mDbName;
        private String pwdKey;
        private String targetDirectory;

        public Context getContext() {
        }

        public String getDbName() {
            return this.mDbName;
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

        public void setDbUpdateListener(DbUpdateListener finalDb$DbUpdateListener0) {
        }

        public void setDbVersion(int v) {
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

        public SqliteDbHelper(FinalDb finalDb0, Context context0, String s, int v, DbUpdateListener finalDb$DbUpdateListener0) {
        }

        @Override  // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase0) {
        }

        @Override  // android.database.sqlite.SQLiteOpenHelper
        public void onDowngrade(SQLiteDatabase sQLiteDatabase0, int v, int v1) {
        }

        @Override  // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sQLiteDatabase0, int v, int v1) {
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
    }

    protected FinalDb() {
    }

    private FinalDb(DaoConfig finalDb$DaoConfig0) {
    }

    static SQLiteDatabase access$002(FinalDb finalDb0, SQLiteDatabase sQLiteDatabase0) {
    }

    public TableInfo checkTableExist(Class class0) {
        TableInfo tableInfo0 = TableInfo.get(class0);
        if(!this.tableIsExist(tableInfo0)) {
            String s = SqlBuilder.getCreatTableSQL(class0);
            this.debugSql(s);
            Log.d("FinalDb", "db  isReadOnly=" + this.db.isReadOnly());
            this.db.execSQL(s);
        }
        return tableInfo0;
    }

    public void close() {
        Class class0 = FinalDb.class;
        synchronized(class0) {
            if(this.db != null) {
                this.db.close();
            }
            return;
        }
    }

    public static FinalDb create(Context context0) {
    }

    public static FinalDb create(Context context0, String s) {
    }

    public static FinalDb create(Context context0, String s, String s1) {
    }

    public static FinalDb create(Context context0, String s, String s1, boolean z) {
        DaoConfig finalDb$DaoConfig0 = new DaoConfig();
        finalDb$DaoConfig0.setContext(context0);
        finalDb$DaoConfig0.setTargetDirectory(s);
        finalDb$DaoConfig0.setDbName(s1);
        finalDb$DaoConfig0.setDebug(z);
        return FinalDb.create(finalDb$DaoConfig0);
    }

    public static FinalDb create(Context context0, String s, String s1, boolean z, int v, DbUpdateListener finalDb$DbUpdateListener0) {
    }

    public static FinalDb create(Context context0, String s, boolean z) {
    }

    public static FinalDb create(Context context0, String s, boolean z, int v, DbUpdateListener finalDb$DbUpdateListener0) {
    }

    public static FinalDb create(Context context0, boolean z) {
    }

    public static FinalDb create(DaoConfig finalDb$DaoConfig0) {
    }

    private SQLiteDatabase createDbFileOnSDCard(String s, String s1, int v, DbUpdateListener finalDb$DbUpdateListener0) {
        File file0 = new File(s, s1);
        SQLiteDatabase sQLiteDatabase0 = null;
        if(file0.exists()) {
            sQLiteDatabase0 = SQLiteDatabase.openDatabase(file0.getPath(), null, 16, null);
        }
        else {
            try {
                if(file0.createNewFile()) {
                    sQLiteDatabase0 = SQLiteDatabase.openDatabase(file0.getPath(), null, 16, null);
                }
            }
            catch(IOException iOException0) {
                throw new DbException("数据库文件创建失败", iOException0);
            }
        }
        Log.d("FinalDb", "db null");
        if(sQLiteDatabase0 != null) {
            int v1 = sQLiteDatabase0.getVersion();
            Log.d("FinalDb", "db cur version=" + v1 + " isReadOnly=" + sQLiteDatabase0.isReadOnly());
            if(v1 != v) {
                if(!sQLiteDatabase0.isReadOnly()) {
                    sQLiteDatabase0.beginTransaction();
                    if(v != 0) {
                        if(finalDb$DbUpdateListener0 == null) {
                            goto label_25;
                        }
                        else {
                            try {
                                Log.d("FinalDb", "db new version=" + v);
                                if(v1 > v) {
                                    finalDb$DbUpdateListener0.onDowngrade(sQLiteDatabase0, v1, v);
                                }
                                else {
                                    finalDb$DbUpdateListener0.onUpgrade(sQLiteDatabase0, v1, v);
                                    goto label_26;
                                label_25:
                                    this.dropDb();
                                }
                            label_26:
                                sQLiteDatabase0.setVersion(v);
                                sQLiteDatabase0.setTransactionSuccessful();
                                goto label_32;
                            }
                            catch(Throwable throwable0) {
                                sQLiteDatabase0.endTransaction();
                                throw throwable0;
                            }
                        }
                    }
                    goto label_26;
                label_32:
                    sQLiteDatabase0.endTransaction();
                    return sQLiteDatabase0;
                }
                throw new SQLiteException("Can\'t upgrade read-only database from version " + sQLiteDatabase0.getVersion() + " to " + v + ": " + s1);
            }
        }
        return sQLiteDatabase0;
    }

    private void debugSql(String s) {
    }

    public void delete(Object object0) {
    }

    public void deleteAll(Class class0) {
    }

    public void deleteById(Class class0, Object object0) {
    }

    public void deleteByWhere(Class class0, String s) {
    }

    public void dropDb() {
    }

    public void dropTable(Class class0) {
    }

    public void exeSql(String s) {
    }

    private void exeSqlInfo(SqlInfo sqlInfo0) {
    }

    public List findAll(Class class0) {
    }

    public List findAll(Class class0, String s) {
    }

    public List findAll(Class class0, String s, String s1) {
    }

    private List findAllBySql(Class class0, String s) {
    }

    public List findAllByWhere(Class class0, String s) {
    }

    public List findAllByWhere(Class class0, String s, String s1) {
    }

    public Object findById(Object object0, Class class0) {
    }

    public DbModel findDbModelBySQL(String s) {
    }

    public List findDbModelListBySQL(String s) {
    }

    public Object findWithManyToOneById(Object object0, Class class0) {
    }

    public Object findWithManyToOneById(Object object0, Class class0, Class[] arr_class) {
    }

    public Object findWithOneToManyById(Object object0, Class class0) {
    }

    public Object findWithOneToManyById(Object object0, Class class0, Class[] arr_class) {
    }

    private SQLiteDatabase generateDb(DaoConfig finalDb$DaoConfig0) {
    }

    private static FinalDb getInstance(DaoConfig finalDb$DaoConfig0) {
    }

    private void insertContentValues(List list0, ContentValues contentValues0) {
    }

    public Object loadManyToOne(DbModel dbModel0, Object object0, Class class0, Class[] arr_class) {
    }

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

    public void reopen() {
    }

    public void save(Object object0) {
        this.checkTableExist(object0.getClass());
        this.exeSqlInfo(SqlBuilder.buildInsertSql(object0));
    }

    public boolean saveBindId(Object object0) {
    }

    public void saveManyByWhereStart(Object object0, String s) {
    }

    public void saveManyEnd() {
    }

    public void saveManyEndByWhere() {
    }

    public void saveManyStart(Object object0) {
    }

    public void saveManyStep(Object object0) {
        SQLiteStatement sQLiteStatement0 = this.statement;
        if(sQLiteStatement0 == null) {
            return;
        }
        sQLiteStatement0.acquireReference();
        this.statement.clearBindings();
        this.statement.bindAllArgsAsStrings(SqlBuilder.getSaveKeyValueArrayByEntity(this.tableInfo, object0));
        this.statement.executeUpdateDelete();
        this.statement.releaseReference();
    }

    public void saveManyStepByWhere(Object object0, String s) {
        SQLiteStatement sQLiteStatement0 = this.statementWhere;
        if(sQLiteStatement0 == null) {
            return;
        }
        sQLiteStatement0.acquireReference();
        this.statementWhere.clearBindings();
        this.statementWhere.bindAllArgsAsStrings(SqlBuilder.getSaveKeyValueArrayByEntityWithId(this.tableInfo, object0, this.statementKey, s));
        this.statementWhere.executeUpdateDelete();
        this.statementWhere.releaseReference();
    }

    private void sqlcipherStatementBindAllStrings(SQLiteStatement sQLiteStatement0, String[] arr_s) {
    }

    private boolean tableIsExist(TableInfo tableInfo0) {
    }

    public void update(Object object0) {
    }

    public void update(Object object0, String s) {
    }
}


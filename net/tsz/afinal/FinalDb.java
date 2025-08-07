package net.tsz.afinal;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.HashMap;
import java.util.List;
import net.tsz.afinal.db.sqlite.CursorUtils;
import net.tsz.afinal.db.sqlite.DbModel;
import net.tsz.afinal.db.sqlite.SqlBuilder;
import net.tsz.afinal.db.sqlite.SqlInfo;
import net.tsz.afinal.db.table.TableInfo;

public class FinalDb {
    public static class DaoConfig {
        private int dbVersion;
        private boolean debug;
        private Context mContext;
        private String mDbName;
        private DbUpdateListener nJu;
        private String targetDirectory;

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DbUpdateListener finalDb$DbUpdateListener0) {
        }

        public DbUpdateListener ewE() {
        }

        public Context getContext() {
        }

        public String getDbName() {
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
        }

        public void setDbVersion(int v) {
            this.dbVersion = v;
        }

        public void setDebug(boolean z) {
        }

        public void setTargetDirectory(String s) {
        }
    }

    public interface DbUpdateListener {
        void onUpgrade(SQLiteDatabase arg1, int arg2, int arg3);
    }

    class SqliteDbHelper extends SQLiteOpenHelper {
        private DbUpdateListener nJv;
        final FinalDb nJw;

        public SqliteDbHelper(FinalDb finalDb0, Context context0, String s, int v, DbUpdateListener finalDb$DbUpdateListener0) {
        }

        @Override  // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase0) {
        }

        @Override  // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sQLiteDatabase0, int v, int v1) {
        }
    }

    private static final String TAG;
    private static HashMap daoMap;
    private SQLiteDatabase db;
    private DaoConfig nJt;

    static {
    }

    private FinalDb(DaoConfig finalDb$DaoConfig0) {
    }

    public DbModel Ex(String s) {
    }

    private void Illll(Class class0) {
    }

    public static FinalDb Illlllllllllllllllllllll(Context context0, String s) {
        DaoConfig finalDb$DaoConfig0 = new DaoConfig();
        finalDb$DaoConfig0.setContext(context0);
        finalDb$DaoConfig0.setDbName(s);
        return FinalDb.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(finalDb$DaoConfig0);
    }

    public static FinalDb Wwwwww(Context context0, String s, String s1) {
        DaoConfig finalDb$DaoConfig0 = new DaoConfig();
        finalDb$DaoConfig0.setContext(context0);
        finalDb$DaoConfig0.setDbName(s1);
        finalDb$DaoConfig0.setTargetDirectory(s);
        return FinalDb.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(finalDb$DaoConfig0);
    }

    public static FinalDb Wwwwwwwwwwwwwwww(Context context0, boolean z) {
    }

    public static FinalDb Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, String s, boolean z) {
    }

    public static FinalDb Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DaoConfig finalDb$DaoConfig0) {
        return FinalDb.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(finalDb$DaoConfig0);
    }

    public static FinalDb Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, String s, String s1, boolean z) {
        DaoConfig finalDb$DaoConfig0 = new DaoConfig();
        finalDb$DaoConfig0.setContext(context0);
        finalDb$DaoConfig0.setTargetDirectory(s);
        finalDb$DaoConfig0.setDbName(s1);
        finalDb$DaoConfig0.setDebug(z);
        return FinalDb.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(finalDb$DaoConfig0);
    }

    public static FinalDb Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, String s, String s1, boolean z, int v, DbUpdateListener finalDb$DbUpdateListener0) {
    }

    public static FinalDb Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, String s, boolean z, int v, DbUpdateListener finalDb$DbUpdateListener0) {
    }

    private static FinalDb Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DaoConfig finalDb$DaoConfig0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SqlInfo sqlInfo0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TableInfo tableInfo0) {
        if(tableInfo0.isCheckDatabese()) {
            return true;
        }
        Cursor cursor0 = null;
        try {
            String s = "SELECT COUNT(*) AS c FROM sqlite_master WHERE type =\'table\' AND name =\'" + tableInfo0.getTableName() + "\' ";
            this.debugSql(s);
            cursor0 = this.db.rawQuery(s, null);
            if(cursor0 != null && (cursor0.moveToNext()) && cursor0.getInt(0) > 0) {
                tableInfo0.setCheckDatabese(true);
                goto label_18;
            }
            goto label_21;
        }
        catch(Exception exception0) {
            try {
                exception0.printStackTrace();
                if(cursor0 != null) {
                    goto label_22;
                }
                return false;
            }
            catch(Throwable throwable0) {
            label_15:
                if(cursor0 != null) {
                    cursor0.close();
                }
                throw throwable0;
            }
        }
        catch(Throwable throwable0) {
            goto label_15;
        }
    label_18:
        if(cursor0 != null) {
            cursor0.close();
        }
        return true;
    label_21:
        if(cursor0 != null) {
        label_22:
            cursor0.close();
            return false;
        }
        return false;
    }

    public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, Class class0, Class[] arr_class) {
    }

    private SQLiteDatabase aj(String s, String s1) {
    }

    private void debugSql(String s) {
    }

    public void delete(Object object0) {
    }

    public void deleteById(Class class0, Object object0) {
    }

    public void deleteByWhere(Class class0, String s) {
    }

    public void dropDb() {
    }

    public static FinalDb dy(Context context0) {
    }

    public List findAll(Class class0) {
    }

    public List findAll(Class class0, String s) {
        this.Illll(class0);
        return this.findAllBySql(class0, SqlBuilder.getSelectSQL(class0) + " ORDER BY " + s);
    }

    private List findAllBySql(Class class0, String s) {
    }

    public List findAllByWhere(Class class0, String s) {
    }

    public List findAllByWhere(Class class0, String s, String s1) {
    }

    public Object findById(Object object0, Class class0) {
        Object object1;
        this.Illll(class0);
        SqlInfo sqlInfo0 = SqlBuilder.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(class0, object0);
        if(sqlInfo0 != null) {
            this.debugSql(sqlInfo0.getSql());
            Cursor cursor0 = this.db.rawQuery(sqlInfo0.getSql(), sqlInfo0.getBindArgsAsStringArray());
            try {
                if(!cursor0.moveToNext()) {
                    goto label_16;
                }
                object1 = CursorUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(cursor0, class0, this);
            }
            catch(Exception exception0) {
                try {
                    exception0.printStackTrace();
                    goto label_16;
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
            return object1;
        label_16:
            cursor0.close();
            return null;
        }
        return null;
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

    private void insertContentValues(List list0, ContentValues contentValues0) {
    }

    public Object loadOneToMany(Object object0, Class class0, Class[] arr_class) {
    }

    public void save(Object object0) {
    }

    public boolean saveBindId(Object object0) {
    }

    public void update(Object object0) {
    }

    public void update(Object object0, String s) {
    }
}


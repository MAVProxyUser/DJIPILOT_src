package dji.thirdparty.com.squareup.sqlbrite;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.database.sqlite.SQLiteTransactionListener;
import dji.thirdparty.rx.Scheduler;
import dji.thirdparty.rx.functions.Action0;
import dji.thirdparty.rx.functions.Func1;
import dji.thirdparty.rx.subjects.PublishSubject;
import java.io.Closeable;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.TimeUnit;

public final class BriteDatabase implements Closeable {
    public @interface ConflictAlgorithm {
    }

    static final class SqliteTransaction extends LinkedHashSet implements SQLiteTransactionListener {
        boolean commit;
        final SqliteTransaction parent;

        SqliteTransaction(SqliteTransaction briteDatabase$SqliteTransaction0) {
        }

        @Override  // android.database.sqlite.SQLiteTransactionListener
        public void onBegin() {
        }

        @Override  // android.database.sqlite.SQLiteTransactionListener
        public void onCommit() {
        }

        @Override  // android.database.sqlite.SQLiteTransactionListener
        public void onRollback() {
        }

        @Override
        public String toString() {
        }
    }

    public interface Transaction extends Closeable {
        @Override
        void close();

        void end();

        void markSuccessful();

        boolean yieldIfContendedSafely();

        boolean yieldIfContendedSafely(long arg1, TimeUnit arg2);
    }

    private final Object databaseLock;
    private final SQLiteOpenHelper helper;
    private final Logger logger;
    volatile boolean logging;
    private volatile SQLiteDatabase readableDatabase;
    private final Scheduler scheduler;
    private final Transaction transaction;
    final ThreadLocal transactions;
    private final PublishSubject triggers;
    private volatile SQLiteDatabase writeableDatabase;

    BriteDatabase(SQLiteOpenHelper sQLiteOpenHelper0, Logger sqlBrite$Logger0, Scheduler scheduler0) {
    }

    static String access$000(String s) {
    }

    @Override
    public void close() {
    }

    private static String conflictString(int v) {
    }

    private QueryObservable createQuery(Func1 func10, String s, String[] arr_s) {

        class dji.thirdparty.com.squareup.sqlbrite.BriteDatabase.4 extends Query {
            final String[] val$args;
            final String val$sql;
            final Func1 val$tableFilter;

            dji.thirdparty.com.squareup.sqlbrite.BriteDatabase.4(BriteDatabase briteDatabase0, String s, String[] arr_s, Func1 func10) {
            }

            @Override  // dji.thirdparty.com.squareup.sqlbrite.SqlBrite$Query
            public Cursor run() {
            }

            @Override
            public String toString() {
            }
        }


        class dji.thirdparty.com.squareup.sqlbrite.BriteDatabase.6 implements Func1 {
            final Query val$query;

            dji.thirdparty.com.squareup.sqlbrite.BriteDatabase.6(Query sqlBrite$Query0) {
                BriteDatabase.this = briteDatabase0;
                this.val$query = sqlBrite$Query0;
                super();
            }

            public Query call(Set set0) {
            }

            @Override  // dji.thirdparty.rx.functions.Func1
            public Object call(Object object0) {
            }
        }


        class dji.thirdparty.com.squareup.sqlbrite.BriteDatabase.5 implements Action0 {
            dji.thirdparty.com.squareup.sqlbrite.BriteDatabase.5(BriteDatabase briteDatabase0) {
            }

            @Override  // dji.thirdparty.rx.functions.Action0
            public void call() {
                if(BriteDatabase.this.transactions.get() == null) {
                    return;
                }
                throw new IllegalStateException("Cannot subscribe to observable query in a transaction.");
            }
        }

    }

    public QueryObservable createQuery(Iterable iterable0, String s, String[] arr_s) {

        class dji.thirdparty.com.squareup.sqlbrite.BriteDatabase.3 implements Func1 {
            final Iterable val$tables;

            dji.thirdparty.com.squareup.sqlbrite.BriteDatabase.3(BriteDatabase briteDatabase0, Iterable iterable0) {
            }

            public Boolean call(Set set0) {
            }

            @Override  // dji.thirdparty.rx.functions.Func1
            public Object call(Object object0) {
            }

            @Override
            public String toString() {
                return this.val$tables.toString();
            }
        }

    }

    public QueryObservable createQuery(String s, String s1, String[] arr_s) {

        class dji.thirdparty.com.squareup.sqlbrite.BriteDatabase.2 implements Func1 {
            final String val$table;

            dji.thirdparty.com.squareup.sqlbrite.BriteDatabase.2(BriteDatabase briteDatabase0, String s) {
            }

            public Boolean call(Set set0) {
            }

            @Override  // dji.thirdparty.rx.functions.Func1
            public Object call(Object object0) {
            }

            @Override
            public String toString() {
                return this.val$table;
            }
        }

    }

    public int delete(String s, String s1, String[] arr_s) {
    }

    public void execute(String s) {
        this.getWriteableDatabase().execSQL(s);
    }

    public void execute(String s, Object[] arr_object) {
    }

    public void executeAndTrigger(String s, String s1) {
    }

    public void executeAndTrigger(String s, String s1, Object[] arr_object) {
    }

    SQLiteDatabase getReadableDatabase() {
        SQLiteDatabase sQLiteDatabase0 = this.readableDatabase;
        if(sQLiteDatabase0 == null) {
            Object object0 = this.databaseLock;
            synchronized(object0) {
                sQLiteDatabase0 = this.readableDatabase;
                if(sQLiteDatabase0 == null) {
                    if(this.logging) {
                        this.log("Creating readable database", new Object[0]);
                    }
                    sQLiteDatabase0 = this.helper.getReadableDatabase();
                    this.readableDatabase = sQLiteDatabase0;
                }
                return sQLiteDatabase0;
            }
        }
        return sQLiteDatabase0;
    }

    SQLiteDatabase getWriteableDatabase() {
    }

    private static String indentSql(String s) {
    }

    public long insert(String s, ContentValues contentValues0) {
    }

    public long insert(String s, ContentValues contentValues0, int v) {
    }

    void log(String s, Object[] arr_object) {
    }

    public Transaction newTransaction() {
    }

    public Cursor query(String s, String[] arr_s) {
    }

    void sendTableTrigger(Set set0) {
    }

    public void setLoggingEnabled(boolean z) {
    }

    public int update(String s, ContentValues contentValues0, int v, String s1, String[] arr_s) {
    }

    public int update(String s, ContentValues contentValues0, String s1, String[] arr_s) {
    }

    class dji.thirdparty.com.squareup.sqlbrite.BriteDatabase.1 implements Transaction {
        dji.thirdparty.com.squareup.sqlbrite.BriteDatabase.1() {
            BriteDatabase.this = briteDatabase0;
            super();
        }

        @Override  // dji.thirdparty.com.squareup.sqlbrite.BriteDatabase$Transaction
        public void close() {
            this.end();
        }

        @Override  // dji.thirdparty.com.squareup.sqlbrite.BriteDatabase$Transaction
        public void end() {
            SqliteTransaction briteDatabase$SqliteTransaction0 = (SqliteTransaction)BriteDatabase.this.transactions.get();
            if(briteDatabase$SqliteTransaction0 != null) {
                BriteDatabase.this.transactions.set(briteDatabase$SqliteTransaction0.parent);
                if(BriteDatabase.this.logging) {
                    BriteDatabase.this.log("TXN END %s", new Object[]{briteDatabase$SqliteTransaction0});
                }
                BriteDatabase.this.getWriteableDatabase().endTransaction();
                if(briteDatabase$SqliteTransaction0.commit) {
                    BriteDatabase.this.sendTableTrigger(briteDatabase$SqliteTransaction0);
                }
                return;
            }
            throw new IllegalStateException("Not in transaction.");
        }

        @Override  // dji.thirdparty.com.squareup.sqlbrite.BriteDatabase$Transaction
        public void markSuccessful() {
        }

        @Override  // dji.thirdparty.com.squareup.sqlbrite.BriteDatabase$Transaction
        public boolean yieldIfContendedSafely() {
        }

        @Override  // dji.thirdparty.com.squareup.sqlbrite.BriteDatabase$Transaction
        public boolean yieldIfContendedSafely(long v, TimeUnit timeUnit0) {
        }
    }

}


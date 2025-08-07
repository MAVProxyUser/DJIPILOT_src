package dji.thirdparty.com.squareup.sqlbrite;

import android.content.ContentResolver;
import android.database.Cursor;
import android.database.sqlite.SQLiteOpenHelper;
import dji.thirdparty.rx.Observable.OnSubscribe;
import dji.thirdparty.rx.Observable.Operator;
import dji.thirdparty.rx.Observable;
import dji.thirdparty.rx.Scheduler;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.functions.Func1;

public final class SqlBrite {
    public interface Logger {
        void log(String arg1);
    }

    public static abstract class Query {
        public final Observable asRows(Func1 func10) {

            class dji.thirdparty.com.squareup.sqlbrite.SqlBrite.Query.1 implements OnSubscribe {
                final Func1 val$mapper;

                dji.thirdparty.com.squareup.sqlbrite.SqlBrite.Query.1(Query sqlBrite$Query0, Func1 func10) {
                }

                public void call(Subscriber subscriber0) {
                }

                @Override  // dji.thirdparty.rx.functions.Action1
                public void call(Object object0) {
                }
            }

        }

        public static Operator mapToList(Func1 func10) {
        }

        public static Operator mapToOne(Func1 func10) {
        }

        public static Operator mapToOneOrDefault(Func1 func10, Object object0) {
        }

        public abstract Cursor run();
    }

    private final Logger logger;

    private SqlBrite(Logger sqlBrite$Logger0) {
    }

    public static SqlBrite create() {

        final class dji.thirdparty.com.squareup.sqlbrite.SqlBrite.1 implements Logger {
            @Override  // dji.thirdparty.com.squareup.sqlbrite.SqlBrite$Logger
            public void log(String s) {
            }
        }

    }

    public static SqlBrite create(Logger sqlBrite$Logger0) {
    }

    public BriteContentResolver wrapContentProvider(ContentResolver contentResolver0, Scheduler scheduler0) {
    }

    public BriteDatabase wrapDatabaseHelper(SQLiteOpenHelper sQLiteOpenHelper0, Scheduler scheduler0) {
    }
}


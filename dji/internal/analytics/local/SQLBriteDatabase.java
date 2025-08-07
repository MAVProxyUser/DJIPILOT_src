package dji.internal.analytics.local;

import android.database.Cursor;
import dji.internal.analytics.helper.DatabaseHelper;
import dji.internal.network.DJIAnalyticsEvent;
import dji.sdk.sdkmanager.DJISDKManager;
import dji.thirdparty.com.squareup.sqlbrite.BriteDatabase;
import dji.thirdparty.com.squareup.sqlbrite.SqlBrite.Logger;
import dji.thirdparty.com.squareup.sqlbrite.SqlBrite;
import dji.thirdparty.rx.Observable;
import dji.thirdparty.rx.Scheduler;
import dji.thirdparty.rx.functions.Action1;
import dji.thirdparty.rx.functions.Func1;
import dji.thirdparty.rx.schedulers.Schedulers;
import java.util.AbstractQueue;

public class SQLBriteDatabase {
    private static final String DATABASE_NAME;
    private static final String TAG;
    private static final String jmJ;
    private static final String jmK;
    private static final String jmL;
    private static SQLBriteDatabase jmM;
    private BriteDatabase jmN;
    private DatabaseHelper jmO;

    private SQLBriteDatabase() {
        SqlBrite sqlBrite0 = SqlBrite.create(new Logger() {
            final SQLBriteDatabase jmP;

            {
                SQLBriteDatabase.this = sQLBriteDatabase0;
                super();
            }

            @Override  // dji.thirdparty.com.squareup.sqlbrite.SqlBrite$Logger
            public void log(String s) {
            }
        });
        this.jmO = new DatabaseHelper(DJISDKManager.getInstance().getContext(), "DJIAnalytics.db");
        Scheduler scheduler0 = Schedulers.io();
        this.jmN = sqlBrite0.wrapDatabaseHelper(this.jmO, scheduler0);
    }

    public Observable Gk(int v) {
        if(v < 1) {
            v = 1;
        }
        return this.jmN.createQuery("event_item", this.Gl(v), new String[0]).mapToList(DJIAnalyticsEvent.MAPPER).subscribeOn(Schedulers.computation());
    }

    private String Gl(int v) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAnalyticsEvent dJIAnalyticsEvent0) {
    }

    static BriteDatabase Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SQLBriteDatabase sQLBriteDatabase0) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AbstractQueue abstractQueue0) {
    }

    private boolean belowMemThreshold() {
    }

    public long cWN() {
    }

    public Observable cWO() {
    }

    Observable cWP() {

        class dji.internal.analytics.local.SQLBriteDatabase.4 implements Func1 {
            final SQLBriteDatabase jmP;

            dji.internal.analytics.local.SQLBriteDatabase.4() {
                SQLBriteDatabase.this = sQLBriteDatabase0;
                super();
            }

            public Long Wwwwwwwwwwwwwwwwwwwwwwwwwww(Cursor cursor0) {
                long v = cursor0.getLong(0);
                cursor0.close();
                return v;
            }

            @Override  // dji.thirdparty.rx.functions.Func1
            public Object call(Object object0) {
                return this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(((Cursor)object0));
            }
        }

    }

    public Observable cWQ() {
    }

    public Observable cWR() {

        class dji.internal.analytics.local.SQLBriteDatabase.5 implements Func1 {
            final SQLBriteDatabase jmP;

            dji.internal.analytics.local.SQLBriteDatabase.5() {
                SQLBriteDatabase.this = sQLBriteDatabase0;
                super();
            }

            public Long Wwwwwwwwwwwwwwwwwwwwwwwwwww(Cursor cursor0) {
            }

            @Override  // dji.thirdparty.rx.functions.Func1
            public Object call(Object object0) {
            }
        }

    }

    public void cWS() {
    }

    private String cWT() {
    }

    public void destroy() {
    }

    public static SQLBriteDatabase getInstance() {
    }

    public void remove() {
    }

    public void remove(int v) {
        if(v < 1) {
            return;
        }
        dji.internal.analytics.local.SQLBriteDatabase.2 sQLBriteDatabase$20 = new Action1(v) {
            final SQLBriteDatabase jmP;
            final int jmQ;

            public void call(Boolean boolean0) {
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        };
        dji.internal.analytics.local.SQLBriteDatabase.3 sQLBriteDatabase$30 = new Action1() {
            final SQLBriteDatabase jmP;

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
                Throwable throwable0 = (Throwable)object0;
            }

            public void call(Throwable throwable0) {
            }
        };
        Observable.just(Boolean.valueOf(true)).observeOn(Schedulers.computation()).subscribe(sQLBriteDatabase$20, sQLBriteDatabase$30);
    }
}


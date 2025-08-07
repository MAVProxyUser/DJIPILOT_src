package dji.thirdparty.com.squareup.sqlbrite;

import android.content.ContentResolver;
import android.database.ContentObserver;
import android.database.Cursor;
import android.net.Uri;
import android.os.Handler;
import dji.thirdparty.rx.Observable.OnSubscribe;
import dji.thirdparty.rx.Scheduler;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.functions.Action0;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;

public final class BriteContentResolver {
    final Handler contentObserverHandler;
    final ContentResolver contentResolver;
    private final Logger logger;
    volatile boolean logging;
    private final Scheduler scheduler;

    BriteContentResolver(ContentResolver contentResolver0, Logger sqlBrite$Logger0, Scheduler scheduler0) {
    }

    public QueryObservable createQuery(Uri uri0, String[] arr_s, String s, String[] arr_s1, String s1, boolean z) {

        class dji.thirdparty.com.squareup.sqlbrite.BriteContentResolver.1 extends Query {
            final boolean val$notifyForDescendents;
            final String[] val$projection;
            final String val$selection;
            final String[] val$selectionArgs;
            final String val$sortOrder;
            final Uri val$uri;

            dji.thirdparty.com.squareup.sqlbrite.BriteContentResolver.1(BriteContentResolver briteContentResolver0, Uri uri0, String[] arr_s, String s, String[] arr_s1, String s1, boolean z) {
            }

            @Override  // dji.thirdparty.com.squareup.sqlbrite.SqlBrite$Query
            public Cursor run() {
                long v = System.nanoTime();
                Cursor cursor0 = BriteContentResolver.this.contentResolver.query(this.val$uri, this.val$projection, this.val$selection, this.val$selectionArgs, this.val$sortOrder);
                if(BriteContentResolver.this.logging) {
                    Object[] arr_object = {TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - v), this.val$uri, Arrays.toString(this.val$projection), this.val$selection, Arrays.toString(this.val$selectionArgs), this.val$sortOrder, Boolean.valueOf(this.val$notifyForDescendents)};
                    BriteContentResolver.this.log("QUERY (%sms)\n  uri: %s\n  projection: %s\n  selection: %s\n  selectionArgs: %s\n  sortOrder: %s\n  notifyForDescendents: %s", arr_object);
                }
                return cursor0;
            }
        }


        class dji.thirdparty.com.squareup.sqlbrite.BriteContentResolver.2 implements OnSubscribe {
            final boolean val$notifyForDescendents;
            final Query val$query;
            final Uri val$uri;

            dji.thirdparty.com.squareup.sqlbrite.BriteContentResolver.2(BriteContentResolver briteContentResolver0, Query sqlBrite$Query0, Uri uri0, boolean z) {
            }

            public void call(Subscriber subscriber0) {

                class dji.thirdparty.com.squareup.sqlbrite.BriteContentResolver.2.1 extends ContentObserver {
                    final Subscriber val$subscriber;

                    dji.thirdparty.com.squareup.sqlbrite.BriteContentResolver.2.1(dji.thirdparty.com.squareup.sqlbrite.BriteContentResolver.2 briteContentResolver$20, Handler handler0, Subscriber subscriber0) {
                    }

                    @Override  // android.database.ContentObserver
                    public void onChange(boolean z) {
                    }
                }


                class dji.thirdparty.com.squareup.sqlbrite.BriteContentResolver.2.2 implements Action0 {
                    final ContentObserver val$observer;

                    dji.thirdparty.com.squareup.sqlbrite.BriteContentResolver.2.2(ContentObserver contentObserver0) {
                        dji.thirdparty.com.squareup.sqlbrite.BriteContentResolver.2.this = briteContentResolver$20;
                        this.val$observer = contentObserver0;
                        super();
                    }

                    @Override  // dji.thirdparty.rx.functions.Action0
                    public void call() {
                    }
                }

            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        }

    }

    void log(String s, Object[] arr_object) {
    }

    public void setLoggingEnabled(boolean z) {
        this.logging = z;
    }
}


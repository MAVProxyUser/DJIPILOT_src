package dji.internal.analytics.local;

import dji.internal.network.DJIAnalyticsEvent;
import dji.thirdparty.rx.Observable;
import dji.thirdparty.rx.Observer;
import dji.thirdparty.rx.Subscription;
import dji.thirdparty.rx.functions.Action1;
import dji.thirdparty.rx.functions.Func1;
import dji.thirdparty.rx.subjects.PublishSubject;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;

public class DJIAnalyticsDatabaseController {
    public interface OnCacheStatusChangeListener {
        void cWA();

        void cWz();

        void j(long arg1);
    }

    private int jmA;
    private volatile int jmB;
    private int jmC;
    private int jmD;
    private long jmE;
    private Subscription jmF;
    private AtomicBoolean jmG;
    private PublishSubject jmH;
    private static DJIAnalyticsDatabaseController jmv;
    private List jmw;
    private final SQLBriteDatabase jmx;
    private ConcurrentLinkedQueue jmy;
    private AtomicLong jmz;
    private final List listeners;

    public void Gi(int v) {
        this.jmD = v;
    }

    public void Gj(int v) {
        synchronized(this) {
            this.jmA = v;
            this.jmB = this.jmA * 2;
            this.jmC = this.jmA;
            this.cWI();
        }
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwww(DJIAnalyticsDatabaseController dJIAnalyticsDatabaseController0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwww(DJIAnalyticsDatabaseController dJIAnalyticsDatabaseController0) {
        return dJIAnalyticsDatabaseController0.jmC;
    }

    static AtomicLong Wwwwwwwwwwwwwwwwwwwwwwwwww(DJIAnalyticsDatabaseController dJIAnalyticsDatabaseController0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAnalyticsDatabaseController dJIAnalyticsDatabaseController0) {
        return dJIAnalyticsDatabaseController0.jmA;
    }

    static List Wwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAnalyticsDatabaseController dJIAnalyticsDatabaseController0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAnalyticsDatabaseController dJIAnalyticsDatabaseController0) {
        return dJIAnalyticsDatabaseController0.jmD;
    }

    static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAnalyticsDatabaseController dJIAnalyticsDatabaseController0) {
    }

    static SQLBriteDatabase Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAnalyticsDatabaseController dJIAnalyticsDatabaseController0) {
    }

    static AtomicBoolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAnalyticsDatabaseController dJIAnalyticsDatabaseController0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnCacheStatusChangeListener dJIAnalyticsDatabaseController$OnCacheStatusChangeListener0) {
        if(this.listeners != null && !this.listeners.isEmpty()) {
            this.listeners.remove(dJIAnalyticsDatabaseController$OnCacheStatusChangeListener0);
        }
    }

    static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAnalyticsDatabaseController dJIAnalyticsDatabaseController0, long v) {
    }

    static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAnalyticsDatabaseController dJIAnalyticsDatabaseController0, List list0) {
    }

    static ConcurrentLinkedQueue Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAnalyticsDatabaseController dJIAnalyticsDatabaseController0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnCacheStatusChangeListener dJIAnalyticsDatabaseController$OnCacheStatusChangeListener0) {
    }

    public void cWC() {
    }

    public void cWD() {
    }

    public PublishSubject cWE() {

        class dji.internal.analytics.local.DJIAnalyticsDatabaseController.1 implements Action1 {
            final DJIAnalyticsDatabaseController jmI;

            dji.internal.analytics.local.DJIAnalyticsDatabaseController.1(DJIAnalyticsDatabaseController dJIAnalyticsDatabaseController0) {
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }

            public void fl(List list0) {
            }
        }


        class dji.internal.analytics.local.DJIAnalyticsDatabaseController.2 implements Action1 {
            final DJIAnalyticsDatabaseController jmI;

            dji.internal.analytics.local.DJIAnalyticsDatabaseController.2(DJIAnalyticsDatabaseController dJIAnalyticsDatabaseController0) {
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }

            public void call(Throwable throwable0) {
            }
        }


        class dji.internal.analytics.local.DJIAnalyticsDatabaseController.3 implements Func1 {
            final DJIAnalyticsDatabaseController jmI;

            dji.internal.analytics.local.DJIAnalyticsDatabaseController.3() {
                DJIAnalyticsDatabaseController.this = dJIAnalyticsDatabaseController0;
                super();
            }

            public Boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAnalyticsEvent dJIAnalyticsEvent0) {
            }

            @Override  // dji.thirdparty.rx.functions.Func1
            public Object call(Object object0) {
                return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((DJIAnalyticsEvent)object0));
            }
        }

    }

    public List cWF() {
    }

    public List cWG() {
    }

    public void cWH() {

        class dji.internal.analytics.local.DJIAnalyticsDatabaseController.4 implements Action1 {
            final DJIAnalyticsDatabaseController jmI;

            dji.internal.analytics.local.DJIAnalyticsDatabaseController.4(DJIAnalyticsDatabaseController dJIAnalyticsDatabaseController0) {
            }

            public void call(Boolean boolean0) {
                if(DJIAnalyticsDatabaseController.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jmI) < ((long)DJIAnalyticsDatabaseController.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jmI)) && (DJIAnalyticsDatabaseController.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jmI).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAnalyticsDatabaseController.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jmI)))) {
                    DJIAnalyticsDatabaseController.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jmI, DJIAnalyticsDatabaseController.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jmI).cWN());
                }
                DJIAnalyticsDatabaseController.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jmI).set(false);
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        }

    }

    private void cWI() {

        class dji.internal.analytics.local.DJIAnalyticsDatabaseController.5 implements Action1 {
            final DJIAnalyticsDatabaseController jmI;

            dji.internal.analytics.local.DJIAnalyticsDatabaseController.5(DJIAnalyticsDatabaseController dJIAnalyticsDatabaseController0) {
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }

            public void fl(List list0) {
            }
        }


        class dji.internal.analytics.local.DJIAnalyticsDatabaseController.6 implements Observer {
            final DJIAnalyticsDatabaseController jmI;

            dji.internal.analytics.local.DJIAnalyticsDatabaseController.6() {
                DJIAnalyticsDatabaseController.this = dJIAnalyticsDatabaseController0;
                super();
            }

            public void QQOOOOOOOOO(Long long0) {
                DJIAnalyticsDatabaseController.Wwwwwwwwwwwwwwwwwwwwwwwwww(DJIAnalyticsDatabaseController.this).set(long0.longValue());
                DJIAnalyticsDatabaseController.this.k(long0.longValue());
                if(DJIAnalyticsDatabaseController.Wwwwwwwwwwwwwwwwwwwwwwwwww(DJIAnalyticsDatabaseController.this).get() == 0L) {
                    DJIAnalyticsDatabaseController.this.cWL();
                }
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onCompleted() {
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onError(Throwable throwable0) {
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onNext(Object object0) {
            }
        }

    }

    public int cWJ() {
    }

    public Observable cWK() {
        return this.jmx.cWQ();
    }

    private void cWL() {
    }

    private void cWM() {
    }

    public void destroy() {
    }

    public static DJIAnalyticsDatabaseController getInstance() {
    }

    private void k(long v) {
    }
}


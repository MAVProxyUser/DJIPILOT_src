package androidx.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;

public class ProcessLifecycleOwner implements LifecycleOwner {
    private int arA;
    private boolean arB;
    private boolean arC;
    private final LifecycleRegistry arD;
    private Runnable arE;
    ActivityInitializationListener arF;
    private static final ProcessLifecycleOwner arG;
    static final long ary;
    private int arz;
    private Handler mHandler;

    static {
        ProcessLifecycleOwner.arG = new ProcessLifecycleOwner();
    }

    private ProcessLifecycleOwner() {
        this.arz = 0;
        this.arA = 0;
        this.arB = true;
        this.arC = true;
        this.arD = new LifecycleRegistry(this);
        this.arE = new Runnable() {
            final ProcessLifecycleOwner arH;

            @Override
            public void run() {
            }
        };
        this.arF = new ActivityInitializationListener() {
            final ProcessLifecycleOwner arH;

            @Override  // androidx.lifecycle.ReportFragment$ActivityInitializationListener
            public void onCreate() {
            }

            @Override  // androidx.lifecycle.ReportFragment$ActivityInitializationListener
            public void onResume() {
            }

            @Override  // androidx.lifecycle.ReportFragment$ActivityInitializationListener
            public void onStart() {
            }
        };
    }

    void Kkkkkkkkkkkkkk(Context context0) {
        this.mHandler = new Handler();
        this.arD.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Event.ON_CREATE);
        ((Application)context0.getApplicationContext()).registerActivityLifecycleCallbacks(new EmptyActivityLifecycleCallbacks() {
            final ProcessLifecycleOwner arH;

            @Override  // androidx.lifecycle.EmptyActivityLifecycleCallbacks
            public void onActivityCreated(Activity activity0, Bundle bundle0) {
            }

            @Override  // androidx.lifecycle.EmptyActivityLifecycleCallbacks
            public void onActivityPaused(Activity activity0) {
            }

            @Override  // androidx.lifecycle.EmptyActivityLifecycleCallbacks
            public void onActivityStopped(Activity activity0) {
            }
        });
    }

    @Override  // androidx.lifecycle.LifecycleOwner
    public Lifecycle getLifecycle() {
    }

    static void init(Context context0) {
    }

    public static LifecycleOwner kM() {
        return ProcessLifecycleOwner.arG;
    }

    void kN() {
    }

    void kO() {
        ++this.arA;
        if(this.arA == 1) {
            if(this.arB) {
                this.arD.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Event.ON_RESUME);
                this.arB = false;
                return;
            }
            this.mHandler.removeCallbacks(this.arE);
        }
    }

    void kP() {
    }

    void kQ() {
    }

    void kR() {
    }

    void kS() {
    }
}


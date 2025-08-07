package androidx.core.app;

import android.app.Service;
import android.app.job.JobInfo.Builder;
import android.app.job.JobInfo;
import android.app.job.JobParameters;
import android.app.job.JobScheduler;
import android.app.job.JobServiceEngine;
import android.app.job.JobWorkItem;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.AsyncTask;
import android.os.IBinder;
import android.os.PowerManager.WakeLock;
import java.util.ArrayList;
import java.util.HashMap;

public abstract class JobIntentService extends Service {
    final class CommandProcessor extends AsyncTask {
        final JobIntentService Kd;

        CommandProcessor(JobIntentService jobIntentService0) {
        }

        protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Void void0) {
        }

        protected Void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Void[] arr_void) {
        }

        protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Void void0) {
            this.Kd.eH();
        }

        @Override  // android.os.AsyncTask
        protected Object doInBackground(Object[] arr_object) {
        }

        @Override  // android.os.AsyncTask
        protected void onCancelled(Object object0) {
        }

        @Override  // android.os.AsyncTask
        protected void onPostExecute(Object object0) {
        }
    }

    interface CompatJobEngine {
        GenericWorkItem eI();

        IBinder eJ();
    }

    static final class CompatWorkEnqueuer extends WorkEnqueuer {
        private final PowerManager.WakeLock Ke;
        private final PowerManager.WakeLock Kf;
        boolean Kg;
        boolean Kh;
        private final Context mContext;

        CompatWorkEnqueuer(Context context0, ComponentName componentName0) {
        }

        @Override  // androidx.core.app.JobIntentService$WorkEnqueuer
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Intent intent0) {
        }

        @Override  // androidx.core.app.JobIntentService$WorkEnqueuer
        public void eK() {
            synchronized(this) {
                this.Kg = false;
                return;
            }
        }

        @Override  // androidx.core.app.JobIntentService$WorkEnqueuer
        public void eL() {
        }

        @Override  // androidx.core.app.JobIntentService$WorkEnqueuer
        public void eM() {
            synchronized(this) {
                if(this.Kh) {
                    if(this.Kg) {
                        this.Ke.acquire(60000L);
                    }
                    this.Kh = false;
                    this.Kf.release();
                }
                return;
            }
        }
    }

    final class CompatWorkItem implements GenericWorkItem {
        final JobIntentService Kd;
        final int Kj;
        final Intent mIntent;

        CompatWorkItem(JobIntentService jobIntentService0, Intent intent0, int v) {
        }

        @Override  // androidx.core.app.JobIntentService$GenericWorkItem
        public void complete() {
            this.Kd.stopSelf(this.Kj);
        }

        @Override  // androidx.core.app.JobIntentService$GenericWorkItem
        public Intent getIntent() {
            return this.mIntent;
        }
    }

    interface GenericWorkItem {
        void complete();

        Intent getIntent();
    }

    static final class JobServiceEngineImpl extends JobServiceEngine implements CompatJobEngine {
        final class WrapperWorkItem implements GenericWorkItem {
            final JobWorkItem Kn;
            final JobServiceEngineImpl Ko;

            WrapperWorkItem(JobServiceEngineImpl jobIntentService$JobServiceEngineImpl0, JobWorkItem jobWorkItem0) {
            }

            @Override  // androidx.core.app.JobIntentService$GenericWorkItem
            public void complete() {
            }

            @Override  // androidx.core.app.JobIntentService$GenericWorkItem
            public Intent getIntent() {
            }
        }

        static final boolean DEBUG;
        final JobIntentService Kl;
        JobParameters Km;
        static final String TAG;
        final Object mLock;

        JobServiceEngineImpl(JobIntentService jobIntentService0) {
        }

        @Override  // androidx.core.app.JobIntentService$CompatJobEngine
        public GenericWorkItem eI() {
        }

        @Override  // androidx.core.app.JobIntentService$CompatJobEngine
        public IBinder eJ() {
        }

        @Override  // android.app.job.JobServiceEngine
        public boolean onStartJob(JobParameters jobParameters0) {
        }

        @Override  // android.app.job.JobServiceEngine
        public boolean onStopJob(JobParameters jobParameters0) {
        }
    }

    static final class JobWorkEnqueuer extends WorkEnqueuer {
        private final JobInfo Kp;
        private final JobScheduler Kq;

        JobWorkEnqueuer(Context context0, ComponentName componentName0, int v) {
            super(componentName0);
            this.Oooo(v);
            this.Kp = new JobInfo.Builder(v, this.mComponentName).setOverrideDeadline(0L).build();
            this.Kq = (JobScheduler)context0.getApplicationContext().getSystemService("jobscheduler");
        }

        @Override  // androidx.core.app.JobIntentService$WorkEnqueuer
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Intent intent0) {
        }
    }

    static abstract class WorkEnqueuer {
        boolean Kr;
        int Ks;
        final ComponentName mComponentName;

        WorkEnqueuer(ComponentName componentName0) {
            this.mComponentName = componentName0;
        }

        void Oooo(int v) {
        }

        abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Intent arg1);

        public void eK() {
        }

        public void eL() {
        }

        public void eM() {
        }
    }

    static final boolean DEBUG;
    CompatJobEngine JX;
    WorkEnqueuer JY;
    CommandProcessor JZ;
    boolean Ka;
    final ArrayList Kb;
    static final HashMap Kc;
    static final String TAG;
    boolean mDestroyed;
    boolean mStopped;
    static final Object sLock;

    static {
    }

    void Kkkkkkkkkkk(boolean z) {
        if(this.JZ == null) {
            this.JZ = new CommandProcessor(this);
            WorkEnqueuer jobIntentService$WorkEnqueuer0 = this.JY;
            if(jobIntentService$WorkEnqueuer0 != null && (z)) {
                jobIntentService$WorkEnqueuer0.eL();
            }
            this.JZ.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
        }
    }

    public void Kkkkkkkkkkkk(boolean z) {
    }

    protected abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Intent arg1);

    static WorkEnqueuer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, ComponentName componentName0, boolean z, int v) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, ComponentName componentName0, int v, Intent intent0) {
        if(intent0 != null) {
            Object object0 = JobIntentService.sLock;
            synchronized(object0) {
                WorkEnqueuer jobIntentService$WorkEnqueuer0 = JobIntentService.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, componentName0, true, v);
                jobIntentService$WorkEnqueuer0.Oooo(v);
                jobIntentService$WorkEnqueuer0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(intent0);
                return;
            }
        }
        throw new IllegalArgumentException("work must not be null");
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, Class class0, int v, Intent intent0) {
    }

    public boolean eE() {
    }

    public boolean eF() {
    }

    boolean eG() {
        CommandProcessor jobIntentService$CommandProcessor0 = this.JZ;
        if(jobIntentService$CommandProcessor0 != null) {
            jobIntentService$CommandProcessor0.cancel(this.Ka);
        }
        this.mStopped = true;
        return true;
    }

    void eH() {
        ArrayList arrayList0 = this.Kb;
        if(arrayList0 != null) {
            synchronized(arrayList0) {
                this.JZ = null;
                if(this.Kb != null && this.Kb.size() > 0) {
                    this.Kkkkkkkkkkk(false);
                }
                else if(!this.mDestroyed) {
                    this.JY.eM();
                }
                return;
            }
        }
    }

    GenericWorkItem eI() {
    }

    @Override  // android.app.Service
    public IBinder onBind(Intent intent0) {
    }

    @Override  // android.app.Service
    public void onCreate() {
    }

    @Override  // android.app.Service
    public void onDestroy() {
    }

    @Override  // android.app.Service
    public int onStartCommand(Intent intent0, int v, int v1) {
    }
}


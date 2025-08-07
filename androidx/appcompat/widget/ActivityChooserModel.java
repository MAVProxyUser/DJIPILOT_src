package androidx.appcompat.widget;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.database.DataSetObservable;
import android.os.AsyncTask;
import android.text.TextUtils;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class ActivityChooserModel extends DataSetObservable {
    public interface ActivityChooserModelClient {
        void setActivityChooserModel(ActivityChooserModel arg1);
    }

    public static final class ActivityResolveInfo implements Comparable {
        public final ResolveInfo resolveInfo;
        public float weight;

        public ActivityResolveInfo(ResolveInfo resolveInfo0) {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActivityResolveInfo activityChooserModel$ActivityResolveInfo0) {
        }

        @Override
        public int compareTo(Object object0) {
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(object0 == null) {
                return false;
            }
            return this.getClass() != object0.getClass() ? false : Float.floatToIntBits(this.weight) == Float.floatToIntBits(((ActivityResolveInfo)object0).weight);
        }

        @Override
        public int hashCode() {
        }

        @Override
        public String toString() {
            return "[resolveInfo:" + this.resolveInfo.toString() + "; weight:" + new BigDecimal(((double)this.weight)) + "]";
        }
    }

    public interface ActivitySorter {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Intent arg1, List arg2, List arg3);
    }

    static final class DefaultSorter implements ActivitySorter {
        private static final float lM;
        private final Map lN;

        DefaultSorter() {
            this.lN = new HashMap();
        }

        @Override  // androidx.appcompat.widget.ActivityChooserModel$ActivitySorter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Intent intent0, List list0, List list1) {
        }
    }

    public static final class HistoricalRecord {
        public final ComponentName lO;
        public final long time;
        public final float weight;

        public HistoricalRecord(ComponentName componentName0, long v, float f) {
        }

        public HistoricalRecord(String s, long v, float f) {
        }

        @Override
        public boolean equals(Object object0) {
        }

        @Override
        public int hashCode() {
        }

        @Override
        public String toString() {
        }
    }

    public interface OnChooseActivityListener {
        boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActivityChooserModel arg1, Intent arg2);
    }

    final class PersistHistoryAsyncTask extends AsyncTask {
        final ActivityChooserModel lP;

        PersistHistoryAsyncTask(ActivityChooserModel activityChooserModel0) {
        }

        @Override  // android.os.AsyncTask
        public Object doInBackground(Object[] arr_object) {
            return this.doInBackground(arr_object);
        }

        public Void doInBackground(Object[] arr_object) {
        }
    }

    static final boolean DEBUG;
    static final String LOG_TAG;
    private static final Map lA;
    private final Object lB;
    private final List lC;
    private final List lD;
    final String lE;
    private ActivitySorter lF;
    private int lG;
    boolean lH;
    private boolean lI;
    private boolean lJ;
    private boolean lK;
    private OnChooseActivityListener lL;
    static final String lo;
    static final String lp;
    static final String lq;
    static final String lr;
    static final String ls;
    public static final String lt;
    public static final int lu;
    private static final int lv;
    private static final float lw;
    private static final String lx;
    private static final int ly;
    private static final Object lz;
    final Context mContext;
    private Intent mIntent;

    static {
        ActivityChooserModel.LOG_TAG = ActivityChooserModel.class.getSimpleName();
        ActivityChooserModel.lz = new Object();
        ActivityChooserModel.lA = new HashMap();
    }

    private ActivityChooserModel(Context context0, String s) {
        this.lB = new Object();
        this.lC = new ArrayList();
        this.lD = new ArrayList();
        this.lF = new DefaultSorter();
        this.lG = 50;
        this.lH = true;
        this.lI = false;
        this.lJ = true;
        this.lK = false;
        this.mContext = context0.getApplicationContext();
        if(!TextUtils.isEmpty(s) && !s.endsWith(".xml")) {
            this.lE = s + ".xml";
            return;
        }
        this.lE = s;
    }

    public void Illllllllllllllllllllllllllll(int v) {
        Object object0 = this.lB;
        synchronized(object0) {
            if(this.lG == v) {
                return;
            }
            this.lG = v;
            this.Zzzzz();
            if(this.Zzzzzzzz()) {
                this.notifyChanged();
            }
            return;
        }
    }

    public void Kk(int v) {
        Object object0 = this.lB;
        synchronized(object0) {
            this.Zzzzzzzzz();
            ActivityResolveInfo activityChooserModel$ActivityResolveInfo0 = (ActivityResolveInfo)this.lC.get(v);
            ActivityResolveInfo activityChooserModel$ActivityResolveInfo1 = (ActivityResolveInfo)this.lC.get(0);
            float f = activityChooserModel$ActivityResolveInfo1 == null ? 1.0f : activityChooserModel$ActivityResolveInfo1.weight - activityChooserModel$ActivityResolveInfo0.weight + 5.0f;
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new HistoricalRecord(new ComponentName(activityChooserModel$ActivityResolveInfo0.resolveInfo.activityInfo.packageName, activityChooserModel$ActivityResolveInfo0.resolveInfo.activityInfo.name), System.currentTimeMillis(), f));
            return;
        }
    }

    public Intent Kkk(int v) {
    }

    public ResolveInfo Kkkk(int v) {
    }

    public static ActivityChooserModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, String s) {
        Object object0 = ActivityChooserModel.lz;
        synchronized(object0) {
            ActivityChooserModel activityChooserModel0 = (ActivityChooserModel)ActivityChooserModel.lA.get(s);
            if(activityChooserModel0 == null) {
                activityChooserModel0 = new ActivityChooserModel(context0, s);
                ActivityChooserModel.lA.put(s, activityChooserModel0);
            }
            return activityChooserModel0;
        }
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HistoricalRecord activityChooserModel$HistoricalRecord0) {
    }

    public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResolveInfo resolveInfo0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActivitySorter activityChooserModel$ActivitySorter0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnChooseActivityListener activityChooserModel$OnChooseActivityListener0) {
    }

    public ResolveInfo Xx() {
    }

    public int Xxx() {
    }

    private void Zzzz() {
    }

    private void Zzzzz() {
    }

    private boolean Zzzzzz() {
    }

    private boolean Zzzzzzz() {
    }

    private boolean Zzzzzzzz() {
    }

    private void Zzzzzzzzz() {
    }

    public int Zzzzzzzzzz() {
        Object object0 = this.lB;
        synchronized(object0) {
            return this.lG;
        }
    }

    private void Zzzzzzzzzzz() {
    }

    public int getHistorySize() {
    }

    public Intent getIntent() {
    }

    public void setIntent(Intent intent0) {
    }
}


package com.facebook.stetho.inspector.elements.android;

import android.app.Activity;
import android.app.Application.ActivityLifecycleCallbacks;
import android.app.Application;
import android.os.Bundle;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

public final class ActivityTracker {
    static abstract class AutomaticTracker {
        static class AutomaticTrackerICSAndBeyond extends AutomaticTracker {
            private final Application mApplication;
            private final Application.ActivityLifecycleCallbacks mLifecycleCallbacks;
            private final ActivityTracker mTracker;

            public AutomaticTrackerICSAndBeyond(Application application0, ActivityTracker activityTracker0) {
            }

            static ActivityTracker access$100(AutomaticTrackerICSAndBeyond activityTracker$AutomaticTracker$AutomaticTrackerICSAndBeyond0) {
            }

            @Override  // com.facebook.stetho.inspector.elements.android.ActivityTracker$AutomaticTracker
            public void register() {
            }

            @Override  // com.facebook.stetho.inspector.elements.android.ActivityTracker$AutomaticTracker
            public void unregister() {
            }

            class com.facebook.stetho.inspector.elements.android.ActivityTracker.AutomaticTracker.AutomaticTrackerICSAndBeyond.1 implements Application.ActivityLifecycleCallbacks {
                com.facebook.stetho.inspector.elements.android.ActivityTracker.AutomaticTracker.AutomaticTrackerICSAndBeyond.1(AutomaticTrackerICSAndBeyond activityTracker$AutomaticTracker$AutomaticTrackerICSAndBeyond0) {
                }

                @Override  // android.app.Application$ActivityLifecycleCallbacks
                public void onActivityCreated(Activity activity0, Bundle bundle0) {
                }

                @Override  // android.app.Application$ActivityLifecycleCallbacks
                public void onActivityDestroyed(Activity activity0) {
                }

                @Override  // android.app.Application$ActivityLifecycleCallbacks
                public void onActivityPaused(Activity activity0) {
                }

                @Override  // android.app.Application$ActivityLifecycleCallbacks
                public void onActivityResumed(Activity activity0) {
                }

                @Override  // android.app.Application$ActivityLifecycleCallbacks
                public void onActivitySaveInstanceState(Activity activity0, Bundle bundle0) {
                }

                @Override  // android.app.Application$ActivityLifecycleCallbacks
                public void onActivityStarted(Activity activity0) {
                }

                @Override  // android.app.Application$ActivityLifecycleCallbacks
                public void onActivityStopped(Activity activity0) {
                }
            }

        }

        private AutomaticTracker() {
        }

        AutomaticTracker(com.facebook.stetho.inspector.elements.android.ActivityTracker.1 activityTracker$10) {
        }

        public static AutomaticTracker newInstanceIfPossible(Application application0, ActivityTracker activityTracker0) {
        }

        public abstract void register();

        public abstract void unregister();
    }

    public interface Listener {
        void onActivityAdded(Activity arg1);

        void onActivityRemoved(Activity arg1);
    }

    private final ArrayList mActivities;
    private final List mActivitiesUnmodifiable;
    private AutomaticTracker mAutomaticTracker;
    private final List mListeners;
    private static final ActivityTracker sInstance;

    static {
    }

    public void add(Activity activity0) {
    }

    public boolean beginTrackingIfPossible(Application application0) {
    }

    public boolean endTracking() {
    }

    public static ActivityTracker get() {
        return ActivityTracker.sInstance;
    }

    public List getActivitiesView() {
    }

    public void registerListener(Listener activityTracker$Listener0) {
    }

    public void remove(Activity activity0) {
    }

    private static boolean removeFromWeakList(ArrayList arrayList0, Object object0) {
        int v = arrayList0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            if(((WeakReference)arrayList0.get(v1)).get() == object0) {
                arrayList0.remove(v1);
                return true;
            }
        }
        return false;
    }

    public Activity tryGetTopActivity() {
    }

    public void unregisterListener(Listener activityTracker$Listener0) {
    }

    class com.facebook.stetho.inspector.elements.android.ActivityTracker.1 {
    }

}


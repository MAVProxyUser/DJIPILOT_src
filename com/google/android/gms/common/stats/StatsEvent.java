package com.google.android.gms.common.stats;

import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

public abstract class StatsEvent extends AbstractSafeParcelable implements ReflectedParcelable {
    public interface Types {
        public static final int EVENT_TYPE_ACQUIRE_WAKE_LOCK;
        public static final int EVENT_TYPE_RELEASE_WAKE_LOCK;

    }

    public abstract int getEventType();

    public abstract long getTimeMillis();

    @Override
    public String toString() {
    }

    public abstract long zzu();

    public abstract String zzv();
}


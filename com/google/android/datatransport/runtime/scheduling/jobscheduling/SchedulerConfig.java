package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.job.JobInfo.Builder;
import com.google.android.datatransport.Priority;
import com.google.android.datatransport.runtime.time.Clock;
import java.util.Map;
import java.util.Set;

public abstract class SchedulerConfig {
    public static class Builder {
        private Clock clock;
        private Map values;

        public Builder addConfig(Priority priority0, ConfigValue schedulerConfig$ConfigValue0) {
        }

        public SchedulerConfig build() {
        }

        public Builder setClock(Clock clock0) {
        }
    }

    public static abstract class ConfigValue {
        public static abstract class com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig.ConfigValue.Builder {
            public abstract ConfigValue build();

            public abstract com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig.ConfigValue.Builder setDelta(long arg1);

            public abstract com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig.ConfigValue.Builder setFlags(Set arg1);

            public abstract com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig.ConfigValue.Builder setMaxAllowedDelay(long arg1);
        }

        public static com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig.ConfigValue.Builder builder() {
        }

        abstract long getDelta();

        abstract Set getFlags();

        abstract long getMaxAllowedDelay();
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Flag extends Enum {
        private static final Flag[] $VALUES;
        public static final enum Flag DEVICE_CHARGING;
        public static final enum Flag DEVICE_IDLE;
        public static final enum Flag NETWORK_UNMETERED;

        static {
        }

        private Flag(String s, int v) {
        }

        public static Flag valueOf(String s) {
        }

        public static Flag[] values() {
        }
    }

    private static final long ONE_SECOND;
    private static final long THIRTY_SECONDS;
    private static final long TWENTY_FOUR_HOURS;

    public static Builder builder() {
    }

    public JobInfo.Builder configureJob(JobInfo.Builder jobInfo$Builder0, Priority priority0, long v, int v1) {
    }

    static SchedulerConfig create(Clock clock0, Map map0) {
        return new AutoValue_SchedulerConfig(clock0, map0);
    }

    abstract Clock getClock();

    public static SchedulerConfig getDefault(Clock clock0) {
    }

    public Set getFlags(Priority priority0) {
        return ((ConfigValue)this.getValues().get(priority0)).getFlags();
    }

    public long getScheduleDelay(Priority priority0, long v, int v1) {
    }

    abstract Map getValues();

    private static Set immutableSetOf(Object[] arr_object) {
    }

    private void populateFlags(JobInfo.Builder jobInfo$Builder0, Set set0) {
        if(set0.contains(Flag.NETWORK_UNMETERED)) {
            jobInfo$Builder0.setRequiredNetworkType(2);
        }
        else {
            jobInfo$Builder0.setRequiredNetworkType(1);
        }
        if(set0.contains(Flag.DEVICE_CHARGING)) {
            jobInfo$Builder0.setRequiresCharging(true);
        }
        if(set0.contains(Flag.DEVICE_IDLE)) {
            jobInfo$Builder0.setRequiresDeviceIdle(true);
        }
    }
}


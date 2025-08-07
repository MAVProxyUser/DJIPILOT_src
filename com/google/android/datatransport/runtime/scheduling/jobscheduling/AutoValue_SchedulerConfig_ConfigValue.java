package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import java.util.Set;

final class AutoValue_SchedulerConfig_ConfigValue extends ConfigValue {
    static final class Builder extends com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig.ConfigValue.Builder {
        private Long delta;
        private Set flags;
        private Long maxAllowedDelay;

        @Override  // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig$ConfigValue$Builder
        public ConfigValue build() {
        }

        @Override  // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig$ConfigValue$Builder
        public com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig.ConfigValue.Builder setDelta(long v) {
        }

        @Override  // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig$ConfigValue$Builder
        public com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig.ConfigValue.Builder setFlags(Set set0) {
        }

        @Override  // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig$ConfigValue$Builder
        public com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig.ConfigValue.Builder setMaxAllowedDelay(long v) {
            this.maxAllowedDelay = v;
            return this;
        }
    }

    private final long delta;
    private final Set flags;
    private final long maxAllowedDelay;

    private AutoValue_SchedulerConfig_ConfigValue(long v, long v1, Set set0) {
    }

    AutoValue_SchedulerConfig_ConfigValue(long v, long v1, Set set0, com.google.android.datatransport.runtime.scheduling.jobscheduling.AutoValue_SchedulerConfig_ConfigValue.1 autoValue_SchedulerConfig_ConfigValue$10) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override  // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig$ConfigValue
    long getDelta() {
    }

    @Override  // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig$ConfigValue
    Set getFlags() {
    }

    @Override  // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig$ConfigValue
    long getMaxAllowedDelay() {
    }

    @Override
    public int hashCode() {
    }

    @Override
    public String toString() {
    }

    class com.google.android.datatransport.runtime.scheduling.jobscheduling.AutoValue_SchedulerConfig_ConfigValue.1 {
    }

}


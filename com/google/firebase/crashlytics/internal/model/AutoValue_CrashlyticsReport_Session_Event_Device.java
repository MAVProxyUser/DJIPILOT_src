package com.google.firebase.crashlytics.internal.model;

final class AutoValue_CrashlyticsReport_Session_Event_Device extends Device {
    static final class Builder extends com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Device.Builder {
        private Double batteryLevel;
        private Integer batteryVelocity;
        private Long diskUsed;
        private Integer orientation;
        private Boolean proximityOn;
        private Long ramUsed;

        @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$Event$Device$Builder
        public Device build() {
        }

        @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$Event$Device$Builder
        public com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Device.Builder setBatteryLevel(Double double0) {
        }

        @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$Event$Device$Builder
        public com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Device.Builder setBatteryVelocity(int v) {
        }

        @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$Event$Device$Builder
        public com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Device.Builder setDiskUsed(long v) {
        }

        @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$Event$Device$Builder
        public com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Device.Builder setOrientation(int v) {
        }

        @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$Event$Device$Builder
        public com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Device.Builder setProximityOn(boolean z) {
        }

        @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$Event$Device$Builder
        public com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Device.Builder setRamUsed(long v) {
        }
    }

    private final Double batteryLevel;
    private final int batteryVelocity;
    private final long diskUsed;
    private final int orientation;
    private final boolean proximityOn;
    private final long ramUsed;

    private AutoValue_CrashlyticsReport_Session_Event_Device(Double double0, int v, boolean z, int v1, long v2, long v3) {
    }

    AutoValue_CrashlyticsReport_Session_Event_Device(Double double0, int v, boolean z, int v1, long v2, long v3, com.google.firebase.crashlytics.internal.model.AutoValue_CrashlyticsReport_Session_Event_Device.1 autoValue_CrashlyticsReport_Session_Event_Device$10) {
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        if((object0 instanceof Device)) {
            Double double0 = this.batteryLevel;
            if(double0 == null) {
                if(((Device)object0).getBatteryLevel() != null) {
                    return false;
                }
                goto label_8;
            }
            if(double0.equals(((Device)object0).getBatteryLevel())) {
            label_8:
                int v = ((Device)object0).getBatteryVelocity();
                if(this.batteryVelocity != v) {
                    return false;
                }
                boolean z = ((Device)object0).isProximityOn();
                if(this.proximityOn != z) {
                    return false;
                }
                int v1 = ((Device)object0).getOrientation();
                if(this.orientation != v1) {
                    return false;
                }
                long v2 = ((Device)object0).getRamUsed();
                if(this.ramUsed != v2) {
                    return false;
                }
                long v3 = ((Device)object0).getDiskUsed();
                return this.diskUsed == v3;
            }
            return false;
        }
        return false;
    }

    @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$Event$Device
    public Double getBatteryLevel() {
        return this.batteryLevel;
    }

    @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$Event$Device
    public int getBatteryVelocity() {
    }

    @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$Event$Device
    public long getDiskUsed() {
    }

    @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$Event$Device
    public int getOrientation() {
    }

    @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$Event$Device
    public long getRamUsed() {
    }

    @Override
    public int hashCode() {
    }

    @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$Event$Device
    public boolean isProximityOn() {
        return this.proximityOn;
    }

    @Override
    public String toString() {
        return "Device{batteryLevel=" + this.batteryLevel + ", batteryVelocity=" + this.batteryVelocity + ", proximityOn=" + this.proximityOn + ", orientation=" + this.orientation + ", ramUsed=" + this.ramUsed + ", diskUsed=" + this.diskUsed + "}";
    }

    class com.google.firebase.crashlytics.internal.model.AutoValue_CrashlyticsReport_Session_Event_Device.1 {
    }

}


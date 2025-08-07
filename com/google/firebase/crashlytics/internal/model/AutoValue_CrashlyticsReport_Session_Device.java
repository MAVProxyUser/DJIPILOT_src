package com.google.firebase.crashlytics.internal.model;

final class AutoValue_CrashlyticsReport_Session_Device extends Device {
    static final class Builder extends com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device.Builder {
        private Integer arch;
        private Integer cores;
        private Long diskSpace;
        private String manufacturer;
        private String model;
        private String modelClass;
        private Long ram;
        private Boolean simulator;
        private Integer state;

        @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$Device$Builder
        public Device build() {
        }

        @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$Device$Builder
        public com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device.Builder setArch(int v) {
            this.arch = v;
            return this;
        }

        @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$Device$Builder
        public com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device.Builder setCores(int v) {
        }

        @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$Device$Builder
        public com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device.Builder setDiskSpace(long v) {
        }

        @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$Device$Builder
        public com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device.Builder setManufacturer(String s) {
        }

        @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$Device$Builder
        public com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device.Builder setModel(String s) {
        }

        @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$Device$Builder
        public com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device.Builder setModelClass(String s) {
        }

        @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$Device$Builder
        public com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device.Builder setRam(long v) {
            this.ram = v;
            return this;
        }

        @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$Device$Builder
        public com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device.Builder setSimulator(boolean z) {
        }

        @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$Device$Builder
        public com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device.Builder setState(int v) {
            this.state = v;
            return this;
        }
    }

    private final int arch;
    private final int cores;
    private final long diskSpace;
    private final String manufacturer;
    private final String model;
    private final String modelClass;
    private final long ram;
    private final boolean simulator;
    private final int state;

    private AutoValue_CrashlyticsReport_Session_Device(int v, String s, int v1, long v2, long v3, boolean z, int v4, String s1, String s2) {
    }

    AutoValue_CrashlyticsReport_Session_Device(int v, String s, int v1, long v2, long v3, boolean z, int v4, String s1, String s2, com.google.firebase.crashlytics.internal.model.AutoValue_CrashlyticsReport_Session_Device.1 autoValue_CrashlyticsReport_Session_Device$10) {
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        if((object0 instanceof Device)) {
            int v = ((Device)object0).getArch();
            if(this.arch == v) {
                String s = ((Device)object0).getModel();
                if(!this.model.equals(s)) {
                    return false;
                }
                int v1 = ((Device)object0).getCores();
                if(this.cores != v1) {
                    return false;
                }
                long v2 = ((Device)object0).getRam();
                if(this.ram != v2) {
                    return false;
                }
                long v3 = ((Device)object0).getDiskSpace();
                if(this.diskSpace != v3) {
                    return false;
                }
                boolean z = ((Device)object0).isSimulator();
                if(this.simulator != z) {
                    return false;
                }
                int v4 = ((Device)object0).getState();
                if(this.state != v4) {
                    return false;
                }
                String s1 = ((Device)object0).getManufacturer();
                if(!this.manufacturer.equals(s1)) {
                    return false;
                }
                String s2 = ((Device)object0).getModelClass();
                return this.modelClass.equals(s2);
            }
            return false;
        }
        return false;
    }

    @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$Device
    public int getArch() {
        return this.arch;
    }

    @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$Device
    public int getCores() {
    }

    @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$Device
    public long getDiskSpace() {
    }

    @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$Device
    public String getManufacturer() {
    }

    @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$Device
    public String getModel() {
    }

    @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$Device
    public String getModelClass() {
        return this.modelClass;
    }

    @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$Device
    public long getRam() {
    }

    @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$Device
    public int getState() {
    }

    @Override
    public int hashCode() {
        int v = (((((this.arch ^ 1000003) * 1000003 ^ this.model.hashCode()) * 1000003 ^ this.cores) * 1000003 ^ ((int)(this.ram ^ this.ram >>> 0x20))) * 1000003 ^ ((int)(this.diskSpace ^ this.diskSpace >>> 0x20))) * 1000003;
        return this.simulator ? (((v ^ 0x4CF) * 1000003 ^ this.state) * 1000003 ^ this.manufacturer.hashCode()) * 1000003 ^ this.modelClass.hashCode() : (((v ^ 0x4D5) * 1000003 ^ this.state) * 1000003 ^ this.manufacturer.hashCode()) * 1000003 ^ this.modelClass.hashCode();
    }

    @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$Session$Device
    public boolean isSimulator() {
    }

    @Override
    public String toString() {
        return "Device{arch=" + this.arch + ", model=" + this.model + ", cores=" + this.cores + ", ram=" + this.ram + ", diskSpace=" + this.diskSpace + ", simulator=" + this.simulator + ", state=" + this.state + ", manufacturer=" + this.manufacturer + ", modelClass=" + this.modelClass + "}";
    }

    class com.google.firebase.crashlytics.internal.model.AutoValue_CrashlyticsReport_Session_Device.1 {
    }

}


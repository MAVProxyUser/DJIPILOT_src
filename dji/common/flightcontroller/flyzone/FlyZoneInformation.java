package dji.common.flightcontroller.flyzone;

import dji.common.model.LocationCoordinate2D;
import dji.common.util.CallbackUtils;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.fscore.jni.unlock.JNIFSUnlockManager;
import dji.fscore.jni.unlock.JNIUnlockCommonCallbacks.JNIUnlockCommonCallbackWith;
import dji.fscore.jni.unlock.JNIUnlockCommonCallbacks.JNIUnlockError;
import dji.fscore.jni.unlock.JNIUnlockCommonCallbacks.UnlockCommonCallbackWithInfo;
import java.util.Arrays;
import java.util.List;

public final class FlyZoneInformation {
    public static final class Builder {
        private FlyZoneCategory category;
        private LocationCoordinate2D coordinate;
        private boolean enabled;
        private String endTime;
        private int flyZoneID;
        private FlyZoneType flyZoneType;
        private int innerID;
        private String name;
        private double radius;
        private FlyZoneShape shape;
        private String startTime;
        private SubFlyZoneInformation[] subFlyZones;
        private FlyZoneReason type;
        private String unlockEndTime;
        private String unlockStartTime;

        static int access$000(Builder flyZoneInformation$Builder0) {
        }

        static LocationCoordinate2D access$100(Builder flyZoneInformation$Builder0) {
        }

        static String access$1000(Builder flyZoneInformation$Builder0) {
        }

        static SubFlyZoneInformation[] access$1100(Builder flyZoneInformation$Builder0) {
        }

        static FlyZoneType access$1200(Builder flyZoneInformation$Builder0) {
        }

        static int access$1300(Builder flyZoneInformation$Builder0) {
            return flyZoneInformation$Builder0.innerID;
        }

        static boolean access$1400(Builder flyZoneInformation$Builder0) {
        }

        static double access$200(Builder flyZoneInformation$Builder0) {
        }

        static String access$300(Builder flyZoneInformation$Builder0) {
        }

        static String access$400(Builder flyZoneInformation$Builder0) {
            return flyZoneInformation$Builder0.endTime;
        }

        static FlyZoneReason access$500(Builder flyZoneInformation$Builder0) {
        }

        static FlyZoneShape access$600(Builder flyZoneInformation$Builder0) {
        }

        static FlyZoneCategory access$700(Builder flyZoneInformation$Builder0) {
        }

        static String access$800(Builder flyZoneInformation$Builder0) {
        }

        static String access$900(Builder flyZoneInformation$Builder0) {
        }

        public FlyZoneInformation build() {
        }

        public Builder category(FlyZoneCategory flyZoneCategory0) {
        }

        public Builder coordinate(LocationCoordinate2D locationCoordinate2D0) {
        }

        public Builder enabled(boolean z) {
        }

        public Builder endTime(String s) {
        }

        public Builder flyZoneID(int v) {
        }

        public Builder flyZoneReason(FlyZoneReason flyZoneReason0) {
        }

        public Builder flyZoneType(FlyZoneType flyZoneType0) {
        }

        public Builder innerID(int v) {
        }

        public Builder name(String s) {
        }

        public Builder radius(double f) {
        }

        public Builder shape(FlyZoneShape flyZoneShape0) {
            this.shape = flyZoneShape0;
            return this;
        }

        public Builder startTime(String s) {
        }

        public Builder subFlyZoneInformation(SubFlyZoneInformation[] arr_subFlyZoneInformation) {
        }

        public Builder unlockEndTime(String s) {
        }

        public Builder unlockStartTime(String s) {
        }
    }

    private final FlyZoneCategory category;
    private final LocationCoordinate2D coordinate;
    private boolean enabled;
    private final String endTime;
    private final int flyZoneID;
    private final FlyZoneType flyZoneType;
    private final int innerID;
    private final String name;
    private final double radius;
    private final FlyZoneReason reason;
    private final FlyZoneShape shape;
    private final String startTime;
    private final SubFlyZoneInformation[] subFlyZones;
    private final String unlockEndTime;
    private final String unlockStartTime;

    private FlyZoneInformation(Builder flyZoneInformation$Builder0) {
    }

    FlyZoneInformation(Builder flyZoneInformation$Builder0, dji.common.flightcontroller.flyzone.FlyZoneInformation.1 flyZoneInformation$10) {
        this(flyZoneInformation$Builder0);
    }

    static int access$1500(FlyZoneInformation flyZoneInformation0) {
    }

    static boolean access$1602(FlyZoneInformation flyZoneInformation0, boolean z) {
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 != null && this.getClass() == object0.getClass()) {
            if(this.flyZoneID != ((FlyZoneInformation)object0).flyZoneID) {
                return false;
            }
            if(Double.compare(((FlyZoneInformation)object0).radius, this.radius) != 0) {
                return false;
            }
            LocationCoordinate2D locationCoordinate2D0 = this.coordinate;
            if(locationCoordinate2D0 != null) {
                if(locationCoordinate2D0.equals(((FlyZoneInformation)object0).coordinate)) {
                    goto label_13;
                }
                return false;
            }
            if(((FlyZoneInformation)object0).coordinate != null) {
                return false;
            }
        label_13:
            String s = this.startTime;
            if(s != null) {
                if(s.equals(((FlyZoneInformation)object0).startTime)) {
                    goto label_19;
                }
                return false;
            }
            if(((FlyZoneInformation)object0).startTime != null) {
                return false;
            }
        label_19:
            String s1 = this.endTime;
            if(s1 != null) {
                if(s1.equals(((FlyZoneInformation)object0).endTime)) {
                    goto label_25;
                }
                return false;
            }
            if(((FlyZoneInformation)object0).endTime != null) {
                return false;
            }
        label_25:
            if(this.reason != ((FlyZoneInformation)object0).reason) {
                return false;
            }
            if(this.shape != ((FlyZoneInformation)object0).shape) {
                return false;
            }
            if(this.category != ((FlyZoneInformation)object0).category) {
                return false;
            }
            String s2 = this.unlockStartTime;
            if(s2 != null) {
                if(s2.equals(((FlyZoneInformation)object0).unlockStartTime)) {
                    goto label_37;
                }
                return false;
            }
            if(((FlyZoneInformation)object0).unlockStartTime != null) {
                return false;
            }
        label_37:
            String s3 = this.unlockEndTime;
            if(s3 != null) {
                if(s3.equals(((FlyZoneInformation)object0).unlockEndTime)) {
                    goto label_43;
                }
                return false;
            }
            if(((FlyZoneInformation)object0).unlockEndTime != null) {
                return false;
            }
        label_43:
            String s4 = this.name;
            if(s4 != null) {
                if(s4.equals(((FlyZoneInformation)object0).name)) {
                    return !Arrays.equals(this.subFlyZones, ((FlyZoneInformation)object0).subFlyZones) ? false : this.flyZoneType == ((FlyZoneInformation)object0).flyZoneType;
                }
                return false;
            }
            if(((FlyZoneInformation)object0).name != null) {
                return false;
            }
            return !Arrays.equals(this.subFlyZones, ((FlyZoneInformation)object0).subFlyZones) ? false : this.flyZoneType == ((FlyZoneInformation)object0).flyZoneType;
        }
        return false;
    }

    public FlyZoneCategory getCategory() {
    }

    public LocationCoordinate2D getCoordinate() {
    }

    public String getEndTime() {
    }

    public int getFlyZoneID() {
    }

    public FlyZoneType getFlyZoneType() {
        return this.flyZoneType;
    }

    public String getName() {
    }

    public double getRadius() {
    }

    public FlyZoneReason getReason() {
    }

    public FlyZoneShape getShape() {
        return this.shape;
    }

    public String getStartTime() {
    }

    public SubFlyZoneInformation[] getSubFlyZones() {
    }

    public String getUnlockEndTime() {
    }

    public String getUnlockStartTime() {
    }

    public void getUnlockingEnabled(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        if(commonCallbacks$CompletionCallbackWith0 == null) {
            return;
        }
        JNIFSUnlockManager.getInstance().queryFCLicensesJni(new JNIUnlockCommonCallbackWith(commonCallbacks$CompletionCallbackWith0) {
            final CompletionCallbackWith val$callback;

            @Override  // dji.fscore.jni.unlock.JNIUnlockCommonCallbacks$JNIUnlockCommonCallbackWith
            public void onFailure(int v) {
            }

            @Override  // dji.fscore.jni.unlock.JNIUnlockCommonCallbacks$JNIUnlockCommonCallbackWith
            public void onSuccess(Object object0) {
            }

            public void onSuccess(List list0) {
            }
        });
    }

    @Override
    public int hashCode() {
        int v = 0;
        long v1 = Double.doubleToLongBits(this.radius);
        int v2 = (((((((((((this.flyZoneID * 0x1F + (this.coordinate == null ? 0 : this.coordinate.hashCode())) * 0x1F + ((int)(v1 ^ v1 >>> 0x20))) * 0x1F + (this.startTime == null ? 0 : this.startTime.hashCode())) * 0x1F + (this.endTime == null ? 0 : this.endTime.hashCode())) * 0x1F + (this.reason == null ? 0 : this.reason.hashCode())) * 0x1F + (this.shape == null ? 0 : this.shape.hashCode())) * 0x1F + (this.category == null ? 0 : this.category.hashCode())) * 0x1F + (this.unlockStartTime == null ? 0 : this.unlockStartTime.hashCode())) * 0x1F + (this.unlockEndTime == null ? 0 : this.unlockEndTime.hashCode())) * 0x1F + (this.name == null ? 0 : this.name.hashCode())) * 0x1F + Arrays.hashCode(this.subFlyZones)) * 0x1F;
        FlyZoneType flyZoneType0 = this.flyZoneType;
        if(flyZoneType0 != null) {
            v = flyZoneType0.hashCode();
        }
        return v2 + v;
    }

    public boolean isEnabled() {
    }

    public void setUnlockingEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.common.flightcontroller.flyzone.FlyZoneInformation.2 implements UnlockCommonCallbackWithInfo {
            final CompletionCallback val$callback;
            final boolean val$enabled;

            dji.common.flightcontroller.flyzone.FlyZoneInformation.2(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
                FlyZoneInformation.this = flyZoneInformation0;
                this.val$enabled = z;
                this.val$callback = commonCallbacks$CompletionCallback0;
                super();
            }

            @Override  // dji.fscore.jni.unlock.JNIUnlockCommonCallbacks$UnlockCommonCallbackWithInfo
            public void onFailure(JNIUnlockError jNIUnlockCommonCallbacks$JNIUnlockError0) {
            }

            @Override  // dji.fscore.jni.unlock.JNIUnlockCommonCallbacks$UnlockCommonCallbackWithInfo
            public void onSuccess(Object object0) {
                this.onSuccess(((boolean[])object0));
            }

            public void onSuccess(boolean[] arr_z) {
                FlyZoneInformation.access$1602(FlyZoneInformation.this, this.val$enabled);
                CallbackUtils.onResult(this.val$callback, null);
            }
        }

    }
}


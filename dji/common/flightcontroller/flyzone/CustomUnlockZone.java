package dji.common.flightcontroller.flyzone;

import android.os.Handler.Callback;
import android.os.Handler;
import android.os.Message;
import dji.common.flysafe.UnlockZoneType;
import dji.common.model.LocationCoordinate2D;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.flysafe.V1WhiteListLicenseInfo;
import dji.fscore.jni.unlock.JNIUnlockCommonCallbacks.JNIUnlockCallback;
import dji.fscore.jni.unlock.JNIUnlockCommonCallbacks.JNIUnlockError;
import dji.fscore.jni.unlock.JNIUnlockCommonCallbacks.UnlockCommonCallbackWithInfo;
import dji.internal.logics.whitelist.licenses.WhiteListLicense;
import dji.midware.data.model.P3.DataFlycGetPushUnlimitState.UnlimitArea;
import java.util.List;

public class CustomUnlockZone {
    public static final class Builder {
        private LocationCoordinate2D center;
        private String country;
        private String endTime;
        private int endTimeStamp;
        private int height;
        private int id;
        private int index;
        boolean isEnabled;
        private boolean isExpired;
        private int level;
        private byte[] liscenseAllBytes;
        private String name;
        private WhiteListLicense newProductLicense;
        private List points;
        private float radius;
        private String startTime;
        private int startTimeStamp;
        private UnlockZoneType unlockZoneType;

        static String access$100(Builder customUnlockZone$Builder0) {
        }

        static byte[] access$1000(Builder customUnlockZone$Builder0) {
        }

        static WhiteListLicense access$1100(Builder customUnlockZone$Builder0) {
        }

        static float access$1200(Builder customUnlockZone$Builder0) {
        }

        static LocationCoordinate2D access$1300(Builder customUnlockZone$Builder0) {
        }

        static UnlockZoneType access$1400(Builder customUnlockZone$Builder0) {
        }

        static List access$1500(Builder customUnlockZone$Builder0) {
        }

        static int access$1600(Builder customUnlockZone$Builder0) {
        }

        static String access$1700(Builder customUnlockZone$Builder0) {
        }

        static boolean access$200(Builder customUnlockZone$Builder0) {
        }

        static int access$300(Builder customUnlockZone$Builder0) {
            return customUnlockZone$Builder0.startTimeStamp;
        }

        static int access$400(Builder customUnlockZone$Builder0) {
        }

        static String access$500(Builder customUnlockZone$Builder0) {
            return customUnlockZone$Builder0.startTime;
        }

        static String access$600(Builder customUnlockZone$Builder0) {
            return customUnlockZone$Builder0.endTime;
        }

        static int access$700(Builder customUnlockZone$Builder0) {
            return customUnlockZone$Builder0.level;
        }

        static int access$800(Builder customUnlockZone$Builder0) {
            return customUnlockZone$Builder0.index;
        }

        static int access$900(Builder customUnlockZone$Builder0) {
            return customUnlockZone$Builder0.id;
        }

        public CustomUnlockZone build() {
        }

        public Builder center(LocationCoordinate2D locationCoordinate2D0) {
        }

        public Builder country(String s) {
            this.country = s;
            return this;
        }

        public Builder endTime(String s) {
        }

        public Builder endTimeStamp(int v) {
        }

        public Builder height(int v) {
        }

        public Builder id(int v) {
        }

        public Builder index(int v) {
        }

        public Builder isEnabled(boolean z) {
        }

        public Builder isExpired(boolean z) {
            this.isExpired = z;
            return this;
        }

        public Builder level(int v) {
        }

        public Builder license(WhiteListLicense whiteListLicense0) {
        }

        public Builder liscenseAllBytes(byte[] arr_b) {
        }

        public Builder name(String s) {
        }

        public Builder points(List list0) {
        }

        public Builder radius(float f) {
        }

        public Builder startTime(String s) {
        }

        public Builder startTimeStamp(int v) {
            this.startTimeStamp = v;
            return this;
        }

        public Builder unlockZoneType(UnlockZoneType unlockZoneType0) {
        }
    }

    class OldLicenseSetting {
        private CompletionCallback callback;
        private boolean enabled;

        OldLicenseSetting(CustomUnlockZone customUnlockZone0, boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
        }

        public CompletionCallback getCallback() {
        }

        public boolean isEnabled() {
        }
    }

    private static final double COORDINATE_ACCURACY;
    private int ID;
    private static final int MSG_ENABLE_LICENSE;
    private String V1LicenseData;
    private LocationCoordinate2D center;
    private String country;
    private String endTime;
    private long endTimeStamp;
    private int height;
    private int index;
    private boolean isEnabled;
    private boolean isExpired;
    private int level;
    private byte[] licenseAllBytes;
    private String name;
    private WhiteListLicense newProductLicense;
    private List points;
    private double radius;
    private List sn;
    private String startTime;
    private long startTimeStamp;
    private UnlockZoneType unlockZoneType;
    private Handler zoneHandler;

    private CustomUnlockZone(Builder customUnlockZone$Builder0) {
    }

    CustomUnlockZone(Builder customUnlockZone$Builder0, dji.common.flightcontroller.flyzone.CustomUnlockZone.1 customUnlockZone$10) {
        this(customUnlockZone$Builder0);
    }

    public CustomUnlockZone(V1WhiteListLicenseInfo v1WhiteListLicenseInfo0) {

        class dji.common.flightcontroller.flyzone.CustomUnlockZone.1 implements Handler.Callback {
            dji.common.flightcontroller.flyzone.CustomUnlockZone.1(CustomUnlockZone customUnlockZone0) {
            }

            @Override  // android.os.Handler$Callback
            public boolean handleMessage(Message message0) {
                if(message0.what == 1) {
                    boolean z = ((OldLicenseSetting)message0.obj).isEnabled();
                    CompletionCallback commonCallbacks$CompletionCallback0 = ((OldLicenseSetting)message0.obj).getCallback();
                    CustomUnlockZone.access$1800(CustomUnlockZone.this, z, commonCallbacks$CompletionCallback0);
                }
                return false;
            }
        }

    }

    public CustomUnlockZone(WhiteListLicense whiteListLicense0) {
    }

    static void access$1800(CustomUnlockZone customUnlockZone0, boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
        customUnlockZone0.setOldProductLicenseEnabled(z, commonCallbacks$CompletionCallback0);
    }

    static boolean access$1902(CustomUnlockZone customUnlockZone0, boolean z) {
    }

    static Handler access$2000(CustomUnlockZone customUnlockZone0) {
    }

    public LocationCoordinate2D getCenter() {
    }

    public String getCountry() {
    }

    public String getEndTime() {
    }

    public long getEndTimeStamp() {
    }

    public int getHeight() {
    }

    public int getID() {
    }

    public int getIndex() {
        return this.index;
    }

    public int getLevel() {
        return this.level;
    }

    public byte[] getLicenseAllBytes() {
    }

    public String getName() {
    }

    public List getPoints() {
        return this.points;
    }

    public double getRadius() {
    }

    public String getStartTime() {
    }

    public long getStartTimeStamp() {
    }

    public UnlockZoneType getUnlockZoneType() {
    }

    private boolean isAreaValid(UnlimitArea dataFlycGetPushUnlimitState$UnlimitArea0) {
    }

    public boolean isEnabled() {
    }

    public boolean isExpired() {
    }

    public void setEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.common.flightcontroller.flyzone.CustomUnlockZone.2 implements UnlockCommonCallbackWithInfo {
            final CompletionCallback val$callback;
            final boolean val$enabled;

            dji.common.flightcontroller.flyzone.CustomUnlockZone.2(CustomUnlockZone customUnlockZone0, boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.fscore.jni.unlock.JNIUnlockCommonCallbacks$UnlockCommonCallbackWithInfo
            public void onFailure(JNIUnlockError jNIUnlockCommonCallbacks$JNIUnlockError0) {
            }

            @Override  // dji.fscore.jni.unlock.JNIUnlockCommonCallbacks$UnlockCommonCallbackWithInfo
            public void onSuccess(Object object0) {
            }

            public void onSuccess(boolean[] arr_z) {
            }
        }

    }

    private void setOldProductLicenseEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.common.flightcontroller.flyzone.CustomUnlockZone.3 implements JNIUnlockCallback {
            final CompletionCallback val$callback;
            final boolean val$enabled;

            dji.common.flightcontroller.flyzone.CustomUnlockZone.3(CustomUnlockZone customUnlockZone0, boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.fscore.jni.unlock.JNIUnlockCommonCallbacks$JNIUnlockCallback
            public void onFailure(int v) {
            }

            @Override  // dji.fscore.jni.unlock.JNIUnlockCommonCallbacks$JNIUnlockCallback
            public void onSuccess() {
            }
        }

    }

    public void setRadius(double f) {
    }

    private void startUploadLicense(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.common.flightcontroller.flyzone.CustomUnlockZone.4 implements JNIUnlockCallback {
            final CompletionCallback val$callback;
            final boolean val$isEnabled;

            dji.common.flightcontroller.flyzone.CustomUnlockZone.4(CustomUnlockZone customUnlockZone0, boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.fscore.jni.unlock.JNIUnlockCommonCallbacks$JNIUnlockCallback
            public void onFailure(int v) {
            }

            @Override  // dji.fscore.jni.unlock.JNIUnlockCommonCallbacks$JNIUnlockCallback
            public void onSuccess() {
            }
        }

    }
}


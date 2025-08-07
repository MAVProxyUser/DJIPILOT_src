package dji.sdk.djinetworkrtkhelper;

import android.content.Context;
import com.qx.wz.dj.rtcm.StringUtil;

public class DJIRTKOptions {
    public static class Builder {
        private DJINetworkRTKListener jKR;
        private Context mContext;
        private String mDeviceId;
        private String mDeviceType;
        private String mDsk;
        private String mDss;

        public Builder() {
        }

        public Builder(DJIRTKOptions dJIRTKOptions0) {
        }

        public Builder Ah(String s) {
            this.mDss = StringUtil.requireNotBlank(s, "dss is blank");
            return this;
        }

        public Builder Ai(String s) {
        }

        public Builder Aj(String s) {
        }

        public Builder Ak(String s) {
        }

        static DJINetworkRTKListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder dJIRTKOptions$Builder0) {
        }

        static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder dJIRTKOptions$Builder0) {
        }

        static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder dJIRTKOptions$Builder0) {
        }

        static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder dJIRTKOptions$Builder0) {
            return dJIRTKOptions$Builder0.mDsk;
        }

        static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder dJIRTKOptions$Builder0) {
        }

        static Context Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder dJIRTKOptions$Builder0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJINetworkRTKListener dJINetworkRTKListener0) {
            this.jKR = dJINetworkRTKListener0;
            return this;
        }

        public DJIRTKOptions dNx() {
        }

        public Builder dh(Context context0) {
        }
    }

    private DJINetworkRTKListener jKR;
    private Context mContext;
    private String mDeviceId;
    private String mDeviceType;
    private String mDsk;
    private String mDss;

    private DJIRTKOptions(Builder dJIRTKOptions$Builder0) {
    }

    DJIRTKOptions(Builder dJIRTKOptions$Builder0, dji.sdk.djinetworkrtkhelper.DJIRTKOptions.1 dJIRTKOptions$10) {
    }

    static DJINetworkRTKListener Wwwwwwwwwwwwwwwwwwwwwwww(DJIRTKOptions dJIRTKOptions0) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwww(DJIRTKOptions dJIRTKOptions0) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwww(DJIRTKOptions dJIRTKOptions0) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRTKOptions dJIRTKOptions0) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRTKOptions dJIRTKOptions0) {
    }

    static Context Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRTKOptions dJIRTKOptions0) {
    }

    public Builder dNv() {
        return new Builder(this);
    }

    public DJINetworkRTKListener dNw() {
        return this.jKR;
    }

    public Context getContext() {
        return this.mContext;
    }

    public String getDeviceId() {
    }

    public String getDeviceType() {
    }

    public String getDsk() {
        return this.mDsk;
    }

    public String getDss() {
    }

    class dji.sdk.djinetworkrtkhelper.DJIRTKOptions.1 {
    }

}


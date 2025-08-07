package com.qx.wz.dj.rtcm;

import android.content.Context;
import android.os.Looper;

public final class Options {
    public static class Builder {
        private Context mContext;
        private String mDeviceId;
        private String mDeviceType;
        private String mDsk;
        private String mDss;
        private RtcmListenerWrapper mRtcmListenerWrapper;

        public Builder() {
        }

        public Builder(Options options0) {
        }

        static Context access$000(Builder options$Builder0) {
        }

        static String access$100(Builder options$Builder0) {
        }

        static String access$200(Builder options$Builder0) {
        }

        static String access$300(Builder options$Builder0) {
        }

        static String access$400(Builder options$Builder0) {
        }

        static RtcmListenerWrapper access$500(Builder options$Builder0) {
            return options$Builder0.mRtcmListenerWrapper;
        }

        public Options build() {
        }

        public Builder context(Context context0) {
            this.mContext = ((Context)ObjectUtil.requireNonNull(context0, "context == null")).getApplicationContext();
            return this;
        }

        public Builder deviceId(String s) {
        }

        public Builder deviceType(String s) {
        }

        public Builder dsk(String s) {
        }

        public Builder dss(String s) {
            this.mDss = StringUtil.requireNotBlank(s, "dss is blank");
            return this;
        }

        public Builder rtcmListener(QxRtcmListener qxRtcmListener0) {
            this.rtcmListener(qxRtcmListener0, null);
            return this;
        }

        public Builder rtcmListener(QxRtcmListener qxRtcmListener0, Looper looper0) {
        }
    }

    private Context mContext;
    private String mDeviceId;
    private String mDeviceType;
    private String mDsk;
    private String mDss;
    private RtcmListenerWrapper mRtcmListenerWrapper;

    private Options(Builder options$Builder0) {
    }

    Options(Builder options$Builder0, com.qx.wz.dj.rtcm.Options.1 options$10) {
    }

    static String access$1000(Options options0) {
    }

    static RtcmListenerWrapper access$1100(Options options0) {
        return options0.mRtcmListenerWrapper;
    }

    static Context access$600(Options options0) {
    }

    static String access$700(Options options0) {
    }

    static String access$800(Options options0) {
        return options0.mDsk;
    }

    static String access$900(Options options0) {
    }

    public Context getContext() {
    }

    public String getDeviceId() {
    }

    public String getDeviceType() {
    }

    public String getDsk() {
    }

    public String getDss() {
    }

    RtcmListenerWrapper getRtcmListenerWrapper() {
    }

    public Builder newBuilder() {
    }

    @Override
    public String toString() {
    }

    class com.qx.wz.dj.rtcm.Options.1 {
    }

}


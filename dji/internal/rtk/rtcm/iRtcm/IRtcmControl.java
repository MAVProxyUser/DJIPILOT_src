package dji.internal.rtk.rtcm.iRtcm;

import android.content.Context;
import dji.common.error.DJIRTKNetworkServiceError;
import dji.common.flightcontroller.rtk.CoordinateSystem;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.internal.rtk.rtcm.GGALocation;
import dji.internal.rtk.rtcm.RemoteServiceState;
import java.util.Map;

public interface IRtcmControl {
    public static class Builder {
        private String appKey;
        private Context context;
        private String deviceId;
        private String deviceType;
        private String jLQ;

        public Builder cL(Context context0) {
        }

        public String dgg() {
        }

        public String getAppKey() {
            return this.appKey;
        }

        public Context getContext() {
        }

        public String getDeviceId() {
        }

        public String getDeviceType() {
        }

        public Builder wF(String s) {
        }

        public Builder wG(String s) {
        }

        public Builder wH(String s) {
        }

        public Builder wI(String s) {
            this.deviceType = s;
            return this;
        }
    }

    public interface DRtcmListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteServiceState arg1, DJIRTKNetworkServiceError arg2);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteServiceState arg1, String arg2);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IRtcmPack arg1);
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletionCallbackWith arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DRtcmListener arg1) throws Exception;

    String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GGALocation arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CoordinateSystem arg1, CompletionCallback arg2);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DRtcmListener arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DRtcmListener arg1, GGALocation arg2, Map arg3) throws Exception;

    void cK(Context arg1);

    void close(boolean arg1);

    void wB(String arg1) throws Exception;
}


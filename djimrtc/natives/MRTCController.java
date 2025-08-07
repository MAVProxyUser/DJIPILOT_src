package djimrtc.natives;

import android.content.Context;
import dji.log.DJILog;
import djimrtc.natives.model.MRTCAgentConfig;
import djimrtc.natives.model.MRTCChannelConfig;
import djimrtc.natives.model.MRTCFlightState;
import djimrtc.natives.model.MRTCFlightWindState;
import djimrtc.natives.model.MRTCGPSInfo;
import djimrtc.natives.model.MRTCGimbalState;
import djimrtc.natives.model.MRTCInherentInfo;
import djimrtc.natives.model.MRTCRealTimeTargetPointInfos;
import djimrtc.natives.receiver.MRTCEventCallback;
import djimrtc.natives.receiver.MRTCLiveStatus;
import djimrtc.natives.receiver.MRTCLiveVideoStreamInfo;
import djimrtc.natives.receiver.MRTCRtspUrl;

public class MRTCController {
    public static final int SUCCEESS;
    private static final String TAG;

    static {
        try {
            System.loadLibrary("mrtc_core_jni");
        }
        catch(UnsatisfiedLinkError unused_ex) {
            DJILog.e("MRTCController", "Couldn\'t load lib", new Object[0]);
        }
    }

    public static native int addNativeMRTCAgentchannel(MRTCChannelConfig arg0) {
    }

    public static native int connectNativeMRTCAgent() {
    }

    public static native int delNativeMRTCAgentchannel(MRTCChannelConfig arg0) {
    }

    public static native int destroyNativeCoreMRTC() {
    }

    public static native int destroyNativeMRTCAgent() {
    }

    public static native int disconnectNativeMRTCAgent() {
    }

    private static String findNativeLibraryPath(Context context0) {
    }

    public static native MRTCLiveStatus getNativeMRTCLiveStatus() {
    }

    public static native MRTCLiveVideoStreamInfo getNativeMRTCLiveVideoStreamInfo() {
    }

    public static native MRTCRtspUrl getNativeMRTCRtspUrl() {
    }

    public static int initNativeCoreMRTC(Context context0) {
    }

    public static native int initNativeMRTCAgent(MRTCAgentConfig arg0, MRTCEventCallback arg1) {
    }

    public static native int initNativeMRTCCore(String arg0) {
    }

    public static native int sendNativeFlightGPSInfoData(MRTCGPSInfo arg0, int arg1) {
    }

    public static native int sendNativeFlightStateData(MRTCFlightState arg0, int arg1) {
    }

    public static native int sendNativeFlightWindStateData(MRTCFlightWindState arg0, int arg1) {
    }

    public static native int sendNativeGimbalStateData(MRTCGimbalState arg0, int arg1) {
    }

    public static native int sendNativeMRTCAgentData(byte[] arg0, int arg1, long arg2, long arg3, int arg4, int arg5) {
    }

    public static native int sendNativeRCGPSInfoData(MRTCGPSInfo arg0, int arg1) {
    }

    public static native int setNativeFlightHomePointInfoData(MRTCGPSInfo arg0, int arg1) {
    }

    public static native int setNativeFlightInherentInfo(MRTCInherentInfo arg0, int arg1) {
    }

    public static native int setNativeFlightOrderId(String arg0, int arg1) {
    }

    public static native int setNativePayloadInherentInfo(MRTCInherentInfo arg0, int arg1, int arg2) {
    }

    public static native int setNativeRCInherentInfo(MRTCInherentInfo arg0, int arg1, int arg2) {
    }

    public static native int setNativeRealTimeTargetPointInfos(MRTCRealTimeTargetPointInfos arg0, int arg1) {
    }
}


package dji.sdk.sdkmanager;

import android.os.Bundle;
import android.os.Handler.Callback;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.text.TextUtils;
import com.dji.mapkit.core.models.DJILatLng;
import com.dji.mapkit.lbs.DJILocationManager;
import com.dji.mapkit.lbs.configuration.DefaultProviderConfiguration.Builder;
import com.dji.mapkit.lbs.configuration.DefaultProviderConfiguration;
import com.dji.mapkit.lbs.configuration.LocationConfiguration;
import com.dji.mapkit.lbs.listener.DJIGpsStatusListener;
import com.dji.mapkit.lbs.listener.DJILocationListener;
import dji.common.error.DJIError;
import dji.common.error.DJIMRTCLiveStreamError;
import dji.common.product.Model;
import dji.common.remotecontroller.RCMode;
import dji.log.DJILog;
import dji.midware.data.model.P3.DataFlycGetPushRTKLocationData;
import dji.midware.data.model.P3.DataGimbalGetPushParams;
import dji.midware.data.model.P3.DataOsdGetPushCommon;
import dji.midware.media.DJIAudioRecordWrapper;
import dji.midware.media.record.RecorderManager;
import dji.midware.media.transcode.fullframe.FullFrameHardwareTranscoder.ResolutionMode;
import dji.midware.media.transcode.fullframe.FullFrameHardwareTranscoder;
import dji.midware.util.ContextUtil;
import dji.publics.DJIExecutor.Purpose;
import dji.publics.DJIExecutor;
import dji.sdksharedlib.extension.CacheHelper;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIGetCallback;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.store.DJISDKCacheParamValue;
import djimrtc.natives.MRTCController;
import djimrtc.natives.model.MRTCAgentConfig;
import djimrtc.natives.model.MRTCChannelConfig;
import djimrtc.natives.model.MRTCFlightState;
import djimrtc.natives.model.MRTCFlightWindState;
import djimrtc.natives.model.MRTCGPSInfo;
import djimrtc.natives.model.MRTCGimbalState;
import djimrtc.natives.model.MRTCRealTimeTargetPointInfos;
import djimrtc.natives.model.UtcTime;
import djimrtc.natives.receiver.MRTCCtrlPtzEvent;
import djimrtc.natives.receiver.MRTCCtrlStreamEvent;
import djimrtc.natives.receiver.MRTCEventCallback;
import djimrtc.natives.receiver.MRTCLiveStatus;
import djimrtc.natives.receiver.MRTCLiveVideoStreamInfo;
import djimrtc.natives.receiver.MRTCPinPointEvent;
import djimrtc.natives.receiver.MRTCPlayEvent;
import djimrtc.natives.receiver.MRTCRegisterEvent;
import djimrtc.natives.receiver.MRTCVideoAttributeEvent;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class MRTCLiveStreamManager {
    public interface LiveStatusCallback {
        void onNotify(MRTCLiveStatus arg1);
    }

    public interface LiveVideoParamInfoCallback {
        void onNotify(MRTCLiveVideoStreamInfo arg1);
    }

    public interface PinPointCallback {
        void onNotify(MRTCPinPointEvent arg1);
    }

    public interface PlayEventCallback {
        void onNotify(MRTCPlayEvent arg1);
    }

    public interface RegisterEventCallback {
        void onNotify(MRTCRegisterEvent arg1);
    }

    public interface VideoAttributeEventCallback {
        void onNotify(MRTCVideoAttributeEvent arg1);
    }

    private static final int ALTITUDE_PRECISION;
    private static final int MAX_CUSTOM_NAME_LENGTH;
    private static final float MIN_ACCURACY;
    private static final int MIN_VALID_GPS_COUNT;
    private static String MRTC_LOG_DIR;
    private static final float RATE_MAX_VALUE;
    private static final float RATE_MIN_VALUE;
    private static final int SEND_NATIVE_FLIGHT_GPS_INFO_DATA;
    private static final int SEND_NATIVE_FLIGHT_HOME_POINT_INFO_DATA;
    private static final int SEND_NATIVE_FLIGHT_STATE_DATA;
    private static final int SEND_NATIVE_FLIGHT_WIND_STATE_DATA;
    private static final int SEND_NATIVE_GIMBAL_STATE_DATA;
    private static final int SEND_NATIVE_RC_GPS_INFO_DATA;
    private static final String TAG;
    private static int bitRate;
    private MRTCChannelConfig channelConfig;
    private static String fightOrderID;
    private String fightSerialNumber;
    private String gimbalSerialNumber;
    private int gpsStatus;
    private Handler handler;
    private Handler.Callback handlerCallback;
    private HandlerThread handlerThread;
    private int isEnableAudio;
    private boolean isListeningPhoneGps;
    private volatile boolean isRunning;
    private DJIParamAccessListener keyListener;
    private static String lastFlightOrderID;
    private LiveStatusCallback liveStatusCallback;
    private LiveVideoParamInfoCallback liveVideoParamInfoCallback;
    private DJIAudioRecordWrapper mAudioRecorder;
    private DJIGpsStatusListener mGpsStatusListener;
    private DJILocationListener mLocationListener;
    private DJILocationManager mPhoneLocationManager;
    private PinPointCallback pinPointCallback;
    private PlayEventCallback playEventCallback;
    private RegisterEventCallback registerEventCallback;
    private String remoteControllerSerialNumber;
    private VideoAttributeEventCallback videoAttributeCallback;
    private LiveStreamVideoSource videoSource;

    static {
    }

    static void access$000(MRTCLiveStreamManager mRTCLiveStreamManager0, MRTCGimbalState mRTCGimbalState0) {
    }

    static void access$100(MRTCLiveStreamManager mRTCLiveStreamManager0, MRTCGPSInfo mRTCGPSInfo0) {
    }

    static LiveStatusCallback access$1000(MRTCLiveStreamManager mRTCLiveStreamManager0) {
    }

    static LiveVideoParamInfoCallback access$1100(MRTCLiveStreamManager mRTCLiveStreamManager0) {
        return mRTCLiveStreamManager0.liveVideoParamInfoCallback;
    }

    static void access$1200(MRTCLiveStreamManager mRTCLiveStreamManager0, DJILatLng dJILatLng0) {
    }

    static String access$1302(MRTCLiveStreamManager mRTCLiveStreamManager0, String s) {
    }

    static void access$200(MRTCLiveStreamManager mRTCLiveStreamManager0, MRTCGPSInfo mRTCGPSInfo0) {
    }

    static void access$300(MRTCLiveStreamManager mRTCLiveStreamManager0, MRTCFlightState mRTCFlightState0) {
    }

    static void access$400(MRTCLiveStreamManager mRTCLiveStreamManager0, MRTCFlightWindState mRTCFlightWindState0) {
    }

    static void access$500(MRTCLiveStreamManager mRTCLiveStreamManager0, MRTCGPSInfo mRTCGPSInfo0) {
    }

    static PlayEventCallback access$600(MRTCLiveStreamManager mRTCLiveStreamManager0) {
    }

    static RegisterEventCallback access$700(MRTCLiveStreamManager mRTCLiveStreamManager0) {
    }

    static PinPointCallback access$800(MRTCLiveStreamManager mRTCLiveStreamManager0) {
    }

    static VideoAttributeEventCallback access$900(MRTCLiveStreamManager mRTCLiveStreamManager0) {
        return mRTCLiveStreamManager0.videoAttributeCallback;
    }

    public DJIError addAgentChannel(MRTCChannelConfig mRTCChannelConfig0) {
    }

    public void changeResolutionMode(ResolutionMode fullFrameHardwareTranscoder$ResolutionMode0) {
        FullFrameHardwareTranscoder.getInstance().changeResolutionMode(fullFrameHardwareTranscoder$ResolutionMode0);
    }

    public DJIError connectMRTCAgent() {
    }

    void destroy() {
    }

    public DJIError destroyMRTCAgent() {
    }

    public DJIError disConnectMRTCAgent() {
    }

    private int getGimbalIndexSendId(int v) {
    }

    public int getKeyFrameInterval() {
    }

    public MRTCLiveStatus getMRTCLiveStatus() {
    }

    public MRTCLiveVideoStreamInfo getMRTCLiveVideoStreamInfo() {
    }

    public ResolutionMode getResolutionMode() {
    }

    public float getTranscodingDataRate() {
    }

    public int getVideoProfile() {
        return FullFrameHardwareTranscoder.getInstance().getVideoProfile();
    }

    private void initKeyListener() {
    }

    private void initListener() {
        this.mLocationListener = new DJILocationListener() {
            @Override  // com.dji.mapkit.lbs.listener.DJILocationListener
            public void onLocationChanged(DJILatLng dJILatLng0) {
            }

            @Override  // com.dji.mapkit.lbs.listener.DJILocationListener
            public void onLocationFailed(int v) {
            }

            @Override  // com.dji.mapkit.lbs.listener.DJILocationListener
            public void onProcessTypeChanged(int v) {
            }

            @Override  // com.dji.mapkit.lbs.listener.DJILocationListener
            public void onProviderDisabled(String s) {
            }

            @Override  // com.dji.mapkit.lbs.listener.DJILocationListener
            public void onProviderEnabled(String s) {
            }

            @Override  // com.dji.mapkit.lbs.listener.DJILocationListener
            public void onStatusChanged(String s, int v, Bundle bundle0) {
            }
        };
        this.mGpsStatusListener = new DJIGpsStatusListener() {
            {
                MRTCLiveStreamManager.this = mRTCLiveStreamManager0;
                super();
            }

            @Override  // com.dji.mapkit.lbs.listener.DJIGpsStatusListener
            public void onGpsFirstFix() {
            }

            @Override  // com.dji.mapkit.lbs.listener.DJIGpsStatusListener
            public void onGpsLocationStarted() {
            }

            @Override  // com.dji.mapkit.lbs.listener.DJIGpsStatusListener
            public void onGpsLocationStopped() {
            }

            @Override  // com.dji.mapkit.lbs.listener.DJIGpsStatusListener
            public void onGpsRealSatelliteCount(int v) {
                DJIExecutor.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Purpose.IO).submit(new Runnable(v) {
                    final int val$gpsSatelliteCount;

                    @Override
                    public void run() {
                        DJILog.logWriteD("METADATA_MSG_RC_POS", "gps Satellite Count = " + this.val$gpsSatelliteCount);
                    }
                });
            }
        };
        this.initPhoneLocationManager();
        this.initKeyListener();
    }

    public DJIError initMRTCAgent(MRTCAgentConfig mRTCAgentConfig0) {
        int v = MRTCController.initNativeMRTCAgent(mRTCAgentConfig0, new MRTCEventCallback() {
            @Override  // djimrtc.natives.receiver.MRTCEventCallback
            public void onCtrlStreamEvent(MRTCCtrlStreamEvent mRTCCtrlStreamEvent0) {
            }

            @Override  // djimrtc.natives.receiver.MRTCEventCallback
            public void onMRTCCtrlPtzEvent(MRTCCtrlPtzEvent mRTCCtrlPtzEvent0) {
            }

            @Override  // djimrtc.natives.receiver.MRTCEventCallback
            public void onMRTCLiveStatusEvent(MRTCLiveStatus mRTCLiveStatus0) {
            }

            @Override  // djimrtc.natives.receiver.MRTCEventCallback
            public void onMRTCLiveVideoParamInfoEvent(MRTCLiveVideoStreamInfo mRTCLiveVideoStreamInfo0) {
            }

            @Override  // djimrtc.natives.receiver.MRTCEventCallback
            public void onMRTCPinPointEvent(MRTCPinPointEvent mRTCPinPointEvent0) {
            }

            @Override  // djimrtc.natives.receiver.MRTCEventCallback
            public void onMRTCPlayEvent(MRTCPlayEvent mRTCPlayEvent0) {
            }

            @Override  // djimrtc.natives.receiver.MRTCEventCallback
            public void onMRTCRegisterEvent(MRTCRegisterEvent mRTCRegisterEvent0) {
            }

            @Override  // djimrtc.natives.receiver.MRTCEventCallback
            public void onMRTCVideoAttributeEvent(MRTCVideoAttributeEvent mRTCVideoAttributeEvent0) {
            }
        });
        return v == 0 ? null : DJIMRTCLiveStreamError.getDJIMRTCLiveStreamError(v);
    }

    private void initPhoneLocationManager() {
        DefaultProviderConfiguration defaultProviderConfiguration0 = new Builder().Uuuuuu(1000L).bTt();
        LocationConfiguration locationConfiguration0 = new com.dji.mapkit.lbs.configuration.LocationConfiguration.Builder().mj(true).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(defaultProviderConfiguration0).bTK();
        this.mPhoneLocationManager = new com.dji.mapkit.lbs.DJILocationManager.Builder(ContextUtil.getContext()).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(locationConfiguration0).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mLocationListener).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mGpsStatusListener).bTg();
        if(this.mPhoneLocationManager.bTd()) {
            this.isListeningPhoneGps = true;
            DJILog.d("METADATA_MSG_RC_POS", "init location provider success!", new Object[0]);
        }
    }

    public boolean isStreaming() {
    }

    static void lambda$new$0(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
    }

    public void onEvent3BackgroundThread(DataFlycGetPushRTKLocationData dataFlycGetPushRTKLocationData0) {
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataGimbalGetPushParams dataGimbalGetPushParams0) {
        if(!this.isRunning) {
            return;
        }
        int v = this.getGimbalIndexSendId(dataGimbalGetPushParams0.getSenderId());
        if(TextUtils.isEmpty(this.gimbalSerialNumber)) {
            CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, "SerialNumber", new DJIGetCallback() {
                @Override  // dji.sdksharedlib.listener.DJIGetCallback
                public void onFails(DJIError dJIError0) {
                }

                @Override  // dji.sdksharedlib.listener.DJIGetCallback
                public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
                    if(dJISDKCacheParamValue0 != null && ((dJISDKCacheParamValue0.getData() instanceof String))) {
                        MRTCLiveStreamManager.access$1302(MRTCLiveStreamManager.this, ((String)dJISDKCacheParamValue0.getData()));
                    }
                }
            });
        }
        if(TextUtils.isEmpty(this.gimbalSerialNumber)) {
            DJILog.e("MRTC_GIMBAL_STATE", "Gimbal serialNumber is NULL", new Object[0]);
            return;
        }
        djimrtc.natives.model.MRTCGimbalState.Builder mRTCGimbalState$Builder0 = new djimrtc.natives.model.MRTCGimbalState.Builder();
        mRTCGimbalState$Builder0.setMode(dataGimbalGetPushParams0.getMode().value()).setPosition(v).setPitch(dataGimbalGetPushParams0.getPitch()).setYaw(dataGimbalGetPushParams0.getYaw()).setRoll(dataGimbalGetPushParams0.getRoll()).setSerialNumber(this.gimbalSerialNumber).setUtcTime(new UtcTime(System.currentTimeMillis()));
        MRTCGimbalState mRTCGimbalState0 = mRTCGimbalState$Builder0.build();
        Handler handler0 = this.handler;
        if(handler0 != null) {
            Message message0 = handler0.obtainMessage();
            message0.obj = mRTCGimbalState0;
            message0.what = 0;
            this.handler.sendMessage(message0);
        }
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataOsdGetPushCommon dataOsdGetPushCommon0) {
        if(!this.isRunning) {
            return;
        }
        djimrtc.natives.model.MRTCFlightState.Builder mRTCFlightState$Builder0 = new djimrtc.natives.model.MRTCFlightState.Builder();
        mRTCFlightState$Builder0.setSpeedX(dataOsdGetPushCommon0.getXSpeed()).setSpeedY(dataOsdGetPushCommon0.getYSpeed()).setSpeedZ(dataOsdGetPushCommon0.getZSpeed()).setPitch(dataOsdGetPushCommon0.getPitch()).setYaw(dataOsdGetPushCommon0.getYaw()).setRoll(dataOsdGetPushCommon0.getRoll()).setRelativeHeight(dataOsdGetPushCommon0.getHeight()).setHeading(dataOsdGetPushCommon0.getYaw()).setUtcTime(new UtcTime(System.currentTimeMillis()));
        MRTCFlightState mRTCFlightState0 = mRTCFlightState$Builder0.build();
        Handler handler0 = this.handler;
        if(handler0 != null) {
            Message message0 = handler0.obtainMessage();
            message0.obj = mRTCFlightState0;
            message0.what = 3;
            this.handler.sendMessage(message0);
        }
        djimrtc.natives.model.MRTCFlightWindState.Builder mRTCFlightWindState$Builder0 = new djimrtc.natives.model.MRTCFlightWindState.Builder();
        mRTCFlightWindState$Builder0.setSpeed(((float)dataOsdGetPushCommon0.getWindSpeed())).setDirection(dataOsdGetPushCommon0.getWindDirection().value()).setUtcTime(new UtcTime(System.currentTimeMillis()));
        MRTCFlightWindState mRTCFlightWindState0 = mRTCFlightWindState$Builder0.build();
        Handler handler1 = this.handler;
        if(handler1 != null) {
            Message message1 = handler1.obtainMessage();
            message1.obj = mRTCFlightWindState0;
            message1.what = 4;
            this.handler.sendMessage(message1);
        }
    }

    public DJIError removeAgentChannel(MRTCChannelConfig mRTCChannelConfig0) {
    }

    private void removeKeyListener() {
    }

    private void resumeListeningPhoneGps() {
    }

    public DJIError sendLiveStreamData(byte[] arr_b, boolean z) {
    }

    private void sendNativeFlightGPSInfoData(MRTCGPSInfo mRTCGPSInfo0) {
    }

    private void sendNativeFlightStateData(MRTCFlightState mRTCFlightState0) {
    }

    private void sendNativeFlightWindStateData(MRTCFlightWindState mRTCFlightWindState0) {
        if(mRTCFlightWindState0 != null) {
            DJILog.d("MRTC_FLIGHT_WIND_STATE_DATA", "errorCode = " + MRTCController.sendNativeFlightWindStateData(mRTCFlightWindState0, 10) + ",flightWindState = " + mRTCFlightWindState0.toString(), new Object[0]);
        }
    }

    private void sendNativeGimbalStateData(MRTCGimbalState mRTCGimbalState0) {
    }

    private void sendNativeRCGPSInfoData(MRTCGPSInfo mRTCGPSInfo0) {
    }

    public DJIError setFlightCustomName(String s) {
        if(this.isStreaming()) {
            if(TextUtils.isEmpty(s)) {
                DJILog.logWriteE("MRTC_FLIGHT_INHERENTINFO", "setFlightCustomName customName is NULL", MRTCLiveStreamManager.MRTC_LOG_DIR);
                return null;
            }
            if(s.length() > 0x20) {
                DJILog.logWriteE("MRTC_FLIGHT_INHERENTINFO", "setFlightCustomName customName is illegal", MRTCLiveStreamManager.MRTC_LOG_DIR);
                return null;
            }
            String s1 = (String)CacheHelper.AG("SerialNumber");
            String s2 = (String)CacheHelper.AB("FirmwarePackageVersion");
            Model model0 = (Model)CacheHelper.AB("ModelName");
            if(!TextUtils.isEmpty(s1) && !TextUtils.isEmpty(s2) && model0 != null) {
                djimrtc.natives.model.MRTCInherentInfo.Builder mRTCInherentInfo$Builder0 = new djimrtc.natives.model.MRTCInherentInfo.Builder();
                mRTCInherentInfo$Builder0.setCustomName(s).setFirmwareVersion(s2).setManufacture("914403007954257495").setModelName(model0.getDisplayName()).setSerialNumber(s1);
                int v = MRTCController.setNativeFlightInherentInfo(mRTCInherentInfo$Builder0.build(), 10);
                DJILog.logWriteD("MRTC_FLIGHT_INHERENTINFO", "errorCode = " + v + ",flight inherent info = " + mRTCInherentInfo$Builder0.build().toString(), MRTCLiveStreamManager.MRTC_LOG_DIR);
                return v == 0 ? null : DJIMRTCLiveStreamError.getDJIMRTCLiveStreamError(v);
            }
            DJILog.logWriteE("MRTC_FLIGHT_INHERENTINFO", "flight serialNumber or firmwareVersion or model is NULL", MRTCLiveStreamManager.MRTC_LOG_DIR);
        }
        return null;
    }

    public DJIError setFlightOrderId(String s) {
    }

    public void setKeyFrameInterval(int v) {
    }

    public void setLiveStatusCallback(LiveStatusCallback mRTCLiveStreamManager$LiveStatusCallback0) {
        this.liveStatusCallback = mRTCLiveStreamManager$LiveStatusCallback0;
    }

    public void setLiveVideoParamInfoCallback(LiveVideoParamInfoCallback mRTCLiveStreamManager$LiveVideoParamInfoCallback0) {
    }

    private void setNativeFlightHomePointInfoData(MRTCGPSInfo mRTCGPSInfo0) {
    }

    public DJIError setPayloadCustomName(String s, int v) {
    }

    public void setPinPointCallback(PinPointCallback mRTCLiveStreamManager$PinPointCallback0) {
        this.pinPointCallback = mRTCLiveStreamManager$PinPointCallback0;
    }

    public void setPlayEventCallback(PlayEventCallback mRTCLiveStreamManager$PlayEventCallback0) {
    }

    public DJIError setRealTimeTargetPointInfo(MRTCRealTimeTargetPointInfos mRTCRealTimeTargetPointInfos0) {
    }

    public void setRegisterEventCallback(RegisterEventCallback mRTCLiveStreamManager$RegisterEventCallback0) {
    }

    public DJIError setRemoteControllerCustomName(String s, RCMode rCMode0) {
        if(this.isStreaming()) {
            if(TextUtils.isEmpty(s)) {
                DJILog.logWriteE("MRTC_RC_INHERENTINFO", "setRemoteControllerCustomName customName is NULL,RcMode = " + rCMode0, "MrtcLiveStreamLog");
                return null;
            }
            if(s.length() > 0x20) {
                DJILog.logWriteE("MRTC_RC_INHERENTINFO", "setRemoteControllerCustomName customName is illegal,RcMode = " + rCMode0, "MrtcLiveStreamLog");
                return null;
            }
            int v = rCMode0 == null || dji.sdk.sdkmanager.MRTCLiveStreamManager.6.$SwitchMap$dji$common$remotecontroller$RCMode[rCMode0.ordinal()] != 1 ? 0 : 1;
            String s1 = (String)CacheHelper.AT("SerialNumber");
            String s2 = (String)CacheHelper.AT("FirmwareVersion");
            String s3 = (String)CacheHelper.AT("DisplayName");
            if(!TextUtils.isEmpty(s1) && !TextUtils.isEmpty(s2) && !TextUtils.isEmpty(s3)) {
                djimrtc.natives.model.MRTCInherentInfo.Builder mRTCInherentInfo$Builder0 = new djimrtc.natives.model.MRTCInherentInfo.Builder();
                mRTCInherentInfo$Builder0.setCustomName(s).setFirmwareVersion(s2).setManufacture("914403007954257495").setModelName(s3).setSerialNumber(s1);
                int v1 = MRTCController.setNativeRCInherentInfo(mRTCInherentInfo$Builder0.build(), v, 10);
                DJILog.logWriteD("MRTC_RC_INHERENTINFO", "errorCode = " + v1 + ",rc inherent info = " + mRTCInherentInfo$Builder0.build().toString() + ",role = " + v, "MrtcLiveStreamLog");
                return v1 == 0 ? null : DJIMRTCLiveStreamError.getDJIMRTCLiveStreamError(v1);
            }
            DJILog.logWriteE("MRTC_RC_INHERENTINFO", "RemoteController serialNumber or firmwareVersion or modelName is NULL", "MrtcLiveStreamLog");
        }
        return null;
    }

    public void setTranscodingDataRate(float f) {
        float f1 = ((float)Math.round(f * 100.0f)) / 100.0f < 0.3f ? 0.3f : ((float)Math.round(f * 100.0f)) / 100.0f;
        if((f1 > 6.0f)) {
            f1 = 6.0f;
        }
        FullFrameHardwareTranscoder.getInstance().setBitRate(((int)(f1 * ((float)RecorderManager.eLA))));
    }

    public void setVideoCallback(VideoAttributeEventCallback mRTCLiveStreamManager$VideoAttributeEventCallback0) {
    }

    public void setVideoProfile(int v) {
    }

    public void setVideoResolution(int v, int v1) {
    }

    private void suspendListeningPhoneGps() {
    }

    private void updateRCLocation(DJILatLng dJILatLng0) {
    }

    class dji.sdk.sdkmanager.MRTCLiveStreamManager.1 implements Handler.Callback {
        dji.sdk.sdkmanager.MRTCLiveStreamManager.1() {
            MRTCLiveStreamManager.this = mRTCLiveStreamManager0;
            super();
        }

        @Override  // android.os.Handler$Callback
        public boolean handleMessage(Message message0) {
            switch(message0.what) {
                case 0: {
                    MRTCLiveStreamManager.access$000(MRTCLiveStreamManager.this, ((MRTCGimbalState)message0.obj));
                    return false;
                }
                case 1: {
                    MRTCLiveStreamManager.access$100(MRTCLiveStreamManager.this, ((MRTCGPSInfo)message0.obj));
                    return false;
                }
                case 2: {
                    MRTCLiveStreamManager.access$200(MRTCLiveStreamManager.this, ((MRTCGPSInfo)message0.obj));
                    return false;
                }
                case 3: {
                    MRTCLiveStreamManager.access$300(MRTCLiveStreamManager.this, ((MRTCFlightState)message0.obj));
                    return false;
                }
                case 4: {
                    MRTCLiveStreamManager.access$400(MRTCLiveStreamManager.this, ((MRTCFlightWindState)message0.obj));
                    return false;
                }
                case 5: {
                    MRTCLiveStreamManager.access$500(MRTCLiveStreamManager.this, ((MRTCGPSInfo)message0.obj));
                    return false;
                }
                default: {
                    return false;
                }
            }
        }
    }


    class dji.sdk.sdkmanager.MRTCLiveStreamManager.6 {
        static final int[] $SwitchMap$dji$common$remotecontroller$RCMode;

        static {
        }
    }

}


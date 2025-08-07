package dji.internal.rtk.rtcm.QX;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import dji.common.error.DJIError;
import dji.common.error.DJIRTKNetworkServiceError;
import dji.common.flightcontroller.rtk.CoordinateSystem;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.internal.callback.CallbackThreadMgr;
import dji.internal.flighthub.ServiceException;
import dji.internal.logics.CommonUtil;
import dji.internal.rtk.NetworkRTKParam;
import dji.internal.rtk.networkservice.MGResponse;
import dji.internal.rtk.networkservice.cache.model.RtkDssInfo;
import dji.internal.rtk.rtcm.GGALocation;
import dji.internal.rtk.rtcm.RemoteServiceState;
import dji.internal.rtk.rtcm.iRtcm.IRtcmControl.DRtcmListener;
import dji.internal.rtk.rtcm.iRtcm.IRtcmControl;
import dji.internal.rtk.rtkutil.EncryptionUtil;
import dji.log.DJILog;
import dji.midware.MidWare;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.model.P3.DataRTKGetPushStateInfo;
import dji.midware.data.model.P3.DataRTKSetCoordinate;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.util.DjiSharedPreferencesManager;
import dji.midware.util.NetworkUtils;
import dji.sdk.djinetworkrtkhelper.DJIRTKOptions;
import dji.sdksharedlib.extension.CacheHelper;
import dji.sdksharedlib.listener.DJIGetCallback;
import dji.sdksharedlib.store.DJISDKCacheParamValue;
import java.util.Map;

public class QXRcPM420 implements IRtcmControl {
    private static String DEVICE_TYPE;
    private static final String TAG;
    private Handler handler;
    private boolean jKA;
    private DeviceType jKB;
    private final int jKC;
    private final int jKD;
    private static final int jKE;
    private static final int jKF;
    private DRtcmListener jKp;
    public static final String jKt;
    private static final String jKu;
    private static final String jKv;
    public static final long jKw;
    private RemoteServiceState jKx;
    private CoordinateSystem jKy;
    private CompletionCallback jKz;
    private int receiverId;

    static {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.internal.rtk.rtcm.QX.QXRcPM420.3 implements DJIGetCallback {
            final QXRcPM420 jKG;
            final CompletionCallbackWith val$callback;

            dji.internal.rtk.rtcm.QX.QXRcPM420.3(QXRcPM420 qXRcPM4200, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
                DJILog.logWriteD("QXRcPM420", "网络RTK请求成功", "QXRcPM420");
                NetworkRTKParam networkRTKParam0 = (NetworkRTKParam)dJISDKCacheParamValue0.getData();
                if(!NetworkUtils.isOnline() && !CacheHelper.toBool(CacheHelper.AH("isSupportRcQx"))) {
                    DJILog.logWriteD("QXRcPM420", "startQxService: No network, and is not 420 or 430", "QXRcPM420");
                    CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.val$callback, DJIError.NO_NETWORK);
                    return;
                }
                if(!TextUtils.isEmpty(networkRTKParam0.getEncSn())) {
                    DJILog.logWriteD("QXRcPM420", "Get EncSn", "QXRcPM420");
                    QXRcPM420.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jKG, networkRTKParam0, this.val$callback);
                    return;
                }
                DJILog.logWriteD("QXRcPM420", "Not get EncSn", "QXRcPM420");
                CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.val$callback, DJIError.COMMON_EXECUTION_FAILED);
            }
        }

    }

    @Override  // dji.internal.rtk.rtcm.iRtcm.IRtcmControl
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    static Handler Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(QXRcPM420 qXRcPM4200) {
    }

    @Override  // dji.internal.rtk.rtcm.iRtcm.IRtcmControl
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DRtcmListener iRtcmControl$DRtcmListener0) throws Exception {
    }

    private static RtkDssInfo Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MGResponse mGResponse0) throws Exception {
        if(mGResponse0.getStatus() == 200) {
            DJILog.logWriteD("QXRcPM420", "fetchDSSInfo: STATUS_OK", "QXRcPM420");
            return (RtkDssInfo)mGResponse0.getData();
        }
        throw new ServiceException(mGResponse0.getStatus(), DJIRTKNetworkServiceError.getError(mGResponse0.getStatus()));
    }

    static DRtcmListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(QXRcPM420 qXRcPM4200) {
    }

    private DJIRTKOptions Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RtkDssInfo rtkDssInfo0, String s, boolean z) {
    }

    private String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NetworkRTKParam networkRTKParam0) {
        return CommonUtil.isPM420Platform() ? networkRTKParam0.getEncSn() : this.dfP();
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NetworkRTKParam networkRTKParam0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NetworkRTKParam networkRTKParam0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0, RtkDssInfo rtkDssInfo0) throws Exception {
        DJIRTKOptions dJIRTKOptions0 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(rtkDssInfo0, this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(networkRTKParam0), true);
        if(dJIRTKOptions0 != null) {
            CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallbackWith0, dJIRTKOptions0);
            return;
        }
        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallbackWith0, DJIRTKNetworkServiceError.INVALID_REQUEST);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NetworkRTKParam networkRTKParam0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0, Throwable throwable0) throws Exception {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(QXRcPM420 qXRcPM4200, NetworkRTKParam networkRTKParam0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(QXRcPM420 qXRcPM4200, DJIRTKOptions dJIRTKOptions0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(QXRcPM420 qXRcPM4200, String s) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRTKOptions dJIRTKOptions0) {

        class dji.internal.rtk.rtcm.QX.QXRcPM420.4 implements DJIDataCallBack {
            final QXRcPM420 jKG;
            final DJIRTKOptions jKI;

            dji.internal.rtk.rtcm.QX.QXRcPM420.4(QXRcPM420 qXRcPM4200, DJIRTKOptions dJIRTKOptions0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                QXRcPM420.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jKG, "nrtk init success deviceId: " + this.jKI.getDeviceId());
            }
        }

    }

    @Override  // dji.internal.rtk.rtcm.iRtcm.IRtcmControl
    public String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GGALocation gGALocation0) {
    }

    @Override  // dji.internal.rtk.rtcm.iRtcm.IRtcmControl
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CoordinateSystem coordinateSystem0, CompletionCallback commonCallbacks$CompletionCallback0) {
        this.jKy = coordinateSystem0;
        this.jKz = commonCallbacks$CompletionCallback0;
        if(coordinateSystem0 != CoordinateSystem.UNKNOWN) {
            int v = 0;
            DJILog.d("QXRcPM420", "set coordinate system", new Object[0]);
            this.jKA = true;
            DataRTKSetCoordinate dataRTKSetCoordinate0 = new DataRTKSetCoordinate();
            if(coordinateSystem0 == CoordinateSystem.WGS84) {
                v = 1;
            }
            dataRTKSetCoordinate0.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jKB, this.receiverId).OZ(v).start(new DJIDataCallBack(commonCallbacks$CompletionCallback0) {
                final QXRcPM420 jKG;
                final CompletionCallback val$callback;

                @Override  // dji.midware.interfaces.DJIDataCallBack
                public void onFailure(Ccode ccode0) {
                }

                @Override  // dji.midware.interfaces.DJIDataCallBack
                public void onSuccess(Object object0) {
                }
            });
        }
    }

    @Override  // dji.internal.rtk.rtcm.iRtcm.IRtcmControl
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DRtcmListener iRtcmControl$DRtcmListener0) {
    }

    @Override  // dji.internal.rtk.rtcm.iRtcm.IRtcmControl
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DRtcmListener iRtcmControl$DRtcmListener0, GGALocation gGALocation0, Map map0) throws Exception {
        this.wB(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(gGALocation0));
    }

    @Override  // dji.internal.rtk.rtcm.iRtcm.IRtcmControl
    public void cK(Context context0) {
    }

    @Override  // dji.internal.rtk.rtcm.iRtcm.IRtcmControl
    public void close(boolean z) {

        class dji.internal.rtk.rtcm.QX.QXRcPM420.5 implements DJIDataCallBack {
            final QXRcPM420 jKG;

            dji.internal.rtk.rtcm.QX.QXRcPM420.5(QXRcPM420 qXRcPM4200) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    private void dfO() {

        class dji.internal.rtk.rtcm.QX.QXRcPM420.1 implements CompletionCallbackWith {
            final QXRcPM420 jKG;

            dji.internal.rtk.rtcm.QX.QXRcPM420.1(QXRcPM420 qXRcPM4200) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRTKOptions dJIRTKOptions0) {
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWith
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWith
            public void onSuccess(Object object0) {
            }
        }

    }

    private String dfP() {
    }

    public static RtkDssInfo lambda$6rfS96_CkTWIy4-25E-KjUzvXxI(MGResponse mGResponse0) {
    }

    public static void lambda$dFeX0zH4o6_qevUfyrEFbrq8jY0(QXRcPM420 qXRcPM4200, NetworkRTKParam networkRTKParam0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0, RtkDssInfo rtkDssInfo0) {
        qXRcPM4200.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(networkRTKParam0, commonCallbacks$CompletionCallbackWith0, rtkDssInfo0);
    }

    public static void lambda$qako23wSAWoRz0BsHrmVUKf4-Pg(QXRcPM420 qXRcPM4200, NetworkRTKParam networkRTKParam0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0, Throwable throwable0) {
    }

    public void onEvent3BackgroundThread(DataRTKGetPushStateInfo dataRTKGetPushStateInfo0) {
    }

    @Override  // dji.internal.rtk.rtcm.iRtcm.IRtcmControl
    public void wB(String s) {
    }

    private RtkDssInfo wC(String s) {
        Context context0 = (Context)MidWare.bOJ.get();
        long v = DjiSharedPreferencesManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, "pref_key_qxrtcm1860_previous_timestamp" + s, 0L);
        DJILog.logWriteD("QXRcPM420", "Determine whether local dss and dsk are available: " + (System.currentTimeMillis() - v >= 2592000000L ? "Unavailable" : "Available"), "QXRcPM420");
        RtkDssInfo rtkDssInfo0 = null;
        if(System.currentTimeMillis() - v < 2592000000L) {
            DJILog.logWriteD("QXRcPM420", "Local dss and dsk remaining valid duration: " + (2592000000L - System.currentTimeMillis() + v) / 60000L + "m", "QXRcPM420");
            String s1 = DjiSharedPreferencesManager.Wwwwwww(context0, "pref_key_qxrtcm1860_dsk" + s, null);
            String s2 = DjiSharedPreferencesManager.Wwwwwww(context0, "pref_key_qxrtcm1860_dss" + s, null);
            if(s1 != null && s2 != null) {
                s1 = EncryptionUtil.wL(s1);
                s2 = EncryptionUtil.wL(s2);
            }
            DJILog.logWriteD("QXRcPM420", "Locale: dsk[" + s1 + "] dss[" + s2 + "]", "QXRcPM420");
            rtkDssInfo0 = new RtkDssInfo();
            rtkDssInfo0.setDsk(s1);
            rtkDssInfo0.setDss(s2);
        }
        return rtkDssInfo0;
    }

    private String wD(String s) {
        return s == null || s.getBytes().length != 14 ? s : s + "\u0000\u0000";
    }

    private void wE(String s) {
    }

    class dji.internal.rtk.rtcm.QX.QXRcPM420.2 extends Handler {
        final QXRcPM420 jKG;

        dji.internal.rtk.rtcm.QX.QXRcPM420.2(QXRcPM420 qXRcPM4200, Looper looper0) {
        }

        @Override  // android.os.Handler
        public void handleMessage(Message message0) {

            class dji.internal.rtk.rtcm.QX.QXRcPM420.2.1 implements CompletionCallbackWith {
                final dji.internal.rtk.rtcm.QX.QXRcPM420.2 jKH;

                dji.internal.rtk.rtcm.QX.QXRcPM420.2.1() {
                    dji.internal.rtk.rtcm.QX.QXRcPM420.2.this = qXRcPM420$20;
                    super();
                }

                public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRTKOptions dJIRTKOptions0) {
                }

                @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWith
                public void onFailure(DJIError dJIError0) {
                    QXRcPM420.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dji.internal.rtk.rtcm.QX.QXRcPM420.2.this.jKG).sendEmptyMessageDelayed(0, 1000L);
                }

                @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWith
                public void onSuccess(Object object0) {
                }
            }

        }
    }


    class dji.internal.rtk.rtcm.QX.QXRcPM420.7 {
        static final int[] jKJ;

        static {
        }
    }

}


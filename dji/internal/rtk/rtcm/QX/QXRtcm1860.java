package dji.internal.rtk.rtcm.QX;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import dji.common.error.DJIError;
import dji.common.error.DJIRTKNetworkServiceError;
import dji.common.flightcontroller.rtk.CoordinateSystem;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.internal.flighthub.ServiceException;
import dji.internal.rtk.networkservice.MGResponse;
import dji.internal.rtk.networkservice.cache.model.RtkDssInfo;
import dji.internal.rtk.rtcm.GGALocation;
import dji.internal.rtk.rtcm.RemoteServiceState;
import dji.internal.rtk.rtcm.iRtcm.IRtcmControl.DRtcmListener;
import dji.internal.rtk.rtcm.iRtcm.IRtcmControl;
import dji.log.DJILog;
import dji.sdk.djinetworkrtkhelper.DJINetworkRTK;
import dji.sdk.djinetworkrtkhelper.DJINetworkRTKListener;
import dji.sdk.djinetworkrtkhelper.DJIRTKOptions;
import dji.sdk.djinetworkrtkhelper.DJIRtcmSnippet;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIGetCallback;
import dji.sdksharedlib.store.DJISDKCacheParamValue;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import java.util.Map;

public class QXRtcm1860 implements IRtcmControl {
    private static final String TAG;
    private Handler handler;
    private boolean jKA;
    private static final int jKE;
    private static final int jKF;
    private Disposable jKK;
    private boolean jKL;
    protected static final String jKM;
    protected static final String jKN;
    DJISDKCacheKey jKO;
    private RemoteServiceState jKP;
    private CoordinateSystem jKQ;
    private DJINetworkRTKListener jKR;
    private DRtcmListener jKp;
    private CoordinateSystem jKy;
    private CompletionCallback jKz;

    static DJINetworkRTKListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(QXRtcm1860 qXRtcm18600) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.internal.rtk.rtcm.QX.QXRtcm1860.3 implements DJIGetCallback {
            final QXRtcm1860 jKS;
            final CompletionCallbackWith val$callback;

            dji.internal.rtk.rtcm.QX.QXRtcm1860.3(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
                QXRtcm1860.this = qXRtcm18600;
                this.val$callback = commonCallbacks$CompletionCallbackWith0;
                super();
            }

            private static RtkDssInfo Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MGResponse mGResponse0) throws Exception {
                if(mGResponse0.getStatus() == 200) {
                    return (RtkDssInfo)mGResponse0.getData();
                }
                throw new ServiceException(mGResponse0.getStatus(), DJIRTKNetworkServiceError.getError(mGResponse0.getStatus()));
            }

            private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0, Throwable throwable0) throws Exception {
            }

            private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0, RtkDssInfo rtkDssInfo0) throws Exception {
            }

            public static void lambda$hBmDiQyhE_e-S0oh2DxZU7cSlh4(dji.internal.rtk.rtcm.QX.QXRtcm1860.3 qXRtcm1860$30, String s, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0, RtkDssInfo rtkDssInfo0) {
            }

            public static void lambda$vL5iMgxu76NviN7DWEk6BU_3xyo(dji.internal.rtk.rtcm.QX.QXRtcm1860.3 qXRtcm1860$30, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0, Throwable throwable0) {
            }

            public static RtkDssInfo lambda$yJrWS9ILTUIYav7yzTIeLTvwFsQ(MGResponse mGResponse0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        }

    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(QXRtcm1860 qXRtcm18600) {
        return qXRtcm18600.dfP();
    }

    @Override  // dji.internal.rtk.rtcm.iRtcm.IRtcmControl
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    static Handler Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(QXRtcm1860 qXRtcm18600) {
    }

    @Override  // dji.internal.rtk.rtcm.iRtcm.IRtcmControl
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DRtcmListener iRtcmControl$DRtcmListener0) throws Exception {
    }

    static RemoteServiceState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(QXRtcm1860 qXRtcm18600, QxStatus qxStatus0) {
    }

    private RemoteServiceState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(QxStatus qxStatus0) {
    }

    static DRtcmListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(QXRtcm1860 qXRtcm18600) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteServiceState remoteServiceState0, int v) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(QXRtcm1860 qXRtcm18600, boolean z) {
    }

    @Override  // dji.internal.rtk.rtcm.iRtcm.IRtcmControl
    public String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GGALocation gGALocation0) {
    }

    @Override  // dji.internal.rtk.rtcm.iRtcm.IRtcmControl
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CoordinateSystem coordinateSystem0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.internal.rtk.rtcm.iRtcm.IRtcmControl
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DRtcmListener iRtcmControl$DRtcmListener0) {
    }

    @Override  // dji.internal.rtk.rtcm.iRtcm.IRtcmControl
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DRtcmListener iRtcmControl$DRtcmListener0, GGALocation gGALocation0, Map map0) throws Exception {
        DJILog.d("QXRtcm1860", "requestRtcmUpdate", new Object[0]);
        this.handler.postDelayed(new Runnable(gGALocation0) {
            final QXRtcm1860 jKS;
            final GGALocation jKU;

            @Override
            public void run() {
            }
        }, 1000L);
    }

    @Override  // dji.internal.rtk.rtcm.iRtcm.IRtcmControl
    public void cK(Context context0) {
    }

    @Override  // dji.internal.rtk.rtcm.iRtcm.IRtcmControl
    public void close(boolean z) {
        if(this.handler.hasMessages(0)) {
            this.handler.removeMessages(0);
        }
        if(this.handler.hasMessages(1)) {
            this.handler.removeMessages(1);
        }
        DJILog.d("QXRtcm1860", "stop QX 1860", new Object[0]);
        if((z) || this.jKP == RemoteServiceState.BROKEN || (this.jKL)) {
            DJINetworkRTK.getInstance().stop();
            this.jKL = false;
        }
        Disposable disposable0 = this.jKK;
        if(disposable0 != null) {
            disposable0.dispose();
            this.jKK = null;
        }
    }

    private void dfO() {

        class dji.internal.rtk.rtcm.QX.QXRtcm1860.1 implements CompletionCallbackWith {
            final QXRtcm1860 jKS;

            dji.internal.rtk.rtcm.QX.QXRtcm1860.1(QXRtcm1860 qXRtcm18600) {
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

    @Override  // dji.internal.rtk.rtcm.iRtcm.IRtcmControl
    public void wB(String s) {
    }

    class dji.internal.rtk.rtcm.QX.QXRtcm1860.2 extends Handler {
        final QXRtcm1860 jKS;

        dji.internal.rtk.rtcm.QX.QXRtcm1860.2(QXRtcm1860 qXRtcm18600, Looper looper0) {
        }

        @Override  // android.os.Handler
        public void handleMessage(Message message0) {

            class dji.internal.rtk.rtcm.QX.QXRtcm1860.2.1 implements CompletionCallbackWith {
                final dji.internal.rtk.rtcm.QX.QXRtcm1860.2 jKT;

                dji.internal.rtk.rtcm.QX.QXRtcm1860.2.1(dji.internal.rtk.rtcm.QX.QXRtcm1860.2 qXRtcm1860$20) {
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
    }


    class dji.internal.rtk.rtcm.QX.QXRtcm1860.6 {
        static final int[] jKJ;

        static {
        }
    }


    class dji.internal.rtk.rtcm.QX.QXRtcm1860.5 implements DJINetworkRTKListener {
        final QXRtcm1860 jKS;

        dji.internal.rtk.rtcm.QX.QXRtcm1860.5(QXRtcm1860 qXRtcm18600) {
        }

        @Override  // dji.sdk.djinetworkrtkhelper.DJINetworkRTKListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRtcmSnippet dJIRtcmSnippet0) {
        }

        @Override  // dji.sdk.djinetworkrtkhelper.DJINetworkRTKListener
        public void onStatusChanged(int v, String s) {
        }
    }

}


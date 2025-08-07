package dji.logic.wifi;

import android.os.Handler.Callback;
import android.os.Handler;
import android.os.Message;
import dji.log.DJILogHelper;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.config.P3.ProductType;
import dji.midware.data.manager.P3.DataCameraEvent;
import dji.midware.data.manager.P3.DataEvent;
import dji.midware.interfaces.DJIDataCallBack;

public class DJIWifiHelper {
    static final class SingletonHolder {
        private static final DJIWifiHelper jTQ;

        static {
        }

        static DJIWifiHelper diX() {
        }
    }

    private static final String TAG;
    private ProductType eCj;
    private static final boolean jTK;
    private static final int jTL;
    private static final int jTM;
    private static final long jTN;
    private volatile boolean jTO;
    private final Handler mHandler;

    static {
    }

    private DJIWifiHelper() {
    }

    DJIWifiHelper(dji.logic.wifi.DJIWifiHelper.1 dJIWifiHelper$10) {
    }

    static Handler Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIWifiHelper dJIWifiHelper0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIWifiHelper dJIWifiHelper0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIWifiHelper dJIWifiHelper0) {
    }

    static String access$300() {
    }

    public void destroy() {
    }

    private void diV() {

        class dji.logic.wifi.DJIWifiHelper.2 implements DJIDataCallBack {
            final DJIWifiHelper jTP;

            dji.logic.wifi.DJIWifiHelper.2(DJIWifiHelper dJIWifiHelper0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                DJILogHelper.getInstance().LOGD(DJIWifiHelper.access$300(), "request wifi snr push success", false, true);
            }
        }

    }

    private void diW() {

        class dji.logic.wifi.DJIWifiHelper.3 implements DJIDataCallBack {
            final DJIWifiHelper jTP;

            dji.logic.wifi.DJIWifiHelper.3(DJIWifiHelper dJIWifiHelper0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                if(Ccode.TIMEOUT == ccode0 && !DJIWifiHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jTP).hasMessages(0x1000)) {
                    DJIWifiHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jTP).sendEmptyMessageDelayed(0x1000, 100L);
                }
                DJILogHelper.getInstance().LOGD(DJIWifiHelper.access$300(), "request wifi-g snr push fail-" + ccode0, false, true);
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public static DJIWifiHelper getInstance() {
    }

    public void init() {
    }

    public void onEvent3BackgroundThread(ProductType productType0) {
    }

    public void onEvent3BackgroundThread(DataCameraEvent dataCameraEvent0) {
    }

    public void onEvent3BackgroundThread(DataEvent dataEvent0) {
    }

    public void qp(boolean z) {
    }

    class dji.logic.wifi.DJIWifiHelper.1 implements Handler.Callback {
        final DJIWifiHelper jTP;

        dji.logic.wifi.DJIWifiHelper.1(DJIWifiHelper dJIWifiHelper0) {
        }

        @Override  // android.os.Handler$Callback
        public boolean handleMessage(Message message0) {
            switch(message0.what) {
                case 0x1000: {
                    DJIWifiHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jTP);
                    return false;
                }
                case 0x1001: {
                    DJIWifiHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jTP);
                    return false;
                }
                default: {
                    return false;
                }
            }
        }
    }

}


package dji.midware.component.radar;

import androidx.core.util.Consumer;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.manager.P3.DataCameraEvent;
import dji.midware.data.model.P3.DataCommonPushAllDeviceInfo;
import dji.midware.data.model.P3.DataCommonQueryDeviceInfo;
import dji.midware.interfaces.DJIDataCallBack;

public class DJIRadarDetectHelper {
    static class SingletonHolder {
        private static final DJIRadarDetectHelper kcC;

        static {
        }

        static DJIRadarDetectHelper doA() {
        }
    }

    private static final String TAG;
    private static final String kcw;
    private boolean kcx;
    private String kcy;

    static {
    }

    private DJIRadarDetectHelper() {
    }

    DJIRadarDetectHelper(dji.midware.component.radar.DJIRadarDetectHelper.1 dJIRadarDetectHelper$10) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Consumer consumer0) {

        class dji.midware.component.radar.DJIRadarDetectHelper.2 implements DJIDataCallBack {
            final Consumer kcB;
            final DJIRadarDetectHelper kcz;

            dji.midware.component.radar.DJIRadarDetectHelper.2(DJIRadarDetectHelper dJIRadarDetectHelper0, Consumer consumer0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRadarDetectHelper dJIRadarDetectHelper0, boolean z) {
    }

    static String access$300() {
        return DJIRadarDetectHelper.TAG;
    }

    public void destroy() {
    }

    public boolean doy() {
    }

    protected void doz() {

        class dji.midware.component.radar.DJIRadarDetectHelper.1 implements Consumer {
            final DJIRadarDetectHelper kcz;

            dji.midware.component.radar.DJIRadarDetectHelper.1(DJIRadarDetectHelper dJIRadarDetectHelper0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0) {
                if(boolean0.booleanValue()) {
                    new DataCommonQueryDeviceInfo().Lu(15).Lv(0).start(new DJIDataCallBack() {
                        final dji.midware.component.radar.DJIRadarDetectHelper.1 kcA;

                        @Override  // dji.midware.interfaces.DJIDataCallBack
                        public void onFailure(Ccode ccode0) {
                        }

                        @Override  // dji.midware.interfaces.DJIDataCallBack
                        public void onSuccess(Object object0) {
                        }
                    });
                }
            }

            @Override  // androidx.core.util.Consumer
            public void accept(Object object0) {
            }
        }

    }

    public static final DJIRadarDetectHelper getInstance() {
    }

    public void init() {
    }

    public void onEvent3BackgroundThread(DataCameraEvent dataCameraEvent0) {
    }

    public void onEvent3BackgroundThread(DataCommonPushAllDeviceInfo dataCommonPushAllDeviceInfo0) {
    }

    private void qI(boolean z) {
    }

    public void xF(String s) {
    }
}


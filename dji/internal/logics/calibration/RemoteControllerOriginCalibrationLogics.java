package dji.internal.logics.calibration;

import android.os.Handler;
import android.os.Message;
import dji.common.remotecontroller.CalibrationState;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataRcSetCalibration.MODE;
import dji.midware.interfaces.DJIDataCallBack;

public class RemoteControllerOriginCalibrationLogics extends DJIRemoteControllerCalibrationLogics {
    final class Controller extends DJIRemoteControllerCalibrationController {
        final RemoteControllerOriginCalibrationLogics jzW;

        private Controller(RemoteControllerOriginCalibrationLogics remoteControllerOriginCalibrationLogics0) {
        }

        Controller(dji.internal.logics.calibration.RemoteControllerOriginCalibrationLogics.1 remoteControllerOriginCalibrationLogics$10) {
        }

        static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Controller remoteControllerOriginCalibrationLogics$Controller0) {
        }

        private void daU() {
        }

        @Override  // dji.internal.logics.calibration.DJIRemoteControllerCalibrationController
        protected boolean hasStart() {
            return this.isStart;
        }

        @Override  // dji.internal.logics.calibration.DJIRemoteControllerCalibrationController
        protected void init() {

            class dji.internal.logics.calibration.RemoteControllerOriginCalibrationLogics.Controller.1 implements DJIDataCallBack {
                final Controller jzX;

                dji.internal.logics.calibration.RemoteControllerOriginCalibrationLogics.Controller.1(Controller remoteControllerOriginCalibrationLogics$Controller0) {
                }

                @Override  // dji.midware.interfaces.DJIDataCallBack
                public void onFailure(Ccode ccode0) {
                }

                @Override  // dji.midware.interfaces.DJIDataCallBack
                public void onSuccess(Object object0) {
                }
            }

        }

        @Override  // dji.internal.logics.calibration.DJIRemoteControllerCalibrationController
        protected MODE pS(boolean z) {
        }

        @Override  // dji.internal.logics.calibration.DJIRemoteControllerCalibrationController
        protected void pT(boolean z) {
        }
    }

    static class LazyHolder {
        private static RemoteControllerOriginCalibrationLogics jzY;

        static {
        }

        static RemoteControllerOriginCalibrationLogics dbe() {
            return LazyHolder.jzY;
        }
    }

    public interface OriginCalibrationCallback extends CalibrationCallback {
        void aKt();
    }

    private static final long jzH;
    private static final int jzQ;
    private static final int jzV;

    private RemoteControllerOriginCalibrationLogics() {
    }

    RemoteControllerOriginCalibrationLogics(dji.internal.logics.calibration.RemoteControllerOriginCalibrationLogics.1 remoteControllerOriginCalibrationLogics$10) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Message message0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteControllerOriginCalibrationLogics remoteControllerOriginCalibrationLogics0) {
    }

    @Override  // dji.internal.logics.calibration.DJIRemoteControllerCalibrationLogics
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CalibrationCallback calibrationCallback0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteControllerOriginCalibrationLogics remoteControllerOriginCalibrationLogics0) {
        return remoteControllerOriginCalibrationLogics0.dbc();
    }

    @Override  // dji.internal.logics.calibration.DJIRemoteControllerCalibrationLogics
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CalibrationCallback calibrationCallback0) {
    }

    @Override  // dji.internal.logics.calibration.DJIRemoteControllerCalibrationLogics
    public void aEP() {
    }

    @Override  // dji.internal.logics.calibration.DJIRemoteControllerCalibrationLogics
    protected DJIRemoteControllerCalibrationController daS() {
    }

    public CalibrationState dba() {
    }

    protected Controller dbb() {
        if(this.jzE == null) {
            this.jzE = new Controller(this, null);
        }
        return (Controller)this.jzE;
    }

    private boolean dbc() {
    }

    private boolean dbd() {
    }

    @Override  // dji.internal.logics.calibration.DJIRemoteControllerCalibrationLogics
    public void destroy() {
    }

    public static RemoteControllerOriginCalibrationLogics getInstance() {
    }

    public boolean hasStart() {
    }

    @Override  // dji.internal.logics.calibration.DJIRemoteControllerCalibrationLogics
    public void init() {
        super.init();
        this.jzE = this.dbb();
        this.handler = new Handler(new -..Lambda.RemoteControllerOriginCalibrationLogics.Bktd6asQrYCfIDF1x__XTQPEUmA(this));
    }

    public static boolean lambda$Bktd6asQrYCfIDF1x__XTQPEUmA(RemoteControllerOriginCalibrationLogics remoteControllerOriginCalibrationLogics0, Message message0) {
    }

    public void pT(boolean z) {
    }

    @Override  // dji.internal.logics.calibration.DJIRemoteControllerCalibrationLogics
    public void pV(boolean z) {
    }

    class dji.internal.logics.calibration.RemoteControllerOriginCalibrationLogics.1 {
    }

}


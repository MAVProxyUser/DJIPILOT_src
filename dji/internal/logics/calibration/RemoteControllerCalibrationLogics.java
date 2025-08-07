package dji.internal.logics.calibration;

import android.os.Message;
import dji.common.remotecontroller.CalibrationState;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataRcSetCalibration.MODE;
import dji.midware.data.model.P3.DataRcSetCalibration;
import dji.midware.interfaces.DJIDataCallBack;

public class RemoteControllerCalibrationLogics extends DJIRemoteControllerCalibrationLogics {
    final class Controller extends DJIRemoteControllerCalibrationController {
        private boolean jzR;
        final RemoteControllerCalibrationLogics jzS;

        private Controller(RemoteControllerCalibrationLogics remoteControllerCalibrationLogics0) {
        }

        Controller(RemoteControllerCalibrationLogics remoteControllerCalibrationLogics0, dji.internal.logics.calibration.RemoteControllerCalibrationLogics.1 remoteControllerCalibrationLogics$10) {
        }

        @Override  // dji.internal.logics.calibration.DJIRemoteControllerCalibrationController
        protected boolean hasStart() {
        }

        @Override  // dji.internal.logics.calibration.DJIRemoteControllerCalibrationController
        protected void init() {
            this.jzA = DataRcSetCalibration.getInstance();
            this.jzB = new DJIDataCallBack() {
                final Controller jzT;

                @Override  // dji.midware.interfaces.DJIDataCallBack
                public void onFailure(Ccode ccode0) {
                }

                @Override  // dji.midware.interfaces.DJIDataCallBack
                public void onSuccess(Object object0) {
                    this.jzT.jzS.handler.obtainMessage(0, 0, 0).sendToTarget();
                }
            };
        }

        @Override  // dji.internal.logics.calibration.DJIRemoteControllerCalibrationController
        protected MODE pS(boolean z) {
        }

        @Override  // dji.internal.logics.calibration.DJIRemoteControllerCalibrationController
        protected void pT(boolean z) {
        }

        @Override  // dji.internal.logics.calibration.DJIRemoteControllerCalibrationController
        protected void start() {
        }

        @Override  // dji.internal.logics.calibration.DJIRemoteControllerCalibrationController
        protected void stop() {
            super.stop();
            this.jzR = false;
        }
    }

    static class LazyHolder {
        private static RemoteControllerCalibrationLogics jzU;

        static {
            LazyHolder.jzU = new RemoteControllerCalibrationLogics();
        }

        static RemoteControllerCalibrationLogics daZ() {
        }
    }

    private static final int jzQ;

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Message message0) {
    }

    @Override  // dji.internal.logics.calibration.DJIRemoteControllerCalibrationLogics
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CalibrationCallback calibrationCallback0) {
    }

    @Override  // dji.internal.logics.calibration.DJIRemoteControllerCalibrationLogics
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CalibrationCallback calibrationCallback0) {
    }

    @Override  // dji.internal.logics.calibration.DJIRemoteControllerCalibrationLogics
    public void aEP() {
        super.aEP();
    }

    @Override  // dji.internal.logics.calibration.DJIRemoteControllerCalibrationLogics
    protected DJIRemoteControllerCalibrationController daS() {
    }

    public CalibrationState daX() {
    }

    protected Controller daY() {
    }

    @Override  // dji.internal.logics.calibration.DJIRemoteControllerCalibrationLogics
    public void destroy() {
    }

    public static RemoteControllerCalibrationLogics getInstance() {
        return LazyHolder.daZ();
    }

    @Override  // dji.internal.logics.calibration.DJIRemoteControllerCalibrationLogics
    public void init() {
    }

    public static boolean lambda$Ots7B1LP3zO04p_HlsN4mK5Nju4(RemoteControllerCalibrationLogics remoteControllerCalibrationLogics0, Message message0) {
    }

    @Override  // dji.internal.logics.calibration.DJIRemoteControllerCalibrationLogics
    public void pV(boolean z) {
    }

    class dji.internal.logics.calibration.RemoteControllerCalibrationLogics.1 {
    }

}


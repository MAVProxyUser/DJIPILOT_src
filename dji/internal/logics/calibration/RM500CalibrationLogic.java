package dji.internal.logics.calibration;

import android.os.Message;
import dji.common.remotecontroller.CalibrationState;
import dji.log.DJILog;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataRcSetCalibration.MODE;
import dji.midware.data.model.P3.DataRcSetCalibration;
import dji.midware.interfaces.DJIDataCallBack;

public class RM500CalibrationLogic extends DJIRemoteControllerCalibrationLogics {
    final class Controller extends DJIRemoteControllerCalibrationController {
        final RM500CalibrationLogic jzI;

        public Controller() {
            this.init();
        }

        public void daU() {
            DataRcSetCalibration.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MODE.Limits).start(this.jzB);
        }

        @Override  // dji.internal.logics.calibration.DJIRemoteControllerCalibrationController
        protected void init() {

            class dji.internal.logics.calibration.RM500CalibrationLogic.Controller.1 implements DJIDataCallBack {
                final Controller jzJ;

                dji.internal.logics.calibration.RM500CalibrationLogic.Controller.1(Controller rM500CalibrationLogic$Controller0) {
                }

                @Override  // dji.midware.interfaces.DJIDataCallBack
                public void onFailure(Ccode ccode0) {
                    RM500CalibrationLogic.this.handler.obtainMessage(0x1000, 1, 0).sendToTarget();
                }

                @Override  // dji.midware.interfaces.DJIDataCallBack
                public void onSuccess(Object object0) {
                }
            }

        }

        @Override  // dji.internal.logics.calibration.DJIRemoteControllerCalibrationController
        protected MODE pS(boolean z) {
            if(z) {
                MODE dataRcSetCalibration$MODE0 = RM500CalibrationLogic.this.jzC;
                RM500CalibrationLogic.this.jzC = DataRcSetCalibration.getInstance().dwK();
                if(dataRcSetCalibration$MODE0 == RM500CalibrationLogic.this.jzC || RM500CalibrationLogic.this.jzC == MODE.Limits) {
                    this.pT(true);
                }
                else if(dataRcSetCalibration$MODE0 == MODE.Normal && RM500CalibrationLogic.this.jzC == MODE.Middle) {
                    this.pT(true);
                }
                else if(dataRcSetCalibration$MODE0 == MODE.Quit && RM500CalibrationLogic.this.jzC == MODE.Normal) {
                    this.pT(true);
                }
                else if(this.isStart) {
                    this.pT(true);
                }
                if(RM500CalibrationLogic.this.jzC != dataRcSetCalibration$MODE0) {
                    for(Object object0: RM500CalibrationLogic.this.jzD) {
                        ((CalibrationCallback)object0).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CalibrationState.find(RM500CalibrationLogic.this.jzC.value()));
                    }
                }
            }
            return RM500CalibrationLogic.this.jzC;
        }

        @Override  // dji.internal.logics.calibration.DJIRemoteControllerCalibrationController
        protected void pT(boolean z) {
            DJILog.d(RM500CalibrationLogic.access$200(), "doNext with Mode = " + RM500CalibrationLogic.this.jzC, new Object[0]);
            if(RM500CalibrationLogic.this.jzC != MODE.OTHER) {
                if(RM500CalibrationLogic.this.jzC == MODE.Normal) {
                    if(this.isStart) {
                        DataRcSetCalibration.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MODE.Middle).start(this.jzB);
                        return;
                    }
                    RM500CalibrationLogic.this.jzC = MODE.OTHER;
                    return;
                }
                if(RM500CalibrationLogic.this.jzC == MODE.Middle) {
                    this.isStart = false;
                    if(RM500CalibrationLogic.this.handler.hasMessages(0x1001)) {
                        RM500CalibrationLogic.this.handler.removeMessages(0x1001);
                    }
                    RM500CalibrationLogic.this.handler.sendEmptyMessageDelayed(0x1001, 500L);
                    return;
                }
                if(RM500CalibrationLogic.this.jzC == MODE.Limits) {
                    if(RM500CalibrationLogic.this.handler.hasMessages(0x1001)) {
                        RM500CalibrationLogic.this.handler.removeMessages(0x1001);
                    }
                    RM500CalibrationLogic.this.handler.sendEmptyMessageDelayed(0x1001, 500L);
                    return;
                }
                if(RM500CalibrationLogic.this.jzC == MODE.Quit) {
                    if(!z) {
                        DataRcSetCalibration.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MODE.Quit).start(this.jzB);
                        return;
                    }
                    if(RM500CalibrationLogic.this.handler.hasMessages(0x1001)) {
                        RM500CalibrationLogic.this.handler.removeMessages(0x1001);
                    }
                    RM500CalibrationLogic.this.handler.sendEmptyMessageDelayed(0x1001, 500L);
                }
            }
            else if(!z) {
                this.isStart = true;
                DataRcSetCalibration.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MODE.Normal).start(this.jzB);
                return;
            }
        }
    }

    static class LazyHolder {
        private static RM500CalibrationLogic jzK;

        static {
        }

        static RM500CalibrationLogic daV() {
        }
    }

    private static final String TAG;
    private static final int jzF;
    private static final int jzG;
    private static final long jzH;

    static {
    }

    private RM500CalibrationLogic() {
    }

    RM500CalibrationLogic(dji.internal.logics.calibration.RM500CalibrationLogic.1 rM500CalibrationLogic$10) {
    }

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

    static String access$200() {
    }

    @Override  // dji.internal.logics.calibration.DJIRemoteControllerCalibrationLogics
    protected DJIRemoteControllerCalibrationController daS() {
        if(this.jzE == null) {
            this.jzE = new Controller(this);
        }
        return (Controller)this.jzE;
    }

    public void daT() {
    }

    @Override  // dji.internal.logics.calibration.DJIRemoteControllerCalibrationLogics
    public void destroy() {
    }

    public static RM500CalibrationLogic getInstance() {
    }

    public boolean hasStart() {
    }

    @Override  // dji.internal.logics.calibration.DJIRemoteControllerCalibrationLogics
    public void init() {
    }

    public static boolean lambda$Z-l2O31n6SiWzyIAS2s1DF0vXUk(RM500CalibrationLogic rM500CalibrationLogic0, Message message0) {
    }

    @Override  // dji.internal.logics.calibration.DJIRemoteControllerCalibrationLogics
    public void pV(boolean z) {
    }

    class dji.internal.logics.calibration.RM500CalibrationLogic.1 {
    }

}


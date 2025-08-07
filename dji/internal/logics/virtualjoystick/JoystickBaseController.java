package dji.internal.logics.virtualjoystick;

import android.os.Handler.Callback;
import android.os.Handler;
import android.os.Message;
import dji.logic.manager.DJIUSBWifiSwitchManager;
import dji.midware.data.manager.P3.DataCameraEvent;
import dji.midware.data.model.P3.DataFlycSetJoyStickParams.FlycMode;
import dji.midware.data.model.P3.DataFlycSetJoyStickParams;
import dji.midware.util.BackgroundLooper;
import dji.midware.util.DJIEventBusUtil;
import java.util.Timer;
import java.util.TimerTask;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class JoystickBaseController {
    static class SingletonHolder {
        private static JoystickBaseController joystickBaseController;

        static {
        }

        static JoystickBaseController dbq() {
        }
    }

    private Handler handler;
    private DataFlycSetJoyStickParams jAA;
    private FlycMode jAB;
    private int jAC;
    private boolean jAD;
    private Timer jAE;
    private static final int jAr;
    private static final int jAs;
    private static final int jAt;
    private static final float jAu;
    private static final int jAv;
    private static final int jAw;
    private static final int jAx;
    public static final int jAy;
    public static final int jAz;
    private int jhw;
    private int pitch;
    private int roll;
    private int yaw;

    private JoystickBaseController() {
        this.jAA = new DataFlycSetJoyStickParams(false);
        this.jAB = FlycMode.P;
        this.jAC = 42;
        this.jAD = false;
        this.jAE = null;
        this.yaw = 0x400;
        this.roll = 0x400;
        this.pitch = 0x400;
        this.jhw = 0x400;
        this.handler = new Handler(BackgroundLooper.getLooper(), new Handler.Callback() {
            final JoystickBaseController jAF;

            @Override  // android.os.Handler$Callback
            public boolean handleMessage(Message message0) {
            }
        });
    }

    JoystickBaseController(dji.internal.logics.virtualjoystick.JoystickBaseController.1 joystickBaseController$10) {
    }

    public void FN(int v) {
    }

    public void GK(int v) {
        this.yaw = v;
        int v1 = this.yaw;
        if(v1 > 0x64B) {
            this.yaw = 0x64B;
            return;
        }
        if(v1 < 437) {
            this.yaw = 437;
        }
    }

    public void GL(int v) {
    }

    public void GM(int v) {
        this.roll = v;
        int v1 = this.roll;
        if(v1 > 0x64B) {
            this.roll = 0x64B;
            return;
        }
        if(v1 < 437) {
            this.roll = 437;
        }
    }

    static DataFlycSetJoyStickParams Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(JoystickBaseController joystickBaseController0) {
        return joystickBaseController0.jAA;
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(JoystickBaseController joystickBaseController0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(JoystickBaseController joystickBaseController0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(JoystickBaseController joystickBaseController0) {
        return joystickBaseController0.pitch;
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(JoystickBaseController joystickBaseController0) {
    }

    static FlycMode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(JoystickBaseController joystickBaseController0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(JoystickBaseController joystickBaseController0, boolean z) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlycMode dataFlycSetJoyStickParams$FlycMode0) {
    }

    public void ch(int v, int v1) {
    }

    public void ci(int v, int v1) {
    }

    public void dbn() {
        this.jAC = 14;
        this.startTimer();
    }

    public void dbo() {
        this.jAC = 42;
        this.startTimer();
    }

    public int dbp() {
    }

    public void destroy() {
    }

    public static JoystickBaseController getInstance() {
    }

    public void init() {
        this.startTimer();
        DJIEventBusUtil.register(this);
    }

    public boolean isConnected() {
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataCameraEvent dataCameraEvent0) {
        if((DJIUSBWifiSwitchManager.getInstance().Kkkkkkkkkkkkkkkk(null)) && !DJIUSBWifiSwitchManager.getInstance().Kkkkkkkkkkkkkkk(null)) {
            if(dataCameraEvent0 == DataCameraEvent.ConnectOK) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jAB);
                this.startTimer();
                return;
            }
            if(dataCameraEvent0 == DataCameraEvent.ConnectLose) {
                this.stopTimer();
                return;
            }
        }
        else if(!DJIUSBWifiSwitchManager.getInstance().diH() || (DJIUSBWifiSwitchManager.getInstance().Kkkkkkkkkkkkkkk(null))) {
            this.stopTimer();
        }
    }

    private void startTimer() {

        class dji.internal.logics.virtualjoystick.JoystickBaseController.1 extends TimerTask {
            final JoystickBaseController jAF;

            dji.internal.logics.virtualjoystick.JoystickBaseController.1(JoystickBaseController joystickBaseController0) {
            }

            @Override
            public void run() {
            }
        }

    }

    private void stopTimer() {
    }
}


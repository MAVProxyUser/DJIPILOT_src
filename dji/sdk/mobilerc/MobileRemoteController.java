package dji.sdk.mobilerc;

import android.os.Handler.Callback;
import android.os.Handler;
import android.os.Message;
import dji.internal.logics.virtualjoystick.JoystickBaseController;
import dji.sdk.base.BaseComponent;

public class MobileRemoteController extends BaseComponent {
    private static final int DEFAULT_DELAY;
    private static final int IDLE_EVENT;
    private float LeftStickHorizontal;
    private float LeftStickVertical;
    private float RightStickHorizontal;
    private float RightStickVertical;
    private static final String TAG;
    private Handler.Callback callback;
    private Handler handler;
    private boolean highFrequency;
    private JoystickBaseController joystickBaseController;

    static boolean access$002(MobileRemoteController mobileRemoteController0, boolean z) {
    }

    static JoystickBaseController access$100(MobileRemoteController mobileRemoteController0) {
    }

    @Override  // dji.sdk.base.BaseComponent
    public void destroy() {
        JoystickBaseController joystickBaseController0 = this.joystickBaseController;
        if(joystickBaseController0 != null) {
            joystickBaseController0.destroy();
        }
        super.destroy();
    }

    public float getLeftStickHorizontal() {
    }

    public float getLeftStickVertical() {
    }

    public float getRightStickHorizontal() {
    }

    public float getRightStickVertical() {
    }

    @Override  // dji.sdk.base.BaseComponent
    public boolean isConnected() {
    }

    public void setLeftStickHorizontal(float f) {
        this.startHighFreqData();
        this.LeftStickHorizontal = f;
        this.joystickBaseController.GK(((int)(587.0f * f)) + 0x400);
    }

    public void setLeftStickVertical(float f) {
    }

    public void setRightStickHorizontal(float f) {
    }

    public void setRightStickVertical(float f) {
    }

    private void startHighFreqData() {
    }

    class dji.sdk.mobilerc.MobileRemoteController.1 implements Handler.Callback {
        dji.sdk.mobilerc.MobileRemoteController.1(MobileRemoteController mobileRemoteController0) {
        }

        @Override  // android.os.Handler$Callback
        public boolean handleMessage(Message message0) {
        }
    }

}


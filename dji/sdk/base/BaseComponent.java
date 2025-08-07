package dji.sdk.base;

import android.os.Handler.Callback;
import android.os.Handler;
import android.os.Message;
import com.dji.frame.util.MD5;
import dji.common.error.DJIError;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.internal.callback.CallbackThreadMgr;
import dji.internal.util.CompletionTester.KeyHolder;
import dji.internal.util.CompletionTester;
import java.util.WeakHashMap;

public abstract class BaseComponent {
    public interface ComponentListener {
        void onConnectivityChange(boolean arg1);
    }

    protected static final String FLIGHT_CONTROLLER_CANCEL_TAKE_OFF;
    protected static final String FLIGHT_CONTROLLER_CHECK_GIMBAL_BEHAVIOR;
    protected static final String FLIGHT_CONTROLLER_TAKE_OFF;
    protected static final int FULL_SERIAL_NUM;
    protected static final String GIMBAL_AUTO_CALIBRATION;
    protected static final String GIMBAL_CHANGE_MODE;
    protected static final String GIMBAL_RESET;
    protected static final int LEGACY_SERIAL_NUM;
    protected static final int SHORT_SERIAL_NUM;
    public static final int START_COUNTING;
    private static WeakHashMap completionCallbackHashMap;
    private ComponentListener componentListener;
    protected static final Handler handler;
    protected int index;
    private boolean isConnected;

    static {
    }

    static WeakHashMap access$000() {
    }

    static ComponentListener access$100(BaseComponent baseComponent0) {
    }

    static ComponentListener access$102(BaseComponent baseComponent0, ComponentListener baseComponent$ComponentListener0) {
    }

    static boolean access$200(BaseComponent baseComponent0) {
    }

    protected void checkCompletionCallback(KeyHolder completionTester$KeyHolder0) {
    }

    protected void checkConnection() {
    }

    protected void connectChanged(boolean z) {
        CallbackThreadMgr.post(new Runnable(z) {
            final boolean val$clear;

            {
                BaseComponent.this = baseComponent0;
                this.val$clear = z;
                super();
            }

            @Override
            public void run() {
            }
        });
    }

    protected void destroy() {
    }

    public static WeakHashMap getCompletionCallbackHashMap() {
    }

    public void getFirmwareVersion(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    protected String getHashSerialNum(String s, int v) {
    }

    public int getIndex() {
    }

    private String getMD5Full(String s) {
    }

    private String getMD5Legacy(String s) {
    }

    private String getMD5Short(String s) {
        return MD5.cs(s).substring(0, 8);
    }

    public void getSerialNumber(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallbackWith0, DJIError.COMMON_UNSUPPORTED);
    }

    protected void init(int v) {
    }

    public boolean isConnected() {
    }

    public static void removeMessages(int v, Object object0) {
    }

    public void setComponentListener(ComponentListener baseComponent$ComponentListener0) {
    }

    public static void startCounting(CompletionTester completionTester0) {
    }

    final class dji.sdk.base.BaseComponent.1 implements Handler.Callback {
        @Override  // android.os.Handler$Callback
        public boolean handleMessage(Message message0) {
        }
    }

}


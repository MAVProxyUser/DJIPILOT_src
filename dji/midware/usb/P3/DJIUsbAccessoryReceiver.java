package dji.midware.usb.P3;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.hardware.usb.UsbAccessory;
import android.hardware.usb.UsbManager;
import android.os.Handler.Callback;
import android.os.Handler;
import android.os.Message;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import dji.log.DJILogHelper;
import dji.logic.manager.DJIUSBWifiSwitchManager;
import dji.midware.aoabridge.AoaController.RcEvent;
import dji.midware.data.manager.P3.DataEvent;
import dji.midware.util.DJIEventBusUtil;
import java.io.InputStream;
import java.io.OutputStream;

public class DJIUsbAccessoryReceiver extends BroadcastReceiver {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class UsbModel extends Enum {
        private static final UsbModel[] $VALUES;
        public static final enum UsbModel AG;
        public static final enum UsbModel NORMAL;
        public static final enum UsbModel UNKNOWN;
        private String value;

        static {
            UsbModel.NORMAL = new UsbModel("NORMAL", 0, "T600");
            UsbModel.AG = new UsbModel("AG", 1, "AG410");
            UsbModel.UNKNOWN = new UsbModel("UNKNOWN", 2, "Unknown");
            UsbModel.$VALUES = new UsbModel[]{UsbModel.NORMAL, UsbModel.AG, UsbModel.UNKNOWN};
        }

        private UsbModel(String s, int v, String s1) {
        }

        public static UsbModel find(String s) {
            UsbModel dJIUsbAccessoryReceiver$UsbModel0 = UsbModel.UNKNOWN;
            if(TextUtils.isEmpty(s)) {
                return dJIUsbAccessoryReceiver$UsbModel0;
            }
            for(int v = 0; v < UsbModel.values().length; ++v) {
                if(UsbModel.values()[v].value.equals(s)) {
                    return UsbModel.values()[v];
                }
            }
            return dJIUsbAccessoryReceiver$UsbModel0;
        }

        public String getModel() {
            return this.value;
        }

        public static UsbModel valueOf(String s) {
        }

        public static UsbModel[] values() {
        }
    }

    public static final String ACTION_USB_ACCESSORY_ATTACHED;
    private final String TAG;
    private Context context;
    private Handler handler;
    private boolean isWaitingForDisconnect;
    public static final String lnG;
    public static final String lnH;
    public static final String lnI;
    private UsbManager lnJ;
    private volatile UsbAccessory lnK;
    private ParcelFileDescriptor lnL;
    private volatile boolean lnM;
    private UsbModel lnN;
    private long lnO;
    private InputStream mInputStream;
    private OutputStream mOutputStream;

    public void Kkkkkkkkkkkkkkkkkkk(Intent intent0) {
    }

    public void Ss(Context context0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUsbAccessoryReceiver dJIUsbAccessoryReceiver0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUsbAccessoryReceiver dJIUsbAccessoryReceiver0) {
    }

    static UsbAccessory Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUsbAccessoryReceiver dJIUsbAccessoryReceiver0) {
    }

    static Handler Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUsbAccessoryReceiver dJIUsbAccessoryReceiver0) {
        return dJIUsbAccessoryReceiver0.handler;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UsbAccessory usbAccessory0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UsbAccessory usbAccessory0, boolean z) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUsbAccessoryReceiver dJIUsbAccessoryReceiver0, boolean z) {
    }

    protected void cQm() {
        DJIUSBWifiSwitchManager.getInstance().diJ();
        if(DJIUSBWifiSwitchManager.getInstance().diH()) {
            return;
        }
        this.dHY();
        UsbAccessoryService.getInstance().onDisconnect();
        DJIEventBusUtil.getDefault().post(DataEvent.ConnectLose);
        this.printUI("receiver disconnected");
    }

    public void cbF() {
    }

    private void dHT() {
    }

    private void dHU() {
    }

    protected UsbModel dHV() {
    }

    protected void dHW() {
        synchronized(this) {
            if(this.lnM) {
                return;
            }
            goto label_4;
        }
        return;
        try {
        label_4:
            this.lnM = true;
            this.cQm();
            if(this.lnK == null) {
                this.dHX();
            }
        }
        catch(Throwable throwable0) {
            throw throwable0;
        }
    }

    protected void dHX() {
    }

    protected void dHY() {
    }

    public boolean dHZ() {
    }

    protected void destroy() {
    }

    protected InputStream getInputStream() {
    }

    protected OutputStream getOutputStream() {
    }

    public boolean isWaitingForDisconnect() {
    }

    public void onEvent3BackgroundThread(RcEvent aoaController$RcEvent0) {
    }

    @Override  // android.content.BroadcastReceiver
    public void onReceive(Context context0, Intent intent0) {

        class dji.midware.usb.P3.DJIUsbAccessoryReceiver.2 implements Runnable {
            final Intent val$intent;

            dji.midware.usb.P3.DJIUsbAccessoryReceiver.2(DJIUsbAccessoryReceiver dJIUsbAccessoryReceiver0, Intent intent0) {
            }

            @Override
            public void run() {
            }
        }

    }

    private void print(String s) {
        DJILogHelper.getInstance().LOGE(this.TAG, s, false, false);
    }

    private void printUI(String s) {
    }

    protected void vg(boolean z) {
        synchronized(this) {
            if(this.lnL == null && (this.vh(z))) {
                this.dHU();
            }
        }
    }

    private boolean vh(boolean z) {
    }

    class dji.midware.usb.P3.DJIUsbAccessoryReceiver.1 implements Handler.Callback {
        dji.midware.usb.P3.DJIUsbAccessoryReceiver.1(DJIUsbAccessoryReceiver dJIUsbAccessoryReceiver0) {
        }

        @Override  // android.os.Handler$Callback
        public boolean handleMessage(Message message0) {
        }
    }

}


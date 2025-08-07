package dji.midware.usbhost.P3;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.hardware.usb.UsbDevice;
import android.hardware.usb.UsbDeviceConnection;
import android.hardware.usb.UsbEndpoint;
import android.hardware.usb.UsbInterface;
import android.hardware.usb.UsbManager;
import dji.log.DJILogHelper;

public class DJIUsbReceiver extends BroadcastReceiver {
    private final String TAG;
    private Context context;
    public static final String lnG;
    private UsbManager lnJ;
    private static final int lpj;
    private static final int lpk;
    private UsbDevice lpl;
    private UsbDeviceConnection lpm;
    private UsbEndpoint lpn;
    private UsbEndpoint lpo;
    private UsbEndpoint lpp;
    private UsbInterface lpq;

    public void Ss(Context context0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UsbInterface usbInterface0) {
    }

    private void cQm() {
    }

    private void dHU() {
    }

    protected boolean dHZ() {
        return this.lpm != null;
    }

    private boolean dIN() {
    }

    protected UsbDeviceConnection dIO() {
        __monitor_enter(this);
        __monitor_exit(this);
        return this.lpm;
    }

    protected UsbEndpoint dIP() {
    }

    protected UsbEndpoint dIQ() {
    }

    protected UsbEndpoint dIR() {
    }

    protected void destroy() {
    }

    @Override  // android.content.BroadcastReceiver
    public void onReceive(Context context0, Intent intent0) {
        String s = intent0.getAction();
        this.printUI(s);
        if(s.equals("com.dji.host.USB")) {
            if(!this.lnJ.hasPermission(this.lpl)) {
                this.printUI("no usbhost permission");
                return;
            }
            this.printUI("has usbhost permission");
            this.dHU();
            return;
        }
        if(s.equals("android.hardware.usb.action.USB_DEVICE_ATTACHED")) {
            if(this.dIN()) {
                this.dHU();
                return;
            }
        }
        else if(s.equals("android.hardware.usb.action.USB_DEVICE_DETACHED")) {
            this.cQm();
        }
    }

    private void print(String s) {
    }

    private void printUI(String s) {
        DJILogHelper.getInstance().LOGE(this.TAG, s, false, true);
    }
}


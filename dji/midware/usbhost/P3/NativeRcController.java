package dji.midware.usbhost.P3;

import android.view.Surface;
import dji.midware.data.manager.Dpad.DpadProductManager;

public class NativeRcController {
    static boolean loadSOOK;

    static {
    }

    public static void loadLibrary() {
    }

    public static native void native_rc_exit() {
    }

    public static native void native_rc_init() {
    }

    public static native int native_rc_sendto_serial(byte[] arg0, int arg1) {
    }

    public static native int native_rc_setIframe(byte[] arg0, int arg1) {
    }

    public static native int native_rc_setPrdType(int arg0) {
    }

    public static native int native_rc_set_cb_obj(Object arg0) {
    }

    public static native int native_rc_set_iep(int arg0, int arg1) {
    }

    public static native int native_rc_set_sre(int arg0) {
    }

    public static native void native_rc_start_dec(Surface arg0) {
    }

    public static native int native_rc_stop_dec() {
    }

    public static void rc_exit() {
        if(!NativeRcController.loadSOOK) {
            return;
        }
        NativeRcController.native_rc_exit();
    }

    public static void rc_init() {
        if(!NativeRcController.loadSOOK) {
            return;
        }
        NativeRcController.native_rc_init();
    }

    public static void rc_sendto_serial(byte[] arr_b, int v) {
    }

    public static void rc_setIframe(byte[] arr_b, int v) {
    }

    public static void rc_setPrdType(int v) {
    }

    public static void rc_set_cb_obj(Object object0) {
    }

    public static void rc_set_iep(int v, int v1) {
    }

    public static void rc_set_sre(int v) {
    }

    public static void rc_start_dec(Surface surface0) {
        if(!NativeRcController.loadSOOK) {
            return;
        }
        NativeRcController.native_rc_start_dec(surface0);
    }

    public static void rc_stop_dec() {
    }

    public static boolean useUsbdec() {
        return (NativeRcController.loadSOOK) && (DpadProductManager.getInstance().useUsbdec());
    }
}


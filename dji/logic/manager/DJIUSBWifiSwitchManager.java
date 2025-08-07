package dji.logic.manager;

import android.app.AlertDialog.Builder;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface.OnClickListener;
import android.content.DialogInterface;
import android.os.Handler.Callback;
import android.os.Handler;
import android.os.Message;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.config.P3.ProductType;
import dji.midware.data.manager.P3.DJIProductManager;
import dji.midware.data.manager.P3.DataCameraEvent;
import dji.midware.data.manager.P3.DataEvent;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.sockets.P3.WifiService;
import dji.midware.usb.P3.UsbAccessoryService;
import dji.midware.util.DJIEventBusUtil;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class DJIUSBWifiSwitchManager {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class SwitchUIAction extends Enum {
        public static final enum SwitchUIAction SHOW_NOT_CONNECT_DLG;
        public static final enum SwitchUIAction SHOW_SWITCH_DLG;
        private static final SwitchUIAction[] jSl;

        static {
        }

        private SwitchUIAction(String s, int v) {
        }

        public static SwitchUIAction valueOf(String s) {
            return (SwitchUIAction)Enum.valueOf(SwitchUIAction.class, s);
        }

        public static SwitchUIAction[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class USBConnectAction extends Enum {
        public static final enum USBConnectAction CONNECT_LOST;
        private static final USBConnectAction[] jSm;

        static {
        }

        private USBConnectAction(String s, int v) {
        }

        public static USBConnectAction valueOf(String s) {
        }

        public static USBConnectAction[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class WifiConnectType extends Enum {
        public static final enum WifiConnectType CONTROL;
        public static final enum WifiConnectType NONE;
        private static final WifiConnectType[] jSn;

        static {
        }

        private WifiConnectType(String s, int v) {
        }

        public static WifiConnectType valueOf(String s) {
        }

        public static WifiConnectType[] values() {
        }
    }

    private WifiConnectType jSa;
    private boolean jSb;
    private AlertDialog jSc;
    private AlertDialog jSd;
    private boolean jSe;
    private static DJIUSBWifiSwitchManager jSf;
    private static final int jSg;
    private static final int jSh;
    private WifiService jSi;
    private Handler mHandler;

    static {
    }

    public void Kkk(Context context0, String s) {

        class dji.logic.manager.DJIUSBWifiSwitchManager.5 implements DialogInterface.OnClickListener {
            final DJIUSBWifiSwitchManager jSj;

            dji.logic.manager.DJIUSBWifiSwitchManager.5() {
                DJIUSBWifiSwitchManager.this = dJIUSBWifiSwitchManager0;
                super();
            }

            @Override  // android.content.DialogInterface$OnClickListener
            public void onClick(DialogInterface dialogInterface0, int v) {
            }
        }

    }

    public boolean Kkkkkkkkkkkkkk(ProductType productType0) {
    }

    public boolean Kkkkkkkkkkkkkkk(ProductType productType0) {
        if(productType0 == null) {
            productType0 = DJIProductManager.getInstance().dpo();
        }
        WifiService wifiService0 = this.jSi;
        return wifiService0 == null ? false : (wifiService0.isRcConnect()) && productType0 == ProductType.Mammoth;
    }

    public boolean Kkkkkkkkkkkkkkkk(ProductType productType0) {
    }

    public void Wwwwwwwwww(Context context0, String s, String s1) {

        class dji.logic.manager.DJIUSBWifiSwitchManager.3 implements DialogInterface.OnClickListener {
            final Context jMU;
            final DJIUSBWifiSwitchManager jSj;

            dji.logic.manager.DJIUSBWifiSwitchManager.3(DJIUSBWifiSwitchManager dJIUSBWifiSwitchManager0, Context context0) {
            }

            @Override  // android.content.DialogInterface$OnClickListener
            public void onClick(DialogInterface dialogInterface0, int v) {

                class dji.logic.manager.DJIUSBWifiSwitchManager.3.1 implements DJIDataCallBack {
                    final dji.logic.manager.DJIUSBWifiSwitchManager.3 jSk;

                    dji.logic.manager.DJIUSBWifiSwitchManager.3.1(dji.logic.manager.DJIUSBWifiSwitchManager.3 dJIUSBWifiSwitchManager$30) {
                    }

                    @Override  // dji.midware.interfaces.DJIDataCallBack
                    public void onFailure(Ccode ccode0) {
                    }

                    @Override  // dji.midware.interfaces.DJIDataCallBack
                    public void onSuccess(Object object0) {
                    }
                }

            }
        }


        class dji.logic.manager.DJIUSBWifiSwitchManager.4 implements DialogInterface.OnClickListener {
            final DJIUSBWifiSwitchManager jSj;

            dji.logic.manager.DJIUSBWifiSwitchManager.4() {
                DJIUSBWifiSwitchManager.this = dJIUSBWifiSwitchManager0;
                super();
            }

            @Override  // android.content.DialogInterface$OnClickListener
            public void onClick(DialogInterface dialogInterface0, int v) {
            }
        }

    }

    public void Wwwwwwwwwww(Context context0, String s, String s1) {
        if(this.jSd != null && (this.jSd.isShowing())) {
            return;
        }
        if(this.jSd != null && !this.jSd.getContext().equals(context0)) {
            this.jSd = null;
        }
        AlertDialog.Builder alertDialog$Builder0 = new AlertDialog.Builder(context0);
        alertDialog$Builder0.setTitle(s);
        alertDialog$Builder0.setMessage(s1);
        alertDialog$Builder0.setPositiveButton(0x1040013, new DialogInterface.OnClickListener() {
            final DJIUSBWifiSwitchManager jSj;

            {
                DJIUSBWifiSwitchManager.this = dJIUSBWifiSwitchManager0;
                super();
            }

            @Override  // android.content.DialogInterface$OnClickListener
            public void onClick(DialogInterface dialogInterface0, int v) {
            }
        });
        alertDialog$Builder0.setCancelable(false);
        this.jSd = alertDialog$Builder0.create();
        if(this.jSc != null && (this.jSc.isShowing())) {
            this.jSc.dismiss();
        }
        this.jSd.show();
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, String s, String s1, String s2) {
    }

    static Handler Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUSBWifiSwitchManager dJIUSBWifiSwitchManager0) {
        return dJIUSBWifiSwitchManager0.mHandler;
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUSBWifiSwitchManager dJIUSBWifiSwitchManager0, boolean z) {
    }

    public boolean diG() {
    }

    public boolean diH() {
    }

    public boolean diI() {
        return UsbAccessoryService.getInstance().isConnected();
    }

    public void diJ() {
    }

    public WifiConnectType diK() {
    }

    public static DJIUSBWifiSwitchManager getInstance() {
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataCameraEvent dataCameraEvent0) {
        if(dataCameraEvent0 == DataCameraEvent.ConnectOK) {
            this.diJ();
        }
    }

    public void onEvent3BackgroundThread(DataEvent dataEvent0) {
    }

    public void qo(boolean z) {
    }

    class dji.logic.manager.DJIUSBWifiSwitchManager.1 implements Handler.Callback {
        final DJIUSBWifiSwitchManager jSj;

        dji.logic.manager.DJIUSBWifiSwitchManager.1(DJIUSBWifiSwitchManager dJIUSBWifiSwitchManager0) {
        }

        @Override  // android.os.Handler$Callback
        public boolean handleMessage(Message message0) {
            if(message0.what == 1) {
                DJIEventBusUtil.getDefault().post(SwitchUIAction.SHOW_NOT_CONNECT_DLG);
            }
            return false;
        }
    }

}


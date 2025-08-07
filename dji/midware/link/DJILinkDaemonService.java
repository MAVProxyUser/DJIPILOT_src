package dji.midware.link;

import android.os.Handler.Callback;
import android.os.Handler;
import android.os.Message;
import dji.midware.ble.BluetoothLeService;
import dji.midware.data.manager.P3.DJIServiceInterface;
import dji.midware.sockets.P3.PhantomService;
import dji.midware.sockets.P3.WifiService;
import dji.midware.sockets.dpad.DPadWifiService;
import dji.midware.usb.P3.UsbAccessoryService;
import dji.midware.usbhost.P3.UsbHostServiceRC;

public class DJILinkDaemonService {
    private Handler handler;
    private volatile boolean iVi;
    private boolean isSupportOnlyForBluetoothDevice;
    private static DJILinkDaemonService kKC;
    private volatile DJILinkType kKD;
    private DJIServiceInterface kKE;

    static {
    }

    private DJILinkDaemonService() {
        this.isSupportOnlyForBluetoothDevice = false;
        this.kKD = DJILinkType.NON;
        this.init();
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJILinkType dJILinkType0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIServiceInterface dJIServiceInterface0) {
    }

    public void dyF() {
        boolean z = DJILinkUtil.dyQ();
        boolean z1 = DJILinkUtil.dyR();
        boolean z2 = DJILinkUtil.dyP();
        if(!this.isSupportOnlyForBluetoothDevice) {
            UsbAccessoryService.getInstance();
            if(UsbAccessoryService.getInstance().isConnected()) {
                return;
            }
            if(!z2) {
                WifiService.getInstance();
            }
            if(z) {
                UsbHostServiceRC.getInstance().resume();
            }
            if(z1) {
                DPadWifiService.getInstance();
            }
        }
        if(!z2) {
            BluetoothLeService.getInstance();
        }
    }

    private void dyG() {
    }

    public DJILinkType dyH() {
        return this.kKD;
    }

    public DJIServiceInterface dyI() {
        return this.kKE;
    }

    public static DJILinkDaemonService getInstance() {
        DJILinkDaemonService dJILinkDaemonService0;
        Class class0 = DJILinkDaemonService.class;
        synchronized(class0) {
            if(DJILinkDaemonService.kKC == null) {
                DJILinkDaemonService.kKC = new DJILinkDaemonService();
            }
            dJILinkDaemonService0 = DJILinkDaemonService.kKC;
        }
        return dJILinkDaemonService0;
    }

    public void init() {

        class dji.midware.link.DJILinkDaemonService.1 implements Handler.Callback {
            final DJILinkDaemonService kKF;

            dji.midware.link.DJILinkDaemonService.1(DJILinkDaemonService dJILinkDaemonService0) {
            }

            @Override  // android.os.Handler$Callback
            public boolean handleMessage(Message message0) {
                this.kKF.dyF();
                return false;
            }
        }

    }

    public void onDestroy() {
        this.iVi = false;
        if(!this.isSupportOnlyForBluetoothDevice) {
            UsbAccessoryService.dGq();
            PhantomService.Destroy();
            WifiService.dGq();
            DPadWifiService.Destroy();
        }
        BluetoothLeService.Destroy();
    }

    public void setSupportOnlyForBluetoothDevice(boolean z) {
    }

    class dji.midware.link.DJILinkDaemonService.2 {
        static final int[] kfN;

        static {
        }
    }

}


package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataCameraGetUsbStatus extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class USBSTATUS extends Enum {
        private static final USBSTATUS[] $VALUES;
        public static final enum USBSTATUS CONNECT;
        public static final enum USBSTATUS DISCONNECT;
        private int value;

        static {
            USBSTATUS.DISCONNECT = new USBSTATUS("DISCONNECT", 0, 0);
            USBSTATUS.CONNECT = new USBSTATUS("CONNECT", 1, 1);
            USBSTATUS.$VALUES = new USBSTATUS[]{USBSTATUS.DISCONNECT, USBSTATUS.CONNECT};
        }

        private USBSTATUS(String s, int v, int v1) {
        }

        public int value() {
            return this.value;
        }

        public static USBSTATUS valueOf(String s) {
        }

        public static USBSTATUS[] values() {
        }
    }

    private static DataCameraGetUsbStatus instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataCameraGetUsbStatus getInstance() {
        DataCameraGetUsbStatus dataCameraGetUsbStatus0;
        Class class0 = DataCameraGetUsbStatus.class;
        synchronized(class0) {
            if(DataCameraGetUsbStatus.instance == null) {
                DataCameraGetUsbStatus.instance = new DataCameraGetUsbStatus();
            }
            dataCameraGetUsbStatus0 = DataCameraGetUsbStatus.instance;
        }
        return dataCameraGetUsbStatus0;
    }

    public USBSTATUS getUSBStatus() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}


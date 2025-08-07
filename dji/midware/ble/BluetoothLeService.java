package dji.midware.ble;

import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Build.VERSION;
import dji.midware.data.manager.P3.DJIPackManager;
import dji.midware.data.manager.P3.DJIServiceInterface;
import dji.midware.data.manager.P3.DataEvent;
import dji.midware.data.model.P3.DataOsdSetLED;
import dji.midware.data.packages.P3.SendPack;
import dji.midware.link.DJILinkDaemonService;
import dji.midware.link.DJILinkType;
import dji.midware.util.BytesUtil;
import dji.midware.util.DJIEventBusUtil;
import java.util.Timer;

public class BluetoothLeService implements BLEListener, DJIServiceInterface {
    class ActionReceiver extends BroadcastReceiver {
        private ActionReceiver(BluetoothLeService bluetoothLeService0) {
        }

        ActionReceiver(BluetoothLeService bluetoothLeService0, dji.midware.ble.BluetoothLeService.1 bluetoothLeService$10) {
        }

        @Override  // android.content.BroadcastReceiver
        public void onReceive(Context context0, Intent intent0) {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class BLEStateNotification extends Enum {
        private static final BLEStateNotification[] $VALUES;
        public static final enum BLEStateNotification OFF;
        public static final enum BLEStateNotification ON;

        static {
        }

        private BLEStateNotification(String s, int v) {
        }

        public static BLEStateNotification valueOf(String s) {
        }

        public static BLEStateNotification[] values() {
        }
    }

    private static final String BLE_STATE_ACTION;
    private static final int SCAN_DURATION;
    private static final String TAG;
    final DataOsdSetLED ledSetter;
    private BLE mBLE;
    private static Context mCtx;
    private Timer mHeartTimer;
    private static BluetoothLeService mInstance;
    boolean mIsReceiverRegistered;
    private ActionReceiver mReceiver;
    private boolean needDelayed;
    private DJIPackManager packManager;

    static {
    }

    public static void Destroy() {
    }

    static void access$000(BluetoothLeService bluetoothLeService0) {
    }

    static void access$100(BluetoothLeService bluetoothLeService0) {
        bluetoothLeService0.onBLEOpened();
    }

    public void connect(String s) {
        this.mBLE.connect(s);
    }

    public void connect(String s, BLEDeviceConnectionCallback bLE$BLEDeviceConnectionCallback0) {
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public void destroy() {
    }

    public void disconnect() {
    }

    public void disconnect(BLEDeviceConnectionCallback bLE$BLEDeviceConnectionCallback0) {
    }

    public boolean enableBLE() {
        return this.mBLE.enable();
    }

    public BLE getBLE() {
        return this.mBLE;
    }

    public static BluetoothLeService getInstance() {
    }

    private void initBroadcastReceiver() {
    }

    public boolean isBleEnabled() {
    }

    public boolean isBleError() {
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public boolean isConnected() {
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public boolean isOK() {
    }

    public boolean isOnGimbal() {
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public boolean isRemoteOK() {
    }

    private void onBLEClosed() {
    }

    private void onBLEOpened() {
    }

    @Override  // dji.midware.ble.BLE$BLEListener
    public void onCharacteristicChanged(BluetoothGatt bluetoothGatt0, BluetoothGattCharacteristic bluetoothGattCharacteristic0) {
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public void onConnect() {
    }

    @Override  // dji.midware.ble.BLE$BLEListener
    public void onConnectionStateChange(BluetoothGatt bluetoothGatt0, int v, int v1) {
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public void onDisconnect() {
        this.needDelayed = true;
        DJILinkDaemonService.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJILinkType.NON);
        DJIEventBusUtil.getDefault().post(DataEvent.ConnectLose);
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public void pauseParseThread() {
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public void pauseRecvThread() {
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public void pauseService(boolean z) {
    }

    public void refreshCache() {
    }

    public void removeBleReconnectListener(BLEReconnectListener bLE$BLEReconnectListener0) {
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public void resumeParseThread() {
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public void resumeRecvThread() {
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public void sendmessage(SendPack sendPack0) {
        if(this.needDelayed) {
            try {
                Thread.sleep(1500L);
                this.needDelayed = false;
            }
            catch(InterruptedException interruptedException0) {
                interruptedException0.printStackTrace();
            }
        }
        int v1 = sendPack0.getLength();
        for(int v = 0; v1 > 0; v += v2) {
            int v2 = v1 >= 20 ? 20 : v1;
            byte[] arr_b = BytesUtil.Wwwwwwwwwwwwwwwwwwwwwwww(sendPack0.buffer, v, v2);
            this.mBLE.writeCharacteristicNonBlock(arr_b);
            v1 -= v2;
        }
        sendPack0.kIt.dym();
    }

    public static void setContext(Context context0) {
    }

    public void setCurDeviceType(DJIBLEDeviceType dJIBLEDeviceType0) {
        BLE bLE0 = this.mBLE;
        if(bLE0 != null) {
            bLE0.setCurDeviceType(dJIBLEDeviceType0);
        }
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public void setDataMode(boolean z) {
    }

    public void setInUpgradeMode(boolean z) {
    }

    public void start(int v) {
        if(Build.VERSION.SDK_INT >= 19) {
            this.initBroadcastReceiver();
            this.mBLE.init(this);
            if(this.mBLE.isEnabled()) {
                this.mBLE.startScan(v);
            }
        }
    }

    public void startScan(int v) {
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public void startStream() {
    }

    public void stopScan() {
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public void stopStream() {
    }

    public void tryReConnect(BLEReconnectListener bLE$BLEReconnectListener0) {
    }

    class dji.midware.ble.BluetoothLeService.1 {
    }

}


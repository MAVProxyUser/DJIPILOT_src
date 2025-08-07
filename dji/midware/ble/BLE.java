package dji.midware.ble;

import android.bluetooth.BluetoothAdapter.LeScanCallback;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCallback;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import android.bluetooth.BluetoothGattService;
import android.bluetooth.BluetoothManager;
import android.bluetooth.BluetoothProfile.ServiceListener;
import android.bluetooth.BluetoothProfile;
import android.bluetooth.le.BluetoothLeScanner;
import android.bluetooth.le.ScanCallback;
import android.bluetooth.le.ScanResult;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import dji.log.DJILog;
import dji.log.DJILogHelper;
import dji.midware.util.DJIEventBusUtil;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
import java.util.UUID;
import java.util.concurrent.locks.Lock;

public class BLE {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class BLEConnectionError extends Enum {
        private static final BLEConnectionError[] $VALUES;
        public static final enum BLEConnectionError BLE_CONNECTION_CONNECTED;
        public static final enum BLEConnectionError BLE_CONNECTION_DISCONNECTED;
        public static final enum BLEConnectionError BLE_CONNECTION_TIMEOUT;

        static {
        }

        private BLEConnectionError(String s, int v) {
        }

        public static BLEConnectionError valueOf(String s) {
        }

        public static BLEConnectionError[] values() {
        }
    }

    public interface BLEDeviceConnectionCallback {
        void onResult(BLEConnectionError arg1);
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class BLEEvent extends Enum {
        private static final BLEEvent[] $VALUES;
        public static final enum BLEEvent BLE_DEVICE_CONNECTED;
        public static final enum BLEEvent BLE_DEVICE_CONNECTING;
        public static final enum BLEEvent BLE_DEVICE_DISCONNECTED;
        public static final enum BLEEvent BLE_FIND_DEVICE;

        static {
        }

        private BLEEvent(String s, int v) {
        }

        public static BLEEvent valueOf(String s) {
            return (BLEEvent)Enum.valueOf(BLEEvent.class, s);
        }

        public static BLEEvent[] values() {
        }
    }

    public interface BLEListener {
        void onCharacteristicChanged(BluetoothGatt arg1, BluetoothGattCharacteristic arg2);

        void onConnectionStateChange(BluetoothGatt arg1, int arg2, int arg3);
    }

    public interface BLEReconnectListener {
        void onConnected();

        void onError(int arg1);

        void onTimeout();
    }

    public interface BLEScanListener {
        void onScanResultUpdate(ArrayList arg1);
    }

    class CallbackHandler extends Handler {
        public CallbackHandler(BLE bLE0, Looper looper0) {
        }

        @Override  // android.os.Handler
        public void handleMessage(Message message0) {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class LinkDataState extends Enum {
        private static final LinkDataState[] $VALUES;
        public static final enum LinkDataState ERROR;
        public static final enum LinkDataState NORMAL;

        static {
        }

        private LinkDataState(String s, int v) {
        }

        public static LinkDataState valueOf(String s) {
        }

        public static LinkDataState[] values() {
        }
    }

    public class bleRequest {
        public byte[] data;
        public long time;

        public bleRequest(BLE bLE0) {
        }
    }

    private static final String BLE_CONNECTED_ADDRESS;
    private static final String BLE_CONNECTED_DEVICE_TYPE;
    private final int BLT_TIMEOUT;
    private static final int CALLBACK_TIMEOUT;
    private static final boolean DEBUG;
    private static final String DEBUG_MESSAGE;
    private static final String ERROR_MESSAGE;
    private static final String LOGNAME;
    private static String MAC;
    private static final int MSG_CONNECTED;
    private static final int MSG_DISCONNECTED;
    private static final int MSG_RECONNECT_TIMEOUT;
    private static final int MSG_RECONNECT_WAITING;
    private static final int MSG_RETRY;
    private static final int MSG_TIMEOUT;
    private static final int MSG_WAITTING;
    private static final int RECONNECT_TIMEOUT_LONG;
    private static final int RECONNECT_TIMEOUT_SHORT;
    private static final int RETRY_WRITE_DESCRIPTOR;
    private static final int STATE_CONNECTED;
    private static final int STATE_CONNECTING;
    private static final int STATE_DISCONNECTED;
    private static final String TAG;
    String UUID_CHAR_READ;
    String UUID_CHAR_WRITE;
    String UUID_DESCRIPTOR_READ;
    public static String UUID_SERVICE;
    private CallbackHandler callbackHandler;
    private BLEDeviceConnectionCallback connectionCallback;
    private final Lock lock;
    private String mAddressOfOnGimbalDevice;
    private ScanResult mAutoConnectScanResult;
    private Timer mAutoScanTimer;
    private BLEListener mBLEListener;
    private static BluetoothAdapter mBluetoothAdapter;
    private String mBluetoothDeviceAddress;
    private BluetoothGatt mBluetoothGatt;
    private static volatile BluetoothManager mBluetoothManager;
    private volatile int mConnectionState;
    private static Context mContex;
    private DJIBLEDeviceType mCurDeviceType;
    private List mDefaultScanFilters;
    public static ArrayList mDevicesList;
    private final BluetoothGattCallback mGattCallback;
    private BluetoothGattService mGattService;
    private static final BLE mInstance;
    private boolean mIsAutoScanning;
    private boolean mIsScanningFromUser;
    private BluetoothAdapter.LeScanCallback mLeScanCallback;
    private LinkDataState mLinkStatus;
    private long mPreTime;
    private List mReconnectListeners;
    private Object mReconnectLock;
    private ScanCallback mScanCallback;
    private WeakReference mScanResultListener;
    private static BluetoothLeScanner mScanner;
    private int mSendBits;
    public int mSleepTime;
    private Object mTimerLock;
    private BluetoothGattCharacteristic mWriteCharacteristic;
    private volatile LinkedList procQueue;
    private Timer scanTimer;
    private int sendResult;
    private Timer stopTimer;

    static {
        BLE.mDevicesList = new ArrayList();
        BLE.mInstance = new BLE();
    }

    static boolean access$000(BLE bLE0, byte[] arr_b) {
        return bLE0.byteFilter(arr_b);
    }

    static int access$100(BLE bLE0) {
        return bLE0.mConnectionState;
    }

    static Context access$1000() {
    }

    static int access$102(BLE bLE0, int v) {
    }

    static BluetoothGattCallback access$1100(BLE bLE0) {
    }

    static void access$1200(BLE bLE0, String s) {
    }

    static boolean access$1300(BLE bLE0) {
    }

    static WeakReference access$1400(BLE bLE0) {
    }

    static boolean access$1500(BLE bLE0) {
    }

    static boolean access$1502(BLE bLE0, boolean z) {
    }

    static void access$1600(BLE bLE0, List list0) {
    }

    static boolean access$1700(BLE bLE0, boolean z) {
        return bLE0.findSystemConnectedDevice(z);
    }

    static BluetoothAdapter access$1800() {
    }

    static BluetoothManager access$1900() {
    }

    static void access$200(BLE bLE0, String s) {
    }

    static Timer access$2000(BLE bLE0) {
    }

    static boolean access$2100(BLE bLE0) {
    }

    static boolean access$2102(BLE bLE0, boolean z) {
    }

    static void access$2200(BLE bLE0, String s) {
    }

    static CallbackHandler access$2300(BLE bLE0) {
    }

    static void access$2400(BLE bLE0) {
    }

    static void access$2500(BLE bLE0) {
        bLE0.onDisconnected();
    }

    static BLEListener access$2600(BLE bLE0) {
    }

    static boolean access$2700(BLE bLE0) {
    }

    static BluetoothGattService access$2800(BLE bLE0) {
    }

    static BluetoothGattCharacteristic access$2900(BLE bLE0) {
    }

    static BluetoothGattCharacteristic access$2902(BLE bLE0, BluetoothGattCharacteristic bluetoothGattCharacteristic0) {
    }

    static String access$300(BLE bLE0) {
    }

    static void access$3000(BLE bLE0) {
    }

    static BLEDeviceConnectionCallback access$3100(BLE bLE0) {
        return bLE0.connectionCallback;
    }

    static void access$3200(BLE bLE0, BluetoothGatt bluetoothGatt0, int v, int v1) {
    }

    static void access$3300(BLE bLE0) {
    }

    static void access$3400(BLE bLE0) {
    }

    static BLEObject access$400(BLE bLE0, BluetoothDevice bluetoothDevice0, BLEEvent bLE$BLEEvent0, int v) {
        return bLE0.generateBleObject(bluetoothDevice0, bLE$BLEEvent0, v);
    }

    static ScanResult access$500(BLE bLE0) {
        return bLE0.mAutoConnectScanResult;
    }

    static ScanResult access$502(BLE bLE0, ScanResult scanResult0) {
    }

    static String access$602(BLE bLE0, String s) {
    }

    static void access$700(BLE bLE0) {
        bLE0.updateScanResultToListener();
    }

    static void access$800(BLE bLE0, BluetoothDevice bluetoothDevice0, int v) {
        bLE0.addDevice(bluetoothDevice0, v);
    }

    static BluetoothGatt access$900(BLE bLE0) {
    }

    static BluetoothGatt access$902(BLE bLE0, BluetoothGatt bluetoothGatt0) {
    }

    private void addDevice(BluetoothDevice bluetoothDevice0, int v) {
    }

    public boolean addRequestToQueue(bleRequest bLE$bleRequest0) {
    }

    private boolean byteFilter(byte[] arr_b) {
    }

    public void cancleAutoScan() {
    }

    public void cancleScan() {
    }

    public boolean checkGatt() {
        return BLE.mBluetoothAdapter == null ? false : this.mBluetoothGatt != null;
    }

    public void connect(String s, BLEDeviceConnectionCallback bLE$BLEDeviceConnectionCallback0) {
    }

    public boolean connect(String s) {

        class dji.midware.ble.BLE.7 implements Runnable {
            final BluetoothDevice val$device;

            dji.midware.ble.BLE.7(BLE bLE0, BluetoothDevice bluetoothDevice0) {
            }

            @Override
            public void run() {
            }
        }

    }

    private void countSendSpeed() {
    }

    public void destroy() {
    }

    public void disconnect() {
    }

    public void disconnect(BLEDeviceConnectionCallback bLE$BLEDeviceConnectionCallback0) {
    }

    public boolean enable() {
    }

    private boolean enableNotification() {

        class dji.midware.ble.BLE.8 implements Runnable {
            dji.midware.ble.BLE.8(BLE bLE0) {
            }

            @Override
            public void run() {
            }
        }

    }

    private void executeQueue() {
    }

    private boolean findSystemConnectedDevice(boolean z) {
        int v = BLE.mBluetoothAdapter.getProfileConnectionState(4);
        if(v == 2) {
            BLE.mBluetoothAdapter.getProfileProxy(BLE.mContex, new BluetoothProfile.ServiceListener(z) {
                final boolean val$connect;

                @Override  // android.bluetooth.BluetoothProfile$ServiceListener
                public void onServiceConnected(int v, BluetoothProfile bluetoothProfile0) {
                }

                @Override  // android.bluetooth.BluetoothProfile$ServiceListener
                public void onServiceDisconnected(int v) {
                }
            }, 4);
            return true;
        }
        DJILog.d("DJIBLE", "hid=" + v + " hid != BluetoothProfile.STATE_CONNECTED", new Object[0]);
        return false;
    }

    private BLEObject generateBleObject(BluetoothDevice bluetoothDevice0, BLEEvent bLE$BLEEvent0, int v) {
    }

    public String getAddress() {
        return this.mBluetoothDeviceAddress;
    }

    public String getAddressOnGimbalDevice() {
    }

    public static BLEObject getAutoConnectableOne(ArrayList arrayList0, boolean z) {
    }

    public int getConnectingStatus(String s) {
    }

    public String getCurConnectedName() {
    }

    public ArrayList getDevices() {
    }

    public static BLE getInstance() {
    }

    public String getLastConnectedAddress() {
    }

    public DJIBLEDeviceType getLastConnectedDeviceType() {
    }

    public String getNameofAddress(String s) {
    }

    public boolean init(BLEListener bLE$BLEListener0) {
    }

    private void initScanCallback() {

        class dji.midware.ble.BLE.1 extends ScanCallback {
            dji.midware.ble.BLE.1() {
                BLE.this = bLE0;
                super();
            }

            @Override  // android.bluetooth.le.ScanCallback
            public void onScanResult(int v, ScanResult scanResult0) {
            }
        }


        class dji.midware.ble.BLE.2 implements BluetoothAdapter.LeScanCallback {
            dji.midware.ble.BLE.2(BLE bLE0) {
            }

            @Override  // android.bluetooth.BluetoothAdapter$LeScanCallback
            public void onLeScan(BluetoothDevice bluetoothDevice0, int v, byte[] arr_b) {
            }
        }

    }

    public boolean isBusy() {
    }

    public boolean isConnected() {
    }

    public boolean isConnecting() {
    }

    public boolean isEnabled() {
    }

    public boolean isLinkError() {
    }

    private boolean isScanListenerAlive() {
    }

    public boolean isScanning() {
    }

    private void logD(String s) {
        DJILogHelper.getInstance().LOGD("DJIBLE", "DJIBLE DEBUG::" + s, "BLELog");
    }

    private void logE(String s) {
    }

    private void notifyReconnectConnected() {
    }

    private void notifyReconnectTimeout() {
    }

    private void onConnect(String s) {
    }

    private void onConnected(BluetoothGatt bluetoothGatt0, int v, int v1) {
    }

    private void onDisconnected() {
    }

    public boolean refreshDeviceCache() {
        BluetoothGatt bluetoothGatt0 = this.mBluetoothGatt;
        if(bluetoothGatt0 == null) {
            this.logE("mothod : refreshDeviceCache -> mBluetoothGatt == null");
        }
        else {
            try {
                Method method0 = bluetoothGatt0.getClass().getMethod("refresh");
                if(method0 != null) {
                    return ((Boolean)method0.invoke(this.mBluetoothGatt)).booleanValue();
                }
            }
            catch(Exception unused_ex) {
                DJILog.e("DJIBLE", "An exception occured while refreshing device", new Object[0]);
                return false;
            }
        }
        return false;
    }

    public void removeReconnectListener(BLEReconnectListener bLE$BLEReconnectListener0) {
    }

    public int sendNonBlockingWriteRequest(bleRequest bLE$bleRequest0) {
    }

    public static void setContext(Context context0) {
        BLE.mContex = context0;
        if(BLE.mBluetoothManager == null) {
            Class class0 = BLE.class;
            synchronized(class0) {
                BLE.mBluetoothManager = (BluetoothManager)BLE.mContex.getSystemService("bluetooth");
                if(BLE.mBluetoothManager == null) {
                    DJILogHelper.getInstance().LOGE("DJIBLE", "DJIBLE ERROR::mothod : setContext -> mBluetoothManager == null", "BLELog");
                    return;
                }
            }
        }
        BLE.mBluetoothAdapter = BLE.mBluetoothManager.getAdapter();
        if(BLE.mBluetoothAdapter == null) {
            DJILogHelper.getInstance().LOGE("DJIBLE", "DJIBLE ERROR::mothod : setContext -> mBluetoothAdapter == null", "BLELog");
        }
    }

    public void setCurDeviceType(DJIBLEDeviceType dJIBLEDeviceType0) {
    }

    public void setHighSpeedMode(boolean z) {
    }

    public void setScanResultListener(BLEScanListener bLE$BLEScanListener0) {
        this.mScanResultListener = new WeakReference(bLE$BLEScanListener0);
    }

    private void simplyScan(List list0) {
    }

    public void startAutoScan() {

        class dji.midware.ble.BLE.6 extends TimerTask {
            dji.midware.ble.BLE.6() {
                BLE.this = bLE0;
                super();
            }

            @Override
            public void run() {

                class dji.midware.ble.BLE.6.1 extends TimerTask {
                    dji.midware.ble.BLE.6.1() {
                        dji.midware.ble.BLE.6.this = bLE$60;
                        super();
                    }

                    @Override
                    public void run() {
                    }
                }

            }
        }

    }

    public void startScan(int v) {
        this.startScan(v, null);
    }

    public void startScan(int v, List list0) {

        class dji.midware.ble.BLE.4 extends TimerTask {
            final List val$finalFilters;

            dji.midware.ble.BLE.4(BLE bLE0, List list0) {
            }

            @Override
            public void run() {
            }
        }


        class dji.midware.ble.BLE.5 extends TimerTask {
            dji.midware.ble.BLE.5(BLE bLE0) {
            }

            @Override
            public void run() {
            }
        }

    }

    private void startSendtaskThread() {

        class dji.midware.ble.BLE.10 extends Thread {
            dji.midware.ble.BLE.10(BLE bLE0) {
            }

            @Override
            public void run() {
            }
        }

    }

    public void stopScan() {
    }

    private void stopUserScanTimer() {
        Object object0 = this.mTimerLock;
        synchronized(object0) {
            if(this.scanTimer != null) {
                this.scanTimer.cancel();
                this.mIsScanningFromUser = false;
            }
            if(this.stopTimer != null) {
                this.stopTimer.cancel();
            }
            return;
        }
    }

    public void tryReconnect(BLEReconnectListener bLE$BLEReconnectListener0) {

        class dji.midware.ble.BLE.11 implements BLEScanListener {
            dji.midware.ble.BLE.11(BLE bLE0) {
            }

            @Override  // dji.midware.ble.BLE$BLEScanListener
            public void onScanResultUpdate(ArrayList arrayList0) {
            }
        }

    }

    private void unpairDevice(BluetoothDevice bluetoothDevice0) {
        try {
            bluetoothDevice0.getClass().getMethod("removeBond", ((Class[])0)).invoke(bluetoothDevice0, ((Object[])0));
        }
        catch(Exception exception0) {
            DJILog.e("DJIBLE", exception0.getMessage(), new Object[0]);
        }
    }

    private void updateConnectingResult() {
        if(this.mConnectionState == 1) {
            if(BLE.mDevicesList.isEmpty()) {
                this.disconnect();
                DJIEventBusUtil.getDefault().post(BLEEvent.BLE_DEVICE_DISCONNECTED);
                return;
            }
            BLEObject bLEObject0 = this.generateBleObject(BLE.mBluetoothAdapter.getRemoteDevice(this.mBluetoothDeviceAddress), BLEEvent.BLE_DEVICE_DISCONNECTED, 0);
            if(!BLE.mDevicesList.contains(bLEObject0)) {
                DJILogHelper.getInstance().LOGD("DJIBLE", "timeout", false, true);
                this.disconnect();
                DJIEventBusUtil.getDefault().post(BLEEvent.BLE_DEVICE_DISCONNECTED);
            }
        }
    }

    private void updateScanResultToListener() {
    }

    public boolean writeCharacteristic(byte[] arr_b) {
    }

    public boolean writeCharacteristicNonBlock(byte[] arr_b) {
        if(this.procQueue == null) {
            return false;
        }
        bleRequest bLE$bleRequest0 = new bleRequest(this);
        bLE$bleRequest0.data = arr_b;
        bLE$bleRequest0.time = System.currentTimeMillis();
        this.addRequestToQueue(bLE$bleRequest0);
        return true;
    }

    class dji.midware.ble.BLE.9 extends BluetoothGattCallback {
        dji.midware.ble.BLE.9() {
            BLE.this = bLE0;
            super();
        }

        @Override  // android.bluetooth.BluetoothGattCallback
        public void onCharacteristicChanged(BluetoothGatt bluetoothGatt0, BluetoothGattCharacteristic bluetoothGattCharacteristic0) {
        }

        @Override  // android.bluetooth.BluetoothGattCallback
        public void onCharacteristicRead(BluetoothGatt bluetoothGatt0, BluetoothGattCharacteristic bluetoothGattCharacteristic0, int v) {
        }

        @Override  // android.bluetooth.BluetoothGattCallback
        public void onCharacteristicWrite(BluetoothGatt bluetoothGatt0, BluetoothGattCharacteristic bluetoothGattCharacteristic0, int v) {
        }

        @Override  // android.bluetooth.BluetoothGattCallback
        public void onConnectionStateChange(BluetoothGatt bluetoothGatt0, int v, int v1) {
        }

        @Override  // android.bluetooth.BluetoothGattCallback
        public void onDescriptorWrite(BluetoothGatt bluetoothGatt0, BluetoothGattDescriptor bluetoothGattDescriptor0, int v) {
        }

        @Override  // android.bluetooth.BluetoothGattCallback
        public void onServicesDiscovered(BluetoothGatt bluetoothGatt0, int v) {
            BLE.access$200(BLE.this, "onServicesDiscovered:" + v);
            if(v == 0) {
                int v1 = 0;
                for(Object object0: BLE.access$900(BLE.this).getServices()) {
                    v1 += ((BluetoothGattService)object0).getCharacteristics().size();
                }
                if(v1 == 0) {
                    BLE.access$2200(BLE.this, "mothod : onServicesDiscovered -> totalCharacteristics == 0");
                    BLE.this.tryReconnect(null);
                    return;
                }
                try {
                    Thread.sleep(200L);
                }
                catch(InterruptedException interruptedException0) {
                    interruptedException0.printStackTrace();
                }
                BLE.access$2700(BLE.this);
                if(BLE.access$2800(BLE.this) != null) {
                    BluetoothGattCharacteristic bluetoothGattCharacteristic0 = BLE.access$2800(BLE.this).getCharacteristic(UUID.fromString(BLE.this.UUID_CHAR_WRITE));
                    BLE.access$2902(BLE.this, bluetoothGattCharacteristic0);
                    if(BLE.access$2900(BLE.this) != null) {
                        BLE.access$2900(BLE.this).setWriteType(1);
                        return;
                    }
                    BLE.access$2200(BLE.this, "mothod : onServicesDiscovered -> mWriteCharacteristic == null");
                    return;
                }
                BLE.access$2200(BLE.this, "mothod : onServicesDiscovered -> mGattService == null");
            }
        }
    }

}


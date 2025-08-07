package dji.sdk.sdkmanager;

import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.midware.ble.BLE.BLEConnectionError;
import dji.midware.ble.BLE.BLEDeviceConnectionCallback;
import dji.midware.ble.BLE.BLEScanListener;
import dji.midware.ble.BluetoothLeService;
import java.util.ArrayList;
import java.util.List;

public class BluetoothProductConnector {
    public interface BluetoothDevicesListCallback {
        void onUpdate(List arg1);
    }

    private static final int SCAN_DURATION;
    private static final String TAG;
    private static BluetoothDevicesListCallback bluetoothDevicesListCallback;
    private static List devices;
    private BLEScanListener scanListener;
    private BluetoothLeService service;

    static List access$000() {
    }

    static BluetoothDevicesListCallback access$100() {
    }

    public void connect(BluetoothDevice bluetoothDevice0, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.sdk.sdkmanager.BluetoothProductConnector.2 implements BLEDeviceConnectionCallback {
            final CompletionCallback val$callback;

            dji.sdk.sdkmanager.BluetoothProductConnector.2(BluetoothProductConnector bluetoothProductConnector0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.midware.ble.BLE$BLEDeviceConnectionCallback
            public void onResult(BLEConnectionError bLE$BLEConnectionError0) {
            }
        }

    }

    public void destroy() {
    }

    public void disconnect(CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.sdk.sdkmanager.BluetoothProductConnector.3 implements BLEDeviceConnectionCallback {
            final CompletionCallback val$callback;

            dji.sdk.sdkmanager.BluetoothProductConnector.3(BluetoothProductConnector bluetoothProductConnector0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.midware.ble.BLE$BLEDeviceConnectionCallback
            public void onResult(BLEConnectionError bLE$BLEConnectionError0) {
            }
        }

    }

    private void init() {

        class dji.sdk.sdkmanager.BluetoothProductConnector.1 implements BLEScanListener {
            dji.sdk.sdkmanager.BluetoothProductConnector.1(BluetoothProductConnector bluetoothProductConnector0) {
            }

            @Override  // dji.midware.ble.BLE$BLEScanListener
            public void onScanResultUpdate(ArrayList arrayList0) {
            }
        }

    }

    public void searchBluetoothProducts(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setBluetoothDevicesListCallback(BluetoothDevicesListCallback bluetoothProductConnector$BluetoothDevicesListCallback0) {
    }

    public void stopSearchBluetoothProducts(CompletionCallback commonCallbacks$CompletionCallback0) {
        if(this.service != null && this.service.getBLE() != null && (this.service.getBLE().isScanning())) {
            this.service.getBLE().cancleScan();
        }
        if(commonCallbacks$CompletionCallback0 != null) {
            commonCallbacks$CompletionCallback0.onResult(null);
        }
    }
}


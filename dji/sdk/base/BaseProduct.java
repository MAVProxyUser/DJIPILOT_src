package dji.sdk.base;

import android.util.SparseArray;
import dji.common.product.Model;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.internal.DJIComponentIndexMapper.ComponentType;
import dji.internal.DJIComponentIndexMapper;
import dji.internal.airlink.WiFiLinkFoldingDrone;
import dji.internal.callback.CallbackThreadMgr;
import dji.internal.camera.BaseCamera;
import dji.internal.camera.GD610DualCamera;
import dji.internal.camera.GD610TripleCamera;
import dji.internal.camera.P4MCamera;
import dji.internal.camera.WM247Camera;
import dji.internal.camera.XT2Camera;
import dji.internal.diagnostics.Air1860DiagnosticsHandler;
import dji.internal.diagnostics.BatteryDiagnosticsHandler;
import dji.internal.diagnostics.BatteryValidatingDiagnosticHandler;
import dji.internal.diagnostics.CameraDiagnosticsHandler;
import dji.internal.diagnostics.CenterBoardDiagnosticsHandler;
import dji.internal.diagnostics.DiagnosticsHandlerUpdateObserver;
import dji.internal.diagnostics.FlightControllerOsdDiagnosticsHandler;
import dji.internal.diagnostics.FlightControllerSelfCheckDiagnosticsHandler;
import dji.internal.diagnostics.GimbalDiagnosticsHandler;
import dji.internal.diagnostics.HealthManagerDiagnosticsHandler;
import dji.internal.diagnostics.LightbridgeDiagnosticsHandler;
import dji.internal.diagnostics.RemoteControllerDiagnosticsHandler;
import dji.internal.diagnostics.VisionDiagnosticsHandler;
import dji.internal.util.ConnectivityUtil;
import dji.log.DJILog;
import dji.logic.manager.DJIUSBWifiSwitchManager;
import dji.midware.component.DJIComponentManager.BatteryBoxComponentType;
import dji.midware.component.DJIComponentManager.CameraComponentType;
import dji.midware.component.DJIComponentManager.GimbalComponentType;
import dji.midware.component.DJIComponentManager.PlatformType;
import dji.midware.component.DJIComponentManager;
import dji.midware.component.camera.DJICamHostIdHelper;
import dji.midware.util.DJIEventBusUtil;
import dji.sdk.accessory.AccessoryAggregation;
import dji.sdk.airlink.AirLink;
import dji.sdk.airlink.LightbridgeLink;
import dji.sdk.airlink.OcuSyncLink;
import dji.sdk.airlink.WiFiLink;
import dji.sdk.basestation.BaseStation;
import dji.sdk.battery.Battery;
import dji.sdk.batterybox.BatteryBox;
import dji.sdk.camera.Camera;
import dji.sdk.gimbal.Gimbal;
import dji.sdk.payload.Payload;
import dji.sdk.sdkmanager.DJISDKManager.SDKManagerCallback;
import dji.sdk.sdkmanager.DJISDKManager;
import dji.sdksharedlib.extension.CacheHelper;
import dji.sdksharedlib.extension.KeyHelper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public abstract class BaseProduct {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ComponentGroupKey extends Enum {
        private static final ComponentGroupKey[] $VALUES;
        public static final enum ComponentGroupKey BatteryGroup;
        public static final enum ComponentGroupKey CameraGroup;
        public static final enum ComponentGroupKey GimbalGroup;
        public static final enum ComponentGroupKey PayloadGroup;

        static {
        }

        private ComponentGroupKey(String s, int v) {
        }

        public static ComponentGroupKey valueOf(String s) {
        }

        public static ComponentGroupKey[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ComponentKey extends Enum {
        private static final ComponentKey[] $VALUES;
        public static final enum ComponentKey ACCESSORY_AGGREGATION;
        public static final enum ComponentKey AIR_LINK;
        public static final enum ComponentKey BASE_STATION;
        public static final enum ComponentKey BATTERY;
        public static final enum ComponentKey BATTERY_BOX;
        public static final enum ComponentKey CAMERA;
        public static final enum ComponentKey FLIGHT_CONTROLLER;
        public static final enum ComponentKey GIMBAL;
        public static final enum ComponentKey HAND_HELD_CONTROLLER;
        public static final enum ComponentKey MOBILE_REMOTE_CONTROLLER;
        public static final enum ComponentKey PAYLOAD;
        public static final enum ComponentKey REMOTE_CONTROLLER;

        static {
        }

        private ComponentKey(String s, int v) {
        }

        public static ComponentKey valueOf(String s) {
        }

        public static ComponentKey[] values() {
        }
    }

    private static final String TAG;
    private List batteries;
    protected List cameras;
    protected Map componentGroupMap;
    protected Map componentMap;
    private List diagnosticsHandlers;
    private DiagnosticsInformationCallback diagnosticsInformationCallback;
    protected List gimbals;
    private PlatformType lastPlatform;
    private Boolean lastPlatformIsWifiConnected;
    protected boolean needReloadBatteryList;
    protected boolean needReloadCameraList;
    protected boolean needReloadGimbalList;
    protected boolean needReloadPayloadList;
    protected List payloads;
    private SDKManagerCallback productListener;

    public BaseProduct(SDKManagerCallback dJISDKManager$SDKManagerCallback0) {
        this.needReloadCameraList = true;
        this.needReloadGimbalList = true;
        this.needReloadBatteryList = true;
        this.needReloadPayloadList = true;
        this.batteries = null;
        this.gimbals = null;
        this.cameras = null;
        this.payloads = null;
        this.productListener = dJISDKManager$SDKManagerCallback0;
        this.componentMap = new HashMap();
        this.componentGroupMap = new HashMap();
        DJIEventBusUtil.register(this);
        this.updateComponent(true);
        this.diagnosticsHandlers = new ArrayList();
        dji.sdk.base.BaseProduct.1 baseProduct$10 = new DiagnosticsHandlerUpdateObserver() {
            @Override  // dji.internal.diagnostics.DiagnosticsHandlerUpdateObserver
            public void onDiagnosisUpdate() {
            }
        };
        this.diagnosticsHandlers.add(new BatteryDiagnosticsHandler(baseProduct$10));
        this.diagnosticsHandlers.add(new CameraDiagnosticsHandler(baseProduct$10));
        if(DJICamHostIdHelper.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwww(DJIComponentManager.getInstance().dmC())) {
            this.diagnosticsHandlers.add(new CameraDiagnosticsHandler(baseProduct$10, 1));
            this.diagnosticsHandlers.add(new GimbalDiagnosticsHandler(baseProduct$10, 1));
        }
        this.diagnosticsHandlers.add(new CameraDiagnosticsHandler(baseProduct$10, 2));
        this.diagnosticsHandlers.add(new CenterBoardDiagnosticsHandler(baseProduct$10));
        FlightControllerSelfCheckDiagnosticsHandler flightControllerSelfCheckDiagnosticsHandler0 = new FlightControllerSelfCheckDiagnosticsHandler(baseProduct$10);
        this.diagnosticsHandlers.add(flightControllerSelfCheckDiagnosticsHandler0);
        this.diagnosticsHandlers.add(new FlightControllerOsdDiagnosticsHandler(flightControllerSelfCheckDiagnosticsHandler0, baseProduct$10));
        this.diagnosticsHandlers.add(new GimbalDiagnosticsHandler(baseProduct$10));
        this.diagnosticsHandlers.add(new LightbridgeDiagnosticsHandler(baseProduct$10));
        this.diagnosticsHandlers.add(new RemoteControllerDiagnosticsHandler(baseProduct$10));
        this.diagnosticsHandlers.add(new VisionDiagnosticsHandler(baseProduct$10));
        this.diagnosticsHandlers.add(new BatteryValidatingDiagnosticHandler(baseProduct$10));
        this.diagnosticsHandlers.add(new Air1860DiagnosticsHandler(baseProduct$10));
        this.diagnosticsHandlers.add(new HealthManagerDiagnosticsHandler(baseProduct$10));
        this.onCreateDiagnostics();
    }

    static List access$000(BaseProduct baseProduct0) {
    }

    static DiagnosticsInformationCallback access$100(BaseProduct baseProduct0) {
    }

    private void checkComponentWithIndex(ComponentKey baseProduct$ComponentKey0, Class class0, boolean z) {
    }

    private void checkComponentWithIndex(ComponentKey baseProduct$ComponentKey0, Class class0, boolean z, int v) {
        BaseComponent baseComponent1;
        BaseComponent baseComponent0 = this.componentMap.get(baseProduct$ComponentKey0) == null || v != ((BaseComponent)this.componentMap.get(baseProduct$ComponentKey0)).getIndex() ? null : ((BaseComponent)this.componentMap.get(baseProduct$ComponentKey0));
        ComponentGroupKey baseProduct$ComponentGroupKey0 = this.findGroupKeyByComponentKey(baseProduct$ComponentKey0);
        int v1 = 1;
        if(class0 == null) {
            if(baseProduct$ComponentGroupKey0 != null && this.componentGroupMap.get(baseProduct$ComponentGroupKey0) != null && ((SparseArray)this.componentGroupMap.get(baseProduct$ComponentGroupKey0)).get(v) != null) {
                baseComponent0 = (BaseComponent)((SparseArray)this.componentGroupMap.get(baseProduct$ComponentGroupKey0)).get(v);
            }
            v1 = 0;
        }
        else if(baseProduct$ComponentGroupKey0 == null) {
            if(baseComponent0 != null && baseComponent0.getClass() == class0) {
                v1 = 0;
            }
        }
        else if(this.componentGroupMap.get(baseProduct$ComponentGroupKey0) != null && ((SparseArray)this.componentGroupMap.get(baseProduct$ComponentGroupKey0)).get(v) != null) {
            baseComponent0 = (BaseComponent)((SparseArray)this.componentGroupMap.get(baseProduct$ComponentGroupKey0)).get(v);
            if(baseComponent0.getClass() == class0) {
                v1 = 0;
            }
        }
        if(v1 != 0) {
            try {
                baseComponent1 = this.createBaseComponent(class0, v);
            }
            catch(Exception exception0) {
                DJILog.e("BaseProduct", baseProduct$ComponentKey0.toString() + DJILog.exceptionToString(exception0), new Object[0]);
                return;
            }
            this.componentMap.put(baseProduct$ComponentKey0, baseComponent1);
            if(baseComponent0 != null) {
                this.destroyComponent(baseComponent0);
            }
            if(baseProduct$ComponentGroupKey0 != null) {
                if(this.componentGroupMap.get(baseProduct$ComponentGroupKey0) == null) {
                    SparseArray sparseArray0 = new SparseArray(2);
                    sparseArray0.put(v, baseComponent1);
                    this.componentGroupMap.put(baseProduct$ComponentGroupKey0, sparseArray0);
                }
                else {
                    ((SparseArray)this.componentGroupMap.get(baseProduct$ComponentGroupKey0)).put(v, baseComponent1);
                }
            }
            SDKManagerCallback dJISDKManager$SDKManagerCallback0 = this.productListener;
            if(dJISDKManager$SDKManagerCallback0 != null && (z)) {
                CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJISDKManager$SDKManagerCallback0, baseProduct$ComponentKey0, baseComponent0, baseComponent1);
                return;
            }
        }
        else if(baseComponent0 != null) {
            if(class0 == null) {
                DJILog.d("BaseProduct", "disconnected, use old Component: " + baseComponent0.getClass().getName() + " index" + baseComponent0.getIndex(), new Object[0]);
            }
            else {
                baseComponent0.init(v);
                DJILog.d("BaseProduct", "use old Component: " + baseComponent0.getClass().getName() + " index" + baseComponent0.getIndex(), new Object[0]);
            }
            baseComponent0.checkConnection();
        }
    }

    private BaseComponent createBaseComponent(Class class0, int v) throws Exception {
    }

    public void destroy() {
    }

    private void destroyComponent(BaseComponent baseComponent0) {
    }

    private ComponentGroupKey findGroupKeyByComponentKey(ComponentKey baseProduct$ComponentKey0) {
        if(ComponentKey.BATTERY == baseProduct$ComponentKey0) {
            return ComponentGroupKey.BatteryGroup;
        }
        if(ComponentKey.CAMERA == baseProduct$ComponentKey0) {
            return ComponentGroupKey.CameraGroup;
        }
        if(ComponentKey.GIMBAL == baseProduct$ComponentKey0) {
            return ComponentGroupKey.GimbalGroup;
        }
        return ComponentKey.PAYLOAD == baseProduct$ComponentKey0 ? ComponentGroupKey.PayloadGroup : null;
    }

    public AccessoryAggregation getAccessoryAggregation() {
    }

    public AirLink getAirLink() {
    }

    public List getBatteries() {
    }

    public Battery getBattery() {
    }

    public BatteryBox getBatteryBox() {
    }

    public Camera getCamera() {
    }

    public Camera getCameraWithComponentIndex(int v) {
    }

    public List getCameras() {
        List list0;
        synchronized(this) {
            if(this.cameras == null || (this.needReloadCameraList)) {
                SparseArray sparseArray0 = (SparseArray)this.componentGroupMap.get(ComponentGroupKey.CameraGroup);
                if(sparseArray0 != null) {
                    this.cameras = new ArrayList();
                    for(int v = 0; v < sparseArray0.size(); ++v) {
                        this.cameras.add(((Camera)sparseArray0.valueAt(v)));
                    }
                }
                this.needReloadCameraList = false;
            }
            list0 = this.cameras;
        }
        return list0;
    }

    public String getFirmwarePackageVersion() {
    }

    public Gimbal getGimbal() {
    }

    private Class getGimbalComponentClass(GimbalComponentType dJIComponentManager$GimbalComponentType0, PlatformType dJIComponentManager$PlatformType0, int v) {
    }

    public Model getModel() {
        return (Model)CacheHelper.AB("ModelName");
    }

    public abstract void getName(CompletionCallbackWith arg1);

    public Payload getPayload() {
    }

    public List getPayloads() {
    }

    public boolean isConnected() {
    }

    private void onCreateDiagnostics() {
    }

    private void onDestroyDiagnostics() {
    }

    public void onEvent3MainThread(DJISDKManager dJISDKManager0) {
    }

    public void setDiagnosticsInformationCallback(DiagnosticsInformationCallback dJIDiagnostics$DiagnosticsInformationCallback0) {
    }

    public abstract void setName(String arg1, CompletionCallback arg2);

    @Override
    public String toString() {
    }

    private void updateAccessory(boolean z) {
    }

    private void updateAirLink(boolean z) {
        AirLink airLink0;
        int v;
        PlatformType dJIComponentManager$PlatformType0 = DJIComponentManager.getInstance().dmC();
        boolean z1 = DJIUSBWifiSwitchManager.getInstance().diH();
        boolean z2 = true;
        if(this.lastPlatform == dJIComponentManager$PlatformType0) {
            v = dJIComponentManager$PlatformType0 == PlatformType.Spark && (this.lastPlatformIsWifiConnected == null || this.lastPlatformIsWifiConnected.booleanValue() != z1) ? 1 : 0;
        }
        else {
            v = 1;
        }
        BaseComponent baseComponent0 = (BaseComponent)this.componentMap.get(ComponentKey.AIR_LINK);
        if(v == 0 && baseComponent0 != null) {
            DJILog.d("BaseProduct", "use old Component: " + baseComponent0.getClass().getName() + " index" + baseComponent0.getIndex(), new Object[0]);
            baseComponent0.checkConnection();
            return;
        }
        switch(dji.sdk.base.BaseProduct.2.$SwitchMap$dji$midware$component$DJIComponentManager$PlatformType[dJIComponentManager$PlatformType0.ordinal()]) {
            case 5: {
                airLink0 = new AirLink(new WiFiLink(), null);
                break;
            }
            case 9: {
                airLink0 = new AirLink(new WiFiLink(), null);
                break;
            }
            case 10: {
                airLink0 = new AirLink(new WiFiLink(), null);
                break;
            }
            case 1: 
            case 2: 
            case 7: 
            case 8: 
            case 11: {
                airLink0 = new AirLink(null, new LightbridgeLink());
                break;
            }
            case 16: 
            case 18: 
            case 19: 
            case 21: {
                airLink0 = z1 ? new AirLink(new WiFiLinkFoldingDrone(), null) : new AirLink(null, new OcuSyncLink());
                break;
            }
            case 17: 
            case 22: {
                airLink0 = new AirLink(new WiFiLinkFoldingDrone(), null);
                break;
            }
            case 3: 
            case 4: 
            case 12: 
            case 13: 
            case 23: 
            case 24: 
            case 25: 
            case 27: {
                airLink0 = new AirLink(null, new LightbridgeLink());
                break;
            }
            case 28: 
            case 29: 
            case 30: {
                airLink0 = new AirLink(null, new LightbridgeLink());
                break;
            }
            case 14: 
            case 15: 
            case 20: 
            case 0x1F: 
            case 0x20: 
            case 33: 
            case 34: {
                airLink0 = new AirLink(null, new OcuSyncLink());
                break;
            }
            default: {
                airLink0 = null;
            }
        }
        if(airLink0 == null) {
            z2 = false;
        }
        ConnectivityUtil.isAirlinkConnected = z2;
        if(baseComponent0 != null) {
            baseComponent0.checkConnection();
            this.destroyComponent(baseComponent0);
        }
        this.componentMap.put(ComponentKey.AIR_LINK, airLink0);
        if(airLink0 == null) {
            DJILog.d("BaseProduct", " disconnected, null AirLink Component", new Object[0]);
        }
        else {
            DJILog.d("BaseProduct", "create new AirLink Component: " + airLink0.toString(), new Object[0]);
            if(z) {
                SDKManagerCallback dJISDKManager$SDKManagerCallback0 = this.productListener;
                if(dJISDKManager$SDKManagerCallback0 != null) {
                    CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJISDKManager$SDKManagerCallback0, ComponentKey.AIR_LINK, baseComponent0, airLink0);
                }
            }
        }
        this.lastPlatform = dJIComponentManager$PlatformType0;
        this.lastPlatformIsWifiConnected = Boolean.valueOf(z1);
    }

    private void updateBaseStation(boolean z) {
        boolean z1 = true;
        Class class0 = dji.sdk.base.BaseProduct.2.$SwitchMap$dji$midware$component$DJIComponentManager$BaseStationType[DJIComponentManager.getInstance().dmQ().ordinal()] == 1 ? BaseStation.class : null;
        if(class0 == null) {
            z1 = false;
        }
        ConnectivityUtil.isBaseStationConnected = z1;
        this.checkComponentWithIndex(ComponentKey.BASE_STATION, class0, z);
    }

    private void updateBattery(boolean z) {
    }

    private void updateBatteryBox(boolean z) {
        if(DJIComponentManager.getInstance().dmP() == BatteryBoxComponentType.SLOT_NUM_12) {
            Class class0 = BatteryBox.class;
            Boolean boolean0 = (Boolean)CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(KeyHelper.getBatteryBoxKey(0, "Connection"));
            if(boolean0 != null && (boolean0.booleanValue())) {
                this.checkComponentWithIndex(ComponentKey.BATTERY_BOX, class0, z, 0);
            }
        }
    }

    private void updateCamera(boolean z) {
        this.needReloadCameraList = true;
        SparseArray sparseArray0 = DJIComponentManager.getInstance().dmH();
        if(sparseArray0 != null && sparseArray0.size() > 0) {
            for(int v = sparseArray0.size() - 1; v >= 0; --v) {
                int v1 = sparseArray0.keyAt(v);
                int v2 = DJIComponentIndexMapper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v1, ComponentType.CAMERA);
                CameraComponentType dJIComponentManager$CameraComponentType0 = DJIComponentManager.getInstance().Ir(v1);
                Class class0 = null;
                if(dJIComponentManager$CameraComponentType0 != CameraComponentType.None) {
                    switch(dji.sdk.base.BaseProduct.2.$SwitchMap$dji$midware$component$DJIComponentManager$CameraComponentType[dJIComponentManager$CameraComponentType0.ordinal()]) {
                        case 1: {
                            class0 = GD610DualCamera.class;
                            break;
                        }
                        case 2: {
                            class0 = GD610TripleCamera.class;
                            break;
                        }
                        case 3: {
                            class0 = P4MCamera.class;
                            break;
                        }
                        case 4: {
                            class0 = WM247Camera.class;
                            break;
                        }
                        default: {
                            class0 = BaseCamera.class;
                        }
                    }
                }
                if(CameraComponentType.WM245DualLightCamera == dJIComponentManager$CameraComponentType0) {
                    this.checkComponentWithIndex(ComponentKey.CAMERA, XT2Camera.class, z, 2);
                }
                else if(CameraComponentType.XT2 == dJIComponentManager$CameraComponentType0) {
                    this.checkComponentWithIndex(ComponentKey.CAMERA, XT2Camera.class, z, 2);
                }
                this.checkComponentWithIndex(ComponentKey.CAMERA, class0, z, v2);
            }
        }
    }

    private void updateComponent(boolean z) {
    }

    private void updateFlightController(boolean z) {
    }

    private void updateGimbal(boolean z) {
    }

    private void updateHandHeld(boolean z) {
    }

    private void updateMobileRemoteController(boolean z) {
    }

    private void updatePayload(boolean z) {
    }

    private void updateRemoteController(boolean z) {
    }

    class dji.sdk.base.BaseProduct.2 {
        static final int[] $SwitchMap$dji$midware$component$DJIComponentManager$BaseStationType;
        static final int[] $SwitchMap$dji$midware$component$DJIComponentManager$CameraComponentType;
        static final int[] $SwitchMap$dji$midware$component$DJIComponentManager$GimbalComponentType;
        static final int[] $SwitchMap$dji$midware$component$DJIComponentManager$PlatformType;
        static final int[] $SwitchMap$dji$midware$component$DJIComponentManager$RcComponentType;

        static {
        }
    }

}


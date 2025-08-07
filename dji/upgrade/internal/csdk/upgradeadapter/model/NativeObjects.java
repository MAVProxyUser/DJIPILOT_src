package dji.upgrade.internal.csdk.upgradeadapter.model;

import dji.midware.upgradeComponent.DJIUpgradeModelType;
import java.util.ArrayList;
import java.util.HashMap;

public class NativeObjects {
    public interface ComponentUpgradeStateCallback {
        void onCallback(int arg1, int arg2, String arg3, int arg4);
    }

    public interface ComponentVersionCheckHandle {
        void onCallback(long arg1, int arg2, int arg3, int arg4, String arg5, String arg6, int arg7, int arg8);
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ComponentVersionCheckState extends Enum {
        public static final enum ComponentVersionCheckState NeedForceUpgrade;
        public static final enum ComponentVersionCheckState NeedUpgrade;
        public static final enum ComponentVersionCheckState NoNeedUpgrade;
        public static final enum ComponentVersionCheckState UnKnown;
        private int data;
        private static final ComponentVersionCheckState[] nfR;

        static {
        }

        private ComponentVersionCheckState(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static ComponentVersionCheckState find(int v) {
        }

        public int value() {
        }

        public static ComponentVersionCheckState valueOf(String s) {
        }

        public static ComponentVersionCheckState[] values() {
            return (ComponentVersionCheckState[])ComponentVersionCheckState.nfR.clone();
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ComponentVersionFetchState extends Enum {
        public static final enum ComponentVersionFetchState Failed;
        public static final enum ComponentVersionFetchState FetchingVersion;
        public static final enum ComponentVersionFetchState Init;
        public static final enum ComponentVersionFetchState Success;
        private int data;
        private static final ComponentVersionFetchState[] nfS;

        static {
        }

        private ComponentVersionFetchState(String s, int v, int v1) {
            super(s, v);
            this.data = v1;
        }

        public boolean _equals(int v) {
        }

        public static ComponentVersionFetchState find(int v) {
        }

        public int value() {
            return this.data;
        }

        public static ComponentVersionFetchState valueOf(String s) {
        }

        public static ComponentVersionFetchState[] values() {
        }
    }

    public interface DataLinkReverseCallbackHandle {
        void onCallback(boolean arg1, long arg2);
    }

    public interface DownloadProcessCallbackHandle {
        void onCallback(int arg1, int arg2, float arg3, int arg4);
    }

    public interface FetchReleaseNoteCallback {
        void onResult(String arg1, String arg2, String arg3, int arg4);
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class FirmwareDownloadProcessState extends Enum {
        public static final enum FirmwareDownloadProcessState DownloadFailed;
        public static final enum FirmwareDownloadProcessState DownloadSuccess;
        public static final enum FirmwareDownloadProcessState Downloading;
        public static final enum FirmwareDownloadProcessState Init;
        private int data;
        private static final FirmwareDownloadProcessState[] nfT;

        static {
        }

        private FirmwareDownloadProcessState(String s, int v, int v1) {
            super(s, v);
            this.data = v1;
        }

        public boolean _equals(int v) {
            return this.data == v;
        }

        public static FirmwareDownloadProcessState find(int v) {
        }

        public int value() {
        }

        public static FirmwareDownloadProcessState valueOf(String s) {
        }

        public static FirmwareDownloadProcessState[] values() {
            return (FirmwareDownloadProcessState[])FirmwareDownloadProcessState.nfT.clone();
        }
    }

    public interface NativeCommonCallbackWith {
        void onFailure(int arg1);

        void onSuccess(Object arg1);
    }

    public interface NativeCompletionCallback {
        void onResult(Object arg1);
    }

    public interface NativeComponentCompletionCallback {
        void onResult(Object arg1, int arg2);
    }

    public interface UpgradeComponentCallbackHandle {
        void onCallback(long arg1, int arg2, int arg3, int arg4);
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class UpgradeComponentChangeState extends Enum {
        public static final enum UpgradeComponentChangeState Add;
        public static final enum UpgradeComponentChangeState Remove;
        public static final enum UpgradeComponentChangeState Unknown;
        private int data;
        private static final UpgradeComponentChangeState[] nfU;

        static {
        }

        private UpgradeComponentChangeState(String s, int v, int v1) {
            super(s, v);
            this.data = v1;
        }

        public boolean _equals(int v) {
        }

        public static UpgradeComponentChangeState find(int v) {
            UpgradeComponentChangeState nativeObjects$UpgradeComponentChangeState0 = UpgradeComponentChangeState.Unknown;
            for(int v1 = 0; v1 < UpgradeComponentChangeState.values().length; ++v1) {
                if(UpgradeComponentChangeState.values()[v1]._equals(v)) {
                    return UpgradeComponentChangeState.values()[v1];
                }
            }
            return nativeObjects$UpgradeComponentChangeState0;
        }

        public int value() {
        }

        public static UpgradeComponentChangeState valueOf(String s) {
        }

        public static UpgradeComponentChangeState[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class UpgradeComponentDynamicState extends Enum {
        public static final enum UpgradeComponentDynamicState None;
        public static final enum UpgradeComponentDynamicState Normal;
        public static final enum UpgradeComponentDynamicState Removed;
        public static final enum UpgradeComponentDynamicState Unknown;
        private static final UpgradeComponentDynamicState[] nfV;

        static {
            UpgradeComponentDynamicState.None = new UpgradeComponentDynamicState("None", 0);
            UpgradeComponentDynamicState.Normal = new UpgradeComponentDynamicState("Normal", 1);
            UpgradeComponentDynamicState.Removed = new UpgradeComponentDynamicState("Removed", 2);
            UpgradeComponentDynamicState.Unknown = new UpgradeComponentDynamicState("Unknown", 3);
            UpgradeComponentDynamicState.nfV = new UpgradeComponentDynamicState[]{UpgradeComponentDynamicState.None, UpgradeComponentDynamicState.Normal, UpgradeComponentDynamicState.Removed, UpgradeComponentDynamicState.Unknown};
        }

        private UpgradeComponentDynamicState(String s, int v) {
            super(s, v);
        }

        public static UpgradeComponentDynamicState valueOf(String s) {
        }

        public static UpgradeComponentDynamicState[] values() {
            return (UpgradeComponentDynamicState[])UpgradeComponentDynamicState.nfV.clone();
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class UpgradeComponentProductType extends Enum {
        private static final UpgradeComponentProductType[] $VALUES;
        public static final enum UpgradeComponentProductType AircraftMavic2Enterprise;
        public static final enum UpgradeComponentProductType AircraftMavic2EnterpriseDualLight;
        public static final enum UpgradeComponentProductType AircraftMavicAir;
        public static final enum UpgradeComponentProductType AircraftMavicPro2;
        public static final enum UpgradeComponentProductType AircraftMavicWM160;
        public static final enum UpgradeComponentProductType AircraftP4P;
        public static final enum UpgradeComponentProductType AircraftPM430;
        public static final enum UpgradeComponentProductType BatteryBoxPM430;
        public static final enum UpgradeComponentProductType CameraGD610;
        public static final enum UpgradeComponentProductType CameraHASSELBLADLENS;
        public static final enum UpgradeComponentProductType CameraHASSELBLADMainBoard;
        public static final enum UpgradeComponentProductType DRTKPM430;
        public static final enum UpgradeComponentProductType GimbalGD620;
        public static final enum UpgradeComponentProductType MavicAirDBWithRC;
        public static final enum UpgradeComponentProductType MavicPro2SerialDB;
        public static final enum UpgradeComponentProductType Other;
        public static final enum UpgradeComponentProductType PM430DBWithRC;
        public static final enum UpgradeComponentProductType RCMavic2240RCSpringboardEnterprise;
        public static final enum UpgradeComponentProductType RCMavic2Enterprise;
        public static final enum UpgradeComponentProductType RCMavic2EnterprisePigeon;
        public static final enum UpgradeComponentProductType RCMavicAir;
        public static final enum UpgradeComponentProductType RCMavicPro2;
        public static final enum UpgradeComponentProductType RCMavicPro2Pigeon;
        public static final enum UpgradeComponentProductType RCMavicWM160;
        public static final enum UpgradeComponentProductType RCP4P;
        public static final enum UpgradeComponentProductType RCPM430;
        public static final enum UpgradeComponentProductType SkyPort2;
        public static final enum UpgradeComponentProductType Unknown;
        public static final enum UpgradeComponentProductType WM160DBWithRC;
        private int data;

        static {
        }

        private UpgradeComponentProductType(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static UpgradeComponentProductType find(int v) {
            UpgradeComponentProductType nativeObjects$UpgradeComponentProductType0 = UpgradeComponentProductType.Unknown;
            for(int v1 = 0; v1 < UpgradeComponentProductType.values().length; ++v1) {
                if(UpgradeComponentProductType.values()[v1]._equals(v)) {
                    return UpgradeComponentProductType.values()[v1];
                }
            }
            return nativeObjects$UpgradeComponentProductType0;
        }

        public static UpgradeComponentProductType getByFCModelType(DJIUpgradeModelType dJIUpgradeModelType0) {
        }

        public static UpgradeComponentProductType getByMainAndExternalModelType(DJIUpgradeModelType dJIUpgradeModelType0, DJIUpgradeModelType dJIUpgradeModelType1) {
            UpgradeComponentProductType nativeObjects$UpgradeComponentProductType0 = UpgradeComponentProductType.Unknown;
            if(dJIUpgradeModelType0 == DJIUpgradeModelType.PM430RC) {
                if(dJIUpgradeModelType1 == DJIUpgradeModelType.PM430BatteryBox) {
                    return UpgradeComponentProductType.BatteryBoxPM430;
                }
                return dJIUpgradeModelType1 == DJIUpgradeModelType.PM430DRTK ? UpgradeComponentProductType.DRTKPM430 : nativeObjects$UpgradeComponentProductType0;
            }
            return nativeObjects$UpgradeComponentProductType0;
        }

        public static UpgradeComponentProductType getByRCAndFCModelType(DJIUpgradeModelType dJIUpgradeModelType0, DJIUpgradeModelType dJIUpgradeModelType1) {
        }

        public static int getUpgradeComponentTypeIntValue(UpgradeComponentProductType nativeObjects$UpgradeComponentProductType0) {
        }

        public int value() {
        }

        public static UpgradeComponentProductType valueOf(String s) {
        }

        public static UpgradeComponentProductType[] values() {
        }
    }

    public class UpgradeFirmwareSubModuleProgressMsg {
        public float bcx;
        public int errorCode;
        public int moduleId;
        public int moduleType;
        public int nfW;
        public int nfX;
        final NativeObjects nfY;
        public String version;

        public UpgradeFirmwareSubModuleProgressMsg(NativeObjects nativeObjects0) {
        }
    }

    public interface UpgradeProcessCallbackHandle {
        void onCallback(long arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, float arg9, float arg10, int arg11);
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class UpgradeProcessStartType extends Enum {
        public static final enum UpgradeProcessStartType InConsistent;
        public static final enum UpgradeProcessStartType Normal;
        public static final enum UpgradeProcessStartType Recover;
        public static final enum UpgradeProcessStartType UnKnown;
        private int data;
        private static final UpgradeProcessStartType[] nfZ;

        static {
        }

        private UpgradeProcessStartType(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static UpgradeProcessStartType find(int v) {
        }

        public int value() {
        }

        public static UpgradeProcessStartType valueOf(String s) {
        }

        public static UpgradeProcessStartType[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class UpgradeProcessState extends Enum {
        public static final enum UpgradeProcessState Init;
        public static final enum UpgradeProcessState TransferEnd;
        public static final enum UpgradeProcessState TransferFailed;
        public static final enum UpgradeProcessState TransferSuccess;
        public static final enum UpgradeProcessState Transferring;
        public static final enum UpgradeProcessState UpgradeFailed;
        public static final enum UpgradeProcessState UpgradeSuccess;
        public static final enum UpgradeProcessState Upgrading;
        private int data;
        private static final UpgradeProcessState[] nga;

        static {
        }

        private UpgradeProcessState(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static UpgradeProcessState find(int v) {
            UpgradeProcessState nativeObjects$UpgradeProcessState0 = UpgradeProcessState.Init;
            for(int v1 = 0; v1 < UpgradeProcessState.values().length; ++v1) {
                if(UpgradeProcessState.values()[v1]._equals(v)) {
                    return UpgradeProcessState.values()[v1];
                }
            }
            return nativeObjects$UpgradeProcessState0;
        }

        public int value() {
            return this.data;
        }

        public static UpgradeProcessState valueOf(String s) {
        }

        public static UpgradeProcessState[] values() {
        }
    }

    public interface UpgradePushStateCallbackHandle {
        void onCallback(long arg1, int arg2, int arg3, int arg4, int arg5, float arg6);
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class UpgradeStatePushComponentType extends Enum {
        public static final enum UpgradeStatePushComponentType Aircraft;
        public static final enum UpgradeStatePushComponentType BatteryBox;
        public static final enum UpgradeStatePushComponentType Camera;
        public static final enum UpgradeStatePushComponentType Gimbal;
        public static final enum UpgradeStatePushComponentType RC;
        public static final enum UpgradeStatePushComponentType Unknown;
        private int data;
        private static final UpgradeStatePushComponentType[] ngb;

        static {
        }

        private UpgradeStatePushComponentType(String s, int v, int v1) {
            super(s, v);
            this.data = v1;
        }

        public boolean _equals(int v) {
        }

        public static UpgradeStatePushComponentType find(int v) {
            UpgradeStatePushComponentType nativeObjects$UpgradeStatePushComponentType0 = UpgradeStatePushComponentType.Unknown;
            for(int v1 = 0; v1 < UpgradeStatePushComponentType.values().length; ++v1) {
                if(UpgradeStatePushComponentType.values()[v1]._equals(v)) {
                    return UpgradeStatePushComponentType.values()[v1];
                }
            }
            return nativeObjects$UpgradeStatePushComponentType0;
        }

        public int value() {
        }

        public static UpgradeStatePushComponentType valueOf(String s) {
        }

        public static UpgradeStatePushComponentType[] values() {
        }
    }

    public interface UpgradeSubModulesFirmwareInformationHandle {
        void onCallback(int arg1, String[] arg2);
    }

    public interface UpgradeSubModulesProcessCallbackHandle {
        void onCallback(long arg1, int arg2, int arg3, String[] arg4);
    }

    public static final HashMap ExternalUpgradComponents;

    static {
    }

    public static final String getUpgradeComponentComposeId(UpgradeComponentProductType nativeObjects$UpgradeComponentProductType0, int v) {
    }

    final class dji.upgrade.internal.csdk.upgradeadapter.model.NativeObjects.1 extends HashMap {

        class dji.upgrade.internal.csdk.upgradeadapter.model.NativeObjects.1.1 extends ArrayList {
            dji.upgrade.internal.csdk.upgradeadapter.model.NativeObjects.1.1(dji.upgrade.internal.csdk.upgradeadapter.model.NativeObjects.1 nativeObjects$10) {
            }
        }

    }


    class dji.upgrade.internal.csdk.upgradeadapter.model.NativeObjects.2 {
        static final int[] gCH;
        static final int[] nfQ;

        static {
            dji.upgrade.internal.csdk.upgradeadapter.model.NativeObjects.2.gCH = new int[UpgradeComponentProductType.values().length];
            try {
                dji.upgrade.internal.csdk.upgradeadapter.model.NativeObjects.2.gCH[UpgradeComponentProductType.AircraftP4P.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.upgrade.internal.csdk.upgradeadapter.model.NativeObjects.2.gCH[UpgradeComponentProductType.AircraftMavicAir.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.upgrade.internal.csdk.upgradeadapter.model.NativeObjects.2.gCH[UpgradeComponentProductType.AircraftMavic2Enterprise.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.upgrade.internal.csdk.upgradeadapter.model.NativeObjects.2.gCH[UpgradeComponentProductType.AircraftMavic2EnterpriseDualLight.ordinal()] = 4;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.upgrade.internal.csdk.upgradeadapter.model.NativeObjects.2.gCH[UpgradeComponentProductType.AircraftMavicPro2.ordinal()] = 5;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.upgrade.internal.csdk.upgradeadapter.model.NativeObjects.2.gCH[UpgradeComponentProductType.AircraftMavicWM160.ordinal()] = 6;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.upgrade.internal.csdk.upgradeadapter.model.NativeObjects.2.gCH[UpgradeComponentProductType.AircraftPM430.ordinal()] = 7;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.upgrade.internal.csdk.upgradeadapter.model.NativeObjects.2.gCH[UpgradeComponentProductType.RCP4P.ordinal()] = 8;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.upgrade.internal.csdk.upgradeadapter.model.NativeObjects.2.gCH[UpgradeComponentProductType.RCMavicAir.ordinal()] = 9;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.upgrade.internal.csdk.upgradeadapter.model.NativeObjects.2.gCH[UpgradeComponentProductType.RCMavicPro2.ordinal()] = 10;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.upgrade.internal.csdk.upgradeadapter.model.NativeObjects.2.gCH[UpgradeComponentProductType.RCMavicPro2Pigeon.ordinal()] = 11;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.upgrade.internal.csdk.upgradeadapter.model.NativeObjects.2.gCH[UpgradeComponentProductType.RCMavic2Enterprise.ordinal()] = 12;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.upgrade.internal.csdk.upgradeadapter.model.NativeObjects.2.gCH[UpgradeComponentProductType.RCMavic2EnterprisePigeon.ordinal()] = 13;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.upgrade.internal.csdk.upgradeadapter.model.NativeObjects.2.gCH[UpgradeComponentProductType.RCMavic2240RCSpringboardEnterprise.ordinal()] = 14;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.upgrade.internal.csdk.upgradeadapter.model.NativeObjects.2.gCH[UpgradeComponentProductType.RCMavicWM160.ordinal()] = 15;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.upgrade.internal.csdk.upgradeadapter.model.NativeObjects.2.gCH[UpgradeComponentProductType.RCPM430.ordinal()] = 16;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.upgrade.internal.csdk.upgradeadapter.model.NativeObjects.2.gCH[UpgradeComponentProductType.MavicAirDBWithRC.ordinal()] = 17;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.upgrade.internal.csdk.upgradeadapter.model.NativeObjects.2.gCH[UpgradeComponentProductType.MavicPro2SerialDB.ordinal()] = 18;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.upgrade.internal.csdk.upgradeadapter.model.NativeObjects.2.gCH[UpgradeComponentProductType.WM160DBWithRC.ordinal()] = 19;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.upgrade.internal.csdk.upgradeadapter.model.NativeObjects.2.gCH[UpgradeComponentProductType.PM430DBWithRC.ordinal()] = 20;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.upgrade.internal.csdk.upgradeadapter.model.NativeObjects.2.gCH[UpgradeComponentProductType.BatteryBoxPM430.ordinal()] = 21;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.upgrade.internal.csdk.upgradeadapter.model.NativeObjects.2.gCH[UpgradeComponentProductType.DRTKPM430.ordinal()] = 22;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.upgrade.internal.csdk.upgradeadapter.model.NativeObjects.2.gCH[UpgradeComponentProductType.CameraGD610.ordinal()] = 23;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.upgrade.internal.csdk.upgradeadapter.model.NativeObjects.2.gCH[UpgradeComponentProductType.GimbalGD620.ordinal()] = 24;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.upgrade.internal.csdk.upgradeadapter.model.NativeObjects.2.gCH[UpgradeComponentProductType.SkyPort2.ordinal()] = 25;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            dji.upgrade.internal.csdk.upgradeadapter.model.NativeObjects.2.nfQ = new int[DJIUpgradeModelType.values().length];
            try {
                dji.upgrade.internal.csdk.upgradeadapter.model.NativeObjects.2.nfQ[DJIUpgradeModelType.WM230AC.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.upgrade.internal.csdk.upgradeadapter.model.NativeObjects.2.nfQ[DJIUpgradeModelType.WM240AC.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.upgrade.internal.csdk.upgradeadapter.model.NativeObjects.2.nfQ[DJIUpgradeModelType.WM245AC.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.upgrade.internal.csdk.upgradeadapter.model.NativeObjects.2.nfQ[DJIUpgradeModelType.WM246AC.ordinal()] = 4;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.upgrade.internal.csdk.upgradeadapter.model.NativeObjects.2.nfQ[DJIUpgradeModelType.WM160AC.ordinal()] = 5;
            }
            catch(NoSuchFieldError unused_ex) {
            }
        }
    }

}


package dji.sdk.base;

import dji.common.healthmanager.DeviceHealthInformation;
import java.util.List;

public class DJIDiagnostics {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class DJIDiagnosticsType extends Enum {
        private static final DJIDiagnosticsType[] $VALUES;
        public static final enum DJIDiagnosticsType AIR1860;
        public static final enum DJIDiagnosticsType BATTERY;
        public static final enum DJIDiagnosticsType CAMERA;
        public static final enum DJIDiagnosticsType CENTER_BOARD;
        public static final enum DJIDiagnosticsType DEVICE_HEALTH_INFORMATION;
        public static final enum DJIDiagnosticsType FLIGHT_CONTROLLER;
        public static final enum DJIDiagnosticsType GIMBAL;
        public static final enum DJIDiagnosticsType LIGHTBRIDGE;
        public static final enum DJIDiagnosticsType ON_SCREEN_DISPLAY;
        public static final enum DJIDiagnosticsType OTHER;
        public static final enum DJIDiagnosticsType REMOTE_CONTROLLER;
        public static final enum DJIDiagnosticsType RTK;
        public static final enum DJIDiagnosticsType VISION;
        private int value;

        static {
        }

        private DJIDiagnosticsType(String s, int v, int v1) {
        }

        public static DJIDiagnosticsType find(int v) {
        }

        public int getValue() {
        }

        public static DJIDiagnosticsType valueOf(String s) {
        }

        public static DJIDiagnosticsType[] values() {
        }
    }

    public interface DiagnosticsInformationCallback {
        void onUpdate(List arg1);
    }

    private final int code;
    private final int componentIndex;
    private DeviceHealthInformation healthInformation;
    private final String reason;
    private final String solution;
    private int subCode;
    private DJIDiagnosticsType type;

    public DJIDiagnostics(DJIDiagnosticsType dJIDiagnostics$DJIDiagnosticsType0, int v, int v1, String s, String s1) {
    }

    public DJIDiagnostics(DJIDiagnosticsType dJIDiagnostics$DJIDiagnosticsType0, int v, int v1, String s, String s1, int v2) {
    }

    public DJIDiagnostics(DJIDiagnosticsType dJIDiagnostics$DJIDiagnosticsType0, int v, int v1, String s, String s1, int v2, DeviceHealthInformation deviceHealthInformation0) {
    }

    public DJIDiagnostics(DJIDiagnosticsType dJIDiagnostics$DJIDiagnosticsType0, int v, String s, String s1) {
    }

    public DJIDiagnostics(DJIDiagnosticsType dJIDiagnostics$DJIDiagnosticsType0, int v, String s, String s1, int v1) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public int getCode() {
    }

    public int getComponentIndex() {
    }

    public DeviceHealthInformation getHealthInformation() {
        return this.healthInformation;
    }

    public String getReason() {
        return this.reason;
    }

    public String getSolution() {
    }

    public int getSubCode() {
    }

    public DJIDiagnosticsType getType() {
    }

    @Override
    public int hashCode() {
    }

    @Override
    public String toString() {
    }
}


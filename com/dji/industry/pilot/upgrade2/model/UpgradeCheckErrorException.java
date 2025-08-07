package com.dji.industry.pilot.upgrade2.model;

public class UpgradeCheckErrorException extends Throwable {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ErrorType extends Enum {
        public static final enum ErrorType BATTERY_WITH_ERROR;
        public static final enum ErrorType DEVICE_DISCONNECT;
        public static final enum ErrorType FIRMWARE_NOT_EXISTS;
        public static final enum ErrorType LOW_BATTERY;
        public static final enum ErrorType MOTOR_RUNNING;
        public static final enum ErrorType NO_NETWORK;
        public static final enum ErrorType SPACE_NOT_ENOUGH;
        public static final enum ErrorType USING_MOBILE_NETWORK;
        private static final ErrorType[] gBT;

        static {
            ErrorType.DEVICE_DISCONNECT = new ErrorType("DEVICE_DISCONNECT", 0);
            ErrorType.LOW_BATTERY = new ErrorType("LOW_BATTERY", 1);
            ErrorType.MOTOR_RUNNING = new ErrorType("MOTOR_RUNNING", 2);
            ErrorType.NO_NETWORK = new ErrorType("NO_NETWORK", 3);
            ErrorType.USING_MOBILE_NETWORK = new ErrorType("USING_MOBILE_NETWORK", 4);
            ErrorType.FIRMWARE_NOT_EXISTS = new ErrorType("FIRMWARE_NOT_EXISTS", 5);
            ErrorType.BATTERY_WITH_ERROR = new ErrorType("BATTERY_WITH_ERROR", 6);
            ErrorType.SPACE_NOT_ENOUGH = new ErrorType("SPACE_NOT_ENOUGH", 7);
            ErrorType.gBT = new ErrorType[]{ErrorType.DEVICE_DISCONNECT, ErrorType.LOW_BATTERY, ErrorType.MOTOR_RUNNING, ErrorType.NO_NETWORK, ErrorType.USING_MOBILE_NETWORK, ErrorType.FIRMWARE_NOT_EXISTS, ErrorType.BATTERY_WITH_ERROR, ErrorType.SPACE_NOT_ENOUGH};
        }

        private ErrorType(String s, int v) {
        }

        public static ErrorType valueOf(String s) {
        }

        public static ErrorType[] values() {
        }
    }

    private ErrorType mErrorType;

    public UpgradeCheckErrorException(ErrorType upgradeCheckErrorException$ErrorType0) {
    }

    public UpgradeCheckErrorException(ErrorType upgradeCheckErrorException$ErrorType0, String s) {
    }

    public ErrorType getErrorType() {
    }

    @Override
    public String toString() {
    }
}


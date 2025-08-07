package dji.sdk.dataprotection;

import dji.common.error.DJIError;

public class DataProtectionError extends DJIError {
    public static final DataProtectionError lDU;
    public static final DataProtectionError lDV;
    public static final DataProtectionError lDW;
    public static final DataProtectionError lDX;

    static {
        DataProtectionError.lDU = new DataProtectionError("Cannot authorize this type data.");
        DataProtectionError.lDV = new DataProtectionError("Cannot remove authorization for this type data.");
        DataProtectionError.lDW = new DataProtectionError("Do not have authorization for hardware information .");
        DataProtectionError.lDX = new DataProtectionError("Do not have enough authorization to access data.");
    }

    private DataProtectionError(String s) {
        super(s);
    }
}


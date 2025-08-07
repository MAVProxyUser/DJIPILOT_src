package dji.internal.version;

import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.config.P3.ProductType;
import dji.midware.data.manager.P3.DJIProductManager;

public class DJIDeviceVersion {
    private static final String TAG;
    public DeviceType deviceType;
    public String firmware;
    public int moduleId;
    public long version;
    public String versionStr;

    public DJIDeviceVersion(String s) {
        this.firmware = null;
        this.deviceType = null;
        this.moduleId = -1;
        this.version = -1L;
        this.versionStr = null;
        this.setFirmware(s);
    }

    public DJIDeviceVersion(String s, String s1) {
        this.firmware = null;
        this.deviceType = null;
        this.moduleId = -1;
        this.version = -1L;
        this.versionStr = null;
        this.setFirmware(s);
        this.setVersion(s1);
    }

    public void setFirmware(String s) {
    }

    public void setVersion(String s) {
        this.versionStr = s;
        String[] arr_s = s.split("\\.");
        if(this.deviceType == DeviceType.CAMERA) {
            switch(this.moduleId) {
                case 0: 
                case 1: {
                    break;
                }
                default: {
                    goto label_10;
                }
            }
            if(DJIProductManager.getInstance().dpo() == ProductType.litchiC && Long.parseLong(arr_s[0]) == 2L) {
                this.version = Long.parseLong(arr_s[0]) * 0x100L * 0x100L * 0x100L + Long.parseLong(arr_s[1]) * 0x100L * 0x100L + Long.parseLong((arr_s[2] + arr_s[3]));
                return;
            }
            this.version = Long.parseLong(arr_s[0]) * 0x100L * 0x100L * 0x100L + Long.parseLong(arr_s[1]) * 0x100L * 0x100L + Long.parseLong(arr_s[2]) * 0x100L + Long.parseLong(arr_s[3]);
            return;
        }
    label_10:
        this.version = Long.parseLong(arr_s[0]) * 0x100L * 0x100L * 0x100L + Long.parseLong(arr_s[1]) * 0x100L * 0x100L + Long.parseLong(arr_s[2]) * 0x100L + Long.parseLong(arr_s[3]);
    }

    @Override
    public String toString() {
    }
}


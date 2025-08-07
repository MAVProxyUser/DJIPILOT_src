package dji.upgrade.component.firmware.model;

import dji.common.error.DJIError;
import dji.common.product.Model;

public interface CacheDeviceFirmwareCheckInfo {
    Model bNK();

    String dGc();

    String eeA();

    String eeB();

    UpgradeFirmwareState eez();

    DJIError getError();
}


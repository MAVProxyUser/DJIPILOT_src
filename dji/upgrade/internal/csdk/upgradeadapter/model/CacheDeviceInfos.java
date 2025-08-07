package dji.upgrade.internal.csdk.upgradeadapter.model;

import dji.common.product.Model;
import dji.midware.upgradeComponent.DJIUpgradeModelType;

public class CacheDeviceInfos {
    public UpgradeComponentProductType componentProductType;
    public String enforceString;
    public String firmwareVersion;
    public DJIUpgradeModelType modelType;
    public Model productModel;

    // String Decryptor: 1 succeeded, 0 failed
    @Override
    public String toString() {
    }
}


package dji.upgrade.component.firmware.model;

public interface UpgradeFirmwareInformation {
    String eeH();

    String eeI();

    long getFileSize();

    String getVersion();
}


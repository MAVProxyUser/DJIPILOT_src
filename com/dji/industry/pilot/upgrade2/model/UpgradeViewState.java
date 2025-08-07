package com.dji.industry.pilot.upgrade2.model;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class UpgradeViewState extends Enum {
    public static final enum UpgradeViewState CHECKING;
    public static final enum UpgradeViewState DOWNLOADING;
    public static final enum UpgradeViewState DOWNLOAD_FAIL;
    public static final enum UpgradeViewState DOWNLOAD_START;
    public static final enum UpgradeViewState DOWNLOAD_SUCCESS;
    public static final enum UpgradeViewState IDEL;
    public static final enum UpgradeViewState INITIALIZING;
    public static final enum UpgradeViewState NEED_FORCE_UPGRADE;
    public static final enum UpgradeViewState NEED_UPGRADE;
    public static final enum UpgradeViewState NOT_SUPPORT_UPGRADE;
    public static final enum UpgradeViewState PRODUCT_CONNECT_CLOSE;
    public static final enum UpgradeViewState PRODUCT_CONNECT_OK;
    public static final enum UpgradeViewState TRANSFERRING;
    public static final enum UpgradeViewState TRANSFER_FAILED;
    public static final enum UpgradeViewState TRANSFER_SUCCESS;
    public static final enum UpgradeViewState UNKNOWN;
    public static final enum UpgradeViewState UPGRADE_FAIL;
    public static final enum UpgradeViewState UPGRADE_START;
    public static final enum UpgradeViewState UPGRADE_SUCCESS;
    public static final enum UpgradeViewState UPGRADING;
    public static final enum UpgradeViewState UP_TO_DATE;
    private static final UpgradeViewState[] gBW;

    static {
    }

    private UpgradeViewState(String s, int v) {
        super(s, v);
    }

    public static UpgradeViewState valueOf(String s) {
        return (UpgradeViewState)Enum.valueOf(UpgradeViewState.class, s);
    }

    public static UpgradeViewState[] values() {
    }
}


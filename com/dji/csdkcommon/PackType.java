package com.dji.csdkcommon;

import dji.midware.data.config.P3.CmdSet;
import dji.midware.interfaces.CmdIdInterface;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class PackType extends Enum {
    public static final enum PackType CheckMd5AndUpgrade;
    public static final enum PackType CommonFileTransfer;
    public static final enum PackType DownloadActionConfig;
    public static final enum PackType DownloadInitInfo;
    public static final enum PackType DownloadWaypointMission;
    public static final enum PackType EnterUpgradeModeAndGetInfo;
    public static final enum PackType EnterUpgradeModeRequest;
    public static final enum PackType FirmwareDataReceiveRequest;
    public static final enum PackType FirmwareDataTransfer;
    public static final enum PackType FirmwareDataTransferFinish;
    public static final enum PackType GetBreakPointInfo;
    public static final enum PackType GetDeviceFile;
    public static final enum PackType GetGlobalCruiseSpeed;
    public static final enum PackType GetMaxWaypointCount;
    public static final enum PackType GetPrecisePhotoFreeDisk;
    public static final enum PackType GetStorageActionStartEndIndex;
    public static final enum PackType GetStorageWaypointStartEndIndex;
    public static final enum PackType GetSupportSetTimeUnit;
    public static final enum PackType GetVersion;
    public static final enum PackType GetWaypoint2InterruptStatus;
    public static final enum PackType GetWaypointVersionInfo;
    public static final enum PackType InitWaypointMission;
    public static final enum PackType InterruptRecoverMission;
    public static final enum PackType MissionEventDataInfoPush;
    public static final enum PackType MissionStateDataInfoPush;
    public static final enum PackType NegotiateUpgradeInfo;
    public static final enum PackType OFDMPushLowFreqOsd;
    public static final enum PackType OFDMPushOsd;
    public static final enum PackType OperatePrecisePhotoFile;
    public static final enum PackType PauseResumeWaypointMission;
    public static final enum PackType QueryDeviceState;
    public static final enum PackType RebootDevice;
    public static final enum PackType SetClimbCircleInfo;
    public static final enum PackType SetGlobalCruiseSpeed;
    public static final enum PackType StartStopWaypointMission;
    public static final enum PackType TrafficControl;
    public static final enum PackType UNKNOWN;
    public static final enum PackType UpgradeDeviceRegister;
    public static final enum PackType UpgradeSetAction;
    public static final enum PackType UpgradeStatePush;
    public static final enum PackType UpgradeTransferRegister;
    public static final enum PackType UploadActionConfig;
    public static final enum PackType UploadWaypointsInfo;
    private static volatile PackType[] bVG;
    private static final PackType[] bVH;
    private CmdIdInterface mCmdId;
    private CmdSet mCmdSet;
    private boolean mHasResultCode;
    private int mValue;

    static {
    }

    private PackType(String s, int v, int v1, CmdSet cmdSet0, CmdIdInterface cmdIdInterface0) {
    }

    private PackType(String s, int v, int v1, CmdSet cmdSet0, CmdIdInterface cmdIdInterface0, boolean z) {
    }

    public static PackType findByCmd(int v, int v1) {
    }

    public static PackType findByValue(int v) {
    }

    public CmdIdInterface getCmdId() {
    }

    public CmdSet getCmdSet() {
    }

    public int getValue() {
    }

    public boolean hasResultCode() {
    }

    public static PackType valueOf(String s) {
        return (PackType)Enum.valueOf(PackType.class, s);
    }

    public static PackType[] values() {
        return (PackType[])PackType.bVH.clone();
    }
}


package dji.midware.data.config.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.CmdIdInterface;

public class CmdIdFlyc extends DJICmdSetBase {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class CmdIdType extends Enum implements CmdIdInterface {
        public static final enum CmdIdType A2PushCommom;
        public static final enum CmdIdType CancelFollowMeMission;
        public static final enum CmdIdType CancelHotPointMission;
        public static final enum CmdIdType Detection;
        public static final enum CmdIdType DownloadWayPointMissionMsg;
        public static final enum CmdIdType DownloadWayPointMsgByIndex;
        public static final enum CmdIdType EIDSwitch;
        public static final enum CmdIdType EnableUnlimitAreas;
        public static final enum CmdIdType ExecFly;
        public static final enum CmdIdType ExternalManagerMotor;
        public static final enum CmdIdType FaultInject;
        public static final enum CmdIdType FollowMeMissionSwitch;
        public static final enum CmdIdType FormatDataRecorder;
        public static final enum CmdIdType FunctionControl;
        public static final enum CmdIdType GetAreaCode;
        public static final enum CmdIdType GetBatteryGroupsSingleInfo;
        public static final enum CmdIdType GetEIDMessage;
        public static final enum CmdIdType GetFsAction;
        public static final enum CmdIdType GetHPMaxAngularVelocity;
        public static final enum CmdIdType GetIoc;
        public static final enum CmdIdType GetLimits;
        public static final enum CmdIdType GetNewFlyforbidArea;
        public static final enum CmdIdType GetOnboardFChannelOutputValue;
        public static final enum CmdIdType GetParamInfoByHash;
        public static final enum CmdIdType GetParamInfoByIndex;
        public static final enum CmdIdType GetParamsByHash;
        public static final enum CmdIdType GetParamsByIndex;
        public static final enum CmdIdType GetPlaneName;
        public static final enum CmdIdType GetPowerParam;
        public static final enum CmdIdType GetPushActiveRequest;
        public static final enum CmdIdType GetPushAgpsState;
        public static final enum CmdIdType GetPushAvoid;
        public static final enum CmdIdType GetPushAvoidParam;
        public static final enum CmdIdType GetPushCommon;
        public static final enum CmdIdType GetPushDeformStatus;
        public static final enum CmdIdType GetPushFaultInject;
        public static final enum CmdIdType GetPushFlightRecord;
        public static final enum CmdIdType GetPushFlyForbidStatus;
        public static final enum CmdIdType GetPushFlycInstallError;
        public static final enum CmdIdType GetPushGoHomeCountDown;
        public static final enum CmdIdType GetPushGpsSnr;
        public static final enum CmdIdType GetPushHome;
        public static final enum CmdIdType GetPushLedStatus;
        public static final enum CmdIdType GetPushLimitState;
        public static final enum CmdIdType GetPushOnBoardRecv;
        public static final enum CmdIdType GetPushParamsByHash;
        public static final enum CmdIdType GetPushParamsByIndex;
        public static final enum CmdIdType GetPushRTKLocationData;
        public static final enum CmdIdType GetPushRequestLimitUpdate;
        public static final enum CmdIdType GetPushSensorState;
        public static final enum CmdIdType GetPushSmartBattery;
        public static final enum CmdIdType GetPushUnlimitAreas;
        public static final enum CmdIdType GetPushWayPointMissionCurrentEvent;
        public static final enum CmdIdType GetPushWayPointMissionInfo;
        public static final enum CmdIdType GetSetVerPhone;
        public static final enum CmdIdType GetSetWarningAreaEnable;
        public static final enum CmdIdType GetVoltageWarnning;
        public static final enum CmdIdType GetWaypointInterruption;
        public static final enum CmdIdType HotPointMissionDownload;
        public static final enum CmdIdType HotPointMissionSwitch;
        public static final enum CmdIdType HotPointResetCamera;
        public static final enum CmdIdType HotPointResetParams;
        public static final enum CmdIdType HotPointResetRadius;
        public static final enum CmdIdType InitializeOnboardFChannel;
        public static final enum CmdIdType JoyStick;
        public static final enum CmdIdType NavigationSwitch;
        public static final enum CmdIdType NoeMissionPauseOrResume;
        public static final enum CmdIdType Other;
        public static final enum CmdIdType PackPushInfo;
        public static final enum CmdIdType PushForbidDataInfos;
        public static final enum CmdIdType PushRedundancyStatus;
        public static final enum CmdIdType RTKSwitch;
        public static final enum CmdIdType RedundancyStatus;
        public static final enum CmdIdType RegisterExternalMotorError;
        public static final enum CmdIdType ResetParamsByHash;
        public static final enum CmdIdType ResetParamsByIndex;
        public static final enum CmdIdType SendAgpsData;
        public static final enum CmdIdType SendGpsInfo;
        public static final enum CmdIdType SendGpsToFlyc;
        public static final enum CmdIdType SendOnlineAGPSData;
        public static final enum CmdIdType SetActiveResult;
        public static final enum CmdIdType SetAndGetRedundancyIMUIndex;
        public static final enum CmdIdType SetBatteryValidStste;
        public static final enum CmdIdType SetDate;
        public static final enum CmdIdType SetEscEcho;
        public static final enum CmdIdType SetFlightIdleSpeed;
        public static final enum CmdIdType SetFlyForbidArea;
        public static final enum CmdIdType SetFlyForbidAreaData;
        public static final enum CmdIdType SetFlyforbidData;
        public static final enum CmdIdType SetFsAction;
        public static final enum CmdIdType SetHaveCheckedStruct;
        public static final enum CmdIdType SetHomePoint;
        public static final enum CmdIdType SetIoc;
        public static final enum CmdIdType SetLimits;
        public static final enum CmdIdType SetMotorForceDisable;
        public static final enum CmdIdType SetOnboardFChannelOutputValue;
        public static final enum CmdIdType SetParamsByHash;
        public static final enum CmdIdType SetParamsByIndex;
        public static final enum CmdIdType SetPlaneName;
        public static final enum CmdIdType SetPushGpsSnr;
        public static final enum CmdIdType SetPushParams;
        public static final enum CmdIdType SetRTKState;
        public static final enum CmdIdType SetReadFlyDataMode;
        public static final enum CmdIdType SetSendOnBoard;
        public static final enum CmdIdType SetTimeZone;
        public static final enum CmdIdType SetVoltageWarnning;
        public static final enum CmdIdType SimCommand;
        public static final enum CmdIdType SimGetParams;
        public static final enum CmdIdType SimParams;
        public static final enum CmdIdType SimRc;
        public static final enum CmdIdType SimScan;
        public static final enum CmdIdType SimStatus;
        public static final enum CmdIdType SmartLowBatteryAck;
        public static final enum CmdIdType StartFollowMeWithInfo;
        public static final enum CmdIdType StartHotPointMissionWithInfo;
        public static final enum CmdIdType StartIoc;
        public static final enum CmdIdType StartNoeMission;
        public static final enum CmdIdType StopIoc;
        public static final enum CmdIdType StopNoeMission;
        public static final enum CmdIdType SubscribePack;
        public static final enum CmdIdType UnregisterExternalMotorError;
        public static final enum CmdIdType UnsubscribePack;
        public static final enum CmdIdType UpdateFlyforbidArea;
        public static final enum CmdIdType UploadUnlimitAreas;
        public static final enum CmdIdType UploadWayPointMissionMsg;
        public static final enum CmdIdType UploadWayPointMsgByIndex;
        public static final enum CmdIdType WayPointMissionPauseOrResume;
        public static final enum CmdIdType WayPointMissionSetIdleSpeed;
        public static final enum CmdIdType WayPointMissionSwitch;
        private Class cls;
        private int data;
        private DataBase dataBase;
        private boolean isBlock;
        private boolean isMix;
        private boolean isNeedCcode;
        private static CmdIdType[] kdj;
        private static final CmdIdType[] kdk;

        static {
        }

        private CmdIdType(String s, int v, int v1) {
        }

        private CmdIdType(String s, int v, int v1, boolean z) {
        }

        private CmdIdType(String s, int v, int v1, boolean z, Class class0) {
        }

        private CmdIdType(String s, int v, int v1, boolean z, boolean z1, Class class0) {
        }

        private CmdIdType(String s, int v, int v1, boolean z, boolean z1, boolean z2, Class class0) {
        }

        public boolean _equals(int v) {
        }

        public static CmdIdType find(int v) {
        }

        @Override  // dji.midware.interfaces.CmdIdInterface
        public DataBase getDataBase() {
        }

        @Override  // dji.midware.interfaces.CmdIdInterface
        public Class getDataModel() {
        }

        @Override  // dji.midware.interfaces.CmdIdInterface
        public boolean isBlock() {
        }

        @Override  // dji.midware.interfaces.CmdIdInterface
        public boolean isMix() {
        }

        @Override  // dji.midware.interfaces.CmdIdInterface
        public boolean isNeedCcode() {
        }

        @Override  // dji.midware.interfaces.CmdIdInterface
        public int value() {
        }

        public static CmdIdType valueOf(String s) {
        }

        public static CmdIdType[] values() {
        }
    }

    @Override  // dji.midware.data.config.P3.DJICmdSetBase
    public String Illllllllllllllllllll(int v, int v1, int v2) {
        return this.cr(v, v2);
    }

    public String cr(int v, int v1) {
        return DataUtil.getDataModelName(DeviceType.find(v).toString(), CmdIdType.find(v1).toString());
    }

    @Override  // dji.midware.data.config.P3.DJICmdSetBase
    public CmdIdInterface[] doO() {
        return CmdIdType.values();
    }
}


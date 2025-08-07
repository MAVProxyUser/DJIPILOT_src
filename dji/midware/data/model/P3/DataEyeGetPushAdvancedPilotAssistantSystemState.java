package dji.midware.data.model.P3;

import dji.midware.data.model.base.DJICommonDataBase;

public class DataEyeGetPushAdvancedPilotAssistantSystemState extends DJICommonDataBase {
    private static final short APAS_WORK_CONDITION_BINOCULAR_DEEP_IMAGE_INVALID_MASK;
    private static final short APAS_WORK_CONDITION_FLIGHT_CONTROLLER_SUB_MODULE_UNSATISTIED_MASK;
    private static final short APAS_WORK_CONDITION_IS_ON_AIR_MASK;
    private static final short APAS_WORK_CONDITION_IS_ON_LIMIT_AREA_BOUNDARIES_MASK;
    private static final short APAS_WORK_CONDITION_OTHER_NAVIGATION_MODULES_WORK_MASK;
    private static final short APAS_WORK_CONDITION_POSITION_SPEED_INVALID_MASK;
    private static DataEyeGetPushAdvancedPilotAssistantSystemState INSTANCE;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    private short getConditions() {
        return (short)(((Short)this.get(2, 1, Short.class)));
    }

    public static DataEyeGetPushAdvancedPilotAssistantSystemState getInstance() {
        DataEyeGetPushAdvancedPilotAssistantSystemState dataEyeGetPushAdvancedPilotAssistantSystemState0;
        Class class0 = DataEyeGetPushAdvancedPilotAssistantSystemState.class;
        synchronized(class0) {
            if(DataEyeGetPushAdvancedPilotAssistantSystemState.INSTANCE == null) {
                DataEyeGetPushAdvancedPilotAssistantSystemState.INSTANCE = new DataEyeGetPushAdvancedPilotAssistantSystemState();
            }
            dataEyeGetPushAdvancedPilotAssistantSystemState0 = DataEyeGetPushAdvancedPilotAssistantSystemState.INSTANCE;
        }
        return dataEyeGetPushAdvancedPilotAssistantSystemState0;
    }

    public boolean isAPASOn() {
    }

    public boolean isAPASWorking() {
    }

    public boolean isBinocularDeepImageInvalid() {
    }

    public boolean isFlightControllerSubModuleUnsatisfied() {
        return (this.getConditions() & 2) != 0;
    }

    public boolean isNotOnAir() {
    }

    public boolean isOnLimitAreaBoundaries() {
    }

    public boolean isPositionSpeedInvalid() {
    }

    public boolean otherNavigationModulesWork() {
        return (this.getConditions() & 4) != 0;
    }
}


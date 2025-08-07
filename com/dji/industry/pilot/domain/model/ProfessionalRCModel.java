package com.dji.industry.pilot.domain.model;

public class ProfessionalRCModel {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ButtonIDEnum extends Enum {
        public static final enum ButtonIDEnum APER;
        public static final enum ButtonIDEnum BA;
        public static final enum ButtonIDEnum BB;
        public static final enum ButtonIDEnum BC;
        public static final enum ButtonIDEnum BD;
        public static final enum ButtonIDEnum BE;
        public static final enum ButtonIDEnum BF;
        public static final enum ButtonIDEnum BG;
        public static final enum ButtonIDEnum BH;
        public static final enum ButtonIDEnum C1;
        public static final enum ButtonIDEnum C2;
        public static final enum ButtonIDEnum C3;
        public static final enum ButtonIDEnum C4;
        public static final enum ButtonIDEnum ISO;
        public static final enum ButtonIDEnum LD;
        public static final enum ButtonIDEnum LW;
        public static final enum ButtonIDEnum Menu;
        public static final enum ButtonIDEnum RD;
        public static final enum ButtonIDEnum RW;
        public static final enum ButtonIDEnum SET;
        public static final enum ButtonIDEnum SHUT;
        public static final enum ButtonIDEnum TD;
        public static final enum ButtonIDEnum UNKNOWN;
        private static final ButtonIDEnum[] dnI;

        static {
        }

        private ButtonIDEnum(String s, int v) {
        }

        public static ButtonIDEnum find(int v) {
        }

        public static ButtonIDEnum find(String s) {
            ButtonIDEnum[] arr_professionalRCModel$ButtonIDEnum = ButtonIDEnum.values();
            for(int v = 0; v < arr_professionalRCModel$ButtonIDEnum.length; ++v) {
                if(arr_professionalRCModel$ButtonIDEnum[v].toString().equals(s)) {
                    return arr_professionalRCModel$ButtonIDEnum[v];
                }
            }
            return null;
        }

        public static int findIndex(ButtonIDEnum professionalRCModel$ButtonIDEnum0) {
            ButtonIDEnum[] arr_professionalRCModel$ButtonIDEnum = ButtonIDEnum.values();
            for(int v = 0; v < arr_professionalRCModel$ButtonIDEnum.length; ++v) {
                if(arr_professionalRCModel$ButtonIDEnum[v] == professionalRCModel$ButtonIDEnum0) {
                    return v;
                }
            }
            return -1;
        }

        public static ButtonIDEnum valueOf(String s) {
        }

        public static ButtonIDEnum[] values() {
        }
    }

    public static class Event {
        private ProfessionalRCFunctionIDEnum dnJ;
        private ButtonIDEnum dnK;
        private ProfessionalRCEventType dnL;
        private int dnM;
        private int dnN;
        private int dnO;
        private int dnP;

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ButtonIDEnum professionalRCModel$ButtonIDEnum0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProfessionalRCEventType professionalRCModel$ProfessionalRCEventType0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProfessionalRCFunctionIDEnum professionalRCModel$ProfessionalRCFunctionIDEnum0) {
        }

        public int aqA() {
        }

        public int aqB() {
        }

        public int aqC() {
            return this.dnP;
        }

        public ProfessionalRCFunctionIDEnum aqw() {
        }

        public ButtonIDEnum aqx() {
            return this.dnK;
        }

        public ProfessionalRCEventType aqy() {
        }

        public int aqz() {
        }

        @Override
        public boolean equals(Object object0) {
        }

        @Override
        public int hashCode() {
        }

        public void mp(int v) {
        }

        public void mq(int v) {
        }

        public void mr(int v) {
        }

        public void ms(int v) {
        }

        @Override
        public String toString() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ProfessionalRCEventType extends Enum {
        public static final enum ProfessionalRCEventType CLICK;
        public static final enum ProfessionalRCEventType CLICK_DOWN;
        public static final enum ProfessionalRCEventType CLICK_UP;
        public static final enum ProfessionalRCEventType LONG_CLICK;
        public static final enum ProfessionalRCEventType ROTATE;
        private static final ProfessionalRCEventType[] dnQ;

        static {
        }

        private ProfessionalRCEventType(String s, int v) {
            super(s, v);
        }

        public static ProfessionalRCEventType valueOf(String s) {
        }

        public static ProfessionalRCEventType[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ProfessionalRCFunctionIDEnum extends Enum {
        public static final enum ProfessionalRCFunctionIDEnum AEMFSwitch;
        public static final enum ProfessionalRCFunctionIDEnum AFMF;
        public static final enum ProfessionalRCFunctionIDEnum AeLock;
        public static final enum ProfessionalRCFunctionIDEnum Apeture;
        public static final enum ProfessionalRCFunctionIDEnum Battery;
        public static final enum ProfessionalRCFunctionIDEnum CUSTOM0;
        public static final enum ProfessionalRCFunctionIDEnum CUSTOM1;
        public static final enum ProfessionalRCFunctionIDEnum CUSTOM2;
        public static final enum ProfessionalRCFunctionIDEnum CUSTOM3;
        public static final enum ProfessionalRCFunctionIDEnum CUSTOM4;
        public static final enum ProfessionalRCFunctionIDEnum CUSTOM5;
        public static final enum ProfessionalRCFunctionIDEnum CUSTOM6;
        public static final enum ProfessionalRCFunctionIDEnum CUSTOM7;
        public static final enum ProfessionalRCFunctionIDEnum CUSTOM8;
        public static final enum ProfessionalRCFunctionIDEnum CUSTOM9;
        public static final enum ProfessionalRCFunctionIDEnum CameraSetting;
        public static final enum ProfessionalRCFunctionIDEnum CameraZoom;
        public static final enum ProfessionalRCFunctionIDEnum CenterFocus;
        public static final enum ProfessionalRCFunctionIDEnum CenterMetering;
        public static final enum ProfessionalRCFunctionIDEnum ClearRoute;
        public static final enum ProfessionalRCFunctionIDEnum CloseDownVPS;
        public static final enum ProfessionalRCFunctionIDEnum CloseFrontAss;
        public static final enum ProfessionalRCFunctionIDEnum CloseRadarMap;
        public static final enum ProfessionalRCFunctionIDEnum CloseTips;
        public static final enum ProfessionalRCFunctionIDEnum CompositionMode;
        public static final enum ProfessionalRCFunctionIDEnum EnterGSMode;
        public static final enum ProfessionalRCFunctionIDEnum ExitFixWing;
        public static final enum ProfessionalRCFunctionIDEnum ExitGSMode;
        public static final enum ProfessionalRCFunctionIDEnum FixWing;
        public static final enum ProfessionalRCFunctionIDEnum FlyExp;
        public static final enum ProfessionalRCFunctionIDEnum Focus;
        public static final enum ProfessionalRCFunctionIDEnum FocusPeaking;
        public static final enum ProfessionalRCFunctionIDEnum ForceMapSwitch;
        public static final enum ProfessionalRCFunctionIDEnum ForeArm;
        public static final enum ProfessionalRCFunctionIDEnum FpvPitch;
        public static final enum ProfessionalRCFunctionIDEnum FullScreen;
        public static final enum ProfessionalRCFunctionIDEnum GetGimbalControl;
        public static final enum ProfessionalRCFunctionIDEnum GimbalCenter;
        public static final enum ProfessionalRCFunctionIDEnum GimbalDirec;
        public static final enum ProfessionalRCFunctionIDEnum GimbalExp;
        public static final enum ProfessionalRCFunctionIDEnum GimbalMode;
        public static final enum ProfessionalRCFunctionIDEnum GimbalPitchYawCenter;
        public static final enum ProfessionalRCFunctionIDEnum GimbalRecenter;
        public static final enum ProfessionalRCFunctionIDEnum GimbalRoll;
        public static final enum ProfessionalRCFunctionIDEnum GridLine;
        public static final enum ProfessionalRCFunctionIDEnum Histogram;
        public static final enum ProfessionalRCFunctionIDEnum ISO;
        public static final enum ProfessionalRCFunctionIDEnum IndexShutterISOSwitch;
        public static final enum ProfessionalRCFunctionIDEnum LiveViewExpand;
        public static final enum ProfessionalRCFunctionIDEnum MapSwitch;
        public static final enum ProfessionalRCFunctionIDEnum MenuSetting;
        public static final enum ProfessionalRCFunctionIDEnum Navigation;
        public static final enum ProfessionalRCFunctionIDEnum Navigation1;
        public static final enum ProfessionalRCFunctionIDEnum Navigation2;
        public static final enum ProfessionalRCFunctionIDEnum OTHER;
        public static final enum ProfessionalRCFunctionIDEnum OnBoardInterfaceFour;
        public static final enum ProfessionalRCFunctionIDEnum OnBoardInterfaceOne;
        public static final enum ProfessionalRCFunctionIDEnum OnBoardInterfaceThree;
        public static final enum ProfessionalRCFunctionIDEnum OnBoardInterfaceTwo;
        public static final enum ProfessionalRCFunctionIDEnum OnBoardInterfaceZero;
        public static final enum ProfessionalRCFunctionIDEnum OneKeyTakeOffLanding;
        public static final enum ProfessionalRCFunctionIDEnum OverExposure;
        public static final enum ProfessionalRCFunctionIDEnum PlayBack;
        public static final enum ProfessionalRCFunctionIDEnum QuickCircle;
        public static final enum ProfessionalRCFunctionIDEnum QuickSetting;
        public static final enum ProfessionalRCFunctionIDEnum ReviewWarning;
        public static final enum ProfessionalRCFunctionIDEnum SHUT;
        public static final enum ProfessionalRCFunctionIDEnum SmartGear;
        public static final enum ProfessionalRCFunctionIDEnum Spotlight;
        public static final enum ProfessionalRCFunctionIDEnum SwitchFrequence;
        public static final enum ProfessionalRCFunctionIDEnum SwitchGimbalFpv;
        public static final enum ProfessionalRCFunctionIDEnum SwitchGimbalMode;
        public static final enum ProfessionalRCFunctionIDEnum TorsGyro;
        public static final enum ProfessionalRCFunctionIDEnum Transformation;
        public static final enum ProfessionalRCFunctionIDEnum UpdateHomeDrone;
        public static final enum ProfessionalRCFunctionIDEnum UpdateHomeRC;
        public static final enum ProfessionalRCFunctionIDEnum UpdateHomeStartFly;
        public static final enum ProfessionalRCFunctionIDEnum VertVelocity;
        public static final enum ProfessionalRCFunctionIDEnum Vision1;
        public static final enum ProfessionalRCFunctionIDEnum Vision2;
        private int data;
        private static final ProfessionalRCFunctionIDEnum[] dnR;

        static {
        }

        private ProfessionalRCFunctionIDEnum(String s, int v, int v1) {
        }

        private boolean _equals(int v) {
            return this.data == v;
        }

        public static ProfessionalRCFunctionIDEnum find(int v) {
        }

        public int value() {
            return this.data;
        }

        public static ProfessionalRCFunctionIDEnum valueOf(String s) {
            return (ProfessionalRCFunctionIDEnum)Enum.valueOf(ProfessionalRCFunctionIDEnum.class, s);
        }

        public static ProfessionalRCFunctionIDEnum[] values() {
            return (ProfessionalRCFunctionIDEnum[])ProfessionalRCFunctionIDEnum.dnR.clone();
        }
    }

    public static class ProfessionalRCSingleConfigModel {
        private ButtonIDEnum dnS;
        private RemoteControllerMode dnT;
        private ProfessionalRCFunctionIDEnum dnU;

        public ProfessionalRCSingleConfigModel(int v, int v1, int v2) {
        }

        public ProfessionalRCSingleConfigModel(RemoteControllerMode remoteControllerMode0, ButtonIDEnum professionalRCModel$ButtonIDEnum0) {
            this.dnU = ProfessionalRCFunctionIDEnum.OTHER;
            this.dnS = professionalRCModel$ButtonIDEnum0;
            this.dnT = remoteControllerMode0;
        }

        public ProfessionalRCSingleConfigModel(RemoteControllerMode remoteControllerMode0, ButtonIDEnum professionalRCModel$ButtonIDEnum0, ProfessionalRCFunctionIDEnum professionalRCModel$ProfessionalRCFunctionIDEnum0) {
        }

        public ButtonIDEnum aqD() {
            return this.dnS;
        }

        public RemoteControllerMode aqE() {
        }

        public ProfessionalRCFunctionIDEnum aqF() {
        }

        @Override
        public boolean equals(Object object0) {
        }

        @Override
        public int hashCode() {
        }

        @Override
        public String toString() {
        }
    }

}


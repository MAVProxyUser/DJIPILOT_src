package dji.common.remotecontroller;

import java.util.LinkedList;
import java.util.List;
import java.util.Map;

public class ProfessionalRC {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ButtonAction extends Enum {
        private static final ButtonAction[] $VALUES;
        public static final enum ButtonAction AEMFSwitch;
        public static final enum ButtonAction AFMF;
        public static final enum ButtonAction AeLock;
        public static final enum ButtonAction ApertureAdd;
        public static final enum ButtonAction ApertureMinus;
        public static final enum ButtonAction Apeture;
        public static final enum ButtonAction AutoHighLight;
        public static final enum ButtonAction Battery;
        public static final enum ButtonAction BeaconOn;
        public static final enum ButtonAction CUSTOM100;
        public static final enum ButtonAction CUSTOM101;
        public static final enum ButtonAction CUSTOM102;
        public static final enum ButtonAction CUSTOM103;
        public static final enum ButtonAction CUSTOM104;
        public static final enum ButtonAction CUSTOM105;
        public static final enum ButtonAction CUSTOM106;
        public static final enum ButtonAction CUSTOM107;
        public static final enum ButtonAction CUSTOM108;
        public static final enum ButtonAction CUSTOM109;
        public static final enum ButtonAction CUSTOM150;
        public static final enum ButtonAction CUSTOM151;
        public static final enum ButtonAction CUSTOM152;
        public static final enum ButtonAction CUSTOM153;
        public static final enum ButtonAction CUSTOM154;
        public static final enum ButtonAction CUSTOM155;
        public static final enum ButtonAction CUSTOM156;
        public static final enum ButtonAction CUSTOM157;
        public static final enum ButtonAction CUSTOM158;
        public static final enum ButtonAction CUSTOM159;
        public static final enum ButtonAction CUSTOM160;
        public static final enum ButtonAction CUSTOM161;
        public static final enum ButtonAction CUSTOM162;
        public static final enum ButtonAction CUSTOM163;
        public static final enum ButtonAction CUSTOM164;
        public static final enum ButtonAction CameraSetting;
        public static final enum ButtonAction CameraZoom;
        public static final enum ButtonAction CenterFocus;
        public static final enum ButtonAction CenterMetering;
        public static final enum ButtonAction ClearRoute;
        public static final enum ButtonAction ClearTipsForConsume;
        public static final enum ButtonAction CloseDownVPS;
        public static final enum ButtonAction CloseFrontAss;
        public static final enum ButtonAction CloseRadarMap;
        public static final enum ButtonAction CloseTips;
        public static final enum ButtonAction ColorOscilloScope;
        public static final enum ButtonAction CompositionMode;
        public static final enum ButtonAction Dial;
        public static final enum ButtonAction DownVisionLight;
        public static final enum ButtonAction EV;
        public static final enum ButtonAction EnterGSMode;
        public static final enum ButtonAction EvAdd;
        public static final enum ButtonAction EvMinus;
        public static final enum ButtonAction ExitFixWing;
        public static final enum ButtonAction ExitGSMode;
        public static final enum ButtonAction FFC;
        public static final enum ButtonAction FightHubLiveVideo;
        public static final enum ButtonAction FixWing;
        public static final enum ButtonAction FlyExp;
        public static final enum ButtonAction FlyMode;
        public static final enum ButtonAction Focus;
        public static final enum ButtonAction FocusPeaking;
        public static final enum ButtonAction ForceMapSwitch;
        public static final enum ButtonAction ForeArm;
        public static final enum ButtonAction FpvPitch;
        public static final enum ButtonAction FullScreen;
        public static final enum ButtonAction GIMBAL_YAW_RECENTER;
        public static final enum ButtonAction GetGimbalControl;
        public static final enum ButtonAction GimbalCenter;
        public static final enum ButtonAction GimbalDirec;
        public static final enum ButtonAction GimbalDown;
        public static final enum ButtonAction GimbalDownCenter;
        public static final enum ButtonAction GimbalExp;
        public static final enum ButtonAction GimbalMode;
        public static final enum ButtonAction GimbalPitch;
        public static final enum ButtonAction GimbalPitchCenterDown;
        public static final enum ButtonAction GimbalPitchDowm;
        public static final enum ButtonAction GimbalPitchYawCenter;
        public static final enum ButtonAction GimbalRoll;
        public static final enum ButtonAction GimbalYaw;
        public static final enum ButtonAction GridLine;
        public static final enum ButtonAction Histogram;
        public static final enum ButtonAction IRIS;
        public static final enum ButtonAction IR_CUT;
        public static final enum ButtonAction ISO;
        public static final enum ButtonAction IndexShutterISOSwitch;
        public static final enum ButtonAction JoyStickFly;
        public static final enum ButtonAction LiveViewExpand;
        public static final enum ButtonAction MapSwitch;
        public static final enum ButtonAction MasterSlaveGroup;
        public static final enum ButtonAction MenuSetting;
        public static final enum ButtonAction NOT_DEFINED;
        public static final enum ButtonAction Navigation;
        public static final enum ButtonAction Navigation1;
        public static final enum ButtonAction Navigation2;
        public static final enum ButtonAction NetworkMode;
        public static final enum ButtonAction OTHER;
        public static final enum ButtonAction OnBoardInterfaceFour;
        public static final enum ButtonAction OnBoardInterfaceOne;
        public static final enum ButtonAction OnBoardInterfaceThree;
        public static final enum ButtonAction OnBoardInterfaceTwo;
        public static final enum ButtonAction OnBoardInterfaceZero;
        public static final enum ButtonAction OneKeyTakeOffLanding;
        public static final enum ButtonAction OverExposure;
        public static final enum ButtonAction PALETTE_SWITCH;
        public static final enum ButtonAction Pause;
        public static final enum ButtonAction PlayBack;
        public static final enum ButtonAction PointFocus;
        public static final enum ButtonAction QUICK_SPIN;
        public static final enum ButtonAction QuickSetting;
        public static final enum ButtonAction RESET_FPV_GIMBAL;
        public static final enum ButtonAction Record;
        public static final enum ButtonAction Return;
        public static final enum ButtonAction ReviewWarning;
        public static final enum ButtonAction SHUT;
        public static final enum ButtonAction SWITCH_FREQUENCY;
        public static final enum ButtonAction Shoot;
        public static final enum ButtonAction SmartGear;
        public static final enum ButtonAction Spotlight;
        public static final enum ButtonAction SwitchGimbalFpv;
        public static final enum ButtonAction SwitchGimbalMode;
        public static final enum ButtonAction SwitchGimbalView1;
        public static final enum ButtonAction SwitchGimbalView2;
        public static final enum ButtonAction SwitchGimbalView3;
        public static final enum ButtonAction SwitchIRAndVL;
        public static final enum ButtonAction SwitchWideZoom;
        public static final enum ButtonAction TOGGLE_LANDING_GEAR;
        public static final enum ButtonAction TemperatureAlert;
        public static final enum ButtonAction Thermometric;
        public static final enum ButtonAction TorsGyro;
        public static final enum ButtonAction UpdateHomeDrone;
        public static final enum ButtonAction UpdateHomeRC;
        public static final enum ButtonAction UpdateHomeStartFly;
        public static final enum ButtonAction VertVelocity;
        public static final enum ButtonAction Vision1;
        public static final enum ButtonAction Vision2;
        public static final enum ButtonAction VisionSwitch;
        private int data;

        static {
        }

        private ButtonAction(String s, int v, int v1) {
            super(s, v);
            this.data = v1;
        }

        private boolean _equals(int v) {
        }

        public static ButtonAction find(int v) {
            ButtonAction professionalRC$ButtonAction0 = ButtonAction.NOT_DEFINED;
            for(int v1 = 0; v1 < ButtonAction.values().length; ++v1) {
                if(ButtonAction.values()[v1]._equals(v)) {
                    return ButtonAction.values()[v1];
                }
            }
            return professionalRC$ButtonAction0;
        }

        public int value() {
            return this.data;
        }

        public static ButtonAction valueOf(String s) {
        }

        public static ButtonAction[] values() {
        }
    }

    public static class ButtonConfiguration {
        private Map buttonActions;

        public ButtonConfiguration(ProRCConfigBean professionalRC$ProRCConfigBean0) {
        }

        public ButtonConfiguration(Map map0) {
        }

        @Override
        public boolean equals(Object object0) {
        }

        public Map getButtonActions() {
        }

        @Override
        public int hashCode() {
        }

        @Override
        public String toString() {
        }
    }

    public static class ButtonConfigurationBuilder {
        private ButtonConfiguration buttonConfiguration;
        private static volatile ProRCConfigBean defaultConfig;
        static final ButtonAction[] settableActions;

        static {
        }

        public ButtonConfiguration build() {
        }

        public ButtonConfigurationBuilder buildButtonConfigurationWithMap(Map map0) {
            this.buttonConfiguration = new ButtonConfiguration(map0);
            return this;
        }

        public ButtonConfigurationBuilder buildDefaultButtonConfiguration() {
        }

        public ButtonConfigurationBuilder configButton(CustomizableButton professionalRC$CustomizableButton0, ButtonAction professionalRC$ButtonAction0) {
        }

        public ButtonAction[] getValidActionsForButton(CustomizableButton professionalRC$CustomizableButton0) {
            return ButtonConfigurationBuilder.settableActions;
        }
    }

    public interface Callback {
        void onEvent(Event arg1);
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class CustomizableButton extends Enum {
        private static final CustomizableButton[] $VALUES;
        public static final enum CustomizableButton APER;
        public static final enum CustomizableButton BA;
        public static final enum CustomizableButton BB;
        public static final enum CustomizableButton BC;
        public static final enum CustomizableButton BD;
        public static final enum CustomizableButton BE;
        public static final enum CustomizableButton BF;
        public static final enum CustomizableButton BG;
        public static final enum CustomizableButton BH;
        public static final enum CustomizableButton C1;
        public static final enum CustomizableButton C1_AND_FIVE_D_DOWN;
        public static final enum CustomizableButton C1_AND_FIVE_D_LEFT;
        public static final enum CustomizableButton C1_AND_FIVE_D_RIGHT;
        public static final enum CustomizableButton C1_AND_FIVE_D_UP;
        public static final enum CustomizableButton C2;
        public static final enum CustomizableButton C2_AND_FIVE_D_DOWN;
        public static final enum CustomizableButton C2_AND_FIVE_D_LEFT;
        public static final enum CustomizableButton C2_AND_FIVE_D_RIGHT;
        public static final enum CustomizableButton C2_AND_FIVE_D_UP;
        public static final enum CustomizableButton C3;
        public static final enum CustomizableButton C4;
        public static final enum CustomizableButton FIVE_D_DOWN;
        public static final enum CustomizableButton FIVE_D_LEFT;
        public static final enum CustomizableButton FIVE_D_PRESSED;
        public static final enum CustomizableButton FIVE_D_RIGHT;
        public static final enum CustomizableButton FIVE_D_UP;
        public static final enum CustomizableButton ISO;
        public static final enum CustomizableButton LS;
        public static final enum CustomizableButton LW;
        public static final enum CustomizableButton Menu;
        public static final enum CustomizableButton RS;
        public static final enum CustomizableButton RW;
        public static final enum CustomizableButton SET;
        public static final enum CustomizableButton SHUT;
        private static String SPLIT;
        public static final enum CustomizableButton TD;
        public static final enum CustomizableButton UNKNOWN;
        private int btnId;

        static {
        }

        private CustomizableButton(String s, int v, int v1) {
        }

        private boolean _equals(int v) {
        }

        public static CustomizableButton find(int v) {
        }

        public static CustomizableButton find(String s) {
        }

        public static int findIndex(CustomizableButton professionalRC$CustomizableButton0) {
            CustomizableButton[] arr_professionalRC$CustomizableButton = CustomizableButton.values();
            for(int v = 0; v < arr_professionalRC$CustomizableButton.length; ++v) {
                if(arr_professionalRC$CustomizableButton[v] == professionalRC$CustomizableButton0) {
                    return v;
                }
            }
            return -1;
        }

        public static CustomizableButton getCombinationButton(CustomizableButton professionalRC$CustomizableButton0, CustomizableButton professionalRC$CustomizableButton1) {
        }

        public static CustomizableButton[] getSplitButton(CustomizableButton professionalRC$CustomizableButton0) {
            CustomizableButton[] arr_professionalRC$CustomizableButton = new CustomizableButton[2];
            String[] arr_s = professionalRC$CustomizableButton0.name().split(CustomizableButton.SPLIT);
            arr_professionalRC$CustomizableButton[0] = CustomizableButton.find(arr_s[0]);
            arr_professionalRC$CustomizableButton[1] = CustomizableButton.find(arr_s[1]);
            return arr_professionalRC$CustomizableButton;
        }

        public int value() {
        }

        public static CustomizableButton valueOf(String s) {
            return (CustomizableButton)Enum.valueOf(CustomizableButton.class, s);
        }

        public static CustomizableButton[] values() {
            return (CustomizableButton[])CustomizableButton.$VALUES.clone();
        }
    }

    public static class Event {
        public static final int MAX_VALUE_OF_DIAL;
        public static final int MAX_VALUE_OF_LEVER;
        public static final int MIN_VALUE_OF_DIAL;
        public static final int MIN_VALUE_OF_LEVER;
        private int currentValue;
        private CustomizableButton customizableButton;
        private ButtonAction functionID;
        private int maxValue;
        private int minValue;
        private ProfessionalRCEventType professionalRCEventType;

        public Event() {
        }

        public Event(ButtonAction professionalRC$ButtonAction0) {
        }

        public Event(CustomizableButton professionalRC$CustomizableButton0, ProfessionalRCEventType professionalRC$ProfessionalRCEventType0, int v, int v1, int v2) {
        }

        @Override
        public boolean equals(Object object0) {
        }

        public int getCurrentValue() {
        }

        public CustomizableButton getCustomizableButton() {
        }

        public ButtonAction getFunctionID() {
        }

        public int getMaxValue() {
        }

        public int getMinValue() {
        }

        public ProfessionalRCEventType getProfessionalRCEventType() {
        }

        @Override
        public int hashCode() {
        }

        @Override
        public String toString() {
        }
    }

    public static class ProRCConfigBean {
        private List funcMaps;

        protected ProRCConfigBean() {
            this.funcMaps = new LinkedList();
        }

        public ProRCConfigBean(ButtonConfiguration professionalRC$ButtonConfiguration0) {
        }

        public ProRCConfigBean(byte[] arr_b) {
        }

        public ProRCConfigBean(int[] arr_v) {
        }

        @Override
        public boolean equals(Object object0) {
        }

        public List getFuncMaps() {
            return this.funcMaps;
        }

        @Override
        public int hashCode() {
        }

        public void setFuncMaps(List list0) {
        }

        public byte[] toBytes() {
        }
    }

    public static class ProRCFuncMapBean {
        private int btn_id;
        private int func_value;

        public ProRCFuncMapBean(int v, int v1) {
        }

        static int access$000(ProRCFuncMapBean professionalRC$ProRCFuncMapBean0) {
        }

        static int access$100(ProRCFuncMapBean professionalRC$ProRCFuncMapBean0) {
            return professionalRC$ProRCFuncMapBean0.func_value;
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof ProRCFuncMapBean)) {
                return false;
            }
            return this.btn_id != ((ProRCFuncMapBean)object0).btn_id ? false : this.func_value == ((ProRCFuncMapBean)object0).func_value;
        }

        public int getBtnID() {
        }

        public int getFuncValue() {
        }

        @Override
        public int hashCode() {
        }

        public void setBtnID(int v) {
        }

        public void setFuncValue(int v) {
            this.func_value = v;
        }
    }

    public static class ProRCUserBean {
        private boolean auto_mode;
        private int configIndex_now;
        private List configs;
        private int master;
        private int single;
        private int slave;
        private String username;

        public ProRCUserBean(String s) {
            this.username = s;
            this.configIndex_now = 0;
            this.configs = new LinkedList();
            this.configs.add(new ProRCConfigBean());
            this.configs.add(new ProRCConfigBean());
            this.configs.add(new ProRCConfigBean());
        }

        @Override
        public boolean equals(Object object0) {
        }

        public int getConfigIndex() {
        }

        public ProRCConfigBean getConfigNow() {
        }

        public List getConfigs() {
            return this.configs;
        }

        public int getMaster() {
        }

        public int getSingle() {
            return this.single;
        }

        public int getSlave() {
        }

        public byte[] getUserInfoHeader() {
        }

        public String getUsername() {
        }

        @Override
        public int hashCode() {
            int v = 0;
            int v1 = ((((((this.username == null ? 0 : this.username.hashCode()) * 0x1F + this.configIndex_now) * 0x1F + this.auto_mode) * 0x1F + this.single) * 0x1F + this.master) * 0x1F + this.slave) * 0x1F;
            List list0 = this.configs;
            if(list0 != null) {
                v = list0.hashCode();
            }
            return v1 + v;
        }

        public boolean isAuto_mode() {
        }

        public void setAuto_mode(boolean z) {
        }

        public void setConfigIndex(int v) {
        }

        public void setConfigNow(ProRCConfigBean professionalRC$ProRCConfigBean0) {
        }

        public void setConfigs(List list0) {
        }

        public void setMaster(int v) {
        }

        public void setSingle(int v) {
        }

        public void setSlave(int v) {
        }

        public void setUsername(String s) {
        }

        @Override
        public String toString() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ProfessionalRCEventType extends Enum {
        private static final ProfessionalRCEventType[] $VALUES;
        public static final enum ProfessionalRCEventType CLICK;
        public static final enum ProfessionalRCEventType CLICK_DOWN;
        public static final enum ProfessionalRCEventType CLICK_UP;
        public static final enum ProfessionalRCEventType LONG_CLICK;
        public static final enum ProfessionalRCEventType ROTATE;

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

}


package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public abstract class DataCameraTauParamer extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ParamCmd extends Enum {
        public static final enum ParamCmd AGC;
        public static final enum ParamCmd AREA_AXIS;
        public static final enum ParamCmd BRIGHTNESS;
        public static final enum ParamCmd DIGITAL_INC;
        public static final enum ParamCmd EXTER_PARAMS;
        public static final enum ParamCmd EXTER_PARAM_TYPE;
        public static final enum ParamCmd FFC_MODE;
        public static final enum ParamCmd GAIN_MODE;
        public static final enum ParamCmd GAIN_MODE_TEMPERATURE_RANGE;
        public static final enum ParamCmd INTEREST_REGION;
        public static final enum ParamCmd ISOTHERM_ENABLE;
        public static final enum ParamCmd ISOTHERM_LOWER;
        public static final enum ParamCmd ISOTHERM_MIDDLE;
        public static final enum ParamCmd ISOTHERM_UNIT;
        public static final enum ParamCmd ISOTHERM_UPPER;
        public static final enum ParamCmd OTHER;
        public static final enum ParamCmd PICTURE_ROTATE;
        public static final enum ParamCmd REGION_THERMOMETRIC;
        public static final enum ParamCmd SCENE_CONTRAST;
        public static final enum ParamCmd SCENE_OPTIMIZATE;
        public static final enum ParamCmd SUNBURN_DETECT_SWITCH;
        public static final enum ParamCmd SUNBURN_OPEN_SHUTTER;
        public static final enum ParamCmd TEMP_UNIT_IN_SPOT;
        public static final enum ParamCmd THERMOMETRIC_TYPE;
        public static final enum ParamCmd TRIGGER_FFC;
        private int data;
        private static final ParamCmd[] kon;

        static {
            ParamCmd.PICTURE_ROTATE = new ParamCmd("PICTURE_ROTATE", 0, 1);
            ParamCmd.INTEREST_REGION = new ParamCmd("INTEREST_REGION", 1, 2);
            ParamCmd.DIGITAL_INC = new ParamCmd("DIGITAL_INC", 2, 3);
            ParamCmd.SCENE_CONTRAST = new ParamCmd("SCENE_CONTRAST", 3, 4);
            ParamCmd.SCENE_OPTIMIZATE = new ParamCmd("SCENE_OPTIMIZATE", 4, 5);
            ParamCmd.AGC = new ParamCmd("AGC", 5, 6);
            ParamCmd.REGION_THERMOMETRIC = new ParamCmd("REGION_THERMOMETRIC", 6, 7);
            ParamCmd.BRIGHTNESS = new ParamCmd("BRIGHTNESS", 7, 8);
            ParamCmd.ISOTHERM_ENABLE = new ParamCmd("ISOTHERM_ENABLE", 8, 9);
            ParamCmd.ISOTHERM_UNIT = new ParamCmd("ISOTHERM_UNIT", 9, 10);
            ParamCmd.ISOTHERM_LOWER = new ParamCmd("ISOTHERM_LOWER", 10, 11);
            ParamCmd.ISOTHERM_MIDDLE = new ParamCmd("ISOTHERM_MIDDLE", 11, 12);
            ParamCmd.ISOTHERM_UPPER = new ParamCmd("ISOTHERM_UPPER", 12, 13);
            ParamCmd.THERMOMETRIC_TYPE = new ParamCmd("THERMOMETRIC_TYPE", 13, 14);
            ParamCmd.GAIN_MODE = new ParamCmd("GAIN_MODE", 14, 15);
            ParamCmd.TEMP_UNIT_IN_SPOT = new ParamCmd("TEMP_UNIT_IN_SPOT", 15, 16);
            ParamCmd.FFC_MODE = new ParamCmd("FFC_MODE", 16, 17);
            ParamCmd.TRIGGER_FFC = new ParamCmd("TRIGGER_FFC", 17, 18);
            ParamCmd.EXTER_PARAM_TYPE = new ParamCmd("EXTER_PARAM_TYPE", 18, 21);
            ParamCmd.EXTER_PARAMS = new ParamCmd("EXTER_PARAMS", 19, 22);
            ParamCmd.AREA_AXIS = new ParamCmd("AREA_AXIS", 20, 23);
            ParamCmd.SUNBURN_DETECT_SWITCH = new ParamCmd("SUNBURN_DETECT_SWITCH", 21, 25);
            ParamCmd.SUNBURN_OPEN_SHUTTER = new ParamCmd("SUNBURN_OPEN_SHUTTER", 22, 26);
            ParamCmd.GAIN_MODE_TEMPERATURE_RANGE = new ParamCmd("GAIN_MODE_TEMPERATURE_RANGE", 23, 27);
            ParamCmd.OTHER = new ParamCmd("OTHER", 24, 100);
            ParamCmd.kon = new ParamCmd[]{ParamCmd.PICTURE_ROTATE, ParamCmd.INTEREST_REGION, ParamCmd.DIGITAL_INC, ParamCmd.SCENE_CONTRAST, ParamCmd.SCENE_OPTIMIZATE, ParamCmd.AGC, ParamCmd.REGION_THERMOMETRIC, ParamCmd.BRIGHTNESS, ParamCmd.ISOTHERM_ENABLE, ParamCmd.ISOTHERM_UNIT, ParamCmd.ISOTHERM_LOWER, ParamCmd.ISOTHERM_MIDDLE, ParamCmd.ISOTHERM_UPPER, ParamCmd.THERMOMETRIC_TYPE, ParamCmd.GAIN_MODE, ParamCmd.TEMP_UNIT_IN_SPOT, ParamCmd.FFC_MODE, ParamCmd.TRIGGER_FFC, ParamCmd.EXTER_PARAM_TYPE, ParamCmd.EXTER_PARAMS, ParamCmd.AREA_AXIS, ParamCmd.SUNBURN_DETECT_SWITCH, ParamCmd.SUNBURN_OPEN_SHUTTER, ParamCmd.GAIN_MODE_TEMPERATURE_RANGE, ParamCmd.OTHER};
        }

        private ParamCmd(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
            return this.data == v;
        }

        public static ParamCmd find(int v) {
            ParamCmd dataCameraTauParamer$ParamCmd0 = ParamCmd.OTHER;
            for(int v1 = 0; v1 < ParamCmd.values().length; ++v1) {
                if(ParamCmd.values()[v1]._equals(v)) {
                    return ParamCmd.values()[v1];
                }
            }
            return dataCameraTauParamer$ParamCmd0;
        }

        public int value() {
        }

        public static ParamCmd valueOf(String s) {
        }

        public static ParamCmd[] values() {
        }
    }

    protected boolean kok;
    protected ParamCmd kol;
    protected byte[] kom;

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public DataCameraTauParamer rH(boolean z) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}


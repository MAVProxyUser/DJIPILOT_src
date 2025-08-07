package dji.common.util;

import dji.common.airlink.WiFiFrequencyBand;
import java.util.Arrays;
import java.util.List;

public class AirLinkUtils {
    private static final List CHANNEL_2_4G_LIST;
    private static final Integer[] CHANNEL_2_4G_VALUES;
    private static final List CHANNEL_5G_LIST;
    private static final Integer[] CHANNEL_5G_VALUES;
    private static final List CHANNEL_DUAL_LIST;
    private static final Integer[] CHANNEL_DUAL_VALUES;
    private static final float ORIGINAL_NF_START_INDEX;

    static {
        Integer[] arr_integer = new Integer[11];
        Integer integer0 = (int)1;
        arr_integer[0] = integer0;
        Integer integer1 = (int)2;
        arr_integer[1] = integer1;
        Integer integer2 = (int)3;
        arr_integer[2] = integer2;
        Integer integer3 = (int)4;
        arr_integer[3] = integer3;
        Integer integer4 = (int)5;
        arr_integer[4] = integer4;
        Integer integer5 = (int)6;
        arr_integer[5] = integer5;
        Integer integer6 = (int)7;
        arr_integer[6] = integer6;
        arr_integer[7] = (int)8;
        arr_integer[8] = (int)9;
        arr_integer[9] = (int)10;
        arr_integer[10] = (int)11;
        AirLinkUtils.CHANNEL_2_4G_VALUES = arr_integer;
        AirLinkUtils.CHANNEL_2_4G_LIST = Arrays.asList(AirLinkUtils.CHANNEL_2_4G_VALUES);
        AirLinkUtils.CHANNEL_5G_VALUES = new Integer[]{((int)0x95), ((int)0x99), ((int)0x9D), ((int)0xA1), ((int)0xA5)};
        AirLinkUtils.CHANNEL_5G_LIST = Arrays.asList(AirLinkUtils.CHANNEL_5G_VALUES);
        AirLinkUtils.CHANNEL_DUAL_VALUES = new Integer[]{integer0, integer1, integer2, integer3, integer4, integer5, integer6, ((int)8), ((int)9), ((int)10), ((int)11), ((int)0x95), ((int)0x99), ((int)0x9D), ((int)0xA1), ((int)0xA5)};
        AirLinkUtils.CHANNEL_DUAL_LIST = Arrays.asList(AirLinkUtils.CHANNEL_DUAL_VALUES);
    }

    public static int convertOcuSyncSignalQuality(int v) {
    }

    public static float convertSDRFrequencyFromFrequencyPointIndex(int v) {
    }

    public static List getValidChannelsForFrequencyBand(WiFiFrequencyBand wiFiFrequencyBand0) {
    }

    public static WiFiFrequencyBand getValidFrequencyBandForChannel(int v) {
        if(AirLinkUtils.CHANNEL_2_4G_LIST.indexOf(Integer.valueOf(v)) >= 0) {
            return WiFiFrequencyBand.FREQUENCY_BAND_2_DOT_4_GHZ;
        }
        return AirLinkUtils.CHANNEL_5G_LIST.indexOf(Integer.valueOf(v)) < 0 ? WiFiFrequencyBand.UNKNOWN : WiFiFrequencyBand.FREQUENCY_BAND_5_GHZ;
    }

    public static int transformRadioSignal(int v) {
    }

    public static boolean verifySSID(String s) {
    }

    class dji.common.util.AirLinkUtils.1 {
        static final int[] $SwitchMap$dji$common$airlink$WiFiFrequencyBand;

        static {
        }
    }

}


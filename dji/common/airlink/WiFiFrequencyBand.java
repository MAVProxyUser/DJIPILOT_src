package dji.common.airlink;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class WiFiFrequencyBand extends Enum {
    private static final WiFiFrequencyBand[] $VALUES;
    public static final enum WiFiFrequencyBand FREQUENCY_BAND_2_DOT_4_GHZ;
    public static final enum WiFiFrequencyBand FREQUENCY_BAND_5_GHZ;
    public static final enum WiFiFrequencyBand FREQUENCY_BAND_DUAL;
    public static final enum WiFiFrequencyBand FREQUENCY_BAND_ONLY_2_DOT_4;
    public static final enum WiFiFrequencyBand UNKNOWN;
    private int value;

    static {
    }

    private WiFiFrequencyBand(String s, int v, int v1) {
    }

    private boolean _equals(int v) {
    }

    public static WiFiFrequencyBand find(int v) {
        WiFiFrequencyBand wiFiFrequencyBand0 = WiFiFrequencyBand.UNKNOWN;
        for(int v1 = 0; v1 < WiFiFrequencyBand.values().length; ++v1) {
            if(WiFiFrequencyBand.values()[v1]._equals(v)) {
                return WiFiFrequencyBand.values()[v1];
            }
        }
        return wiFiFrequencyBand0;
    }

    public int value() {
    }

    public static WiFiFrequencyBand valueOf(String s) {
    }

    public static WiFiFrequencyBand[] values() {
    }
}


package dji.midware.data.model.P3;

public class DataCameraTauParamTempUnit extends DataCameraTauParamer {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class TempUnit extends Enum {
        public static final enum TempUnit Celsius;
        public static final enum TempUnit Fahrenheit;
        public static final enum TempUnit OTHER;
        private int data;
        private static final TempUnit[] koi;

        static {
            TempUnit.Fahrenheit = new TempUnit("Fahrenheit", 0, 1);
            TempUnit.Celsius = new TempUnit("Celsius", 1, 2);
            TempUnit.OTHER = new TempUnit("OTHER", 2, 100);
            TempUnit.koi = new TempUnit[]{TempUnit.Fahrenheit, TempUnit.Celsius, TempUnit.OTHER};
        }

        private TempUnit(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static TempUnit find(int v) {
            TempUnit dataCameraTauParamTempUnit$TempUnit0 = TempUnit.OTHER;
            for(int v1 = 0; v1 < TempUnit.values().length; ++v1) {
                if(TempUnit.values()[v1]._equals(v)) {
                    return TempUnit.values()[v1];
                }
            }
            return dataCameraTauParamTempUnit$TempUnit0;
        }

        public int value() {
        }

        public static TempUnit valueOf(String s) {
            return (TempUnit)Enum.valueOf(TempUnit.class, s);
        }

        public static TempUnit[] values() {
        }
    }

    public DataCameraTauParamTempUnit() {
        this.kol = ParamCmd.TEMP_UNIT_IN_SPOT;
    }

    public DataCameraTauParamTempUnit Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TempUnit dataCameraTauParamTempUnit$TempUnit0) {
    }

    public TempUnit dra() {
    }
}


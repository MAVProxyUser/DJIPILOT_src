package dji.common.camera;

public class ColorWaveformSettings {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ColorWaveformDisplayMode extends Enum {
        private static final ColorWaveformDisplayMode[] $VALUES;
        public static final enum ColorWaveformDisplayMode MIX;
        public static final enum ColorWaveformDisplayMode SEPARATE;
        public static final enum ColorWaveformDisplayMode UNKNOWN;
        private final int value;

        static {
            ColorWaveformDisplayMode.MIX = new ColorWaveformDisplayMode("MIX", 0, 0);
            ColorWaveformDisplayMode.SEPARATE = new ColorWaveformDisplayMode("SEPARATE", 1, 1);
            ColorWaveformDisplayMode.UNKNOWN = new ColorWaveformDisplayMode("UNKNOWN", 2, 0xFF);
            ColorWaveformDisplayMode.$VALUES = new ColorWaveformDisplayMode[]{ColorWaveformDisplayMode.MIX, ColorWaveformDisplayMode.SEPARATE, ColorWaveformDisplayMode.UNKNOWN};
        }

        private ColorWaveformDisplayMode(String s, int v, int v1) {
            super(s, v);
            this.value = v1;
        }

        private boolean _equals(int v) {
            return this.value == v;
        }

        public static ColorWaveformDisplayMode find(int v) {
        }

        public int value() {
            return this.value;
        }

        public static ColorWaveformDisplayMode valueOf(String s) {
            return (ColorWaveformDisplayMode)Enum.valueOf(ColorWaveformDisplayMode.class, s);
        }

        public static ColorWaveformDisplayMode[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ColorWaveformDisplayState extends Enum {
        private static final ColorWaveformDisplayState[] $VALUES;
        public static final enum ColorWaveformDisplayState COLOR;
        public static final enum ColorWaveformDisplayState EXPOSURE;
        public static final enum ColorWaveformDisplayState UNKNOWN;
        private final int value;

        static {
        }

        private ColorWaveformDisplayState(String s, int v, int v1) {
            super(s, v);
            this.value = v1;
        }

        private boolean _equals(int v) {
            return this.value == v;
        }

        public static ColorWaveformDisplayState find(int v) {
        }

        public int value() {
            return this.value;
        }

        public static ColorWaveformDisplayState valueOf(String s) {
        }

        public static ColorWaveformDisplayState[] values() {
        }
    }

}


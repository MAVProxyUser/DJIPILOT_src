package dji.midware.parser.plugins;

public class DJIPlaybackChanneParser {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class DJIPlaybackType extends Enum {
        public static final enum DJIPlaybackType Audio;
        public static final enum DJIPlaybackType Video;
        private static final DJIPlaybackType[] lgm;
        private int mValue;

        static {
        }

        private DJIPlaybackType(String s, int v, int v1) {
        }

        public int value() {
        }

        public static DJIPlaybackType valueOf(String s) {
        }

        public static DJIPlaybackType[] values() {
        }
    }

    private String TAG;
    private final boolean bVd;
    private final byte[] header;
    private int lgf;
    private int lgg;
    private int lgh;
    private byte[] lgi;
    byte[] lgj;
    private DJIPluginRingBufferParser lgk;

    public DJIPlaybackChanneParser() {
        this.header = new byte[]{68, 74, 65, 86};
        this.lgf = 0;
        this.lgg = 0;
        this.lgh = 0;
        this.lgi = new byte[8];
        this.lgj = new byte[4];
        this.bVd = false;
        this.TAG = this.getClass().getSimpleName();
        DJIRingBufferModel dJIRingBufferModel0 = new DJIRingBufferModel();
        dJIRingBufferModel0.header = this.header;
        dJIRingBufferModel0.lgS = 16;
        this.lgk = new DJIPluginRingBufferParser(0x100000, dJIRingBufferModel0, new DJIRingBufferParserListener() {
            final DJIPlaybackChanneParser lgl;

            @Override  // dji.midware.parser.plugins.DJIPluginRingBufferParser$DJIRingBufferParserListener
            public void Wwwwwwwwwwww(byte[] arr_b, int v, int v1) {
            }

            @Override  // dji.midware.parser.plugins.DJIPluginRingBufferParser$DJIRingBufferParserListener
            public int Wwwwwwwwwwwww(byte[] arr_b, int v, int v1) {
            }
        });
        this.lgk.setName("Playback");
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIPlaybackChanneParser dJIPlaybackChanneParser0) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIPlaybackChanneParser dJIPlaybackChanneParser0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIPlaybackChanneParser dJIPlaybackChanneParser0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIPlaybackChanneParser dJIPlaybackChanneParser0, int v) {
        dJIPlaybackChanneParser0.lgg = v;
        return v;
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIPlaybackChanneParser dJIPlaybackChanneParser0, int v) {
    }

    static byte[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIPlaybackChanneParser dJIPlaybackChanneParser0) {
    }

    public void parse(byte[] arr_b, int v, int v1) {
    }
}


package dji.midware.parser.plugins;

public class DJIPluginLBChanneParser {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class DJILBChannelID extends Enum {
        public static final enum DJILBChannelID ARPush;
        public static final enum DJILBChannelID FileDownload;
        public static final enum DJILBChannelID FlightLog;
        public static final enum DJILBChannelID FourthLiveViewXT;
        public static final enum DJILBChannelID LiveView;
        public static final enum DJILBChannelID PayloadCMD;
        public static final enum DJILBChannelID PayloadLiveView;
        public static final enum DJILBChannelID SecondaryLiveView;
        public static final enum DJILBChannelID ThirdLiveViewZ30;
        private static final DJILBChannelID[] lgr;
        private int mValue;

        static {
            DJILBChannelID.LiveView = new DJILBChannelID("LiveView", 0, 17);
            DJILBChannelID.FileDownload = new DJILBChannelID("FileDownload", 1, 18);
            DJILBChannelID.SecondaryLiveView = new DJILBChannelID("SecondaryLiveView", 2, 19);
            DJILBChannelID.ThirdLiveViewZ30 = new DJILBChannelID("ThirdLiveViewZ30", 3, 21);
            DJILBChannelID.FourthLiveViewXT = new DJILBChannelID("FourthLiveViewXT", 4, 23);
            DJILBChannelID.PayloadCMD = new DJILBChannelID("PayloadCMD", 5, 24);
            DJILBChannelID.PayloadLiveView = new DJILBChannelID("PayloadLiveView", 6, 25);
            DJILBChannelID.ARPush = new DJILBChannelID("ARPush", 7, 35);
            DJILBChannelID.FlightLog = new DJILBChannelID("FlightLog", 8, 0x40);
            DJILBChannelID.lgr = new DJILBChannelID[]{DJILBChannelID.LiveView, DJILBChannelID.FileDownload, DJILBChannelID.SecondaryLiveView, DJILBChannelID.ThirdLiveViewZ30, DJILBChannelID.FourthLiveViewXT, DJILBChannelID.PayloadCMD, DJILBChannelID.PayloadLiveView, DJILBChannelID.ARPush, DJILBChannelID.FlightLog};
        }

        private DJILBChannelID(String s, int v, int v1) {
        }

        public int value() {
        }

        public static DJILBChannelID valueOf(String s) {
        }

        public static DJILBChannelID[] values() {
        }
    }

    public interface DJILBChannelListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int arg1, byte[] arg2, int arg3, int arg4);
    }

    private String TAG;
    private final boolean bVd;
    private int checkSum;
    private final byte[] kLL;
    private final int kLN;
    private int lgf;
    private DJIPluginRingBufferParser lgk;
    private int lgn;
    private int lgo;
    private int version;

    public DJIPluginLBChanneParser(DJILBChannelListener dJIPluginLBChanneParser$DJILBChannelListener0) {
        this.kLN = 12;
        this.kLL = new byte[]{0, 0, 1, -1};
        this.lgf = 0;
        this.version = 0;
        this.lgn = 0;
        this.checkSum = 0;
        this.lgo = 0;
        this.bVd = false;
        this.TAG = this.getClass().getSimpleName();
        DJIRingBufferModel dJIRingBufferModel0 = new DJIRingBufferModel();
        dJIRingBufferModel0.header = this.kLL;
        dJIRingBufferModel0.lgS = 8;
        this.lgk = new DJIPluginRingBufferParser(0x100000, dJIRingBufferModel0, new DJIRingBufferParserListener(dJIPluginLBChanneParser$DJILBChannelListener0) {
            final DJILBChannelListener lgp;
            final DJIPluginLBChanneParser lgq;

            @Override  // dji.midware.parser.plugins.DJIPluginRingBufferParser$DJIRingBufferParserListener
            public void Wwwwwwwwwwww(byte[] arr_b, int v, int v1) {
                int v2 = DJIPluginLBChanneParser.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lgq);
                this.lgp.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v2, arr_b, v, v1);
            }

            @Override  // dji.midware.parser.plugins.DJIPluginRingBufferParser$DJIRingBufferParserListener
            public int Wwwwwwwwwwwww(byte[] arr_b, int v, int v1) {
            }
        });
        this.lgk.setName("LB");
    }

    private int Wwww(byte[] arr_b, int v, int v1) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIPluginLBChanneParser dJIPluginLBChanneParser0, int v) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIPluginLBChanneParser dJIPluginLBChanneParser0, int v) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIPluginLBChanneParser dJIPluginLBChanneParser0, int v) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIPluginLBChanneParser dJIPluginLBChanneParser0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIPluginLBChanneParser dJIPluginLBChanneParser0, int v) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIPluginLBChanneParser dJIPluginLBChanneParser0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIPluginLBChanneParser dJIPluginLBChanneParser0, int v) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIPluginLBChanneParser dJIPluginLBChanneParser0, byte[] arr_b, int v, int v1) {
    }

    public void parse(byte[] arr_b, int v, int v1) {
        this.lgk.parse(arr_b, v, v1);
    }
}


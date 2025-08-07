package dji.midware.parser.plugins;

import dji.midware.media.SaveLogHelper;

public class DJIPluginRingBufferAsyncParser extends DJIPluginRingBufferParser {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class AOA_BUFFER_EVENT extends Enum {
        public static final enum AOA_BUFFER_EVENT FULL;
        private static final AOA_BUFFER_EVENT[] lgF;

        static {
        }

        private AOA_BUFFER_EVENT(String s, int v) {
        }

        public static AOA_BUFFER_EVENT valueOf(String s) {
            return (AOA_BUFFER_EVENT)Enum.valueOf(AOA_BUFFER_EVENT.class, s);
        }

        public static AOA_BUFFER_EVENT[] values() {
        }
    }

    class ByteBufferQueue {
        private static final int MAX_BUFFER_SIZE;
        private byte[] buffer;
        final DJIPluginRingBufferAsyncParser lgE;
        private static final int lgG;
        private static final int lgH;
        private long lgI;
        private int lgJ;
        private int lgK;
        private int lgL;
        private byte[] lgM;

        public ByteBufferQueue(DJIPluginRingBufferAsyncParser dJIPluginRingBufferAsyncParser0, int v) {
        }

        public void Kkkkkkkkkkkkkkkkkkkkkkkkkk(byte[] arr_b, int v, int v1) {
        }

        public void RL(int v) {
        }

        private void RM(int v) {
        }

        public void RN(int v) {
        }

        public void RO(int v) {
        }

        private void RP(int v) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, int v, int v1, boolean z) {
        }

        static byte[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ByteBufferQueue dJIPluginRingBufferAsyncParser$ByteBufferQueue0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ByteBufferQueue dJIPluginRingBufferAsyncParser$ByteBufferQueue0, int v, boolean z) {
        }

        public void bTS() {
            this.lgK = 0;
            this.lgL = 0;
        }

        public int dFI() {
            return this.lgL < this.lgK ? this.lgK - this.lgL - 1 : this.buffer.length - this.lgL + this.lgK - 1;
        }

        public int dFJ() {
        }

        public int dFK() {
            return this.lgL;
        }

        public int dFL() {
        }

        public void dFM() {
        }

        private int dc(int v, int v1) {
        }

        public byte[] getBuffer() {
        }

        public String getDataString() {
        }

        public boolean isEmpty() {
        }

        public void remove(int v) {
        }

        public int size() {
        }

        public String toString(int v) {
        }

        public String toString(int v, int v1) {
        }
    }

    private static final String TAG;
    private int bHp;
    private long lastLogTime;
    private int[] lgA;
    private long lgB;
    private long lgC;
    private Runnable lgD;
    private static final String lgs;
    private ByteBufferQueue lgt;
    private ByteBufferQueue lgu;
    private ByteBufferQueue lgv;
    private Thread lgw;
    private boolean lgx;
    private Object lgy;
    private Object lgz;
    private SaveLogHelper logHelper;

    public DJIPluginRingBufferAsyncParser(int v, DJIRingBufferModel dJIRingBufferModel0, DJIRingBufferParserListener dJIPluginRingBufferParser$DJIRingBufferParserListener0) {
    }

    private void Www(byte[] arr_b, int v, int v1) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIPluginRingBufferAsyncParser dJIPluginRingBufferAsyncParser0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIPluginRingBufferAsyncParser dJIPluginRingBufferAsyncParser0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIPluginRingBufferAsyncParser dJIPluginRingBufferAsyncParser0) {
    }

    static Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIPluginRingBufferAsyncParser dJIPluginRingBufferAsyncParser0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIPluginRingBufferAsyncParser dJIPluginRingBufferAsyncParser0) {
        return dJIPluginRingBufferAsyncParser0.lgx;
    }

    static ByteBufferQueue Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIPluginRingBufferAsyncParser dJIPluginRingBufferAsyncParser0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIPluginRingBufferAsyncParser dJIPluginRingBufferAsyncParser0, String s) {
        dJIPluginRingBufferAsyncParser0.zt(s);
    }

    private void dFC() {
    }

    private void dFD() {
    }

    @Override  // dji.midware.parser.plugins.DJIPluginRingBufferParser
    public void dFE() {
    }

    private boolean dFF() {
    }

    private void dFG() {
    }

    private void dFH() {
    }

    @Override  // dji.midware.parser.plugins.DJIPluginRingBufferParser
    public void parse(byte[] arr_b, int v, int v1) {
    }

    private void zt(String s) {
    }

    class dji.midware.parser.plugins.DJIPluginRingBufferAsyncParser.1 implements Runnable {
        final DJIPluginRingBufferAsyncParser lgE;

        dji.midware.parser.plugins.DJIPluginRingBufferAsyncParser.1(DJIPluginRingBufferAsyncParser dJIPluginRingBufferAsyncParser0) {
        }

        @Override
        public void run() {
            while(DJIPluginRingBufferAsyncParser.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lgE)) {
                Object object0 = DJIPluginRingBufferAsyncParser.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lgE);
                __monitor_enter(object0);
                if(!DJIPluginRingBufferAsyncParser.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lgE)) {
                    try {
                        DJIPluginRingBufferAsyncParser.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lgE).wait();
                        goto label_10;
                    }
                    catch(InterruptedException interruptedException0) {
                    }
                    catch(Throwable throwable0) {
                        __monitor_exit(object0);
                        throw throwable0;
                    }
                    try {
                        interruptedException0.printStackTrace();
                    label_10:
                        if(!DJIPluginRingBufferAsyncParser.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lgE)) {
                            __monitor_exit(object0);
                            return;
                        }
                        if(!DJIPluginRingBufferAsyncParser.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lgE)) {
                            __monitor_exit(object0);
                            continue;
                        }
                        DJIPluginRingBufferAsyncParser.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lgE);
                        __monitor_exit(object0);
                        goto label_18;
                    }
                    catch(Throwable throwable0) {
                        __monitor_exit(object0);
                        throw throwable0;
                    }
                }
                goto label_10;
            label_18:
                DJIPluginRingBufferAsyncParser.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lgE);
                continue;
            }
        }
    }

}


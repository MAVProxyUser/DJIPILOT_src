package dji.midware.usb.P3;

import dji.midware.data.manager.P3.DJIPackManager;
import dji.midware.liveview.StreamDataParser;
import dji.midware.parser.plugins.DJIPluginRingBufferParser.DJIRingBufferParserListener;
import dji.midware.util.BytesUtil;
import dji.midware.util.save.StreamDataObserver;
import dji.midware.util.save.StreamSaver;

public class AoaRawChannelHandler implements DJIRingBufferParserListener {
    private static final int MAX_CHANNEL;
    private boolean isPauseRecvThread;
    private boolean isStartStream;
    private int jQy;
    private static final int lmM;
    private static final int lmN;
    private static final int lmO;
    private static final int lmP;
    private static final int lmQ;
    private static final int lmR;
    private static final int lmS;
    private static final int lmT;
    private static final int lmU;
    private StreamDataObserver lmV;
    private StreamDataObserver lmW;
    private StreamDataObserver lmX;
    private StreamDataObserver lmY;
    private StreamDataObserver lmZ;
    private StreamDataObserver lna;
    private StreamDataObserver lnb;
    private DJIPackManager lnc;
    private VideoDataTransferor lnd;
    public static boolean lne;
    private StreamDataParser lnf;
    private short lnh;

    static {
    }

    public AoaRawChannelHandler(VideoDataTransferor videoDataTransferor0) {
    }

    private boolean RZ(int v) {
    }

    @Override  // dji.midware.parser.plugins.DJIPluginRingBufferParser$DJIRingBufferParserListener
    public void Wwwwwwwwwwww(byte[] arr_b, int v, int v1) {
    }

    @Override  // dji.midware.parser.plugins.DJIPluginRingBufferParser$DJIRingBufferParserListener
    public int Wwwwwwwwwwwww(byte[] arr_b, int v, int v1) {
        this.lnh = BytesUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_b, v, 2);
        this.jQy = BytesUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_b, v + 2, 4);
        if(StreamSaver.lrQ) {
            byte[] arr_b1 = (System.currentTimeMillis() + " type=" + ((int)this.lnh) + " len=" + this.jQy + "\n").getBytes();
            StreamSaver.getInstance("dji_usbHybridDataType").write(arr_b1, 0, arr_b1.length);
        }
        return this.RZ(((int)this.lnh)) ? this.jQy : -1;
    }

    public DJIPackManager dHH() {
    }

    public void vd(boolean z) {
    }

    public void ve(boolean z) {
    }

    class dji.midware.usb.P3.AoaRawChannelHandler.1 {
        static final int[] jsS;

        static {
        }
    }

}


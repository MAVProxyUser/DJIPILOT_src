package dji.midware.usb.P3;

import com.lmax.disruptor.dsl.Disruptor;
import dji.midware.aoabridge.AoaController;
import dji.midware.data.manager.P3.DJIServiceInterface;
import dji.midware.parser.plugins.DJIPluginRingBufferParser;
import dji.midware.util.BytesUtil;
import dji.midware.util.save.StreamDelaySaver;
import dji.midware.util.save.StreamSaver;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Locale;
import java.util.concurrent.ThreadFactory;

public class AoaRawDataReceiver {
    public interface OnParseEndListener {
        void onReceiverEnd();
    }

    private static final boolean IS_PRINT_RATE;
    public static final String TAG;
    private boolean isPauseService;
    private volatile boolean isRunning;
    private Disruptor khJ;
    ThreadFactory khL;
    private DJIPluginRingBufferParser lni;
    private DJIServiceInterface lnj;
    private Thread lnk;
    private InputStream lnl;
    private int lnm;
    private OnParseEndListener lnn;
    public static boolean lno;
    public static boolean lnp;
    private static final boolean lnq;
    private File lnr;
    private FileOutputStream lns;
    private Runnable lnt;

    static {
    }

    public AoaRawDataReceiver(DJIPluginRingBufferParser dJIPluginRingBufferParser0, DJIServiceInterface dJIServiceInterface0, OnParseEndListener aoaRawDataReceiver$OnParseEndListener0) {
    }

    private void Kkkkkkkk(byte[] arr_b, int v) {
        if((AoaController.dje().isEnable()) && (AoaController.dje().isProxy())) {
            AoaController.dje().Wwwwwwwwwwww(arr_b, v);
        }
        AoaLogUtil.printRate(v);
        if(StreamDelaySaver.lrz) {
            try {
                StreamDelaySaver.getInstance().lrC.append(String.format(Locale.US, "   [HybridReceived] word 0: %X word 1: %X word 2: %X size=%d time=%d \n", BytesUtil.getInt(arr_b, 0), BytesUtil.getInt(arr_b, 4), BytesUtil.getInt(arr_b, 8), v, System.currentTimeMillis()));
            }
            catch(IOException iOException0) {
                iOException0.printStackTrace();
            }
        }
        if(StreamSaver.lrO) {
            StreamSaver.getInstance("dji_usbHybridDataStream").write(arr_b, 0, v);
        }
    }

    public void Kkkkkkkkkkkkkkkkkkkkkkkkkk(InputStream inputStream0) {
    }

    static Disruptor Wwwwwwwwwwwwwwwwwwwwwwwww(AoaRawDataReceiver aoaRawDataReceiver0) {
        return aoaRawDataReceiver0.khJ;
    }

    static OnParseEndListener Wwwwwwwwwwwwwwwwwwwwwwwwww(AoaRawDataReceiver aoaRawDataReceiver0) {
        return aoaRawDataReceiver0.lnn;
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwww(AoaRawDataReceiver aoaRawDataReceiver0) {
        return aoaRawDataReceiver0.lnm;
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwww(AoaRawDataReceiver aoaRawDataReceiver0) {
    }

    static DJIPluginRingBufferParser Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(AoaRawDataReceiver aoaRawDataReceiver0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AoaRawDataReceiver aoaRawDataReceiver0) {
        return aoaRawDataReceiver0.isPauseService;
    }

    static InputStream Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AoaRawDataReceiver aoaRawDataReceiver0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AoaRawDataReceiver aoaRawDataReceiver0) {
        aoaRawDataReceiver0.dGx();
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AoaRawDataReceiver aoaRawDataReceiver0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AoaRawDataReceiver aoaRawDataReceiver0, int v) {
    }

    static DJIServiceInterface Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AoaRawDataReceiver aoaRawDataReceiver0) {
    }

    static InputStream Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AoaRawDataReceiver aoaRawDataReceiver0, InputStream inputStream0) {
    }

    static Thread Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AoaRawDataReceiver aoaRawDataReceiver0, Thread thread0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AoaRawDataReceiver aoaRawDataReceiver0, byte[] arr_b, int v) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AoaRawDataReceiver aoaRawDataReceiver0, boolean z) {
        aoaRawDataReceiver0.isRunning = z;
        return z;
    }

    private void dGx() {
    }

    public void dHI() {
    }

    public void vf(boolean z) {
    }

    class dji.midware.usb.P3.AoaRawDataReceiver.1 implements ThreadFactory {
        final AoaRawDataReceiver lnu;

        dji.midware.usb.P3.AoaRawDataReceiver.1() {
            AoaRawDataReceiver.this = aoaRawDataReceiver0;
            super();
        }

        @Override
        public Thread newThread(Runnable runnable0) {
        }
    }


    class dji.midware.usb.P3.AoaRawDataReceiver.2 implements Runnable {
        final AoaRawDataReceiver lnu;

        dji.midware.usb.P3.AoaRawDataReceiver.2(AoaRawDataReceiver aoaRawDataReceiver0) {
        }

        @Override
        public void run() {
        }
    }

}


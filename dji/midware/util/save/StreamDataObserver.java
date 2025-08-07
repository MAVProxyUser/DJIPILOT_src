package dji.midware.util.save;

import android.os.Build.VERSION;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import dji.midware.R.string;
import dji.midware.data.manager.P3.ServiceManager;
import dji.midware.usb.P3.UsbAccessoryService.VideoStreamSource;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class StreamDataObserver {
    public interface IStreamDataObserverGlobalListener {
        void Wwwww(Map arg1);
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ObservingContext extends Enum {
        public static final enum ObservingContext ByteRate;
        public static final enum ObservingContext FrameRate;
        public static final enum ObservingContext Height;
        public static final enum ObservingContext KeyframeNum;
        public static final enum ObservingContext SpsppsNum;
        public static final enum ObservingContext TotalByteCount;
        public static final enum ObservingContext TotalFrameCount;
        public static final enum ObservingContext Width;
        private String desc;
        private static final ObservingContext[] lrq;

        static {
        }

        private ObservingContext(String s, int v, String s1) {
        }

        static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObservingContext streamDataObserver$ObservingContext0) {
        }

        @Override
        public String toString() {
        }

        public static ObservingContext valueOf(String s) {
            return (ObservingContext)Enum.valueOf(ObservingContext.class, s);
        }

        public static ObservingContext[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ObservingPoint extends Enum {
        public static final enum ObservingPoint AoaGetBody;
        public static final enum ObservingPoint AoaGetStream;
        public static final enum ObservingPoint AoaGetStream2;
        public static final enum ObservingPoint AoaGetStream3;
        public static final enum ObservingPoint AoaGetStreamDefault;
        public static final enum ObservingPoint AoaGetStreamDual;
        public static final enum ObservingPoint AoaGetStreamSingle;
        public static final enum ObservingPoint AoaHandleNewMethod;
        public static final enum ObservingPoint AoaHandleOldMethod;
        public static final enum ObservingPoint AoaPutVideoBuffer;
        public static final enum ObservingPoint AoaPutVideoNotBuffer;
        public static final enum ObservingPoint AoaTransVideoDataNeedPack;
        public static final enum ObservingPoint AoaTransVideoDataNoNeedPack;
        public static final enum ObservingPoint AudioRecord;
        public static final enum ObservingPoint DPadCmdServiceParse;
        public static final enum ObservingPoint DPadUdpServiceParse;
        public static final enum ObservingPoint DPadUdpServiceParse1;
        public static final enum ObservingPoint DPadUdpServiceParse2;
        public static final enum ObservingPoint DPadUdpServiceParseIp0;
        public static final enum ObservingPoint DPadUdpServiceParseIp1;
        public static final enum ObservingPoint DPadUdpServiceParseLte;
        public static final enum ObservingPoint DecoderQueueIn;
        public static final enum ObservingPoint DecoderQueueToCodec;
        public static final enum ObservingPoint FullFrameTranscodrEncData;
        public static final enum ObservingPoint GlyuvSurfaceDisplay;
        public static final enum ObservingPoint MammothService;
        public static final enum ObservingPoint OnlineTranscoderFrameInput;
        public static final enum ObservingPoint OnlineTranscoderRun;
        public static final enum ObservingPoint P3cService;
        public static final enum ObservingPoint RecorderAudioFullFrameInput;
        public static final enum ObservingPoint RecorderAudioMp4Input;
        public static final enum ObservingPoint RecorderFullFrameInput;
        public static final enum ObservingPoint RecorderMp4Input;
        public static final enum ObservingPoint RecorderQuickMovieNormal;
        public static final enum ObservingPoint RecorderQuickMovieQuick;
        public static final enum ObservingPoint RecorderSpeedAdjustInput;
        public static final enum ObservingPoint SendMessage;
        public static final enum ObservingPoint SwUdpServiceParse;
        public static final enum ObservingPoint UdtRunnable;
        public static final enum ObservingPoint VideoDataRecverNotRaw;
        private int descId;
        private String descString;
        private static final ObservingPoint[] lrr;
        private String pos;

        static {
        }

        private ObservingPoint(String s, int v, String s1, int v1) {
        }

        public String getDesc() {
        }

        public int getDescId() {
        }

        public String getPos() {
        }

        public static ObservingPoint valueOf(String s) {
        }

        public static ObservingPoint[] values() {
        }
    }

    private static boolean isRunning;
    private static List jOt;
    private static final Object jVt;
    public static final String lqZ;
    public static final String lra;
    public static final String lrb;
    public static final String lrc;
    public static final String lrd;
    public static final String lre;
    public static final String lrf;
    public static final String lrg;
    public static final String lrh;
    private static final int lri;
    private static StreamDataObserver[][] lrj;
    private static Map lrk;
    private static HandlerThread lrl;
    private static Handler lrm;
    private ObservingPoint lrn;
    private long[] lro;
    private static Object lrp;
    private VideoStreamSource source;

    static {
    }

    private StreamDataObserver(ObservingPoint streamDataObserver$ObservingPoint0, VideoStreamSource usbAccessoryService$VideoStreamSource0) {
    }

    static void Kkkkkkkkkkkkkkkkkkkkkkkkkk(Map map0) {
    }

    static Map Www(Map map0) {
        StreamDataObserver.lrk = map0;
        return map0;
    }

    private static void Wwww(Map map0) {
    }

    static VideoStreamSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StreamDataObserver streamDataObserver0) {
        return streamDataObserver0.source;
    }

    static ObservingPoint Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StreamDataObserver streamDataObserver0) {
        return streamDataObserver0.lrn;
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IStreamDataObserverGlobalListener streamDataObserver$IStreamDataObserverGlobalListener0) {
    }

    static Map Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StreamDataObserver streamDataObserver0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IStreamDataObserverGlobalListener streamDataObserver$IStreamDataObserverGlobalListener0) {
    }

    public StreamDataObserver Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObservingContext streamDataObserver$ObservingContext0, long v) {
    }

    static Map access$000() {
    }

    private void dJA() {
    }

    private Map dJB() {
    }

    static Object dJC() {
    }

    static StreamDataObserver[][] dJD() {
    }

    static List dJE() {
    }

    public static Set dJw() {
    }

    private static void dJx() {

        final class dji.midware.util.save.StreamDataObserver.1 extends Handler {
            dji.midware.util.save.StreamDataObserver.1(Looper looper0) {
            }

            @Override  // android.os.Handler
            public void handleMessage(Message message0) {
                if(message0.what == 0) {
                    String s = ServiceManager.getContext() == null ? "data_stream_from" : ServiceManager.getContext().getString(string.stream_observer_stream_source);
                    StreamDataObserver.Www(new HashMap());
                    Object object0 = StreamDataObserver.dJC();
                    synchronized(object0) {
                        StreamDataObserver[][] arr2_streamDataObserver = StreamDataObserver.dJD();
                        for(int v = 0; v < arr2_streamDataObserver.length; ++v) {
                            dji.midware.util.save.StreamDataObserver[] arr_streamDataObserver = arr2_streamDataObserver[v];
                            if(arr_streamDataObserver != null) {
                                for(int v1 = 0; v1 < arr_streamDataObserver.length; ++v1) {
                                    StreamDataObserver streamDataObserver0 = arr_streamDataObserver[v1];
                                    if(streamDataObserver0 != null) {
                                        Map map0 = StreamDataObserver.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(streamDataObserver0);
                                        if(map0.size() > 0 && !StreamDataObserver.dJE().isEmpty()) {
                                            StreamDataObserver.access$000().put(StreamDataObserver.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(streamDataObserver0).getDesc() + ", " + s + ":" + StreamDataObserver.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(streamDataObserver0).name(), map0);
                                        }
                                    }
                                }
                            }
                        }
                    }
                    StreamDataObserver.Kkkkkkkkkkkkkkkkkkkkkkkkkk(StreamDataObserver.access$000());
                    this.sendEmptyMessageDelayed(0, 1000L);
                }
            }
        }

    }

    private static void dJy() {
        Handler handler0 = StreamDataObserver.lrm;
        if(handler0 != null) {
            handler0.removeCallbacksAndMessages(null);
            StreamDataObserver.lrm = null;
        }
        StreamDataObserver.isRunning = false;
        HandlerThread handlerThread0 = StreamDataObserver.lrl;
        if(handlerThread0 != null) {
            if(handlerThread0.isAlive()) {
                if(Build.VERSION.SDK_INT >= 18) {
                    StreamDataObserver.lrl.quitSafely();
                }
                else {
                    StreamDataObserver.lrl.quit();
                }
            }
            StreamDataObserver.lrl = null;
        }
    }

    public static boolean dJz() {
    }

    public void destroy() {
    }

    public static StreamDataObserver getInstance(ObservingPoint streamDataObserver$ObservingPoint0) {
    }

    public static StreamDataObserver getInstance(ObservingPoint streamDataObserver$ObservingPoint0, VideoStreamSource usbAccessoryService$VideoStreamSource0) {
        StreamDataObserver streamDataObserver0 = StreamDataObserver.lrj[streamDataObserver$ObservingPoint0.ordinal()][usbAccessoryService$VideoStreamSource0.ordinal()];
        if(streamDataObserver0 == null) {
            streamDataObserver0 = new StreamDataObserver(streamDataObserver$ObservingPoint0, usbAccessoryService$VideoStreamSource0);
            StreamDataObserver.lrj[streamDataObserver$ObservingPoint0.ordinal()][usbAccessoryService$VideoStreamSource0.ordinal()] = streamDataObserver0;
        }
        return streamDataObserver0;
    }

    public static Set getKeys() {
    }
}


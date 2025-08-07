package dji.midware.media;

import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Build.VERSION;
import android.text.TextUtils;
import dji.midware.data.config.P3.ProductType;
import dji.midware.data.manager.P3.DJIProductManager;
import dji.midware.data.manager.P3.ServiceManager;
import dji.midware.liveview.CodecFormat;
import dji.midware.natives.FPVController;
import java.nio.ByteBuffer;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.TreeSet;

public class DJIVideoUtil {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ExtraMemInvokePoint extends Enum {
        public static final enum ExtraMemInvokePoint DJIMediaPlayer;
        public static final enum ExtraMemInvokePoint DJIMediaPlayerLitchix;
        public static final enum ExtraMemInvokePoint H264FileLoader;
        public static final enum ExtraMemInvokePoint LTELiveVideo;
        public static final enum ExtraMemInvokePoint MammothStreamService;
        public static final enum ExtraMemInvokePoint Other;
        public static final enum ExtraMemInvokePoint P3CLiveStreamService;
        public static final enum ExtraMemInvokePoint PSDKLiveVideo;
        public static final enum ExtraMemInvokePoint PSDKLiveVideo1;
        public static final enum ExtraMemInvokePoint SwUdpService;
        public static final enum ExtraMemInvokePoint UsbHostRC;
        public static final enum ExtraMemInvokePoint UsbHostRC2;
        public static final enum ExtraMemInvokePoint UsbHostServiceLBChanneParser;
        private static final ExtraMemInvokePoint[] kQC;

        static {
        }

        private ExtraMemInvokePoint(String s, int v) {
        }

        public static ExtraMemInvokePoint valueOf(String s) {
        }

        public static ExtraMemInvokePoint[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class HEVCNalType extends Enum {
        public static final enum HEVCNalType NAL_AUD;
        public static final enum HEVCNalType NAL_EOB_NUT;
        public static final enum HEVCNalType NAL_EOS_NUT;
        public static final enum HEVCNalType NAL_FD_NUT;
        public static final enum HEVCNalType NAL_PPS;
        public static final enum HEVCNalType NAL_SEI_PREFIX;
        public static final enum HEVCNalType NAL_SEI_SUFFIX;
        public static final enum HEVCNalType NAL_SPS;
        public static final enum HEVCNalType NAL_TRAIL_N;
        public static final enum HEVCNalType NAL_TRAIL_R;
        public static final enum HEVCNalType NAL_VPS;
        private static final HEVCNalType[] kQD;
        private int value;

        static {
        }

        private HEVCNalType(String s, int v, int v1) {
        }

        public int value() {
        }

        public static HEVCNalType valueOf(String s) {
        }

        public static HEVCNalType[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class NalType extends Enum {
        public static final enum NalType Aud;
        public static final enum NalType AuxiliarySlice;
        public static final enum NalType Dpa;
        public static final enum NalType Dpb;
        public static final enum NalType Dpc;
        public static final enum NalType EndSequence;
        public static final enum NalType EndStream;
        public static final enum NalType FfIgnore;
        public static final enum NalType FillerData;
        public static final enum NalType IdrSlice;
        public static final enum NalType Pps;
        public static final enum NalType Sei;
        public static final enum NalType Slice;
        public static final enum NalType Sps;
        public static final enum NalType SpsExt;
        private static final NalType[] kQE;
        private int value;

        static {
            NalType.Slice = new NalType("Slice", 0, 1);
            NalType.Dpa = new NalType("Dpa", 1, 2);
            NalType.Dpb = new NalType("Dpb", 2, 3);
            NalType.Dpc = new NalType("Dpc", 3, 4);
            NalType.IdrSlice = new NalType("IdrSlice", 4, 5);
            NalType.Sei = new NalType("Sei", 5, 6);
            NalType.Sps = new NalType("Sps", 6, 7);
            NalType.Pps = new NalType("Pps", 7, 8);
            NalType.Aud = new NalType("Aud", 8, 9);
            NalType.EndSequence = new NalType("EndSequence", 9, 10);
            NalType.EndStream = new NalType("EndStream", 10, 11);
            NalType.FillerData = new NalType("FillerData", 11, 12);
            NalType.SpsExt = new NalType("SpsExt", 12, 13);
            NalType.AuxiliarySlice = new NalType("AuxiliarySlice", 13, 19);
            NalType.FfIgnore = new NalType("FfIgnore", 14, 0xFF0F001);
            NalType.kQE = new NalType[]{NalType.Slice, NalType.Dpa, NalType.Dpb, NalType.Dpc, NalType.IdrSlice, NalType.Sei, NalType.Sps, NalType.Pps, NalType.Aud, NalType.EndSequence, NalType.EndStream, NalType.FillerData, NalType.SpsExt, NalType.AuxiliarySlice, NalType.FfIgnore};
        }

        private NalType(String s, int v, int v1) {
        }

        public int value() {
        }

        public static NalType valueOf(String s) {
        }

        public static NalType[] values() {
            return (NalType[])NalType.kQE.clone();
        }
    }

    public static class Resolution {
        public int height;
        public int width;

    }

    public static class TreeSetPool {
        private int capacity;
        private TreeSet kQF;

        public TreeSetPool(int v, Comparator comparator0) {
        }

        public void clear() {
            synchronized(this) {
                this.kQF.clear();
            }
        }

        public Object fa(Object object0) {
        }

        public void fb(Object object0) {
            synchronized(this) {
                if(object0 == null) {
                    return;
                }
                goto label_4;
            }
            return;
            try {
            label_4:
                while(this.capacity > 0 && this.kQF.size() > this.capacity) {
                    this.kQF.remove(this.kQF.first());
                }
                if(this.capacity > 0 && this.kQF.size() == this.capacity) {
                    Object object1 = this.kQF.first();
                    if(object1 == null || this.kQF.comparator().compare(object0, object1) > 0) {
                        this.kQF.remove(object1);
                        this.kQF.add(object0);
                    }
                }
                else {
                    this.kQF.add(object0);
                }
            }
            catch(Throwable throwable0) {
                throw throwable0;
            }
        }
    }

    private static final String KEY_CROP_BOTTOM;
    private static final String KEY_CROP_LEFT;
    private static final String KEY_CROP_RIGHT;
    private static final String KEY_CROP_TOP;
    private static String TAG;
    private static Context context;
    private static final long kNY;
    public static boolean kPQ;
    public static boolean kPR;
    public static final String[] kPS;
    public static final String[] kPT;
    public static final int kPU;
    public static final int kPV;
    public static final int kPW;
    public static final int kPX;
    public static final int kPY;
    public static boolean kPZ;
    public static final int kQA;
    private static ArrayList kQB;
    public static boolean kQa;
    public static boolean kQb;
    public static boolean kQc;
    public static int kQd;
    public static int kQe;
    public static final int kQf;
    public static final int kQg;
    private static final long kQh;
    private static final long kQi;
    private static final long kQj;
    private static final long kQk;
    private static final byte[] kQl;
    public static final int kQm;
    public static final int kQn;
    private static final int kQo;
    public static byte[][] kQp;
    public static final int kQq;
    public static final int kQr;
    public static final int kQs;
    public static final int kQt;
    private static final int[] kQu;
    private static final double kQv;
    public static long kQw;
    public static long kQx;
    private static DecimalFormat kQy;
    private static DecimalFormat kQz;
    public static final int kvO;
    private static final int position;

    static {
    }

    public static int Illllllllllllll(int v, int v1, int v2) {
    }

    public static int Kkkkkkkkkkkkkkkkkkkkk(byte[] arr_b, int v) {
    }

    private static boolean Kkkkkkkkkkkkkkkkkkkkkk(byte[] arr_b, int v) {
        byte[] arr_b1 = DJIVideoUtil.kQl;
        if(v > arr_b1.length) {
            int v1 = v - arr_b1.length;
            for(int v2 = 0; true; ++v2) {
                byte[] arr_b2 = DJIVideoUtil.kQl;
                if(v2 >= arr_b2.length) {
                    return true;
                }
                if(arr_b2[v2] != arr_b[v1 + v2]) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    public static long QV(int v) {
    }

    public static String Wwwwwww(byte[] arr_b, int v, int v1) {
    }

    public static CodecFormat Wwwwwwww(byte[] arr_b, int v, int v1) {
    }

    public static int Wwwwwwwww(byte[] arr_b, int v, int v1) {
        for(int v2 = v; true; v2 = v3 + 4) {
            int v3 = DJIVideoUtil.Wwwwwwwwwww(arr_b, v2, v1 - v2 + v);
            if(v3 < 0) {
                return -1;
            }
            if(v3 + 3 < arr_b.length) {
                int v4 = arr_b[v3 + 3] >> 1 & 0x3F;
                if(v4 == HEVCNalType.NAL_SPS.value() || v4 == HEVCNalType.NAL_PPS.value() || v4 == HEVCNalType.NAL_VPS.value() || v4 == HEVCNalType.NAL_TRAIL_R.value() || v4 == HEVCNalType.NAL_TRAIL_N.value()) {
                    return v3;
                }
            }
        }
        return -1;
    }

    public static int Wwwwwwwwww(byte[] arr_b, int v, int v1) {
    }

    public static int Wwwwwwwwwww(byte[] arr_b, int v, int v1) {
    }

    public static Resolution Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaFormat mediaFormat0) {
    }

    public static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, long v1, long v2) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, boolean z) {
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaCodec mediaCodec0) {
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaCodec mediaCodec0, MediaCodec mediaCodec1) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ByteBuffer byteBuffer0, int v, int v1, String s) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ByteBuffer byteBuffer0, ByteBuffer byteBuffer1, int v, int v1, int v2) {
        FPVController.native_transcodeYUVConvert(byteBuffer0, byteBuffer1, v, v1, v2);
        DJIVideoUtil.kQw = DJIVideoUtil.kQw;
        ++DJIVideoUtil.kQx;
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, int v, byte[] arr_b1, int v1, int v2, int v3, int v4) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, byte[] arr_b1, int v, int v1) {
    }

    public static byte[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ExtraMemInvokePoint dJIVideoUtil$ExtraMemInvokePoint0, byte[] arr_b, int v, int v1) {
    }

    public static long ag(long v) {
    }

    public static int ah(long v) {
    }

    public static int ai(long v) {
    }

    public static long dAA() {
    }

    public static boolean dAB() {
        try {
            if(!TextUtils.isEmpty(MediaCodec.createDecoderByType("video/hevc").getName())) {
                return Build.VERSION.SDK_INT >= 24;
            }
        }
        catch(Exception unused_ex) {
        }
        return false;
    }

    public static boolean dAC() {
        DJIVideoDecoder dJIVideoDecoder0;
        boolean z;
        Class class0 = DJIVideoUtil.class;
        synchronized(class0) {
            z = false;
            if(DJIProductManager.getInstance().dpo() != ProductType.WM240 && DJIProductManager.getInstance().dpo() != ProductType.WM245 && DJIProductManager.getInstance().dpo() != ProductType.PM430PRO_RTK) {
                dJIVideoDecoder0 = ServiceManager.getInstance().dpM();
                goto label_5;
            }
            return false;
        }
    label_5:
        if(dJIVideoDecoder0 == null) {
            return false;
        }
        try {
            int v = DJIVideoDecoder.getIframeRawId(DJIProductManager.getInstance().dpo(), dJIVideoDecoder0.getVideoWidth(), dJIVideoDecoder0.getVideoHeight());
        }
        catch(Throwable throwable0) {
            throw throwable0;
        }
        if(v == -1) {
            z = true;
        }
        return z;
    }

    public static int dAu() {
    }

    public static String dAv() {
    }

    public static double dAw() {
        return 1000.0 / ((double)DJIVideoUtil.dzn());
    }

    public static long dAx() {
        return (long)(1000000 / DJIVideoUtil.dzn());
    }

    public static int[] dAy() {
    }

    public static boolean dAz() {
    }

    public static int dzn() {
    }

    public static Context getContext() {
    }

    public static long getTotalExternalMemorySize() {
    }

    public static boolean isDebug() {
    }

    public static void setContext(Context context0) {
        if(ServiceManager.getInstance() != null) {
            return;
        }
        DJIVideoUtil.context = context0;
    }

    public static boolean uF(boolean z) {
    }

    public static String yL(String s) {
    }

    public static boolean yM(String s) {
    }

    public static boolean yN(String s) {
    }
}


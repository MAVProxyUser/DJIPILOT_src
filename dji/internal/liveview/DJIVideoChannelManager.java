package dji.internal.liveview;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import com.dji.frame.util.V_JsonUtil;
import dji.internal.logics.CommonUtil;
import dji.log.DJILog;
import dji.midware.liveview.CameraVideoSource;
import dji.midware.liveview.ChannelOptions.Priority;
import dji.midware.liveview.ChannelOptions;
import dji.midware.liveview.DJIVideoChannelService;
import dji.midware.liveview.VideoChannelStream;
import dji.midware.liveview.VideoDataSource;
import dji.midware.liveview.VideoSubscriber.Role;
import dji.midware.usb.P3.UsbAccessoryService.VideoStreamSource;
import dji.sdksharedlib.extension.CacheHelper;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

public class DJIVideoChannelManager implements DJIVideoChannelService {
    interface ChannelDispatcher {
        VideoDataSource GF(int arg1);

        int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoDataSource arg1);

        ChannelOptions Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoChannelStream arg1, ChannelRangeType arg2);

        int[] das();
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ChannelRangeType extends Enum {
        public static final enum ChannelRangeType LTE;
        public static final enum ChannelRangeType OSDK;
        public static final enum ChannelRangeType SDR_IP;
        public static final enum ChannelRangeType SDR_MA;
        private static final ChannelRangeType[] jys;

        static {
        }

        private ChannelRangeType(String s, int v) {
        }

        public static ChannelRangeType valueOf(String s) {
        }

        public static ChannelRangeType[] values() {
        }
    }

    public class PM430ChannelDispatcher implements ChannelDispatcher {
        private static final int jyA;
        private static final int jyB;
        private static final int jyC;
        final DJIVideoChannelManager jyp;
        private static final int jyt;
        private static final int jyu;
        private static final int jyv;
        private static final int jyw;
        private static final int jyx;
        private static final int jyy;
        private static final int jyz;

        public PM430ChannelDispatcher(DJIVideoChannelManager dJIVideoChannelManager0) {
        }

        @Override  // dji.internal.liveview.DJIVideoChannelManager$ChannelDispatcher
        public VideoDataSource GF(int v) {
        }

        private boolean GG(int v) {
        }

        private boolean Wwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, int v) {
        }

        private int[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ChannelRangeType dJIVideoChannelManager$ChannelRangeType0) {
        }

        private ChannelOptions Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraVideoSource cameraVideoSource0) {
        }

        private VideoChannelStream Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoChannelStream videoChannelStream0) {
        }

        @Override  // dji.internal.liveview.DJIVideoChannelManager$ChannelDispatcher
        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoDataSource videoDataSource0) {
        }

        @Override  // dji.internal.liveview.DJIVideoChannelManager$ChannelDispatcher
        public ChannelOptions Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoChannelStream videoChannelStream0, ChannelRangeType dJIVideoChannelManager$ChannelRangeType0) {
            if(dJIVideoChannelManager$ChannelRangeType0 == ChannelRangeType.LTE) {
                ChannelOptions channelOptions0 = new ChannelOptions(0x30);
                channelOptions0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Priority.HIGHEST);
                return channelOptions0;
            }
            if(dJIVideoChannelManager$ChannelRangeType0 == ChannelRangeType.SDR_MA) {
                SparseBooleanArray sparseBooleanArray0 = new SparseBooleanArray();
                int[] arr_v = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ChannelRangeType.SDR_MA);
                for(int v1 = 0; v1 < arr_v.length; ++v1) {
                    sparseBooleanArray0.put(arr_v[v1], false);
                }
                for(Object object0: DJIVideoChannelManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jyp)) {
                    VideoChannelStream videoChannelStream1 = (VideoChannelStream)object0;
                    if(videoChannelStream1 == null || videoChannelStream1.dzw() == null) {
                        continue;
                    }
                    sparseBooleanArray0.put(videoChannelStream1.dzw().dxX(), true);
                }
                if(DJIVideoChannelManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jyp)) {
                    for(int v2 = 0; v2 < DJIVideoChannelManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jyp).size(); ++v2) {
                        sparseBooleanArray0.put(DJIVideoChannelManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jyp).keyAt(v2), true);
                    }
                }
                VideoChannelStream videoChannelStream2 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(videoChannelStream0);
                if(videoChannelStream2 != null && videoChannelStream2.dzw() != null && (this.Wwwwwwwwwwwwwwwwwwwwwwwww(arr_v, videoChannelStream2.dzw().dxX()))) {
                    int v3 = videoChannelStream2.dzw().dxX();
                    ChannelOptions channelOptions1 = new ChannelOptions(v3);
                    channelOptions1.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Priority.HIGHEST);
                    if(DJIVideoChannelManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jyp)) {
                        DJIVideoChannelManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jyp).put(v3, videoChannelStream0);
                    }
                    return channelOptions1;
                }
                int v4 = -1;
                for(int v = 0; v < sparseBooleanArray0.size(); ++v) {
                    int v5 = sparseBooleanArray0.keyAt(v);
                    if(!sparseBooleanArray0.get(v5, true)) {
                        if(!this.GG(v5)) {
                            v4 = v5;
                            break;
                        }
                        v4 = v5;
                    }
                }
                if(v4 != -1) {
                    ChannelOptions channelOptions2 = new ChannelOptions(v4);
                    channelOptions2.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Priority.HIGHEST);
                    if(DJIVideoChannelManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jyp)) {
                        DJIVideoChannelManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jyp).put(v4, videoChannelStream0);
                    }
                    return channelOptions2;
                }
                return new ChannelOptions(-1);
            }
            if(dJIVideoChannelManager$ChannelRangeType0 == ChannelRangeType.SDR_IP) {
                List list0 = videoChannelStream0.biV();
                return list0 == null || list0.size() <= 0 ? this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(null) : this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((CameraVideoSource)list0.get(0)));
            }
            return new ChannelOptions(-1);
        }

        @Override  // dji.internal.liveview.DJIVideoChannelManager$ChannelDispatcher
        public int[] das() {
            return new int[]{0, 1, 2, 0x30, 16, 17, 18, 19, 20, 21};
        }
    }

    private List jye;
    private List jyf;
    private List jyg;
    private ChannelDispatcher jyh;
    private SparseArray jyi;
    private SparseIntArray jyj;
    private SparseArray jyk;
    private boolean jyl;
    private volatile boolean jym;
    public static boolean jyn;
    private static Map jyo;

    static {
    }

    @Override  // dji.midware.liveview.DJIVideoChannelService
    public VideoStreamSource GB(int v) {
        return (VideoStreamSource)this.jyi.get(v, VideoStreamSource.Unknown);
    }

    private void GC(int v) {
    }

    private ChannelRangeType GD(int v) {
    }

    private boolean GE(int v) {
    }

    private void Kkkkkkkkkkkkkkkkkk(int[] arr_v) {
        for(int v = 0; v < arr_v.length; ++v) {
            if(arr_v[v] >= 0) {
                this.GC(arr_v[v]);
            }
        }
    }

    private int[] Kkkkkkkkkkkkkkkkkkk(int[] arr_v) {
        int v1;
        int v;
        if(DJIVideoChannelManager.jyn) {
            return arr_v;
        }
        boolean z = true;
        if(CacheHelper.AW("IsMobileNetworkUsing") == Boolean.TRUE) {
            int[] arr_v1 = DJIVideoChannelManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ChannelRangeType.LTE);
            v = arr_v1[0];
            v1 = arr_v1[arr_v1.length - 1];
        }
        else {
            v = DJIVideoChannelManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ChannelRangeType.SDR_MA)[0];
            int[] arr_v2 = DJIVideoChannelManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ChannelRangeType.SDR_IP);
            v1 = arr_v2[arr_v2.length - 1];
            z = false;
        }
        int v3 = 0;
        for(int v2 = 0; v2 < arr_v.length; ++v2) {
            int v4 = arr_v[v2];
            if(v4 >= v && v4 <= v1) {
                ++v3;
            }
        }
        int[] arr_v3 = new int[v3];
        int v6 = 0;
        for(int v5 = 0; v5 < arr_v.length && v6 < v3; ++v5) {
            int v7 = arr_v[v5];
            if(v7 >= v && v7 <= v1) {
                arr_v3[v6] = v7;
                ++v6;
            }
        }
        DJILog.d("DJIVideoChannelManager", "is Using LTE link " + z + " channels = " + V_JsonUtil.toJson(arr_v3), new Object[0]);
        return arr_v3;
    }

    public void Wwww(Collection collection0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, int v) {
    }

    static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVideoChannelManager dJIVideoChannelManager0) {
        return dJIVideoChannelManager0.jyf;
    }

    @Override  // dji.midware.liveview.DJIVideoChannelService
    public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoStreamSource usbAccessoryService$VideoStreamSource0) {
    }

    static SparseArray Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVideoChannelManager dJIVideoChannelManager0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoStreamSource usbAccessoryService$VideoStreamSource0) {
    }

    @Override  // dji.midware.liveview.DJIVideoChannelService
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoDataSource videoDataSource0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVideoChannelManager dJIVideoChannelManager0) {
    }

    @Override  // dji.midware.liveview.DJIVideoChannelService
    public VideoStreamSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoDataSource videoDataSource0) {
    }

    static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVideoChannelManager dJIVideoChannelManager0) {
        return dJIVideoChannelManager0.jyg;
    }

    private List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, int[] arr_v, List list1) {
    }

    public static int[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ChannelRangeType dJIVideoChannelManager$ChannelRangeType0) {
        switch(dji.internal.liveview.DJIVideoChannelManager.2.jyq[dJIVideoChannelManager$ChannelRangeType0.ordinal()]) {
            case 1: {
                return new int[]{0, 15};
            }
            case 2: {
                return new int[]{16, 0x2F};
            }
            case 3: {
                return new int[]{0x30, 0x3F};
            }
            case 4: {
                return new int[]{0x40, 0x4F};
            }
            default: {
                return new int[]{-1, -1};
            }
        }
    }

    public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoDataSource videoDataSource0) {
    }

    public ChannelOptions Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoChannelStream videoChannelStream0, VideoStreamSource usbAccessoryService$VideoStreamSource0, ChannelRangeType dJIVideoChannelManager$ChannelRangeType0) {
    }

    private int[] cf(int v, int v1) {
    }

    public void dah() {
    }

    public void dai() {
    }

    private void daj() {
    }

    private void dak() {
    }

    private void dal() {
    }

    private void dam() {
    }

    private Role dan() {
        return (CommonUtil.isSlaveRc(null)) || (CommonUtil.isChannelBRc()) ? Role.SLAVE_RC : Role.MASTER_RC;
    }

    public int[] dao() {
    }

    public int[] dap() {
    }

    public VideoStreamSource[] daq() {
    }

    static Map dar() {
    }

    private void fn(List list0) {

        class dji.internal.liveview.DJIVideoChannelManager.1 implements Comparator {
            final DJIVideoChannelManager jyp;

            dji.internal.liveview.DJIVideoChannelManager.1(DJIVideoChannelManager dJIVideoChannelManager0) {
            }

            public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PushVideoChannelStream pushVideoChannelStream0, PushVideoChannelStream pushVideoChannelStream1) {
            }

            @Override
            public int compare(Object object0, Object object1) {
            }
        }

    }

    private void fo(List list0) {
    }

    private void fp(List list0) {
    }

    private void fq(List list0) {
    }

    public void onCreate() {
    }

    public void onDestroy() {
    }

    class dji.internal.liveview.DJIVideoChannelManager.2 {
        static final int[] jyq;
        static final int[] jyr;

        static {
        }
    }

}


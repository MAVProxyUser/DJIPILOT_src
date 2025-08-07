package com.dji.industry.pilot.utils;

import com.dji.industry.pilot.domain.model.CameraIndex;
import com.dji.industry.pilot.domain.model.RemoteControllerMode;
import dji.midware.data.model.P3.DataMultiRcControlAuthoritySurpass.RCAuthority;
import java.util.List;

public class GimbalSourceManager {
    static class LazyHolder {
        private static final GimbalSourceManager gDE;

        static {
        }

        static GimbalSourceManager bNs() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class StreamCountsValidState extends Enum {
        public static final enum StreamCountsValidState Less;
        public static final enum StreamCountsValidState More;
        public static final enum StreamCountsValidState Valid;
        private static final StreamCountsValidState[] gDF;

        static {
        }

        private StreamCountsValidState(String s, int v) {
            super(s, v);
        }

        public static StreamCountsValidState valueOf(String s) {
            return (StreamCountsValidState)Enum.valueOf(StreamCountsValidState.class, s);
        }

        public static StreamCountsValidState[] values() {
        }
    }

    private static final String TAG;
    private List gDD;

    private GimbalSourceManager() {
    }

    GimbalSourceManager(com.dji.industry.pilot.utils.GimbalSourceManager.1 gimbalSourceManager$10) {
    }

    public void Kkkk(byte[] arr_b) {
    }

    public StreamCountsValidState Kkkkk(byte[] arr_b) {
        byte[] arr_b1 = new byte[arr_b.length];
        GimbalSourceUsed gimbalSourceItemState$GimbalSourceUsed0 = GlobalParamsManager.getInstance().agy() == RemoteControllerMode.ChannelA ? GimbalSourceUsed.RC_B : GimbalSourceUsed.RC_A;
        for(Object object0: GimbalSourceState.getInstance().bNu()) {
            GimbalSourceItemState gimbalSourceItemState0 = (GimbalSourceItemState)object0;
            if(gimbalSourceItemState0.bNp() != gimbalSourceItemState$GimbalSourceUsed0 && gimbalSourceItemState0.bNp() != GimbalSourceUsed.RC_A_B) {
                continue;
            }
            arr_b1[this.gDD.indexOf(gimbalSourceItemState0.getCameraIndex())] = 1;
        }
        int v2 = 0;
        for(int v1 = 0; v1 < arr_b1.length; ++v1) {
            if(arr_b1[v1] == 1 || arr_b[v1] == 1) {
                ++v2;
            }
        }
        if(v2 > GimbalSourceState.gDG) {
            return StreamCountsValidState.More;
        }
        int v3 = 0;
        for(int v = 0; v < arr_b.length; ++v) {
            if(arr_b[v] == 1) {
                ++v3;
            }
        }
        return v3 >= 1 ? StreamCountsValidState.Valid : StreamCountsValidState.Less;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwww(List list0, boolean z) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwww(List list0, boolean z) {
    }

    public RCAuthority af(CameraIndex cameraIndex0) {
    }

    public int bNq() {
    }

    public boolean bNr() {
    }

    public static GimbalSourceManager getInstance() {
    }

    private RemoteControllerMode li(boolean z) {
    }

    public CameraIndex xj(int v) {
    }

    class com.dji.industry.pilot.utils.GimbalSourceManager.1 {
        static final int[] dfs;

        static {
        }
    }

}


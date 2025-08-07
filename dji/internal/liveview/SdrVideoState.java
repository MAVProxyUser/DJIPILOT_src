package dji.internal.liveview;

import android.os.Looper;
import dji.internal.airlink.VideoCameraStateManager;
import dji.log.DJILog;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataRcSetMaster.MODE;
import dji.midware.interfaces.DJIDataSyncListener;
import dji.midware.liveview.CameraVideoSource;
import dji.midware.liveview.VideoChannelStream.Action;
import dji.midware.liveview.VideoChannelStream;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import java.util.ArrayList;
import java.util.List;

public class SdrVideoState extends VideoCameraStateManager implements VideoStreamState {
    private static final String TAG;
    protected static final int jzp;
    private static final int jzq;
    protected List jzr;
    protected List jzs;
    private volatile boolean jzt;
    private long jzu;
    private Runnable jzv;
    protected volatile int mVersion;

    public SdrVideoState(Looper looper0) {
    }

    private List Wwwwwwwwwwwwww(List list0, List list1) {
        if(list0 != null && list0.size() != 0) {
            if(list1 != null && list1.size() != 0) {
                List list2 = new ArrayList();
                list2.addAll(list0);
                list2.addAll(list1);
                return list2;
            }
            return list0;
        }
        return list1;
    }

    @Override  // dji.internal.airlink.VideoCameraStateManager
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Ccode ccode0) {
    }

    @Override  // dji.internal.liveview.VideoStreamState
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.internal.airlink.VideoCameraStateManager
    public void cWs() {
    }

    @Override  // dji.internal.airlink.VideoCameraStateManager
    public DJIDataSyncListener cWv() {
    }

    @Override  // dji.internal.airlink.VideoCameraStateManager
    public boolean cWw() {
    }

    @Override  // dji.internal.airlink.VideoCameraStateManager
    public boolean cWx() {
        List list0 = this.daO();
        this.daP();
        return list0 != null && list0.size() > 0;
    }

    // String Decryptor: 1 succeeded, 0 failed
    protected String daH() {
    }

    protected MODE daI() {
    }

    private List daO() {
    }

    private void daP() {
    }

    protected void daQ() {
    }

    @Override  // dji.internal.airlink.VideoCameraStateManager
    public void eM(Object object0) {
    }

    @Override  // dji.internal.airlink.VideoCameraStateManager
    public boolean eN(Object object0) {
        return true;
    }

    private String fA(List list0) {
        if(list0 == null) {
            return "";
        }
        StringBuilder stringBuilder0 = new StringBuilder();
        for(Object object0: list0) {
            VideoChannelStream videoChannelStream0 = (VideoChannelStream)object0;
            if(videoChannelStream0 == null) {
                continue;
            }
            stringBuilder0.append("action : ");
            stringBuilder0.append(videoChannelStream0.dzz());
            if(videoChannelStream0.dzw() != null) {
                stringBuilder0.append(" channel : ");
                stringBuilder0.append(videoChannelStream0.dzw().dxX());
            }
            if(videoChannelStream0.dzx() != null) {
                stringBuilder0.append(" media : ");
                stringBuilder0.append("[Fps:30 width:0 height:0 Strategy:ON_DEMAND_I format:DEFAULT]");
            }
            if(videoChannelStream0.biV() != null && !videoChannelStream0.biV().isEmpty() && videoChannelStream0.biV().get(0) != null && ((CameraVideoSource)videoChannelStream0.biV().get(0)).dyY() != null) {
                stringBuilder0.append(" camera : ");
                stringBuilder0.append(((CameraVideoSource)videoChannelStream0.biV().get(0)).dyY().toString());
            }
            stringBuilder0.append('\n');
        }
        return stringBuilder0.toString();
    }

    private List fB(List list0) {
        List list1 = new ArrayList();
        for(Object object0: list0) {
            VideoChannelStream videoChannelStream0 = (VideoChannelStream)object0;
            if(videoChannelStream0 == null) {
                continue;
            }
            VideoChannelStream videoChannelStream1 = new VideoChannelStream(Action.CLOSE, videoChannelStream0.dzy());
            videoChannelStream1.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(videoChannelStream0.dzw());
            list1.add(videoChannelStream1);
        }
        return list1;
    }

    private void fC(List list0) {
    }

    @Override  // dji.internal.liveview.VideoStreamState
    public boolean fx(List list0) {
    }

    @Override  // dji.internal.liveview.VideoStreamState
    public boolean fy(List list0) {
        this.jzt = true;
        this.fz(list0);
        this.jzr.clear();
        this.jzr.addAll(list0);
        DJILog.d(this.daH(), "setTarget = " + this.fA(this.jzr), new Object[0]);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(null);
        return true;
    }

    private void fz(List list0) {
    }

    @Override  // dji.internal.liveview.VideoStreamState
    public void stop() {
    }

    class dji.internal.liveview.SdrVideoState.1 implements Runnable {
        final SdrVideoState jzw;

        dji.internal.liveview.SdrVideoState.1(SdrVideoState sdrVideoState0) {
        }

        @Override
        public void run() {
            if(this.jzw.cWx()) {
                this.jzw.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(null);
                DJILog.d("SdrVideoState", "start async after update streams", new Object[0]);
            }
        }
    }

}


package dji.internal.liveview;

import dji.midware.liveview.CameraVideoSource;
import dji.midware.liveview.ChannelOptions;
import dji.midware.liveview.DataStreamSource;
import dji.midware.liveview.VideoChannelStream;
import dji.midware.liveview.VideoSubscriber.Role;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

public class DJIVideoStreamManager {
    private static final String TAG;
    protected DJIVideoChannelManager jyE;
    protected List jyM;
    protected List jyN;
    protected List jyO;
    protected List jyP;
    protected List jyQ;
    private List jyR;
    private Map jyS;
    protected List jyT;
    protected DJIVideoMediaManager jyU;
    protected VideoStreamStateManager jyV;

    protected DJIVideoStreamManager() {
        this.jyN = new CopyOnWriteArrayList();
        this.jyO = new CopyOnWriteArrayList();
        this.jyM = new CopyOnWriteArrayList();
        this.jyQ = new CopyOnWriteArrayList();
        this.jyP = new CopyOnWriteArrayList();
        this.jyR = new CopyOnWriteArrayList();
        this.jyT = new CopyOnWriteArrayList();
        this.jyS = new ConcurrentHashMap();
        this.jyE = new DJIVideoChannelManager();
        this.jyU = new DJIVideoMediaManager(this.jyE);
        this.jyV = new VideoStreamStateManager();
    }

    private VideoChannelStream Wwwwwwwwwwwwwwww(List list0, int v) {
        if(list0 != null && !list0.isEmpty()) {
            for(Object object0: list0) {
                VideoChannelStream videoChannelStream0 = (VideoChannelStream)object0;
                if(videoChannelStream0.dzw().dxX() != v) {
                    continue;
                }
                return videoChannelStream0;
            }
        }
        return null;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, int v, int v1, Role videoSubscriber$Role0) {
        if(list0 == null) {
            return;
        }
        for(Object object0: this.jyS.keySet()) {
            ChannelOptions channelOptions0 = (ChannelOptions)object0;
            if(channelOptions0.dxX() < v || channelOptions0.dxX() > v1) {
                continue;
            }
            PushVideoChannelStream pushVideoChannelStream0 = (PushVideoChannelStream)this.jyS.get(channelOptions0);
            if(pushVideoChannelStream0 == null || !pushVideoChannelStream0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(videoSubscriber$Role0)) {
                continue;
            }
            list0.add(pushVideoChannelStream0);
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ChannelOptions channelOptions0, CameraVideoSource cameraVideoSource0, Role videoSubscriber$Role0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, int v, int v1, Role videoSubscriber$Role0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, DataStreamSource dataStreamSource0) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public DataStreamSource cg(int v, int v1) {
    }

    public List daA() {
    }

    public List daB() {
    }

    private List daC() {
    }

    private Role dan() {
    }

    private void dat() {
    }

    protected void dau() {
    }

    public List dav() {
        return this.jyM;
    }

    public List daw() {
        return this.jyN;
    }

    public List dax() {
        return this.jyO;
    }

    public List day() {
        return this.jyP;
    }

    public List daz() {
        return this.jyQ;
    }

    public void fs(List list0) {
    }

    protected boolean ft(List list0) {
    }

    protected boolean fu(List list0) {
    }

    public boolean isReady() {
    }

    public void onCreate() {
        this.jyE.onCreate();
        this.jyU.onCreate();
    }

    public void onDestroy() {
    }
}


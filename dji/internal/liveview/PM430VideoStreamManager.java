package dji.internal.liveview;

import dji.common.camera.SettingsDefinitions.CameraType;
import dji.common.error.DJIError;
import dji.common.util.CallbackUtils;
import dji.internal.airlink.CameraVideoStream;
import dji.internal.logics.CommonUtil;
import dji.log.DJILog;
import dji.midware.data.model.P3.DataDm368SetLiveVideoParams;
import dji.midware.data.model.P3.DataRcSetMaster.MODE;
import dji.midware.liveview.ChannelOptions.Priority;
import dji.midware.liveview.ChannelOptions;
import dji.midware.liveview.DataStreamSource;
import dji.midware.liveview.VideoChannelStream;
import dji.midware.usb.P3.UsbAccessoryService.VideoStreamSource;
import dji.sdksharedlib.extension.CacheHelper;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class PM430VideoStreamManager extends DJIVideoStreamManager {
    private static final String TAG;
    private static final int jzh;
    private static final int jzi;
    private static final int jzj;
    private Map jzk;
    private PM430BandwidthManager jzl;
    private Runnable jzm;

    private boolean Wwwwwwwwwwwwwwwww(CameraType settingsDefinitions$CameraType0) {
    }

    private DataStreamSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraVideoStream cameraVideoStream0) {
    }

    public VideoChannelStream Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraVideoStream cameraVideoStream0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoChannelStream videoChannelStream0) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraVideoStream cameraVideoStream0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoChannelStream videoChannelStream0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraVideoStream cameraVideoStream0) {
    }

    private ChannelRangeType Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoChannelStream videoChannelStream0, CameraVideoStream cameraVideoStream0) {
    }

    private VideoChannelStream Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataStreamSource dataStreamSource0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraVideoStream cameraVideoStream0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PM430VideoStreamManager pM430VideoStreamManager0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, int v2, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        List list0 = this.dav();
        if(list0 != null && list0.size() > 0) {
            DataDm368SetLiveVideoParams dataDm368SetLiveVideoParams0 = new DataDm368SetLiveVideoParams();
            dataDm368SetLiveVideoParams0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww((CommonUtil.isChannelBRc() ? MODE.Slave : MODE.Master));
            for(Object object0: list0) {
                VideoChannelStream videoChannelStream0 = (VideoChannelStream)object0;
                if(videoChannelStream0 == null || videoChannelStream0.dzw() == null) {
                    continue;
                }
                int v2 = videoChannelStream0.dzw().dxX();
                ChannelOptions channelOptions0 = new ChannelOptions(v2);
                Priority channelOptions$Priority0 = videoChannelStream0.dzw().dza();
                int v3 = videoChannelStream0.dzw().getBandwidth();
                VideoStreamSource usbAccessoryService$VideoStreamSource0 = this.jyE.GB(v2);
                if(usbAccessoryService$VideoStreamSource0 == VideoStreamSource.Camera) {
                    channelOptions$Priority0 = Priority.HIGHEST;
                    v3 = v;
                }
                else if(usbAccessoryService$VideoStreamSource0 == VideoStreamSource.Fpv) {
                    channelOptions$Priority0 = Priority.HIGH;
                    v3 = v1;
                }
                channelOptions0.QO(v3);
                channelOptions0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(channelOptions$Priority0);
                dataDm368SetLiveVideoParams0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(channelOptions0);
            }
            if(dataDm368SetLiveVideoParams0.dtb()) {
                dataDm368SetLiveVideoParams0.start(CallbackUtils.getSetterDJIDataCallback(dJISDKCacheHWAbstraction$InnerCallback0));
                return;
            }
        }
        CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJIError.COMMON_EXECUTION_FAILED);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, VideoStreamSource usbAccessoryService$VideoStreamSource0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataStreamSource dataStreamSource0, DataStreamSource dataStreamSource1, boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraVideoStream cameraVideoStream0, CameraVideoStream cameraVideoStream1) {
        if(!this.isReady()) {
            DJILog.logWriteD("PM430VideoStreamManager", "data not ready : channel model " + CacheHelper.AT("Mode"), "PM430VideoStreamManager");
            return false;
        }
        ArrayList arrayList0 = new ArrayList();
        this.jyE.dah();
        if(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(cameraVideoStream0)) {
            VideoChannelStream videoChannelStream0 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(cameraVideoStream0);
            ChannelRangeType dJIVideoChannelManager$ChannelRangeType0 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(videoChannelStream0, cameraVideoStream0);
            if(dJIVideoChannelManager$ChannelRangeType0 == ChannelRangeType.SDR_MA) {
                videoChannelStream0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jyE.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(videoChannelStream0, VideoStreamSource.Camera, dJIVideoChannelManager$ChannelRangeType0));
                arrayList0.add(videoChannelStream0);
            }
        }
        if(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(cameraVideoStream1)) {
            VideoChannelStream videoChannelStream1 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(cameraVideoStream1);
            ChannelRangeType dJIVideoChannelManager$ChannelRangeType1 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(videoChannelStream1, cameraVideoStream1);
            if(dJIVideoChannelManager$ChannelRangeType1 == ChannelRangeType.SDR_MA) {
                videoChannelStream1.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jyE.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(videoChannelStream1, VideoStreamSource.Fpv, dJIVideoChannelManager$ChannelRangeType1));
                arrayList0.add(videoChannelStream1);
            }
        }
        this.jyE.dai();
        return this.ft(arrayList0);
    }

    private void daJ() {
    }

    private void daK() {
    }

    protected void daL() {
        Iterator iterator0 = this.dav().iterator();
        int v = 0;
        int v1 = 0;
        int v2 = 0;
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            VideoChannelStream videoChannelStream0 = (VideoChannelStream)object0;
            if(videoChannelStream0 == null) {
                continue;
            }
            if(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(videoChannelStream0)) {
                v2 = 1;
                continue;
            }
            v1 += videoChannelStream0.dzw().getBandwidth();
        }
        if(v1 == 0) {
            for(Object object1: this.dav()) {
                VideoChannelStream videoChannelStream1 = (VideoChannelStream)object1;
                if(videoChannelStream1 == null || (this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(videoChannelStream1))) {
                    continue;
                }
                videoChannelStream1.dzw().QO(50);
                v1 += 50;
            }
        }
        if(v2 != 0) {
            v = v1 == 0 ? 100 : v1;
        }
        DataDm368SetLiveVideoParams dataDm368SetLiveVideoParams0 = new DataDm368SetLiveVideoParams();
        dataDm368SetLiveVideoParams0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww((CommonUtil.isChannelBRc() ? MODE.Slave : MODE.Master));
        for(Object object2: this.dav()) {
            VideoChannelStream videoChannelStream2 = (VideoChannelStream)object2;
            if(videoChannelStream2 == null) {
                continue;
            }
            boolean z = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(videoChannelStream2);
            int v3 = z ? v : videoChannelStream2.dzw().getBandwidth();
            ChannelOptions channelOptions0 = new ChannelOptions(videoChannelStream2.dzw().dxX());
            if(v2 == 0) {
                channelOptions0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Priority.HIGHEST);
            }
            else if(z) {
                channelOptions0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Priority.HIGHEST);
            }
            else {
                channelOptions0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Priority.HIGH);
            }
            channelOptions0.QO(v3 * 100 / (v1 + v));
            dataDm368SetLiveVideoParams0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(channelOptions0);
        }
        if(dataDm368SetLiveVideoParams0.dtb()) {
            dataDm368SetLiveVideoParams0.start(null);
        }
    }

    private boolean daM() {
    }

    public List daN() {
    }

    @Override  // dji.internal.liveview.DJIVideoStreamManager
    protected void dau() {
    }

    private void fw(List list0) {
    }

    private boolean isInPlaybackMode(int v) {
    }

    public void stopPlayback() {
    }

    class dji.internal.liveview.PM430VideoStreamManager.1 implements Runnable {
        final PM430VideoStreamManager jzn;

        dji.internal.liveview.PM430VideoStreamManager.1(PM430VideoStreamManager pM430VideoStreamManager0) {
        }

        @Override
        public void run() {
        }
    }

}


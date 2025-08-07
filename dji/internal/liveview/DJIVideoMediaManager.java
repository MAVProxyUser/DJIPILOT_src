package dji.internal.liveview;

import androidx.collection.ArrayMap;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.model.P3.DataDm368OnDemandIStatus;
import dji.midware.liveview.CameraVideoSource;
import dji.midware.liveview.CodecFormat;
import dji.midware.liveview.DJIVideoMediaService;
import dji.midware.liveview.MediaOptions;
import dji.midware.liveview.VideoDataSource;
import dji.midware.usb.P3.UsbAccessoryService.VideoStreamSource;
import java.util.List;
import java.util.Map;

public class DJIVideoMediaManager implements DJIVideoMediaService {
    class OnDemandICmdReporter {
        private static final int jyI;
        private DataDm368OnDemandIStatus jyJ;
        private long jyK;
        final DJIVideoMediaManager jyL;

        OnDemandICmdReporter(DJIVideoMediaManager dJIVideoMediaManager0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, boolean z, DeviceType deviceType0, int v1) {
        }
    }

    private static final String TAG;
    private List jyD;
    private DJIVideoChannelManager jyE;
    private ArrayMap jyF;
    private Map jyG;
    private OnDemandICmdReporter jyH;

    public DJIVideoMediaManager(DJIVideoChannelManager dJIVideoChannelManager0) {
    }

    @Override  // dji.midware.liveview.DJIVideoMediaService
    public CodecFormat GH(int v) {
    }

    @Override  // dji.midware.liveview.DJIVideoMediaService
    public boolean GI(int v) {
    }

    private CameraVideoSource GJ(int v) {
    }

    @Override  // dji.midware.liveview.DJIVideoMediaService
    public void Kkkkkkkkkkkkk(int v, boolean z) {
        this.jyG.put(Integer.valueOf(v), Boolean.valueOf(z));
        if(this.checkLteChannel(v)) {
            this.jyH.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, z, DeviceType.WIFI, 3);
        }
    }

    @Override  // dji.midware.liveview.DJIVideoMediaService
    public CodecFormat Wwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoStreamSource usbAccessoryService$VideoStreamSource0) {
    }

    @Override  // dji.midware.liveview.DJIVideoMediaService
    public CameraVideoSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoStreamSource usbAccessoryService$VideoStreamSource0) {
    }

    @Override  // dji.midware.liveview.DJIVideoMediaService
    public MediaOptions Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoStreamSource usbAccessoryService$VideoStreamSource0) {
    }

    static CameraVideoSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVideoMediaManager dJIVideoMediaManager0, int v) {
    }

    @Override  // dji.midware.liveview.DJIVideoMediaService
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoDataSource videoDataSource0, CodecFormat codecFormat0) {
    }

    private boolean checkLteChannel(int v) {
    }

    public void fr(List list0) {
        this.jyD.clear();
        this.jyD.addAll(list0);
    }

    public void onCreate() {
    }

    public void onDestroy() {
    }
}


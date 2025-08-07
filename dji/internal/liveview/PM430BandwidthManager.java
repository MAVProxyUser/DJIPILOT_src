package dji.internal.liveview;

import dji.midware.data.manager.P3.PM430PayloadDataManager;
import dji.midware.liveview.ChannelOptions.Priority;
import dji.midware.liveview.ChannelOptions;
import dji.midware.liveview.VideoDataSource;
import dji.midware.usb.P3.UsbAccessoryService.VideoStreamSource;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class PM430BandwidthManager {
    public static final int jzb;
    public static final int jzc;
    public static final int jzd;
    private Map jze;
    private Map jzf;
    private DJIVideoChannelManager jzg;

    public List Illllllllllllllllllllll(int v, int v1, int v2) {
        VideoDataSource videoDataSource0 = PM430PayloadDataManager.getChannelByIndexForVideo(v);
        VideoDataSource videoDataSource1 = PM430PayloadDataManager.getChannelByIndexForStream(v);
        if(videoDataSource0 != null && videoDataSource1 != null) {
            ChannelOptions channelOptions0 = (ChannelOptions)this.jzf.get(Integer.valueOf(videoDataSource0.value() - 1));
            ChannelOptions channelOptions1 = (ChannelOptions)this.jzf.get(Integer.valueOf(videoDataSource1.value() - 1));
            if(channelOptions0 != null && channelOptions1 != null) {
                this.jzf.remove(Integer.valueOf(videoDataSource0.value() - 1));
                this.jzf.remove(Integer.valueOf(videoDataSource1.value() - 1));
                if(v2 < 0) {
                    v2 = channelOptions1.getBandwidth() + channelOptions0.getBandwidth();
                }
                int v3 = (int)(((float)v1) / 100.0f * ((float)v2));
                List list0 = new ArrayList();
                if(!this.jze.isEmpty()) {
                    list0.addAll(this.jze.values());
                }
                channelOptions0.QO(v3);
                channelOptions0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Priority.NORMAL);
                channelOptions1.QO(v2 - v3);
                channelOptions1.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Priority.NORMAL);
                list0.add(channelOptions0);
                list0.add(channelOptions1);
                list0.addAll(this.jzf.values());
                return list0;
            }
        }
        return null;
    }

    public List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, VideoStreamSource usbAccessoryService$VideoStreamSource0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, DJIVideoChannelManager dJIVideoChannelManager0) {
    }
}


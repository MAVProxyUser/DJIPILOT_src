package dji.midware.usb.P3;

import dji.midware.data.manager.P3.DJIVideoPackManager;
import dji.midware.data.manager.P3.ServiceManager;
import dji.midware.media.DJIVideoDataRecver;
import dji.midware.parser.plugins.DJIPluginLBChanneParser.DJILBChannelListener;

public class LbChannelHandler implements DJILBChannelListener {
    private VideoDataTransferor lob;
    private ServiceManager loc;
    private DJIVideoDataRecver lod;
    private DJIVideoPackManager loe;

    public LbChannelHandler(VideoDataTransferor videoDataTransferor0) {
    }

    @Override  // dji.midware.parser.plugins.DJIPluginLBChanneParser$DJILBChannelListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, byte[] arr_b, int v1, int v2) {
    }
}


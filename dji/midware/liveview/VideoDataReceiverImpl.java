package dji.midware.liveview;

import dji.midware.media.DJIVideoDecoder;
import dji.midware.media.DJIVideoUtil.ExtraMemInvokePoint;
import dji.midware.usb.P3.UsbAccessoryService.VideoStreamSource;
import dji.midware.util.save.StreamDataObserver.ObservingPoint;

public class VideoDataReceiverImpl implements ChannelDataReceiver {
    protected volatile VideoStreamSource dEk;
    private String kLW;
    private VideoDataSource kLX;
    private ExtraMemInvokePoint kLY;
    private ObservingPoint kLZ;
    private static final int kMi;
    private long kMj;
    private CodecFormat kMk;

    public VideoDataReceiverImpl(VideoDataSource videoDataSource0, ExtraMemInvokePoint dJIVideoUtil$ExtraMemInvokePoint0, String s, ObservingPoint streamDataObserver$ObservingPoint0) {
    }

    private void QQ(int v) {
    }

    @Override  // dji.midware.liveview.ChannelDataReceiver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, byte[] arr_b, int v1, int v2) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoDataSource videoDataSource0, CodecFormat codecFormat0) {
    }

    protected ExtraMemInvokePoint dzD() {
        return this.kLY;
    }

    protected VideoDataSource dzE() {
        return this.kLX;
    }

    protected ObservingPoint dzF() {
    }

    private void dzG() {
    }

    private DJIVideoDecoder dzH() {
    }

    private boolean dzI() {
    }

    private DJIVideoChannelService dzb() {
    }

    private DJIVideoMediaService dzc() {
    }

    protected String dzv() {
        return this.kLW;
    }

    protected boolean isNeedRawData() {
    }
}


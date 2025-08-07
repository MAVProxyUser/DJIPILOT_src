package dji.midware.liveview;

import dji.midware.data.manager.P3.PM430PayloadDataManager;
import dji.midware.data.model.common.ByteObject;
import dji.midware.media.DJIVideoUtil.ExtraMemInvokePoint;
import dji.midware.util.save.StreamDataObserver.ObservingPoint;
import dji.midware.util.save.StreamSaver;

public class StreamDataReceiverImpl implements ChannelDataReceiver {
    private String kLW;
    private VideoDataSource kLX;
    private ExtraMemInvokePoint kLY;
    private ObservingPoint kLZ;

    public StreamDataReceiverImpl(VideoDataSource videoDataSource0, ExtraMemInvokePoint dJIVideoUtil$ExtraMemInvokePoint0, String s, ObservingPoint streamDataObserver$ObservingPoint0) {
    }

    @Override  // dji.midware.liveview.ChannelDataReceiver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, byte[] arr_b, int v1, int v2) {
        if(v != this.kLX.value) {
            this.kLX = VideoDataSource.find(v);
        }
        if(StreamSaver.lrH) {
            StreamSaver.getInstance(this.dzv()).write(arr_b, v1, v2);
        }
        ByteObject byteObject0 = ByteObject.obtain(v2, v, StreamDataParser.class.getSimpleName());
        System.arraycopy(arr_b, v1, byteObject0.getBytes(), 0, v2);
        PM430PayloadDataManager.getInstance().feedData(byteObject0);
    }

    protected String dzv() {
    }
}


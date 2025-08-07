package dji.midware.data.manager.P3;

import dji.midware.data.model.common.ByteObject;
import dji.midware.liveview.VideoDataSource;
import java.util.Map;

public class PM430PayloadDataManager extends DJIPayloadUsbDataManager {
    public interface DataListener {
        void onDataInput(byte[] arg1, int arg2);
    }

    private static final Map khe;
    protected static volatile PM430PayloadDataManager khg;

    static {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, DataListener pM430PayloadDataManager$DataListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, DataListener pM430PayloadDataManager$DataListener0) {
        VideoDataSource videoDataSource0 = PM430PayloadDataManager.getChannelByIndexForVideo(v);
        if(videoDataSource0 != null) {
            PM430PayloadDataManager.khe.put(videoDataSource0, pM430PayloadDataManager$DataListener0);
        }
    }

    @Override  // dji.midware.data.manager.P3.DJIPayloadUsbDataManager
    protected void dpm() {
    }

    @Override  // dji.midware.data.manager.P3.DJIPayloadUsbDataManager
    public void feedData(ByteObject byteObject0) {
    }

    public static VideoDataSource getChannelByIndexForStream(int v) {
    }

    public static VideoDataSource getChannelByIndexForVideo(int v) {
    }

    public static PM430PayloadDataManager getInstance() {
    }
}


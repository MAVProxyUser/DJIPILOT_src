package dji.midware.mop;

import dji.midware.liveview.ChannelDataReceiver;
import dji.midware.util.DJIEventBusUtil;

public class MOPChannelReceiver implements ChannelDataReceiver {
    @Override  // dji.midware.liveview.ChannelDataReceiver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, byte[] arr_b, int v1, int v2) {
        byte[] arr_b1 = new byte[v2];
        System.arraycopy(arr_b, v1, arr_b1, 0, v2);
        MopReceiveData mopReceiveData0 = new Builder().Ll(arr_b1).RI(0).RJ(v2).dFB();
        DJIEventBusUtil.getDefault().post(mopReceiveData0);
    }
}


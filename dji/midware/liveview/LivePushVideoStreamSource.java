package dji.midware.liveview;

import java.util.ArrayList;
import java.util.List;

public class LivePushVideoStreamSource {
    private boolean kLA;
    private int kLB;
    private DataStreamSource kLu;
    private boolean kLv;
    private List kLw;
    private boolean kLx;
    private List kLy;
    private boolean kLz;
    private int mDataLen;

    public static LivePushVideoStreamSource Kkkkkkkkkkkkkkkkkkkkkkkkk(byte[] arr_b, int v) {
        int v9;
        LivePushVideoStreamSource livePushVideoStreamSource0 = new LivePushVideoStreamSource();
        livePushVideoStreamSource0.kLu = DataStreamSource.Kkkkkkkkkkkkkkkkkkkkkkkkkk(arr_b, v);
        int v1 = 5 + v;
        boolean z = false;
        livePushVideoStreamSource0.kLv = arr_b[4 + v] == 1;
        if(livePushVideoStreamSource0.kLv) {
            ArrayList arrayList0 = new ArrayList();
            int v2 = arr_b[v1];
            int v3 = v1 + 1;
            for(int v4 = 0; v4 < v2; ++v4) {
                VideoSubscriber videoSubscriber0 = VideoSubscriber.Kkkkkkkkkkkkkkkkkkkkkkkk(arr_b, v3);
                v3 += videoSubscriber0.getDataLen();
                arrayList0.add(videoSubscriber0);
            }
            livePushVideoStreamSource0.kLw = arrayList0;
            v1 = v3;
        }
        int v5 = v1 + 1;
        livePushVideoStreamSource0.kLx = arr_b[v1] == 1;
        if(livePushVideoStreamSource0.kLx) {
            ArrayList arrayList1 = new ArrayList();
            int v6 = arr_b[v5];
            int v7 = v5 + 1;
            for(int v8 = 0; v8 < v6; ++v8) {
                VideoSubscriber videoSubscriber1 = VideoSubscriber.Kkkkkkkkkkkkkkkkkkkkkkkk(arr_b, v7);
                v7 += videoSubscriber1.getDataLen();
                arrayList1.add(videoSubscriber1);
            }
            livePushVideoStreamSource0.kLy = arrayList1;
            v5 = v7;
        }
        livePushVideoStreamSource0.kLA = arr_b[v5] == 1;
        if(livePushVideoStreamSource0.kLA) {
            v9 = v5 + 2;
            livePushVideoStreamSource0.kLB = arr_b[v5 + 1];
        }
        else {
            v9 = v5 + 1;
        }
        if(arr_b[v9] == 1) {
            z = true;
        }
        livePushVideoStreamSource0.kLz = z;
        livePushVideoStreamSource0.mDataLen = v9 + 1 - v;
        return livePushVideoStreamSource0;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataStreamSource dataStreamSource0) {
    }

    public boolean dzf() {
    }

    public boolean dzg() {
    }

    public DataStreamSource dzh() {
    }

    public boolean dzi() {
    }

    public boolean dzj() {
    }

    public int dzk() {
    }

    public List dzl() {
    }

    public List dzm() {
    }

    public int getDataLen() {
    }
}


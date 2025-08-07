package dji.midware.media.metadata;

import dji.midware.data.config.P3.Ccode;
import dji.midware.data.config.P3.ProductType;
import dji.midware.data.model.P3.DataCameraGetPushShotParams;
import dji.midware.data.model.P3.DataCameraGetPushStateInfo;
import dji.midware.data.model.P3.DataCameraGetVideoParams;
import dji.midware.data.model.P3.DataOsdGetPushCommon;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.util.DJIEventBusUtil;
import java.util.Date;

public class VideoRecordInfoSetter {
    private static final String TAG;
    private VideoRecordInfo kVf;
    private String kVg;
    private boolean kVh;
    private boolean kVi;
    private boolean kVj;
    private boolean kVk;
    private boolean kVl;
    private boolean kVm;

    public VideoRecordInfoSetter(VideoRecordInfo videoRecordInfo0, Date date0, int v, int v1, String s, String s1) {

        class dji.midware.media.metadata.VideoRecordInfoSetter.1 implements DJIDataCallBack {
            final VideoRecordInfoSetter kVn;

            dji.midware.media.metadata.VideoRecordInfoSetter.1(VideoRecordInfoSetter videoRecordInfoSetter0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Rl(int v) {
        this.kVf.Rl(v);
        this.dCv();
    }

    public void Rq(int v) {
    }

    public void cQ(int v, int v1) {
    }

    public void dCv() {
    }

    public void onDestroy() {
        DJIEventBusUtil.fj(this);
    }

    public void onEvent3BackgroundThread(ProductType productType0) {
    }

    public void onEvent3BackgroundThread(DataCameraGetPushShotParams dataCameraGetPushShotParams0) {
    }

    public void onEvent3BackgroundThread(DataCameraGetPushStateInfo dataCameraGetPushStateInfo0) {
    }

    public void onEvent3BackgroundThread(DataCameraGetVideoParams dataCameraGetVideoParams0) {
    }

    public void onEvent3BackgroundThread(DataOsdGetPushCommon dataOsdGetPushCommon0) {
    }
}


package dji.sdksharedlib.hardware.abstractions.airlink.ocusync;

import dji.common.airlink.PhysicalSource;
import dji.common.airlink.VideoFeedPriority;
import dji.internal.airlink.CameraVideoStream.VideoStreamIndex;
import dji.internal.airlink.CameraVideoStream;
import dji.internal.liveview.PM430VideoStreamManager;
import dji.internal.logics.CommonUtil;
import dji.midware.data.model.P3.DataCameraGetPushStateInfo.CameraType;
import dji.midware.data.model.P3.DataDm368PushVideoStreamStatus;
import dji.midware.liveview.DataStreamSource;
import dji.midware.liveview.LivePushVideoStreamSource;
import dji.sdksharedlib.extension.CacheHelper;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.store.DJISDKCacheParamValue;
import dji.sdksharedlib.store.DJISDKCacheStoreLayer;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class DJIOcuSyncDualBandLinkPM430Abstraction extends DJIOcuSyncDualBandLinkPM420Abstraction {
    private PM430VideoStreamManager lPg;

    public void Kkkkkkk(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    private CameraVideoStream[] Tf(int v) {
    }

    private CameraType Wwwwwwwwwwwwwww(List list0, int v) {
        if(list0 != null && list0.size() > 0) {
            for(Object object0: list0) {
                LivePushVideoStreamSource livePushVideoStreamSource0 = (LivePushVideoStreamSource)object0;
                if(livePushVideoStreamSource0 == null || livePushVideoStreamSource0.dzh() == null || livePushVideoStreamSource0.dzh().getPosition() != v) {
                    continue;
                }
                DataStreamSource dataStreamSource0 = livePushVideoStreamSource0.dzh();
                if(dataStreamSource0.dze()) {
                    return CameraType.DJIPayloadCamera;
                }
                if(!dataStreamSource0.isCamera()) {
                    continue;
                }
                return CameraType.find(dataStreamSource0.getSubType());
            }
        }
        return CameraType.OTHER;
    }

    private VideoStreamIndex Wwwwwwwwwwwwwwww(dji.common.camera.SettingsDefinitions.CameraType settingsDefinitions$CameraType0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.airlink.ocusync.DJIOcuSyncDualBandLinkPM420Abstraction
    public void Wwwwwwwwwwwwwwwwwwwwww(float f, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataStreamSource dataStreamSource0) {
        return dataStreamSource0 == null ? false : !dataStreamSource0.isCamera() || !CommonUtil.isGD610Camera(CameraType.find(dataStreamSource0.getSubType())) || dataStreamSource0.getIndex() == VideoStreamIndex.SECOND_STREAM.value();
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.airlink.ocusync.DJIOcuSyncDualBandLinkPM420Abstraction
    protected CameraType Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(PhysicalSource physicalSource0) {
        if(physicalSource0 == PhysicalSource.LEFT_CAM) {
            return (CameraType)CacheHelper.AR("LeftCameraType");
        }
        if(physicalSource0 == PhysicalSource.RIGHT_CAM) {
            return (CameraType)CacheHelper.AR("RightCameraType");
        }
        if(physicalSource0 == PhysicalSource.FPV_CAM) {
            return (CameraType)CacheHelper.AR("FPVCameraType");
        }
        return physicalSource0 == PhysicalSource.TOP_CAM ? ((CameraType)CacheHelper.AR("TopCameraType")) : CameraType.OTHER;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoFeedPriority videoFeedPriority0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoFeedPriority videoFeedPriority0) {
        switch(dji.sdksharedlib.hardware.abstractions.airlink.ocusync.DJIOcuSyncDualBandLinkPM430Abstraction.2.lPi[videoFeedPriority0.ordinal()]) {
            case 1: {
                return 80;
            }
            case 2: {
                return 50;
            }
            case 3: {
                return 20;
            }
            default: {
                return 0;
            }
        }
    }

    private PhysicalSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraType dataCameraGetPushStateInfo$CameraType0, List list0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, CameraVideoStream[] arr_cameraVideoStream) {
        ArrayList arrayList0 = new ArrayList();
        CameraType dataCameraGetPushStateInfo$CameraType0 = this.Wwwwwwwwwwwwwww(list0, CameraVideoStream.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PhysicalSource.LEFT_CAM));
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dataCameraGetPushStateInfo$CameraType0, this.AY("LeftCameraType"));
        arrayList0.add(dataCameraGetPushStateInfo$CameraType0);
        CameraType dataCameraGetPushStateInfo$CameraType1 = this.Wwwwwwwwwwwwwww(list0, CameraVideoStream.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PhysicalSource.RIGHT_CAM));
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dataCameraGetPushStateInfo$CameraType1, this.AY("RightCameraType"));
        arrayList0.add(dataCameraGetPushStateInfo$CameraType1);
        CameraType dataCameraGetPushStateInfo$CameraType2 = this.Wwwwwwwwwwwwwww(list0, CameraVideoStream.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PhysicalSource.TOP_CAM));
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dataCameraGetPushStateInfo$CameraType2, this.AY("TopCameraType"));
        arrayList0.add(dataCameraGetPushStateInfo$CameraType2);
        DJISDKCacheKey dJISDKCacheKey0 = this.AY("FPVCameraType");
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraType.DJICameraFPV, dJISDKCacheKey0);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_cameraVideoStream, arrayList0);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.gn(list0), this.AY("AvailableVideoStreams"));
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraVideoStream[] arr_cameraVideoStream, List list0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoFeedPriority videoFeedPriority0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.airlink.ocusync.DJIOcuSyncDualBandLinkPM420Abstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraVideoStream cameraVideoStream0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.airlink.ocusync.DJIOcuSyncDualBandLinkPM420Abstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, PhysicalSource physicalSource0, PhysicalSource physicalSource1) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.airlink.ocusync.DJIOcuSyncDualBandLinkPM420Abstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, String s1, int v1, DJISDKCacheStoreLayer dJISDKCacheStoreLayer0, OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.airlink.ocusync.DJIOcuSyncDualBandLinkPM420Abstraction
    public void dej() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.airlink.ocusync.DJIOcuSyncDualBandLinkPM420Abstraction
    public void destroy() {
    }

    private CameraVideoStream[] gk(List list0) {
    }

    private void gl(List list0) {
    }

    private void gm(List list0) {
    }

    private CameraVideoStream[] gn(List list0) {

        class dji.sdksharedlib.hardware.abstractions.airlink.ocusync.DJIOcuSyncDualBandLinkPM430Abstraction.1 implements Comparator {
            final DJIOcuSyncDualBandLinkPM430Abstraction lPh;

            dji.sdksharedlib.hardware.abstractions.airlink.ocusync.DJIOcuSyncDualBandLinkPM430Abstraction.1(DJIOcuSyncDualBandLinkPM430Abstraction dJIOcuSyncDualBandLinkPM430Abstraction0) {
            }

            public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraVideoStream cameraVideoStream0, CameraVideoStream cameraVideoStream1) {
                return cameraVideoStream0.cWq() - cameraVideoStream1.cWq();
            }

            @Override
            public int compare(Object object0, Object object1) {
                return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((CameraVideoStream)object0), ((CameraVideoStream)object1));
            }
        }

    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataDm368PushVideoStreamStatus dataDm368PushVideoStreamStatus0) {
        if((dataDm368PushVideoStreamStatus0.isGetted()) && this.lPg != null) {
            dataDm368PushVideoStreamStatus0.dsV();
            this.lPg.fs(dataDm368PushVideoStreamStatus0.biV());
            CameraVideoStream[] arr_cameraVideoStream = this.gk(this.lPg.daN());
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_cameraVideoStream, this.AY("SdrVideoStreamCameras"));
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.gk(this.lPg.day()), this.AY("OtherRoleSdrVideoStreamCameras"));
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dataDm368PushVideoStreamStatus0.biV(), arr_cameraVideoStream);
            this.gm(this.lPg.daB());
            this.gl(this.lPg.daz());
        }
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.airlink.ocusync.DJIOcuSyncDualBandLinkPM420Abstraction
    public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
        super.onValueChange(dJISDKCacheKey0, dJISDKCacheParamValue0, dJISDKCacheParamValue1);
        if(dJISDKCacheParamValue1 != null && dJISDKCacheParamValue1.getData() != null && ("Mode".equals(dJISDKCacheKey0.dXy()))) {
            this.onEvent3BackgroundThread(DataDm368PushVideoStreamStatus.getInstance());
        }
    }

    class dji.sdksharedlib.hardware.abstractions.airlink.ocusync.DJIOcuSyncDualBandLinkPM430Abstraction.2 {
        static final int[] lPi;

        static {
        }
    }

}


package dji.sdksharedlib.hardware.abstractions.flightcontroller.virtualfence;

import dji.common.error.DJIError;
import dji.common.error.DJIFlightControllerError;
import dji.common.flightcontroller.virtualfence.AreaShape;
import dji.common.flightcontroller.virtualfence.FlightHeightType;
import dji.common.flightcontroller.virtualfence.VirtualCircleFenceArea;
import dji.common.flightcontroller.virtualfence.VirtualFenceArea.Builder;
import dji.common.flightcontroller.virtualfence.VirtualFenceArea;
import dji.common.flightcontroller.virtualfence.VirtualPolygonFenceArea;
import dji.common.util.CallbackUtils;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataFlightDeleteVFenceData;
import dji.midware.data.model.P3.DataFlightSetVFenceData;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.hardware.abstractions.DJISubComponentHWAbstraction;
import dji.sdksharedlib.store.DJISDKCacheStoreLayer;
import dji.sdksharedlib.util.Util;
import java.util.ArrayList;

public class VirtualFenceAbstraction extends DJISubComponentHWAbstraction {
    public void Illllllllllll(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.virtualfence.VirtualFenceAbstraction.4 implements DJIDataCallBack {
            final VirtualFenceAbstraction lZj;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.virtualfence.VirtualFenceAbstraction.4(VirtualFenceAbstraction virtualFenceAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    private VirtualCircleFenceArea Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dji.midware.data.model.P3.DataFlightSetVFenceData.VirtualCircleFenceArea dataFlightSetVFenceData$VirtualCircleFenceArea0) {
    }

    private VirtualPolygonFenceArea Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dji.midware.data.model.P3.DataFlightSetVFenceData.VirtualPolygonFenceArea dataFlightSetVFenceData$VirtualPolygonFenceArea0) {
        return dataFlightSetVFenceData$VirtualPolygonFenceArea0 == null ? null : new VirtualPolygonFenceArea(dataFlightSetVFenceData$VirtualPolygonFenceArea0.getTotalPointsCount(), Util.Kkkkkkkkkkkkkkkkkkk(dataFlightSetVFenceData$VirtualPolygonFenceArea0.getCoordinatePoints()));
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArrayList arrayList0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.virtualfence.VirtualFenceAbstraction.1 implements DJIDataCallBack {
            final VirtualFenceAbstraction lZj;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.virtualfence.VirtualFenceAbstraction.1(VirtualFenceAbstraction virtualFenceAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                if(DataFlightSetVFenceData.getInstance().getRspResult()) {
                    CallbackUtils.onSuccess(this.val$callback, null);
                    return;
                }
                DJIError dJIError0 = DJIFlightControllerError.getSetVirtualFenceErrorCode(DataFlightSetVFenceData.getInstance().dtE());
                CallbackUtils.onFailure(this.val$callback, dJIError0);
            }
        }

    }

    private VirtualFenceArea Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dji.midware.data.model.P3.DataFlightGetVFenceData.VirtualFenceArea dataFlightGetVFenceData$VirtualFenceArea0) {
        return new Builder().areaId(dataFlightGetVFenceData$VirtualFenceArea0.getAreaId()).areaShape(AreaShape.find(dataFlightGetVFenceData$VirtualFenceArea0.getAreaShape().value())).circleFenceArea(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dataFlightGetVFenceData$VirtualFenceArea0.getCircleFenceArea())).polygonFenceArea(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dataFlightGetVFenceData$VirtualFenceArea0.getPolygonFenceArea())).flightHeight(dataFlightGetVFenceData$VirtualFenceArea0.getFlightHeight()).flightHeightType(FlightHeightType.find(dataFlightGetVFenceData$VirtualFenceArea0.getFlightHeightType().value())).isFlightAllowed(dataFlightGetVFenceData$VirtualFenceArea0.isFlightAllowed()).build();
    }

    static VirtualFenceArea Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VirtualFenceAbstraction virtualFenceAbstraction0, dji.midware.data.model.P3.DataFlightGetVFenceData.VirtualFenceArea dataFlightGetVFenceData$VirtualFenceArea0) {
    }

    private dji.midware.data.model.P3.DataFlightSetVFenceData.VirtualCircleFenceArea Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VirtualCircleFenceArea virtualCircleFenceArea0) {
    }

    private dji.midware.data.model.P3.DataFlightSetVFenceData.VirtualFenceArea Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VirtualFenceArea virtualFenceArea0) {
    }

    private dji.midware.data.model.P3.DataFlightSetVFenceData.VirtualPolygonFenceArea Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VirtualPolygonFenceArea virtualPolygonFenceArea0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISubComponentHWAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, String s1, int v1, DJISDKCacheStoreLayer dJISDKCacheStoreLayer0, OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0) {
        super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, v, s1, v1, dJISDKCacheStoreLayer0, dJISDKCacheHWAbstraction$OnValueChangeListener0);
    }

    public void bN(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.virtualfence.VirtualFenceAbstraction.2 implements DJIDataCallBack {
            final VirtualFenceAbstraction lZj;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.virtualfence.VirtualFenceAbstraction.2(VirtualFenceAbstraction virtualFenceAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void bO(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.virtualfence.VirtualFenceAbstraction.3 implements DJIDataCallBack {
            final VirtualFenceAbstraction lZj;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.virtualfence.VirtualFenceAbstraction.3(VirtualFenceAbstraction virtualFenceAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                if(DataFlightDeleteVFenceData.getInstance().getRspResult()) {
                    CallbackUtils.onSuccess(this.val$callback, null);
                    return;
                }
                CallbackUtils.onFailure(this.val$callback, DJIFlightControllerError.COMMON_EXECUTION_FAILED);
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void deb() {
    }
}


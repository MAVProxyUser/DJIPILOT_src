package dji.sdksharedlib.hardware.abstractions.basestation;

import dji.common.error.DJIError;
import dji.common.error.DJIFlightControllerError;
import dji.common.flightcontroller.LocationCoordinate3D;
import dji.common.util.CallbackUtils;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataRTKGetMultiParam;
import dji.midware.data.model.P3.DataRTKSetMultiParam;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;

public class DJIPM430BaseStationAbstraction extends DJIBaseStationAbstraction {
    private static final String lPI;
    private static final int lPJ;
    private static final String lPL;
    private String password;

    static {
    }

    private void Bb(String s) {
    }

    public void Illlllllllllllllllll(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.basestation.DJIPM430BaseStationAbstraction.4 implements DJIDataCallBack {
            final DataRTKGetMultiParam lPO;
            final DJIPM430BaseStationAbstraction lPQ;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.basestation.DJIPM430BaseStationAbstraction.4(DJIPM430BaseStationAbstraction dJIPM430BaseStationAbstraction0, DataRTKGetMultiParam dataRTKGetMultiParam0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Illllllllllllllllllll(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.basestation.DJIBaseStationAbstraction
    public void Illlllllllllllllllllllll(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.basestation.DJIPM430BaseStationAbstraction.7 implements DJIDataCallBack {
            final DataRTKSetMultiParam lPM;
            final DJIPM430BaseStationAbstraction lPQ;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.basestation.DJIPM430BaseStationAbstraction.7(DJIPM430BaseStationAbstraction dJIPM430BaseStationAbstraction0, DataRTKSetMultiParam dataRTKSetMultiParam0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                DJIError dJIError0 = DJIFlightControllerError.getDJIError(ccode0);
                CallbackUtils.onFailure(this.val$callback, dJIError0);
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.basestation.DJIBaseStationAbstraction
    public void Illllllllllllllllllllllll(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.basestation.DJIPM430BaseStationAbstraction.6 implements DJIDataCallBack {
            final DataRTKGetMultiParam lPO;
            final DJIPM430BaseStationAbstraction lPQ;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.basestation.DJIPM430BaseStationAbstraction.6(DJIPM430BaseStationAbstraction dJIPM430BaseStationAbstraction0, DataRTKGetMultiParam dataRTKGetMultiParam0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                DJIError dJIError0 = DJIFlightControllerError.getDJIError(ccode0);
                CallbackUtils.onFailure(this.val$callback, dJIError0);
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.basestation.DJIPM430BaseStationAbstraction.3 implements DJIDataCallBack {
            final DataRTKSetMultiParam lPM;
            final DJIPM430BaseStationAbstraction lPQ;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.basestation.DJIPM430BaseStationAbstraction.3(DJIPM430BaseStationAbstraction dJIPM430BaseStationAbstraction0, DataRTKSetMultiParam dataRTKSetMultiParam0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    static DJISDKCacheKey Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIPM430BaseStationAbstraction dJIPM430BaseStationAbstraction0, String s) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIPM430BaseStationAbstraction dJIPM430BaseStationAbstraction0, Object object0, DJISDKCacheKey dJISDKCacheKey0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIPM430BaseStationAbstraction dJIPM430BaseStationAbstraction0, String s) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.basestation.DJIBaseStationAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationCoordinate3D locationCoordinate3D0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.basestation.DJIPM430BaseStationAbstraction.5 implements DJIDataCallBack {
            final DataRTKSetMultiParam lPM;
            final DJIPM430BaseStationAbstraction lPQ;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.basestation.DJIPM430BaseStationAbstraction.5(DJIPM430BaseStationAbstraction dJIPM430BaseStationAbstraction0, DataRTKSetMultiParam dataRTKSetMultiParam0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                DJIError dJIError0 = DJIFlightControllerError.getDJIError(ccode0);
                CallbackUtils.onFailure(this.val$callback, dJIError0);
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                if(this.lPM.getResult() == 0) {
                    CallbackUtils.onSuccess(this.val$callback, null);
                    return;
                }
                DJIError dJIError0 = DJIFlightControllerError.getSetBaseStationParameterErrorCode(this.lPM.getResult());
                CallbackUtils.onFailure(this.val$callback, dJIError0);
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, String s) {

        class dji.sdksharedlib.hardware.abstractions.basestation.DJIPM430BaseStationAbstraction.1 implements DJIDataCallBack {
            final String ePY;
            final DataRTKSetMultiParam lPM;
            final DJIPM430BaseStationAbstraction lPQ;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.basestation.DJIPM430BaseStationAbstraction.1(DJIPM430BaseStationAbstraction dJIPM430BaseStationAbstraction0, DataRTKSetMultiParam dataRTKSetMultiParam0, String s, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, String s, String s1) {

        class dji.sdksharedlib.hardware.abstractions.basestation.DJIPM430BaseStationAbstraction.2 implements DJIDataCallBack {
            final DataRTKSetMultiParam lPM;
            final DJIPM430BaseStationAbstraction lPQ;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.basestation.DJIPM430BaseStationAbstraction.2(DataRTKSetMultiParam dataRTKSetMultiParam0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                DJIPM430BaseStationAbstraction.this = dJIPM430BaseStationAbstraction0;
                this.lPM = dataRTKSetMultiParam0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                super();
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }
}


package dji.internal;

import dji.midware.data.config.P3.Ccode;
import dji.midware.data.config.P3.ProductType;
import dji.midware.data.manager.P3.DJIProductManager;
import dji.midware.data.model.P3.DataOsdSetSdrAssitantRead.SdrCpuType;
import dji.midware.data.model.P3.DataOsdSetSdrAssitantRead.SdrDataType;
import dji.midware.data.model.P3.DataOsdSetSdrAssitantRead.SdrDeviceType;
import dji.midware.data.model.P3.DataOsdSetSdrAssitantWrite;
import dji.midware.interfaces.DJIDataCallBack;

public class PilotLinkHighPowerHelper {
    static class Holder {
        private static PilotLinkHighPowerHelper jkr;

        static {
        }

        static PilotLinkHighPowerHelper cVw() {
        }
    }

    private static final String STR_AREA_CODE_CHINA;
    private static final String STR_AREA_CODE_USA;
    private boolean fVE;
    private static final int jkn;
    private static final int jko;

    private PilotLinkHighPowerHelper() {
    }

    PilotLinkHighPowerHelper(dji.internal.PilotLinkHighPowerHelper.1 pilotLinkHighPowerHelper$10) {
    }

    private boolean IIlllllll(byte[] arr_b) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PilotLinkHighPowerHelper pilotLinkHighPowerHelper0, SdrDeviceType dataOsdSetSdrAssitantRead$SdrDeviceType0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SdrDeviceType dataOsdSetSdrAssitantRead$SdrDeviceType0, int v) {
        if(v > 2) {
            return;
        }
        new DataOsdSetSdrAssitantWrite().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SdrCpuType.CP_A7).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SdrDataType.Byte_Data).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dataOsdSetSdrAssitantRead$SdrDeviceType0).OE(0xFFFF0065).OF(1).start(new DJIDataCallBack(v, dataOsdSetSdrAssitantRead$SdrDeviceType0) {
            final int guc;
            final SdrDeviceType jkp;
            final PilotLinkHighPowerHelper jkq;

            private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SdrDeviceType dataOsdSetSdrAssitantRead$SdrDeviceType0, int v) {
                PilotLinkHighPowerHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jkq, dataOsdSetSdrAssitantRead$SdrDeviceType0, v);
            }

            public static void lambda$emRRfRv30OWV-y0J7M3Sakfkekw(dji.internal.PilotLinkHighPowerHelper.1 pilotLinkHighPowerHelper$10, SdrDeviceType dataOsdSetSdrAssitantRead$SdrDeviceType0, int v) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    private boolean cVr() {
    }

    public boolean cVs() {
    }

    public boolean cVt() {
    }

    public boolean cVu() {
    }

    private boolean cVv() {
    }

    public void destroy() {
    }

    public static PilotLinkHighPowerHelper getInstance() {
        return Holder.cVw();
    }

    private boolean isPM420Platform() {
        ProductType productType0 = DJIProductManager.getInstance().dpo();
        return ProductType.PM420 == productType0 || ProductType.PM420PRO == productType0 || ProductType.PM420PRO_RTK == productType0;
    }

    public void onCreate() {
    }

    public String vv(String s) {
        return !this.cVt() || !"CN".equalsIgnoreCase(s) ? s : "US";
    }
}


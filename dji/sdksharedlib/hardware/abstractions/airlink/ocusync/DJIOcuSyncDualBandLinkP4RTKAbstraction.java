package dji.sdksharedlib.hardware.abstractions.airlink.ocusync;

import dji.common.airlink.OcuSyncFrequencyBand;
import dji.common.error.DJIError;
import dji.common.util.CallbackUtils;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.store.DJISDKCacheParamValue;

public class DJIOcuSyncDualBandLinkP4RTKAbstraction extends DJIOcuSyncDualBandLinkAbstraction {
    private static final OcuSyncFrequencyBand[] lOO;

    static {
        DJIOcuSyncDualBandLinkP4RTKAbstraction.lOO = new OcuSyncFrequencyBand[]{OcuSyncFrequencyBand.FREQUENCY_BAND_5_DOT_8_GHZ};
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.airlink.ocusync.DJIOcuSyncDualBandLinkAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OcuSyncFrequencyBand ocuSyncFrequencyBand0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJIError.COMMON_UNSUPPORTED);
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.airlink.ocusync.DJIOcuSyncDualBandLinkAbstraction
    protected OcuSyncFrequencyBand[] dSB() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.airlink.ocusync.DJIOcuSyncDualBandLinkAbstraction
    public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
        super.onValueChange(dJISDKCacheKey0, dJISDKCacheParamValue0, dJISDKCacheParamValue1);
    }
}


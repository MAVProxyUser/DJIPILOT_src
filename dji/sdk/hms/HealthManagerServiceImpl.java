package dji.sdk.hms;

import dji.common.healthmanager.FaultInfoPack;
import dji.common.healthmanager.FaultInfoUpdateListener;
import dji.sdksharedlib.extension.CacheHelper;
import dji.sdksharedlib.extension.KeyHelper;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.store.DJISDKCacheParamValue;
import java.util.List;

public class HealthManagerServiceImpl implements HealthManagerService {
    static class Inner {
        private static HealthManagerServiceImpl lHf;

        static {
        }

        static HealthManagerServiceImpl dOr() {
            return Inner.lHf;
        }
    }

    private List listeners;
    private DJIParamAccessListener paramAccessListener;

    private HealthManagerServiceImpl() {
    }

    HealthManagerServiceImpl(dji.sdk.hms.HealthManagerServiceImpl.1 healthManagerServiceImpl$10) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FaultInfoPack faultInfoPack0) {
    }

    @Override  // dji.sdk.hms.HealthManagerService
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FaultInfoUpdateListener faultInfoUpdateListener0) {
    }

    @Override  // dji.sdk.hms.HealthManagerService
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FaultInfoUpdateListener faultInfoUpdateListener0) {
    }

    public static HealthManagerServiceImpl getInstance() {
    }

    public void init() {
        CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.paramAccessListener, KeyHelper.getHealthManagerKey("FaultPush"));
    }

    public void lambda$new$0$HealthManagerServiceImpl(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
        if(dJISDKCacheParamValue1 != null && dJISDKCacheParamValue1.getData() != null && ((dJISDKCacheParamValue1.getData() instanceof FaultInfoPack))) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((FaultInfoPack)dJISDKCacheParamValue1.getData()));
        }
    }

    public void release() {
    }

    class dji.sdk.hms.HealthManagerServiceImpl.1 {
    }

}


package dji.sdksharedlib.extension;

import dji.common.error.DJIError;
import dji.sdksharedlib.DJISDKCache;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIActionCallback;
import dji.sdksharedlib.listener.DJIGetCallback;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.listener.DJISetCallback;
import dji.sdksharedlib.store.DJISDKCacheParamValue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

public class CacheHelper {
    static class GetCallback implements DJIGetCallback {
        public DJIError error;
        public DJISDKCacheParamValue lLT;
        public boolean lLU;
        public CountDownLatch latch;

        public GetCallback(CountDownLatch countDownLatch0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, TimeUnit timeUnit0) {
        }

        public void await() {
        }

        @Override  // dji.sdksharedlib.listener.DJIGetCallback
        public void onFails(DJIError dJIError0) {
        }

        @Override  // dji.sdksharedlib.listener.DJIGetCallback
        public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            this.lLT = dJISDKCacheParamValue0;
            this.lLU = true;
            this.latch.countDown();
        }
    }

    public static Object AB(String s) {
    }

    public static Object AC(String s) {
    }

    public static Object AD(String s) {
    }

    public static Object AE(String s) {
    }

    public static Object AF(String s) {
    }

    public static Object AG(String s) {
    }

    public static Object AH(String s) {
    }

    public static Object AI(String s) {
    }

    public static Object AJ(String s) {
    }

    public static Object AK(String s) {
    }

    public static Object AL(String s) {
        return CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(KeyHelper.getSpeakerKey(s));
    }

    public static Object AM(String s) {
    }

    public static Object AN(String s) {
    }

    public static Object AO(String s) {
    }

    public static Object AP(String s) {
    }

    public static Object AQ(String s) {
    }

    public static Object AR(String s) {
    }

    public static Object AS(String s) {
        return CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(KeyHelper.getGimbalKey(s));
    }

    public static Object AT(String s) {
        return CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(KeyHelper.getRemoteControllerKey(s));
    }

    public static Object AU(String s) {
        return CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(KeyHelper.getBaseStationKey(s));
    }

    public static Object AV(String s) {
        return CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(KeyHelper.getMobileNetworkKey(s));
    }

    public static Object AW(String s) {
    }

    public static Object Illlllllllllllllll(String s, int v) {
    }

    public static Object Illllllllllllllllll(String s, int v) {
    }

    public static Object Kkkkkkkkkkkkkk(int v, String s) {
        return CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(KeyHelper.getGimbalKey(v, s));
    }

    public static Object Kkkkkkkkkkkkkkk(int v, String s) {
    }

    public static Object Kkkkkkkkkkkkkkkk(int v, String s) {
    }

    public static Object Kkkkkkkkkkkkkkkkk(int v, String s) {
        return CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(KeyHelper.getBatteryBoxKey(v, s));
    }

    public static Object Kkkkkkkkkkkkkkkkkk(int v, String s) {
    }

    public static Object Kkkkkkkkkkkkkkkkkkkkk(String s, boolean z) {
    }

    public static void Wwwwwwwwwwwww(DJIParamAccessListener dJIParamAccessListener0, String[] arr_s) {
    }

    public static void Wwwwwwwwwwwwww(DJIParamAccessListener dJIParamAccessListener0, String[] arr_s) {
    }

    public static void Wwwwwwwwwwwwwww(DJIParamAccessListener dJIParamAccessListener0, String[] arr_s) {
    }

    public static void Wwwwwwwwwwwwwwww(DJIParamAccessListener dJIParamAccessListener0, String[] arr_s) {
    }

    public static void Wwwwwwwwwwwwwwwww(DJIParamAccessListener dJIParamAccessListener0, String[] arr_s) {
    }

    public static void Wwwwwwwwwwwwwwwwww(DJIParamAccessListener dJIParamAccessListener0, String[] arr_s) {
    }

    public static void Wwwwwwwwwwwwwwwwwww(DJIParamAccessListener dJIParamAccessListener0, String[] arr_s) {
    }

    public static void Wwwwwwwwwwwwwwwwwww(String s, DJIGetCallback dJIGetCallback0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwww(DJIParamAccessListener dJIParamAccessListener0, String[] arr_s) {
    }

    public static void Wwwwwwwwwwwwwwwwwwww(String s, DJIGetCallback dJIGetCallback0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwww(String s, Object object0, DJISetCallback dJISetCallback0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwww(DJIParamAccessListener dJIParamAccessListener0, String[] arr_s) {
        CacheHelper.addListener(dJIParamAccessListener0, KeyHelper.getLightbridgeLinkKey(arr_s));
    }

    public static void Wwwwwwwwwwwwwwwwwwwww(String s, DJIGetCallback dJIGetCallback0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwww(String s, Object object0, DJISetCallback dJISetCallback0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwww(DJIParamAccessListener dJIParamAccessListener0, String[] arr_s) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwww(String s, DJIGetCallback dJIGetCallback0) {
        CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(KeyHelper.getBatteryKey(s), dJIGetCallback0);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwww(String s, Object object0, DJISetCallback dJISetCallback0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwww(DJIParamAccessListener dJIParamAccessListener0, String[] arr_s) {
        CacheHelper.addListener(dJIParamAccessListener0, KeyHelper.getAirLinkKey(arr_s));
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwww(String s, DJIGetCallback dJIGetCallback0) {
        CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(KeyHelper.getOcuSyncLinkKey(s), dJIGetCallback0);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwww(String s, Object object0, DJISetCallback dJISetCallback0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwww(DJIParamAccessListener dJIParamAccessListener0, String[] arr_s) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwww(String s, DJIGetCallback dJIGetCallback0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwww(String s, Object object0, DJISetCallback dJISetCallback0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwww(DJIParamAccessListener dJIParamAccessListener0, String[] arr_s) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwww(String s, DJIGetCallback dJIGetCallback0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwww(String s, Object object0, DJISetCallback dJISetCallback0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwww(DJIParamAccessListener dJIParamAccessListener0, String[] arr_s) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwww(String s, DJIGetCallback dJIGetCallback0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwww(String s, Object object0, DJISetCallback dJISetCallback0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwww(DJIParamAccessListener dJIParamAccessListener0, String[] arr_s) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwww(String s, DJIGetCallback dJIGetCallback0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Object object0, DJISetCallback dJISetCallback0) {
    }

    public static Object Wwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISDKCacheKey dJISDKCacheKey0) {
        return CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJISDKCacheKey0, null);
    }

    public static Object Wwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Object object0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIParamAccessListener dJIParamAccessListener0, int v, String[] arr_s) {
        CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJIParamAccessListener0, false, KeyHelper.getMobileNetworkLinkKey(0, v, arr_s));
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIParamAccessListener dJIParamAccessListener0, String[] arr_s) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, DJIGetCallback dJIGetCallback0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Object object0, DJISetCallback dJISetCallback0) {
        CacheHelper.setValue(KeyHelper.getAccessLockerKey(s), object0, dJISetCallback0);
    }

    public static Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Object object0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIParamAccessListener dJIParamAccessListener0, int v, String[] arr_s) {
        CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJIParamAccessListener0, false, KeyHelper.getPayloadKey(v, arr_s));
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIParamAccessListener dJIParamAccessListener0, String[] arr_s) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, DJIGetCallback dJIGetCallback0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Object object0, DJISetCallback dJISetCallback0) {
        CacheHelper.setValue(KeyHelper.getIntelligentFlightAssistantKey(s), object0, dJISetCallback0);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIParamAccessListener dJIParamAccessListener0, int v, String[] arr_s) {
        CacheHelper.addListener(dJIParamAccessListener0, KeyHelper.getPayloadKey(v, arr_s));
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIParamAccessListener dJIParamAccessListener0, String[] arr_s) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, DJIGetCallback dJIGetCallback0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Object object0, DJISetCallback dJISetCallback0) {
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, int v) {
        return object0 == null || !(object0 instanceof Integer) ? v : ((int)(((Integer)object0)));
    }

    public static Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, String s) {
        return CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(KeyHelper.getLensKey(v, v1, s));
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, String s, DJIGetCallback dJIGetCallback0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, String s, Object object0, DJISetCallback dJISetCallback0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIParamAccessListener dJIParamAccessListener0, int v, String[] arr_s) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIParamAccessListener dJIParamAccessListener0, String[] arr_s) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, DJIActionCallback dJIActionCallback0, Object[] arr_object) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, DJIGetCallback dJIGetCallback0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Object object0, DJISetCallback dJISetCallback0) {
        CacheHelper.setValue(KeyHelper.getOcuSyncLinkKey(s), object0, dJISetCallback0);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, String s, DJIActionCallback dJIActionCallback0, Object[] arr_object) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, String s, DJIGetCallback dJIGetCallback0) {
        CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(KeyHelper.getPayloadKey(v, s), dJIGetCallback0);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, String s, Object object0, DJISetCallback dJISetCallback0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIParamAccessListener dJIParamAccessListener0, int v, String[] arr_s) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIParamAccessListener dJIParamAccessListener0, DJISDKCacheKey[] arr_dJISDKCacheKey) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIParamAccessListener dJIParamAccessListener0, String[] arr_s) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, DJIActionCallback dJIActionCallback0, Object[] arr_object) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, DJIGetCallback dJIGetCallback0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Object object0, DJISetCallback dJISetCallback0) {
        CacheHelper.setValue(KeyHelper.getFlightControllerKey(s), object0, dJISetCallback0);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, String s, DJIActionCallback dJIActionCallback0, Object[] arr_object) {
        CacheHelper.performAction(KeyHelper.getCameraKey(v, s), dJIActionCallback0, arr_object);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, String s, DJIGetCallback dJIGetCallback0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, String s, Object object0, DJISetCallback dJISetCallback0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIParamAccessListener dJIParamAccessListener0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIParamAccessListener dJIParamAccessListener0, int v, String[] arr_s) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIParamAccessListener dJIParamAccessListener0, String s) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIParamAccessListener dJIParamAccessListener0, DJISDKCacheKey[] arr_dJISDKCacheKey) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIParamAccessListener dJIParamAccessListener0, String[] arr_s) {
        CacheHelper.addListener(dJIParamAccessListener0, KeyHelper.getProductKey(arr_s));
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, DJIActionCallback dJIActionCallback0, Object[] arr_object) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, DJIGetCallback dJIGetCallback0) {
        CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(KeyHelper.getHandheldControllerKey(s), dJIGetCallback0);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Object object0, DJISetCallback dJISetCallback0) {
    }

    public static DJISDKCacheParamValue Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISDKCacheKey dJISDKCacheKey0, int v) {
        GetCallback cacheHelper$GetCallback0 = new GetCallback(new CountDownLatch(1));
        DJISDKCache.getInstance().getValue(dJISDKCacheKey0, cacheHelper$GetCallback0);
        if(v > 0) {
            cacheHelper$GetCallback0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, TimeUnit.MILLISECONDS);
            return cacheHelper$GetCallback0.lLU ? cacheHelper$GetCallback0.lLT : null;
        }
        cacheHelper$GetCallback0.await();
        return cacheHelper$GetCallback0.lLU ? cacheHelper$GetCallback0.lLT : null;
    }

    public static Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISDKCacheKey dJISDKCacheKey0, Object object0) {
    }

    public static Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISDKCacheParamValue dJISDKCacheParamValue0, Class class0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, String s, DJIActionCallback dJIActionCallback0, Object[] arr_object) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, String s, DJIGetCallback dJIGetCallback0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, String s, Object object0, DJISetCallback dJISetCallback0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, String s, DJIActionCallback dJIActionCallback0, Object[] arr_object) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, String s, DJIGetCallback dJIGetCallback0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, String s, Object object0, DJISetCallback dJISetCallback0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISDKCacheKey dJISDKCacheKey0, DJIGetCallback dJIGetCallback0) {
        DJISDKCache.getInstance().getValue(dJISDKCacheKey0, dJIGetCallback0);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIParamAccessListener dJIParamAccessListener0, int v, int v1, String[] arr_s) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIParamAccessListener dJIParamAccessListener0, int v, String[] arr_s) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIParamAccessListener dJIParamAccessListener0, DJISDKCacheKey dJISDKCacheKey0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIParamAccessListener dJIParamAccessListener0, String s) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIParamAccessListener dJIParamAccessListener0, boolean z, DJISDKCacheKey[] arr_dJISDKCacheKey) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIParamAccessListener dJIParamAccessListener0, DJISDKCacheKey[] arr_dJISDKCacheKey) {
        for(int v = 0; v < arr_dJISDKCacheKey.length; ++v) {
            DJISDKCache.getInstance().startListeningForUpdates(arr_dJISDKCacheKey[v], dJIParamAccessListener0, false);
        }
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, DJIGetCallback dJIGetCallback0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, Object object0, DJISetCallback dJISetCallback0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, DJIActionCallback dJIActionCallback0, Object[] arr_object) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, DJIGetCallback dJIGetCallback0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Object object0, DJISetCallback dJISetCallback0) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, DJIParamAccessListener dJIParamAccessListener0) {
    }

    public static void addListener(DJIParamAccessListener dJIParamAccessListener0, DJISDKCacheKey[] arr_dJISDKCacheKey) {
    }

    public static void performAction(DJISDKCacheKey dJISDKCacheKey0, DJIActionCallback dJIActionCallback0, Object[] arr_object) {
    }

    public static void setValue(DJISDKCacheKey dJISDKCacheKey0, Object object0, DJISetCallback dJISetCallback0) {
    }

    public static boolean toBool(Object object0) {
    }

    public static boolean toBool(Object object0, boolean z) {
    }

    public static double toDouble(Object object0) {
    }

    public static float toFloat(Object object0) {
    }

    public static float toFloat(Object object0, float f) {
    }

    public static int toInt(Object object0) {
    }

    public static long toLong(Object object0) {
    }

    public static short toShort(Object object0) {
    }
}


package dji.sdksharedlib.extension;

import dji.sdksharedlib.keycatalog.DJISDKCacheKey.Builder;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;

public class KeyHelper {
    public static DJISDKCacheKey get(String s, int v, String s1) {
    }

    public static DJISDKCacheKey get(String s, String s1) {
    }

    public static DJISDKCacheKey get(String s, String s1, int v) {
    }

    public static DJISDKCacheKey get(String s, String s1, int v, int v1, String s2) {
    }

    public static DJISDKCacheKey[] get(String s, int v, String[] arr_s) {
        if(arr_s == null) {
            return null;
        }
        DJISDKCacheKey[] arr_dJISDKCacheKey = new DJISDKCacheKey[arr_s.length];
        for(int v1 = 0; v1 < arr_s.length; ++v1) {
            arr_dJISDKCacheKey[v1] = KeyHelper.get(s, v, arr_s[v1]);
        }
        return arr_dJISDKCacheKey;
    }

    public static DJISDKCacheKey[] get(String s, String[] arr_s) {
    }

    public static DJISDKCacheKey[] get(String s, String[] arr_s, int v) {
    }

    public static DJISDKCacheKey getAccessLockerKey(String s) {
        Builder dJISDKCacheKey$Builder0 = new Builder();
        dJISDKCacheKey$Builder0.Bt("FlightController").TQ(0).Bu("AccessLocker").TR(0);
        return dJISDKCacheKey$Builder0.Bv(s).dXB();
    }

    public static DJISDKCacheKey[] getAccessLockerKeys(String[] arr_s) {
        DJISDKCacheKey[] arr_dJISDKCacheKey = new DJISDKCacheKey[arr_s.length];
        Builder dJISDKCacheKey$Builder0 = new Builder();
        dJISDKCacheKey$Builder0.Bt("FlightController").TQ(0).Bu("AccessLocker").TR(0);
        for(int v = 0; v < arr_s.length; ++v) {
            arr_dJISDKCacheKey[v] = dJISDKCacheKey$Builder0.Bv(arr_s[v]).dXB();
        }
        return arr_dJISDKCacheKey;
    }

    public static DJISDKCacheKey getAccessoryKey(String s) {
    }

    public static DJISDKCacheKey[] getAccessoryKey(String[] arr_s) {
        return KeyHelper.get("AccessoryAggregation", arr_s);
    }

    public static DJISDKCacheKey getAirLinkKey(String s) {
    }

    public static DJISDKCacheKey[] getAirLinkKey(String[] arr_s) {
        return KeyHelper.get("AirLink", arr_s);
    }

    public static DJISDKCacheKey getBaseStationKey(String s) {
    }

    public static DJISDKCacheKey[] getBaseStationKey(String[] arr_s) {
    }

    public static DJISDKCacheKey getBatteryAggregationKey(String s) {
    }

    public static DJISDKCacheKey[] getBatteryAggregationKey(String[] arr_s) {
        return KeyHelper.get("Battery", arr_s, 0x7FFFFFFF);
    }

    public static DJISDKCacheKey getBatteryBoxKey(int v, String s) {
    }

    public static DJISDKCacheKey getBatteryKey(int v, String s) {
    }

    public static DJISDKCacheKey getBatteryKey(String s) {
    }

    public static DJISDKCacheKey[] getBatteryKey(int v, String[] arr_s) {
    }

    public static DJISDKCacheKey[] getBatteryKey(String[] arr_s) {
    }

    public static DJISDKCacheKey getBeaconKey(int v, int v1, String s) {
    }

    public static DJISDKCacheKey getBeaconKey(String s) {
    }

    public static DJISDKCacheKey getBigBatteryKey(int v, String s) {
        Builder dJISDKCacheKey$Builder0 = new Builder();
        dJISDKCacheKey$Builder0.Bt("BatteryBox").TQ(0).Bu("BigBatterySub").TR(v);
        return dJISDKCacheKey$Builder0.Bv(s).dXB();
    }

    public static DJISDKCacheKey getCameraKey(int v, String s) {
        return KeyHelper.get("Camera", v, s);
    }

    public static DJISDKCacheKey getCameraKey(String s) {
    }

    public static DJISDKCacheKey[] getCameraKey(int v, String[] arr_s) {
    }

    public static DJISDKCacheKey[] getCameraKey(String[] arr_s) {
    }

    public static DJISDKCacheKey getFlightControllerKey(String s) {
    }

    public static DJISDKCacheKey[] getFlightControllerKey(String[] arr_s) {
    }

    public static DJISDKCacheKey getGimbalKey(int v, String s) {
    }

    public static DJISDKCacheKey getGimbalKey(String s) {
    }

    public static DJISDKCacheKey[] getGimbalKey(int v, String[] arr_s) {
    }

    public static DJISDKCacheKey[] getGimbalKey(String[] arr_s) {
    }

    public static DJISDKCacheKey getHandheldControllerKey(String s) {
    }

    public static DJISDKCacheKey[] getHandheldControllerKey(String[] arr_s) {
    }

    public static DJISDKCacheKey getHealthManagerKey(String s) {
    }

    public static DJISDKCacheKey[] getHealthManagerKeys(String[] arr_s) {
        return KeyHelper.get("HealthManager", arr_s);
    }

    public static DJISDKCacheKey getIntelligentFlightAssistantKey(String s) {
    }

    public static DJISDKCacheKey[] getIntelligentFlightAssistantKeys(String[] arr_s) {
    }

    public static DJISDKCacheKey getLensKey(int v, int v1, String s) {
    }

    public static DJISDKCacheKey[] getLensKey(int v, int v1, String[] arr_s) {
        return KeyHelper.getSubComponentKeys("Camera", "Lens", v, v1, arr_s);
    }

    public static DJISDKCacheKey getLightbridgeLinkKey(int v, int v1, String s) {
    }

    public static DJISDKCacheKey getLightbridgeLinkKey(String s) {
    }

    public static DJISDKCacheKey[] getLightbridgeLinkKey(String[] arr_s) {
    }

    public static DJISDKCacheKey getLogSystemKey(String s) {
    }

    public static DJISDKCacheKey getMOPKeys(String s) {
    }

    public static DJISDKCacheKey getMobileNetworkKey(String s) {
    }

    public static DJISDKCacheKey[] getMobileNetworkKey(String[] arr_s) {
    }

    public static DJISDKCacheKey getMobileNetworkLinkKey(int v, int v1, String s) {
        Builder dJISDKCacheKey$Builder0 = new Builder();
        dJISDKCacheKey$Builder0.Bt("MobileNetwork").TQ(v).Bu("MobileNetworkLink").TR(v1);
        return dJISDKCacheKey$Builder0.Bv(s).dXB();
    }

    public static DJISDKCacheKey getMobileNetworkLinkKey(int v, String s) {
    }

    public static DJISDKCacheKey[] getMobileNetworkLinkKey(int v, int v1, String[] arr_s) {
        DJISDKCacheKey[] arr_dJISDKCacheKey = new DJISDKCacheKey[arr_s.length];
        Builder dJISDKCacheKey$Builder0 = new Builder();
        dJISDKCacheKey$Builder0.Bt("MobileNetwork").TQ(v).Bu("MobileNetworkLink").TR(v1);
        for(int v2 = 0; v2 < arr_s.length; ++v2) {
            arr_dJISDKCacheKey[v2] = dJISDKCacheKey$Builder0.Bv(arr_s[v2]).dXB();
        }
        return arr_dJISDKCacheKey;
    }

    public static DJISDKCacheKey getOcuSyncLinkKey(int v, int v1, String s) {
    }

    public static DJISDKCacheKey getOcuSyncLinkKey(String s) {
        return KeyHelper.getOcuSyncLinkKey(0, 0, s);
    }

    public static DJISDKCacheKey[] getOcuSyncLinkKey(String[] arr_s) {
        DJISDKCacheKey[] arr_dJISDKCacheKey = new DJISDKCacheKey[arr_s.length];
        Builder dJISDKCacheKey$Builder0 = new Builder();
        dJISDKCacheKey$Builder0.Bt("AirLink").TQ(0).Bu("OcuSyncLink").TR(0);
        for(int v = 0; v < arr_s.length; ++v) {
            arr_dJISDKCacheKey[v] = dJISDKCacheKey$Builder0.Bv(arr_s[v]).dXB();
        }
        return arr_dJISDKCacheKey;
    }

    public static DJISDKCacheKey getPayloadKey(int v, String s) {
        return KeyHelper.get("Payload", v, s);
    }

    public static DJISDKCacheKey[] getPayloadKey(int v, String[] arr_s) {
        return KeyHelper.get("Payload", v, arr_s);
    }

    public static DJISDKCacheKey[] getPayloadKey(String[] arr_s) {
        return KeyHelper.get("Payload", arr_s);
    }

    public static DJISDKCacheKey getProductKey(String s) {
    }

    public static DJISDKCacheKey[] getProductKey(String[] arr_s) {
    }

    public static DJISDKCacheKey getRTKDongleKey(int v, int v1, String s) {
        Builder dJISDKCacheKey$Builder0 = new Builder();
        dJISDKCacheKey$Builder0.Bt("AccessoryAggregation").TQ(v).Bu("RTKDongle").TR(v1);
        return dJISDKCacheKey$Builder0.Bv(s).dXB();
    }

    public static DJISDKCacheKey getRTKDongleKey(String s) {
        return KeyHelper.getRTKDongleKey(0, 0, s);
    }

    public static DJISDKCacheKey[] getRTKDongleKeys(String[] arr_s) {
    }

    public static DJISDKCacheKey getRTKKey(String s) {
    }

    public static DJISDKCacheKey[] getRTKKeys(String[] arr_s) {
    }

    public static DJISDKCacheKey getRadarKey(String s) {
    }

    public static DJISDKCacheKey getRemoteControllerKey(String s) {
    }

    public static DJISDKCacheKey[] getRemoteControllerKey(String[] arr_s) {
    }

    public static DJISDKCacheKey getSmallBatteryKey(int v, String s) {
    }

    public static DJISDKCacheKey getSpeakerKey(int v, int v1, String s) {
        Builder dJISDKCacheKey$Builder0 = new Builder();
        dJISDKCacheKey$Builder0.Bt("AccessoryAggregation").TQ(v).Bu("Speaker").TR(v1);
        return dJISDKCacheKey$Builder0.Bv(s).dXB();
    }

    public static DJISDKCacheKey getSpeakerKey(String s) {
    }

    public static DJISDKCacheKey getSpotlightKey(int v, int v1, String s) {
    }

    public static DJISDKCacheKey getSpotlightKey(String s) {
    }

    public static DJISDKCacheKey[] getSpotlightKeys(String[] arr_s) {
        DJISDKCacheKey[] arr_dJISDKCacheKey = new DJISDKCacheKey[arr_s.length];
        Builder dJISDKCacheKey$Builder0 = new Builder();
        dJISDKCacheKey$Builder0.Bt("AccessoryAggregation").TQ(0).Bu("SearchlightLED").TR(0);
        for(int v = 0; v < arr_s.length; ++v) {
            arr_dJISDKCacheKey[v] = dJISDKCacheKey$Builder0.Bv(arr_s[v]).dXB();
        }
        return arr_dJISDKCacheKey;
    }

    public static DJISDKCacheKey[] getSubComponentKeys(String s, String s1, int v, int v1, String[] arr_s) {
    }

    public static DJISDKCacheKey getVirtualFenceKey(String s) {
    }

    public static DJISDKCacheKey getWiFiAirLinkKey(int v, int v1, String s) {
    }

    public static DJISDKCacheKey getWiFiAirLinkKey(String s) {
    }

    public static DJISDKCacheKey[] getWiFiAirLinkKey(String[] arr_s) {
    }
}


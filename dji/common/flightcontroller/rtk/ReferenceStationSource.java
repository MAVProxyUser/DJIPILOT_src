package dji.common.flightcontroller.rtk;

public enum ReferenceStationSource {
    public interface Callback {
        void onReferenceStationSourceUpdate(ReferenceStationSource arg1);
    }

    NONE(0),
    NETWORK_RTK(1),
    BASE_STATION(2),
    DPS(3),
    CUSTOM_NETWORK_SERVICE(4),
    UNKNOWN(100);

    public int value;

    private ReferenceStationSource(int v1) {
        this.value = v1;
    }

    public static ReferenceStationSource find(int v) {
        ReferenceStationSource[] arr_referenceStationSource = ReferenceStationSource.values();
        for(int v1 = 0; v1 < arr_referenceStationSource.length; ++v1) {
            ReferenceStationSource referenceStationSource0 = arr_referenceStationSource[v1];
            if(referenceStationSource0.value == v) {
                return referenceStationSource0;
            }
        }
        return ReferenceStationSource.UNKNOWN;
    }
}


package dji.sdk.realname.aircraftbinding;

import dji.common.realname.AircraftBindingState;

public class CachedObject {
    protected AircraftBindingState aircraftBindingState;
    protected String countryCode;
    protected String phoneNum;
    protected String sn;
    protected CacheObjectSyncState syncState;

    public CachedObject(String s, AircraftBindingState aircraftBindingState0) {
        this.sn = "";
        this.sn = s;
        this.aircraftBindingState = aircraftBindingState0;
        this.phoneNum = "";
        this.countryCode = "";
        this.syncState = CacheObjectSyncState.INITIAL;
    }
}


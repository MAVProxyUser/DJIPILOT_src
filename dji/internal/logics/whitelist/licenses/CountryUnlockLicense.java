package dji.internal.logics.whitelist.licenses;

import dji.flysafe.v3.License;
import dji.midware.data.model.P3.DataWhiteListRequestLicense;

public class CountryUnlockLicense extends WhiteListLicense {
    private int jBq;

    public CountryUnlockLicense() {
    }

    public CountryUnlockLicense(License license0) {
    }

    public CountryUnlockLicense(DataWhiteListRequestLicense dataWhiteListRequestLicense0, int v) {
        super(dataWhiteListRequestLicense0, v);
        this.jBq = dataWhiteListRequestLicense0.dxJ();
    }

    public void GO(int v) {
    }

    public int dbw() {
    }
}


package dji.internal.logics.whitelist.licenses;

import dji.flysafe.v3.License;
import dji.midware.data.model.P3.DataWhiteListRequestLicense;

public class HeightUnlockLicense extends WhiteListLicense {
    private int mHeight;

    public HeightUnlockLicense() {
    }

    public HeightUnlockLicense(License license0) {
    }

    public HeightUnlockLicense(DataWhiteListRequestLicense dataWhiteListRequestLicense0, int v) {
        super(dataWhiteListRequestLicense0, v);
        this.mHeight = -1;
    }

    public int getHeight() {
    }
}


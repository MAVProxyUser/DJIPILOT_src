package dji.internal.logics.whitelist.licenses;

import dji.flysafe.v3.License;
import dji.midware.data.model.P3.DataWhiteListRequestLicense;
import java.util.List;

public class GeoUnlockLicense extends WhiteListLicense {
    private List jBr;

    public GeoUnlockLicense() {
    }

    public GeoUnlockLicense(License license0) {
    }

    public GeoUnlockLicense(DataWhiteListRequestLicense dataWhiteListRequestLicense0, int v) {
    }

    public boolean GP(int v) {
        for(Object object0: this.jBr) {
            if(((int)(((Integer)object0))) != v) {
                continue;
            }
            return true;
        }
        return false;
    }

    public void fI(List list0) {
    }

    public boolean fJ(List list0) {
    }

    public List getAreaIds() {
    }

    public String getAreaIdsStr() {
    }
}


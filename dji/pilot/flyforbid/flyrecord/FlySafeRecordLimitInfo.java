package dji.pilot.flyforbid.flyrecord;

import dji.midware.data.forbid.DJIFlightLimitAreaModel;
import dji.midware.data.forbid.NewNfzDesc;
import dji.midware.data.model.P3.DataADSBGetPushUnlockInfo;
import dji.midware.data.model.P3.DataFlycGetPushForbidStatus;
import dji.midware.data.model.P3.DataFlycGetPushNewUnlimitState.ValidWhiteListAreaType;
import dji.midware.data.model.P3.DataFlycGetPushNewUnlimitState;
import dji.midware.data.model.P3.DataFlycGetPushUnlimitState;
import java.util.ArrayList;
import java.util.List;

public class FlySafeRecordLimitInfo {
    public int lxo;
    public int lxp;
    public int lxq;
    public int lxr;
    public int lxs;
    public int lxt;
    public List lxu;
    public int lxv;
    public List lxw;

    public FlySafeRecordLimitInfo() {
        this.lxu = new ArrayList();
        this.lxw = new ArrayList();
    }

    public void cUd() {
        DataFlycGetPushForbidStatus dataFlycGetPushForbidStatus0 = DataFlycGetPushForbidStatus.getInstance();
        this.lxo = dataFlycGetPushForbidStatus0.getVersion();
        this.lxp = dataFlycGetPushForbidStatus0.getFlightLimitAreaState().value();
        this.lxq = dataFlycGetPushForbidStatus0.getNewState().value();
        DataFlycGetPushUnlimitState dataFlycGetPushUnlimitState0 = DataFlycGetPushUnlimitState.getInstance();
        DataFlycGetPushNewUnlimitState dataFlycGetPushNewUnlimitState0 = DataFlycGetPushNewUnlimitState.getInstance();
        if((dataFlycGetPushUnlimitState0.isGetted()) && !dataFlycGetPushUnlimitState0.isPushLosed()) {
            this.lxr = dataFlycGetPushUnlimitState0.getUnlimitAreasEnabled();
            this.lxs = ValidWhiteListAreaType.CIRCLE.value();
        }
        else if((dataFlycGetPushNewUnlimitState0.isGetted()) && !dataFlycGetPushNewUnlimitState0.isPushLosed() && dataFlycGetPushNewUnlimitState0.getValidWhiteListType() != ValidWhiteListAreaType.NON && dataFlycGetPushNewUnlimitState0.getValidWhiteListType() != ValidWhiteListAreaType.OTHER) {
            this.lxr = 1;
            this.lxs = dataFlycGetPushNewUnlimitState0.getValidWhiteListType().value();
        }
        else {
            this.lxr = 0;
            this.lxs = 0;
        }
        if(this.lxo < 1) {
            ArrayList arrayList0 = dataFlycGetPushForbidStatus0.getFlightLimitAreaModels();
            this.lxt = arrayList0.size();
            this.lxu.clear();
            for(Object object0: arrayList0) {
                this.lxu.add(Long.valueOf(((DJIFlightLimitAreaModel)object0).area_id));
            }
        }
        else {
            List list0 = dataFlycGetPushForbidStatus0.getNewNfzDescs();
            this.lxt = list0.size();
            this.lxu.clear();
            for(Object object1: list0) {
                this.lxu.add(Long.valueOf(((NewNfzDesc)object1).mAreaId));
            }
        }
        List list1 = DataADSBGetPushUnlockInfo.getInstance().getUnlockAreaIds();
        this.lxv = list1.size();
        for(Object object2: list1) {
            this.lxw.add(Long.valueOf(((Integer)object2).intValue()));
        }
    }

    public byte[] getBytes() {
    }

    @Override
    public String toString() {
    }
}


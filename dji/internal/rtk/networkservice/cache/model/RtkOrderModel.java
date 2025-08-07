package dji.internal.rtk.networkservice.cache.model;

import java.util.ArrayList;
import java.util.List;

public class RtkOrderModel {
    private List plans;
    private int status;
    private int supportedRenewalTimes;

    public RtkOrderModel() {
        this.plans = new ArrayList();
    }

    public List getPlans() {
    }

    public int getStatus() {
    }

    public int getSupportedRenewalTimes() {
    }

    public void setPlans(List list0) {
    }

    public void setStatus(int v) {
        this.status = v;
    }

    public void setSupportedRenewalTimes(int v) {
        this.supportedRenewalTimes = v;
    }
}


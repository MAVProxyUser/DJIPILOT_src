package dji.common.flightcontroller.rtk;

public class NetworkServicePlan {
    public static class Builder {
        public String activatedDate;
        public String expiredDate;
        public NetworkServicePlanType planName;
        public NetworkServicePlanState planState;

        public Builder activatedDate(String s) {
        }

        public NetworkServicePlan build() {
        }

        public Builder expiredDate(String s) {
            this.expiredDate = s;
            return this;
        }

        public Builder planName(NetworkServicePlanType networkServicePlanType0) {
            this.planName = networkServicePlanType0;
            return this;
        }

        public Builder planState(NetworkServicePlanState networkServicePlanState0) {
        }
    }

    private String activatedDate;
    private String expiredDate;
    private NetworkServicePlanType planName;
    private NetworkServicePlanState planState;

    private NetworkServicePlan(Builder networkServicePlan$Builder0) {
    }

    NetworkServicePlan(Builder networkServicePlan$Builder0, dji.common.flightcontroller.rtk.NetworkServicePlan.1 networkServicePlan$10) {
    }

    public String getActivationDate() {
    }

    public String getExpirationDate() {
    }

    public NetworkServicePlanType getPlanName() {
    }

    public NetworkServicePlanState getPlanState() {
    }

    class dji.common.flightcontroller.rtk.NetworkServicePlan.1 {
    }

}


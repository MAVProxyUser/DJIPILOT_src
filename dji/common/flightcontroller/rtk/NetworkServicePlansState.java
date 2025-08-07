package dji.common.flightcontroller.rtk;

import java.util.List;

public class NetworkServicePlansState {
    public static class Builder {
        private List plans;
        private NetworkServiceAccountState state;
        private int supportedRenewalTimes;

        static NetworkServiceAccountState access$000(Builder networkServicePlansState$Builder0) {
            return networkServicePlansState$Builder0.state;
        }

        static int access$100(Builder networkServicePlansState$Builder0) {
        }

        static List access$200(Builder networkServicePlansState$Builder0) {
            return networkServicePlansState$Builder0.plans;
        }

        public NetworkServicePlansState build() {
        }

        public Builder plans(List list0) {
        }

        public Builder state(NetworkServiceAccountState networkServiceAccountState0) {
        }

        public Builder supportedRenewalTimes(int v) {
        }
    }

    private final List plans;
    private final NetworkServiceAccountState state;
    private final int supportedRenewalTimes;

    public NetworkServicePlansState(Builder networkServicePlansState$Builder0) {
    }

    public List getPlans() {
    }

    public NetworkServiceAccountState getState() {
    }

    public int getSupportedRenewalTimes() {
    }
}


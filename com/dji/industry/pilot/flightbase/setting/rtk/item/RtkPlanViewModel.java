package com.dji.industry.pilot.flightbase.setting.rtk.item;

import dji.common.flightcontroller.rtk.NetworkServiceAccountState;
import dji.common.flightcontroller.rtk.NetworkServicePlan;
import dji.common.flightcontroller.rtk.NetworkServicePlanState;
import dji.common.flightcontroller.rtk.NetworkServicePlanType;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

public class RtkPlanViewModel {
    public static class RtkNetworkPlan {
        private String activatedDate;
        private static DateFormat cru;
        private boolean evJ;
        private boolean evK;
        private String expiredDate;
        private NetworkServicePlanType planName;
        private NetworkServicePlanState planState;

        static {
            RtkNetworkPlan.cru = new SimpleDateFormat("yyyy-MM-dd", Locale.CHINA);
        }

        public RtkNetworkPlan(NetworkServicePlanType networkServicePlanType0) {
        }

        public void Sssssss(long v) {
            if(v > 0L) {
                Date date0 = new Date(v);
                Calendar calendar0 = Calendar.getInstance();
                calendar0.setTimeInMillis(v);
                calendar0.set(2, calendar0.get(2) + 6);
                Date date1 = calendar0.getTime();
                this.activatedDate = RtkNetworkPlan.cru.format(date0);
                this.expiredDate = RtkNetworkPlan.cru.format(date1);
                this.planState = NetworkServicePlanState.ACTIVATED;
                this.fQ(false);
                long v1 = System.currentTimeMillis();
                if(v1 < date0.getTime()) {
                    this.planState = NetworkServicePlanState.UNACTIVATED;
                    this.fQ(true);
                    return;
                }
                if(v1 > date1.getTime()) {
                    this.planState = NetworkServicePlanState.EXPIRED;
                    return;
                }
            }
            else {
                this.activatedDate = null;
                this.expiredDate = null;
                this.planState = NetworkServicePlanState.UNACTIVATED;
                this.fQ(true);
            }
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NetworkServicePlan networkServicePlan0) {
            this.planName = networkServicePlan0.getPlanName();
            this.activatedDate = networkServicePlan0.getActivationDate();
            this.expiredDate = networkServicePlan0.getExpirationDate();
            this.planState = networkServicePlan0.getPlanState();
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NetworkServicePlanState networkServicePlanState0) {
        }

        public boolean aNn() {
        }

        public String aNo() {
        }

        public String aNp() {
        }

        public NetworkServicePlanType aNq() {
        }

        public boolean aNr() {
        }

        public boolean aNs() {
        }

        public void fQ(boolean z) {
        }

        public void fR(boolean z) {
            this.evK = z;
        }

        public boolean isActivated() {
            return this.planState == NetworkServicePlanState.ACTIVATED;
        }

        public boolean isExpired() {
        }
    }

    public RtkNetworkPlan evF;
    public RtkNetworkPlan evG;
    public boolean evH;
    private NetworkServiceAccountState evI;

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NetworkServiceAccountState networkServiceAccountState0) {
    }

    public NetworkServiceAccountState aNm() {
    }
}


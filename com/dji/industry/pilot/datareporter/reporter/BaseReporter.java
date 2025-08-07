package com.dji.industry.pilot.datareporter.reporter;

import android.text.TextUtils;
import com.dji.industry.pilot.data.service.config.ServiceConfig;
import com.dji.industry.pilot.datareporter.ReportUtils;
import com.dji.industry.pilot.gdpr.PrivacyAuthManager;
import java.util.HashMap;

public class BaseReporter {
    public static class ReporterBuilder {
        private String action;
        private String cUE;
        private String cUG;
        private String cZE;
        private String cZF;
        private String cZG;
        private String cZH;
        private HashMap cZJ;
        private long createTime;
        private String deviceType;
        private String eventId;

        public ReporterBuilder(String s) {
            this.eventId = s;
        }

        public ReporterBuilder OO0(long v) {
        }

        public ReporterBuilder Wwwwwwwwwwwwwwwwwwwwwwww(HashMap hashMap0) {
            this.cZJ = hashMap0;
            return this;
        }

        public BaseReporter ajQ() {
        }

        public ReporterBuilder fF(String s) {
        }

        public ReporterBuilder fG(String s) {
        }

        public ReporterBuilder fH(String s) {
        }

        public ReporterBuilder fI(String s) {
        }

        public ReporterBuilder fJ(String s) {
            this.cUG = s;
            return this;
        }

        public ReporterBuilder fK(String s) {
        }

        public ReporterBuilder fL(String s) {
        }

        public ReporterBuilder fM(String s) {
        }
    }

    protected String action;
    protected String cUE;
    protected String cUG;
    protected String cZE;
    protected String cZF;
    protected String cZG;
    protected String cZH;
    protected HashMap cZI;
    protected long createTime;
    protected String deviceType;
    protected String eventId;

    protected void ajP() {
        boolean z = ServiceConfig.isLDMEnabled();
        if((PrivacyAuthManager.getInstance().aQJ()) && !z && !TextUtils.isEmpty(this.eventId)) {
            HashMap hashMap0 = new HashMap(10);
            if(!TextUtils.isEmpty(this.action)) {
                hashMap0.put("action", this.action);
            }
            long v = this.createTime;
            if(v > 0L) {
                hashMap0.put("create_time", String.valueOf(v));
            }
            else {
                hashMap0.put("create_time", String.valueOf(System.currentTimeMillis()));
            }
            if(!TextUtils.isEmpty(this.cZE)) {
                hashMap0.put("action_type", this.cZE);
            }
            if(!TextUtils.isEmpty(this.deviceType)) {
                hashMap0.put("device_type", this.deviceType);
            }
            if(!TextUtils.isEmpty(this.cZH)) {
                hashMap0.put("device_type_spec", this.cZH);
            }
            if(!TextUtils.isEmpty(this.cUE)) {
                hashMap0.put("rc_ver", this.cUE);
            }
            if(!TextUtils.isEmpty(this.cZG)) {
                hashMap0.put("device_ver", this.cZG);
            }
            if(!TextUtils.isEmpty(this.cZF) && (ReportUtils.getInstance().ajv())) {
                hashMap0.put("sn_sign", this.cZF);
            }
            if(this.cZI != null && !this.cZI.isEmpty()) {
                hashMap0.putAll(this.cZI);
            }
            ReportUtils.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.eventId, hashMap0);
        }
    }
}


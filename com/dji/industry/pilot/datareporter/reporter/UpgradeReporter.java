package com.dji.industry.pilot.datareporter.reporter;

import java.util.HashMap;

public class UpgradeReporter {
    private static final String TAG;
    private String cZL;
    private String cZM;
    private String cZN;
    private static UpgradeReporter cZO;
    private String version;

    public void Wwwwwwwwwwwwwwwwwwwwww(String s, String s1, String s2, String s3) {
    }

    public void ajU() {
    }

    public void ajV() {
    }

    public void ajW() {
        this.fN("3");
    }

    public void ajX() {
        this.fN("5");
    }

    private HashMap ajY() {
    }

    private void fN(String s) {
    }

    public void fX(String s) {
    }

    public void fY(String s) {
        HashMap hashMap0 = this.ajY();
        if(hashMap0 != null && !hashMap0.isEmpty()) {
            hashMap0.put("fail_reason", s);
            new ReporterBuilder("pilot_firmware_upgrade").fF("8").Wwwwwwwwwwwwwwwwwwwwwwww(hashMap0).ajQ().ajP();
        }
    }

    public void fZ(String s) {
    }

    public void ga(String s) {
    }

    public static UpgradeReporter getInstance() {
        if(UpgradeReporter.cZO == null) {
            Class class0 = UpgradeReporter.class;
            synchronized(class0) {
                if(UpgradeReporter.cZO == null) {
                    UpgradeReporter.cZO = new UpgradeReporter();
                }
                return UpgradeReporter.cZO;
            }
        }
        return UpgradeReporter.cZO;
    }
}


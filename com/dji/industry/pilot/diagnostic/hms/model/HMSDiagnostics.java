package com.dji.industry.pilot.diagnostic.hms.model;

import android.text.TextUtils;
import com.dji.diagnostic.faq.model.HMSModel;
import com.dji.diagnostic.log.manager.model.LogHistory;
import com.dji.industry.pilot.diagnostic.hms.HmsModuleMapper;
import com.dji.industry.pilot.domain.model.CameraIndex;
import dji.midware.data.config.P3.DeviceType;
import dji.sdk.base.DJIDiagnostics.DJIDiagnosticsType;
import dji.sdk.base.DJIDiagnostics;

public class HMSDiagnostics implements HmsModelCloneable {
    private long MO;
    private int cmN;
    private String ddI;
    private String ddJ;
    private int ddK;
    private String ddL;
    private String ddM;
    private int ddO;
    private int ddP;
    private int ddQ;
    private int ddR;
    private String ddS;
    private DJIDiagnosticsType ddT;
    private int ddU;
    private int ddV;
    private String ddW;
    private String ddX;
    private String ddY;

    public String NA() {
    }

    @Override  // com.dji.industry.pilot.diagnostic.hms.model.HmsModelCloneable
    public String NF() {
    }

    @Override  // com.dji.industry.pilot.diagnostic.hms.model.HmsModelCloneable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HMSModel hMSModel0) {
    }

    public static HMSDiagnostics Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogHistory logHistory0) {
        HMSDiagnostics hMSDiagnostics0 = new HMSDiagnostics();
        hMSDiagnostics0.MO = logHistory0.timestamp;
        hMSDiagnostics0.ddS = logHistory0.date;
        hMSDiagnostics0.ddJ = "0x" + logHistory0.alarmId;
        hMSDiagnostics0.cmN = logHistory0.level;
        hMSDiagnostics0.ddO = logHistory0.index;
        hMSDiagnostics0.ddK = HMSDiagnostics.gp(hMSDiagnostics0.ddJ);
        hMSDiagnostics0.ddT = DJIDiagnosticsType.DEVICE_HEALTH_INFORMATION;
        hMSDiagnostics0.ddL = null;
        hMSDiagnostics0.ddM = null;
        hMSDiagnostics0.ddQ = 0;
        hMSDiagnostics0.ddR = 0;
        hMSDiagnostics0.ddP = 0;
        if((TextUtils.isDigitsOnly(logHistory0.bXF)) && logHistory0.bXF.length() == 4) {
            int v = (int)Integer.valueOf(logHistory0.bXF.substring(0, 2));
            int v1 = (int)Integer.valueOf(logHistory0.bXF.substring(2, 4));
            if(v == DeviceType.CAMERA.value() || v == DeviceType.GIMBAL.value()) {
                if(v1 == 0) {
                    hMSDiagnostics0.ddP = CameraIndex.CAMERA_1.value();
                }
                else {
                    switch(v1) {
                        case 1: {
                            hMSDiagnostics0.ddP = CameraIndex.CAMERA_1.value();
                            break;
                        }
                        case 2: 
                        case 3: {
                            hMSDiagnostics0.ddP = CameraIndex.CAMERA_2.value();
                            break;
                        }
                        case 4: {
                            hMSDiagnostics0.ddP = CameraIndex.CAMERA_3.value();
                            break;
                        }
                        default: {
                            if(v1 == 5) {
                                hMSDiagnostics0.ddP = CameraIndex.CAMERA_3.value();
                            }
                        }
                    }
                }
            }
        }
        hMSDiagnostics0.ddU = 0;
        hMSDiagnostics0.ddV = 0;
        hMSDiagnostics0.ddW = null;
        hMSDiagnostics0.ddX = null;
        hMSDiagnostics0.ddY = null;
        hMSDiagnostics0.ddI = null;
        return hMSDiagnostics0;
    }

    public static HMSDiagnostics Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIDiagnostics dJIDiagnostics0) {
    }

    @Override  // com.dji.industry.pilot.diagnostic.hms.model.HmsModelCloneable
    public boolean alp() {
    }

    public int alq() {
    }

    public int alr() {
        return this.ddO;
    }

    public int als() {
    }

    public int alt() {
    }

    public int alu() {
    }

    public int alv() {
    }

    public String alw() {
    }

    public String alx() {
        return this.ddX;
    }

    public String aly() {
    }

    public int alz() {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public int getComponentIndex() {
    }

    public String getDate() {
    }

    public int getLevel() {
    }

    public String getReason() {
    }

    public String getSolution() {
        return this.ddM;
    }

    public long getTimestamp() {
        return this.MO;
    }

    public DJIDiagnosticsType getType() {
    }

    private static int gp(String s) {
        try {
            return HmsModuleMapper.find(s.substring(2)).getAppModuleId();
        }
        catch(Exception unused_ex) {
            return -1;
        }
    }

    @Override
    public int hashCode() {
    }

    @Override
    public String toString() {
    }
}


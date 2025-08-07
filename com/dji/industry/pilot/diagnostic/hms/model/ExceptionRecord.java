package com.dji.industry.pilot.diagnostic.hms.model;

import com.dji.diagnostic.faq.model.HMSModel;

public class ExceptionRecord implements HmsModelCloneable {
    private int cmN;
    private String ddI;
    private String ddJ;
    private int ddK;
    private String ddL;
    private String ddM;
    private String ddN;
    private int ddO;
    private int ddP;
    private long mTime;

    public ExceptionRecord() {
    }

    public ExceptionRecord(String s, int v, int v1, int v2, String s1, String s2, int v3, String s3, long v4, String s4) {
    }

    public String NA() {
    }

    @Override  // com.dji.industry.pilot.diagnostic.hms.model.HmsModelCloneable
    public String NF() {
        return this.ddJ;
    }

    @Override  // com.dji.industry.pilot.diagnostic.hms.model.HmsModelCloneable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HMSModel hMSModel0) {
    }

    public static ExceptionRecord Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HMSDiagnostics hMSDiagnostics0) {
    }

    @Override  // com.dji.industry.pilot.diagnostic.hms.model.HmsModelCloneable
    public boolean alp() {
        return true;
    }

    public int alq() {
    }

    public int alr() {
        return this.ddO;
    }

    @Override
    public boolean equals(Object object0) {
    }

    public int getComponentIndex() {
    }

    public String getDateTime() {
        return this.ddN;
    }

    public int getLevel() {
    }

    public String getReason() {
    }

    public String getSolution() {
    }

    public long getTime() {
    }

    @Override
    public int hashCode() {
    }

    @Override
    public String toString() {
    }
}


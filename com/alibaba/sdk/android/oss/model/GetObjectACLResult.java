package com.alibaba.sdk.android.oss.model;

public class GetObjectACLResult extends OSSResult {
    private Owner bpk;
    private CannedAccessControlList bpl;

    public GetObjectACLResult() {
        this.bpk = new Owner();
    }

    public void Xx(String s) {
    }

    public void Zzzzzzzzzz(String s) {
        this.bpl = CannedAccessControlList.parseACL(s);
    }

    public void Zzzzzzzzzzz(String s) {
    }

    public Owner yP() {
    }

    public String yU() {
    }

    public String yV() {
        return this.bpk.getId();
    }

    public String yW() {
    }
}


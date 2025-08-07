package com.dji.industry.pilot.domain.model;

public class RcAuthorizationInfo {
    private String code;
    private String id;
    private String name;

    public RcAuthorizationInfo(String s, String s1) {
    }

    public RcAuthorizationInfo(String s, String s1, String s2) {
        this.id = s;
        this.name = s1;
        this.code = s2;
    }

    public String getCode() {
    }

    public String getId() {
    }

    public String getName() {
        return this.name;
    }

    public void setCode(String s) {
    }

    public void setId(String s) {
    }

    public void setName(String s) {
        this.name = s;
    }
}


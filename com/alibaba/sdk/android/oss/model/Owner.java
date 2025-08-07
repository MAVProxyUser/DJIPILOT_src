package com.alibaba.sdk.android.oss.model;

import java.io.Serializable;

public class Owner implements Serializable {
    private String displayName;
    private String id;
    private static final long serialVersionUID;

    public Owner() {
    }

    public Owner(String s, String s1) {
        this.id = s;
        this.displayName = s1;
    }

    @Override
    public boolean equals(Object object0) {
        if(!(object0 instanceof Owner)) {
            return false;
        }
        String s = ((Owner)object0).getId();
        String s1 = ((Owner)object0).getDisplayName();
        String s2 = this.getId();
        String s3 = this.getDisplayName();
        if(s == null) {
            s = "";
        }
        if(s1 == null) {
            s1 = "";
        }
        if(s2 == null) {
            s2 = "";
        }
        if(s3 == null) {
            s3 = "";
        }
        return (s.equals(s2)) && (s1.equals(s3));
    }

    public String getDisplayName() {
    }

    public String getId() {
    }

    @Override
    public int hashCode() {
    }

    public void setDisplayName(String s) {
        this.displayName = s;
    }

    public void setId(String s) {
    }

    @Override
    public String toString() {
    }
}


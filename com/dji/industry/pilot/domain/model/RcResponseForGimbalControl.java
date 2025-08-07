package com.dji.industry.pilot.domain.model;

public class RcResponseForGimbalControl {
    private boolean isAgree;
    private int requesterId;

    public RcResponseForGimbalControl(int v, boolean z) {
        this.requesterId = v;
        this.isAgree = z;
    }

    @Override
    public boolean equals(Object object0) {
    }

    public int getRequesterId() {
        return this.requesterId;
    }

    @Override
    public int hashCode() {
    }

    public boolean isAgree() {
    }
}


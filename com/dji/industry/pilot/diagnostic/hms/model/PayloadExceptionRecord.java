package com.dji.industry.pilot.diagnostic.hms.model;

import java.util.Objects;

public class PayloadExceptionRecord extends ExceptionRecord {
    private int deb;

    public PayloadExceptionRecord() {
    }

    public PayloadExceptionRecord(String s, int v, int v1, int v2, String s1, String s2, int v3, String s3, long v4, String s4, int v5) {
    }

    @Override  // com.dji.industry.pilot.diagnostic.hms.model.ExceptionRecord
    public boolean equals(Object object0) {
    }

    public int getPayloadType() {
    }

    @Override  // com.dji.industry.pilot.diagnostic.hms.model.ExceptionRecord
    public int hashCode() {
        return Objects.hash(new Object[]{super.hashCode(), this.getPayloadType()});
    }
}


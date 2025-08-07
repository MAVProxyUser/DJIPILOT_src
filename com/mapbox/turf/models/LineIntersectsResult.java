package com.mapbox.turf.models;

public class LineIntersectsResult {
    public static class Builder {
        private Double iqn;
        private Double iqo;
        private Boolean iqr;
        private Boolean iqs;

        Builder() {
        }

        private Builder(LineIntersectsResult lineIntersectsResult0) {
        }

        Builder(LineIntersectsResult lineIntersectsResult0, com.mapbox.turf.models.LineIntersectsResult.1 lineIntersectsResult$10) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Double double0) {
            this.iqo = double0;
            return this;
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Double double0) {
        }

        public LineIntersectsResult cBJ() {
        }

        public Builder oA(boolean z) {
            this.iqr = Boolean.valueOf(z);
            return this;
        }

        public Builder oB(boolean z) {
        }
    }

    private final Double iqn;
    private final Double iqo;
    private final boolean iqp;
    private final boolean iqq;

    private LineIntersectsResult(Double double0, Double double1, boolean z, boolean z1) {
    }

    LineIntersectsResult(Double double0, Double double1, boolean z, boolean z1, com.mapbox.turf.models.LineIntersectsResult.1 lineIntersectsResult$10) {
    }

    public static Builder cBD() {
    }

    public Double cBE() {
    }

    public Double cBF() {
    }

    public boolean cBG() {
        return this.iqp;
    }

    public boolean cBH() {
    }

    public Builder cBI() {
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        if((object0 instanceof LineIntersectsResult)) {
            Double double0 = this.iqn;
            if(double0 == null) {
                if(((LineIntersectsResult)object0).cBE() != null) {
                    return false;
                }
                goto label_8;
            }
            if(double0.equals(((LineIntersectsResult)object0).cBE())) {
            label_8:
                Double double1 = this.iqo;
                if(double1 == null) {
                    if(((LineIntersectsResult)object0).cBF() != null) {
                        return false;
                    }
                    goto label_13;
                }
                if(double1.equals(((LineIntersectsResult)object0).cBF())) {
                label_13:
                    boolean z = ((LineIntersectsResult)object0).cBG();
                    if(this.iqp != z) {
                        return false;
                    }
                    boolean z1 = ((LineIntersectsResult)object0).cBH();
                    return this.iqq == z1;
                }
            }
            return false;
        }
        return false;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = this.iqn == null ? 0 : this.iqn.hashCode();
        Double double0 = this.iqo;
        if(double0 != null) {
            v = double0.hashCode();
        }
        int v2 = 0x4CF;
        int v3 = this.iqp ? 0x4CF : 0x4D5;
        if(!this.iqq) {
            v2 = 0x4D5;
        }
        return (((v1 ^ 1000003) * 1000003 ^ v) * 1000003 ^ v3) * 1000003 ^ v2;
    }

    @Override
    public String toString() {
    }

    class com.mapbox.turf.models.LineIntersectsResult.1 {
    }

}


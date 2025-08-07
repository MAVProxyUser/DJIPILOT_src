package com.vividsolutions.jts.algorithm;

public interface BoundaryNodeRule {
    public static class EndPointBoundaryNodeRule implements BoundaryNodeRule {
        @Override  // com.vividsolutions.jts.algorithm.BoundaryNodeRule
        public boolean De(int v) {
        }
    }

    public static class Mod2BoundaryNodeRule implements BoundaryNodeRule {
        @Override  // com.vividsolutions.jts.algorithm.BoundaryNodeRule
        public boolean De(int v) {
            return v % 2 == 1;
        }
    }

    public static class MonoValentEndPointBoundaryNodeRule implements BoundaryNodeRule {
        @Override  // com.vividsolutions.jts.algorithm.BoundaryNodeRule
        public boolean De(int v) {
            return v == 1;
        }
    }

    public static class MultiValentEndPointBoundaryNodeRule implements BoundaryNodeRule {
        @Override  // com.vividsolutions.jts.algorithm.BoundaryNodeRule
        public boolean De(int v) {
        }
    }

    public static final BoundaryNodeRule iBn;
    public static final BoundaryNodeRule iBo;
    public static final BoundaryNodeRule iBp;
    public static final BoundaryNodeRule iBq;
    public static final BoundaryNodeRule iBr;

    static {
    }

    boolean De(int arg1);
}


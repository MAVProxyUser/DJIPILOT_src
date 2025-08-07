package com.dji.industry.pilot.missionflight.common.operator;

public class ExecutionProgress {
    static class Builder {
        private int fwd;
        private int fwe;
        private int fwf;
        private int fwg;
        private int fwh;
        private int totalWaypointCount;

        static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder executionProgress$Builder0) {
        }

        static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder executionProgress$Builder0) {
        }

        static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder executionProgress$Builder0) {
        }

        static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder executionProgress$Builder0) {
        }

        static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder executionProgress$Builder0) {
        }

        static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder executionProgress$Builder0) {
        }

        public ExecutionProgress bkA() {
        }

        public Builder rs(int v) {
        }

        public Builder rt(int v) {
            this.fwe = v;
            return this;
        }

        public Builder ru(int v) {
        }

        public Builder rv(int v) {
        }

        public Builder rw(int v) {
        }

        public Builder rx(int v) {
        }
    }

    private final int fwd;
    private final int fwe;
    private final int fwf;
    private final int fwg;
    private final int fwh;
    private final int totalWaypointCount;

    public ExecutionProgress(Builder executionProgress$Builder0) {
    }

    public int bkv() {
        return this.fwd;
    }

    public int bkw() {
    }

    public int bkx() {
    }

    public int bky() {
        return this.fwg;
    }

    public int bkz() {
    }

    public int getProgress() {
        int v = this.fwd;
        if(v > 0) {
            return this.fwe <= 0 ? 0 : ((int)(((float)v) * 100.0f / ((float)(v + this.fwe))));
        }
        return 0;
    }

    public int getTotalWaypointCount() {
    }
}


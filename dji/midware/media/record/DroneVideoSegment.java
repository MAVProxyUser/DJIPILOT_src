package dji.midware.media.record;

import dji.midware.media.DJIVideoUtil;

public class DroneVideoSegment {
    private final int kiY;
    private final int kiZ;
    public static final int lcg;

    static {
        DroneVideoSegment.lcg = (int)(120.0 / ((double)DJIVideoUtil.dzn()) * 1000.0 - ((double)DJIVideoUtil.kQe));
    }

    public DroneVideoSegment(int v, int v1) {
        this.kiY = v + DroneVideoSegment.lcg;
        this.kiZ = v1 + DroneVideoSegment.lcg;
    }

    public int dAS() {
    }

    public int dAT() {
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override
    public String toString() {
    }
}


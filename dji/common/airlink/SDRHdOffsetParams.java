package dji.common.airlink;

public class SDRHdOffsetParams {
    public int pathLossOffset;
    public int rcLinkOffset;
    public int txPowerOffset;

    public SDRHdOffsetParams(int v, int v1, int v2) {
        this.pathLossOffset = v;
        this.rcLinkOffset = v1;
        this.txPowerOffset = v2;
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override
    public int hashCode() {
    }
}


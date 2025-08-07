package dji.midware.data.params.P3;

public class SdkKeyInfo extends MultiRcBaseInfo {
    private int index;
    private int kKi;
    private int kKj;
    private int kKk;
    private int subIndex;

    public SdkKeyInfo(int v, int v1, int v2, int v3, int v4, int v5, int v6) {
        super(v, v1);
        this.kKi = v2;
        this.kKj = v3;
        this.index = v4;
        this.subIndex = v5;
        this.kKk = v6;
    }

    public void QK(int v) {
    }

    public void QL(int v) {
    }

    public void QM(int v) {
    }

    public void QN(int v) {
    }

    public int getComponent() {
    }

    public int getIndex() {
        return this.index;
    }

    public int getParamKeyIndex() {
    }

    public int getSubComponent() {
    }

    public int getSubIndex() {
    }

    public void setIndex(int v) {
    }
}


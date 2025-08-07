package dji.midware.data.params.P3;

public class MultiRcBaseInfo {
    protected int kID;
    protected int kIE;

    MultiRcBaseInfo(int v, int v1) {
    }

    public void QI(int v) {
    }

    public void QJ(int v) {
        this.kIE = v;
    }

    public int getFrom() {
        return this.kID;
    }

    public int getTo() {
    }
}


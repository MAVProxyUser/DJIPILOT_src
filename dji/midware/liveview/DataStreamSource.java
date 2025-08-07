package dji.midware.liveview;

public class DataStreamSource {
    public static final int DATA_LEN;
    public static final int kLr;
    public static final int kLs;
    private int kLt;
    private int mIndex;
    private int mPosition;
    private int mSubType;
    private int mVersion;

    public DataStreamSource(int v, int v1, int v2) {
    }

    public DataStreamSource(int v, int v1, int v2, int v3) {
        this.mVersion = 1;
        this.kLt = v;
        this.mSubType = v1;
        this.mPosition = v2;
        this.mIndex = v3;
    }

    public static DataStreamSource Kkkkkkkkkkkkkkkkkkkkkkkkkk(byte[] arr_b, int v) {
    }

    public byte[] dta() {
    }

    public boolean dze() {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public int getDataLen() {
        return 4;
    }

    public int getIndex() {
        return this.mIndex;
    }

    public int getPosition() {
    }

    public int getSubType() {
    }

    @Override
    public int hashCode() {
    }

    public boolean isCamera() {
    }

    public void setVersion(int v) {
        this.mVersion = v;
    }

    @Override
    public String toString() {
    }
}


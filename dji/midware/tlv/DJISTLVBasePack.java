package dji.midware.tlv;

public class DJISTLVBasePack {
    public static class DJISTLVBasePackData {
        public int length() {
            return 0;
        }

        @Override
        public String toString() {
        }
    }

    public int index;
    public int length;
    public float ljE;
    public static final byte ljF;
    public byte ljG;
    public byte ljH;
    public DJISTLVBasePackData ljI;
    public short ljJ;
    public int type;

    protected DJISTLVBasePackData dHe() {
    }

    public static DJISTLVBasePack dHf() {
    }

    public boolean dHg() {
    }

    public int length() {
        return this.ljI.length() + 20;
    }

    @Override
    public String toString() {
    }
}


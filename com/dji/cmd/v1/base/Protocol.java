package com.dji.cmd.v1.base;

public abstract class Protocol {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Type extends Enum {
        public static final enum Type REQ;
        public static final enum Type RSP;
        private static final Type[] bUZ;

        static {
        }

        private Type(String s, int v) {
        }

        public static Type valueOf(String s) {
        }

        public static Type[] values() {
        }
    }

    protected byte[] bUU;
    protected byte[] bUV;
    protected int bUW;
    protected int bUX;
    protected int bUY;
    protected int cmdId;
    protected int cmdSet;

    public byte[] MM() {
        byte[] arr_b = this.bUU;
        if(arr_b != null && arr_b.length > 0) {
            byte[] arr_b1 = new byte[arr_b.length];
            System.arraycopy(arr_b, 0, arr_b1, 0, arr_b.length);
            return arr_b1;
        }
        return null;
    }

    public byte[] MN() {
    }

    public void MO() {
    }

    public void MP() {
    }

    public int MQ() {
    }

    public void Wwwwwwwwww(byte[] arr_b) {
    }

    public void Wwwwwwwwwww(byte[] arr_b) {
        this.bUV = new byte[arr_b.length];
        System.arraycopy(arr_b, 0, this.bUV, 0, arr_b.length);
    }

    public byte Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Type protocol$Type0, int v, int v1) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protocol$Type0);
        return protocol$Type0 == Type.REQ ? ProtocolBytesUtil.Wwwwwwwwwwwwwwwwwwwwwwwwww(this.bUU, v, v1) : ProtocolBytesUtil.Wwwwwwwwwwwwwwwwwwwwwwwwww(this.bUV, v, v1);
    }

    public double Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Type protocol$Type0, int v, int v1) {
    }

    public float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Type protocol$Type0, int v, int v1) {
    }

    public long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Type protocol$Type0, int v, int v1, int v2, int v3) {
    }

    public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Type protocol$Type0, int v, int v1, int v2, int v3) {
    }

    public long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Type protocol$Type0, int v, int v1) {
    }

    public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Type protocol$Type0, int v, int v1) {
    }

    public short Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Type protocol$Type0, int v, int v1, int v2, int v3) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Type protocol$Type0) {
    }

    public byte Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Type protocol$Type0, int v) {
    }

    public byte Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Type protocol$Type0, int v, int v1, int v2, int v3) {
    }

    public short Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Type protocol$Type0, int v, int v1) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protocol$Type0);
        return protocol$Type0 == Type.REQ ? ProtocolBytesUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.bUU, v, v1) : ProtocolBytesUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.bUV, v, v1);
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Type protocol$Type0, byte b, int v, int v1) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Type protocol$Type0, byte b, int v, int v1, int v2, int v3) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Type protocol$Type0, double f, int v, int v1) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protocol$Type0);
        return protocol$Type0 == Type.REQ ? ProtocolBytesUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(f, this.bUU, v, v1) : ProtocolBytesUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(f, this.bUV, v, v1);
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Type protocol$Type0, float f, int v, int v1) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Type protocol$Type0, int v, int v1, int v2) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protocol$Type0);
        return protocol$Type0 == Type.REQ ? ProtocolBytesUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, this.bUU, v1, v2) : ProtocolBytesUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, this.bUV, v1, v2);
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Type protocol$Type0, int v, int v1, int v2, int v3, int v4) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Type protocol$Type0, long v, int v1, int v2) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Type protocol$Type0, long v, int v1, int v2, int v3, int v4) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Type protocol$Type0, short v, int v1, int v2) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Type protocol$Type0, short v, int v1, int v2, int v3, int v4) {
    }

    public int getCmdId() {
    }

    public int getCmdSet() {
    }
}


package com.drew.imaging.tiff;

public class TiffDataFormat {
    private final String _name;
    public static final int hpR;
    public static final int hpS;
    public static final int hpT;
    public static final int hpU;
    public static final int hpV;
    public static final int hpW;
    public static final int hpX;
    public static final int hpY;
    public static final int hpZ;
    public static final int hqa;
    public static final int hqb;
    public static final int hqc;
    public static final TiffDataFormat hqd;
    public static final TiffDataFormat hqe;
    public static final TiffDataFormat hqf;
    public static final TiffDataFormat hqg;
    public static final TiffDataFormat hqh;
    public static final TiffDataFormat hqi;
    public static final TiffDataFormat hqj;
    public static final TiffDataFormat hqk;
    public static final TiffDataFormat hql;
    public static final TiffDataFormat hqm;
    public static final TiffDataFormat hqn;
    public static final TiffDataFormat hqo;
    private final int hqp;
    private final int hqq;

    static {
        TiffDataFormat.hqd = new TiffDataFormat("BYTE", 1, 1);
        TiffDataFormat.hqe = new TiffDataFormat("STRING", 2, 1);
        TiffDataFormat.hqf = new TiffDataFormat("USHORT", 3, 2);
        TiffDataFormat.hqg = new TiffDataFormat("ULONG", 4, 4);
        TiffDataFormat.hqh = new TiffDataFormat("URATIONAL", 5, 8);
        TiffDataFormat.hqi = new TiffDataFormat("SBYTE", 6, 1);
        TiffDataFormat.hqj = new TiffDataFormat("UNDEFINED", 7, 1);
        TiffDataFormat.hqk = new TiffDataFormat("SSHORT", 8, 2);
        TiffDataFormat.hql = new TiffDataFormat("SLONG", 9, 4);
        TiffDataFormat.hqm = new TiffDataFormat("SRATIONAL", 10, 8);
        TiffDataFormat.hqn = new TiffDataFormat("SINGLE", 11, 4);
        TiffDataFormat.hqo = new TiffDataFormat("DOUBLE", 12, 8);
    }

    private TiffDataFormat(String s, int v, int v1) {
    }

    public int ccM() {
        return this.hqq;
    }

    public int ccN() {
    }

    @Override
    public String toString() {
    }

    public static TiffDataFormat zj(int v) {
    }
}


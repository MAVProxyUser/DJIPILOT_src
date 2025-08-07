package dji.internal.rtk.GNSS;

public class GnssUtils {
    public static final long jIR;
    public static final long jIS;
    public static final long jIT;
    public static final long jIU;
    public static final long jIV;
    public static final long jIW;
    public static final long[] jIX;
    public static final Datetime jIY;
    private static Integer[] jIZ;

    static {
        GnssUtils.jIX = new long[]{46828800000L, 78364801000L, 109900802000L, 173059203000L, 252028804000L, 315187205000L, 346723206000L, 393984007000L, 425520008000L, 457056009000L, 504489610000L, 551750411000L, 599184012000L, 820108813000L, 914803214000L, 1025136015000L, 1119744016000L, 1167264017000L};
        Integer integer0 = (int)1;
        GnssUtils.jIY = new Datetime(2006, 1, 1);
        Integer[] arr_integer = new Integer[29];
        Integer integer1 = (int)0;
        arr_integer[0] = integer0;
        Integer integer2 = (int)-4;
        arr_integer[1] = integer2;
        Integer integer3 = (int)5;
        arr_integer[2] = integer3;
        Integer integer4 = (int)6;
        arr_integer[3] = integer4;
        arr_integer[4] = integer0;
        arr_integer[5] = integer2;
        arr_integer[6] = integer3;
        arr_integer[7] = integer4;
        Integer integer5 = (int)-2;
        arr_integer[8] = integer5;
        Integer integer6 = (int)-7;
        arr_integer[9] = integer6;
        arr_integer[10] = integer1;
        arr_integer[11] = (int)-1;
        arr_integer[12] = integer5;
        arr_integer[13] = integer6;
        arr_integer[14] = integer1;
        arr_integer[15] = (int)-1;
        arr_integer[16] = (int)4;
        arr_integer[17] = (int)-3;
        arr_integer[18] = (int)3;
        arr_integer[19] = (int)2;
        arr_integer[20] = (int)4;
        arr_integer[21] = (int)-3;
        arr_integer[22] = (int)3;
        arr_integer[23] = (int)2;
        arr_integer[24] = null;
        arr_integer[25] = (int)-5;
        arr_integer[26] = null;
        arr_integer[27] = null;
        arr_integer[28] = null;
        GnssUtils.jIZ = arr_integer;
    }

    public static long A(long v) {
    }

    public static long B(long v) {
    }

    public static long C(long v) {
    }

    public static long[] D(long v) {
    }

    public static long[] E(long v) {
    }

    public static Datetime F(long v) {
    }

    public static Datetime G(long v) {
        return new Datetime(v + 315964800000L);
    }

    public static long H(long v) {
    }

    public static Integer Hv(int v) {
    }

    public static Integer Hw(int v) {
    }

    public static boolean I(long v) {
    }

    public static double[] OO00(double f) {
    }

    public static long Wwwwwwwwwwwwww(long v, long v1) {
    }

    public static long Wwwwwwwwwwwwwww(long v, long v1) {
    }

    public static long Wwwwwwwwwwwwwwww(long v, long v1) {
    }

    public static long Wwwwwwwwwwwwwwwww(long v, long v1) {
    }

    public static long Wwwwwwwwwwwwwwwwww(long v, long v1) {
    }

    public static long Wwwwwwwwwwwwwwwwwww(long v, long v1) {
    }

    public static long Wwwwwwwwwwwwwwwwwwww(long v, long v1) {
        return (v + 10800000L - ((long)(GnssUtils.v(GnssUtils.Wwwwwwwwwwwwwwwwwwwww(v1, v)) * 1000))) % 86400000L;
    }

    public static long Wwwwwwwwwwwwwwwwwwwww(long v, long v1) {
    }

    public static double Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, double f) {
    }

    public static int dft() {
    }

    public static long dfu() {
    }

    public static long dfv() {
    }

    public static long u(long v) {
    }

    public static int v(long v) {
        for(int v1 = GnssUtils.jIX.length - 1; v1 >= 0; --v1) {
            if(v >= GnssUtils.jIX[v1]) {
                return v1 + 1;
            }
        }
        return 0;
    }

    public static int w(long v) {
    }

    public static long x(long v) {
    }

    public static long y(long v) {
    }

    public static long z(long v) {
    }
}


package dji.midware.media.mp4;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

public class MP4BytesUtil {
    private static final int[] kVu;

    static {
    }

    public static byte[] Kkkkkkkkkk(long v) {
        return new byte[]{((byte)(((int)(v & 0xFFL)))), ((byte)(((int)(v >> 8 & 0xFFL)))), ((byte)(((int)(v >> 16 & 0xFFL)))), ((byte)(((int)(v >> 24 & 0xFFL)))), ((byte)(((int)(v >> 0x20 & 0xFFL)))), ((byte)(((int)(v >> 40 & 0xFFL)))), ((byte)(((int)(v >> 0x30 & 0xFFL)))), ((byte)(((int)(v >> 56 & 0xFFL))))};
    }

    public static byte[] Kkkkkkkkkkkkkkk(byte[] arr_b, int v) {
    }

    public static byte[] Kkkkkkkkkkkkkkkk(byte[] arr_b, int v) {
    }

    private static byte[] Kkkkkkkkkkkkkkkkk(byte[] arr_b, int v) {
    }

    public static long Kkkkkkkkkkkkkkkkkk(byte[] arr_b, int v) {
    }

    public static float Kkkkkkkkkkkkkkkkkkk(byte[] arr_b, int v) {
    }

    public static int Kkkkkkkkkkkkkkkkkkk(short v) {
    }

    public static String Kkkkkkkkkkkkkkkkkkk(byte[] arr_b) {
    }

    public static int Kkkkkkkkkkkkkkkkkkkk(short v) {
    }

    public static String Kkkkkkkkkkkkkkkkkkkk(byte[] arr_b) {
    }

    public static byte Kkkkkkkkkkkkkkkkkkkkk(short v) {
    }

    public static String Lllllll(byte[] arr_b) {
    }

    public static String Llllllll(byte[] arr_b) {
    }

    public static double Lllllllll(byte[] arr_b) {
        return ByteBuffer.wrap(MP4BytesUtil.Kkkkkkkkkkkkkkkkk(arr_b, 8)).order(ByteOrder.BIG_ENDIAN).getDouble();
    }

    public static float Llllllllll(byte[] arr_b) {
    }

    public static long Lllllllllll(byte[] arr_b) {
    }

    public static int Llllllllllll(byte[] arr_b) {
    }

    public static byte[] O0000(float f) {
    }

    public static short Ooo(byte[] arr_b) {
    }

    public static String Oooo(byte[] arr_b) {
    }

    public static byte[] Rr(int v) {
    }

    public static byte Rs(int v) {
        return (byte)(v / 10 * 16 + v % 10);
    }

    public static byte[] Ssssssss(double f) {
    }

    public static byte[] Sssssssss(double f) {
    }

    public static boolean Wwww(byte b) {
    }

    public static String Wwwww(byte b) {
    }

    public static String Wwwww(byte[] arr_b, int v, int v1) {
    }

    public static String Wwwwww(byte b) {
    }

    public static String Wwwwww(byte[] arr_b, int v, int v1) {
    }

    public static short Wwwwwww(byte b) {
    }

    public static short Wwwwwwww(byte b) {
    }

    public static String Wwwwwwwwwwwwwwwwwww(byte[] arr_b, int v, int v1) {
        for(int v2 = v; v2 < v1; ++v2) {
            if(arr_b[v2] == 0) {
                return MP4BytesUtil.getString(arr_b, v, v2 - v, "UTF-8");
            }
        }
        return MP4BytesUtil.getString(arr_b, v, v1, "UTF-8");
    }

    public static byte[] Wwwwwwwwwwwwwwwwwwwwww(char c) {
    }

    public static double Wwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, int v) {
    }

    public static byte[] Wwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, int v, int v1) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, String s) {
    }

    public static byte[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, byte[] arr_b1) {
    }

    public static byte[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, byte[] arr_b1) {
        byte[] arr_b2 = new byte[arr_b.length + arr_b1.length];
        System.arraycopy(arr_b, 0, arr_b2, 0, arr_b.length);
        System.arraycopy(arr_b1, 0, arr_b2, arr_b.length, arr_b1.length);
        return arr_b2;
    }

    public static byte[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(short v) {
    }

    public static byte[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, byte b) {
    }

    public static byte[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, byte[] arr_b1, int v) {
    }

    public static byte[] am(long v) {
    }

    public static byte[] dm(float f) {
    }

    public static byte[] eh(String s) {
    }

    public static byte getByte(int v) {
    }

    public static byte[] getBytes(int v) {
        return new byte[]{((byte)(v & 0xFF)), ((byte)((0xFF00 & v) >> 8)), ((byte)((0xFF0000 & v) >> 16)), ((byte)((v & 0xFF000000) >> 24))};
    }

    public static byte[] getBytes(String s) {
    }

    private static byte[] getBytes(String s, String s1) {
    }

    public static int getInt(byte[] arr_b, int v) {
    }

    public static long getLong(byte[] arr_b, int v) {
    }

    public static short getShort(byte[] arr_b, int v) {
    }

    public static String getString(byte[] arr_b, int v, int v1) {
    }

    private static String getString(byte[] arr_b, int v, int v1, String s) {
    }

    private static String getString(byte[] arr_b, String s) {
    }

    public static int getUShort(byte[] arr_b, int v) {
    }

    public static byte[] os(String s) {
        if(s == null) {
            return null;
        }
        String s1 = s.trim();
        int v = s1.length();
        if(v != 0 && v % 2 != 1) {
            byte[] arr_b = new byte[v / 2];
            try {
                for(int v1 = 0; v1 < s1.length(); v1 += 2) {
                    arr_b[v1 / 2] = (byte)(((int)Integer.decode(("0X" + s1.substring(v1, v1 + 2)))));
                }
                return arr_b;
            }
            catch(Exception unused_ex) {
                return null;
            }
        }
        return null;
    }
}


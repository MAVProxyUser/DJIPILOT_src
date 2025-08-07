package dji.midware.util;

import dji.midware.data.model.P3.DataFlycGetParamInfo.TypeId;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;

public class BytesUtil {
    private static final int[] kVu;
    public static byte[] lpI;
    public static int lpJ;

    static {
        BytesUtil.kVu = new int[]{0x30, 57, 65, 90, 97, 0x7A};
        BytesUtil.lpJ = 0;
    }

    public static int Illllllll(int v, int v1, int v2) {
    }

    public static byte[] Kkkkkkkkkk(long v) {
        return new byte[]{((byte)(((int)(v & 0xFFL)))), ((byte)(((int)(v >> 8 & 0xFFL)))), ((byte)(((int)(v >> 16 & 0xFFL)))), ((byte)(((int)(v >> 24 & 0xFFL)))), ((byte)(((int)(v >> 0x20 & 0xFFL)))), ((byte)(((int)(v >> 40 & 0xFFL)))), ((byte)(((int)(v >> 0x30 & 0xFFL)))), ((byte)(((int)(v >> 56 & 0xFFL))))};
    }

    public static long Kkkkkkkkkkkkk(byte[] arr_b, int v, int v1) {
    }

    public static String Kkkkkkkkkkkkkk(byte[] arr_b, int v, int v1) {
    }

    public static String Kkkkkkkkkkkkkkk(byte[] arr_b, int v, int v1) {
    }

    public static byte[] Kkkkkkkkkkkkkkk(byte[] arr_b, int v) {
    }

    public static String Kkkkkkkkkkkkkkkk(byte[] arr_b, int v, int v1) {
    }

    public static byte[] Kkkkkkkkkkkkkkkk(byte[] arr_b, int v) {
        int v1 = arr_b.length - v;
        byte[] arr_b1 = new byte[v1];
        System.arraycopy(arr_b, v, arr_b1, 0, v1);
        return arr_b1;
    }

    private static byte[] Kkkkkkkkkkkkkkkkk(byte[] arr_b, int v) {
    }

    public static byte[] Kkkkkkkkkkkkkkkkk(byte[] arr_b, int v, int v1) {
    }

    public static long Kkkkkkkkkkkkkkkkkk(byte[] arr_b, int v) {
    }

    public static float Kkkkkkkkkkkkkkkkkkk(byte[] arr_b, int v) {
    }

    public static int Kkkkkkkkkkkkkkkkkkk(short v) {
    }

    public static String Kkkkkkkkkkkkkkkkkkk(byte[] arr_b) {
        if(arr_b == null) {
            return "";
        }
        int v = 0;
        while(v < arr_b.length) {
            switch(arr_b[v]) {
                case -1: 
                case 0: {
                    goto label_7;
                }
            }
            ++v;
            continue;
        label_7:
            arr_b = BytesUtil.Wwwwwwwwwwwwwwwwwwwwwwww(arr_b, 0, v);
            break;
        }
        return BytesUtil.getString(arr_b, "GBK");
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
        return ByteBuffer.wrap(BytesUtil.Kkkkkkkkkkkkkkkkk(arr_b, 8)).order(ByteOrder.LITTLE_ENDIAN).getDouble();
    }

    public static float Llllllllll(byte[] arr_b) {
    }

    public static long Lllllllllll(byte[] arr_b) {
    }

    public static int Llllllllllll(byte[] arr_b) {
    }

    public static byte[] O0000(float f) {
        return BytesUtil.getBytes(Float.floatToIntBits(f));
    }

    public static short Ooo(byte[] arr_b) {
    }

    public static String Oooo(byte[] arr_b) {
    }

    public static byte[] Rr(int v) {
        return new byte[]{((byte)(v & 0xFF)), ((byte)((v & 0xFF00) >> 8))};
    }

    public static byte Rs(int v) {
    }

    public static byte[] Ssssssss(double f) {
    }

    public static byte[] Sssssssss(double f) {
    }

    public static int[] Uuuu(byte[] arr_b) {
    }

    public static long Uuuuu(byte[] arr_b) {
    }

    public static void Uuuuuu(byte[] arr_b) {
    }

    public static boolean Wwww(byte b) {
        return BytesUtil.kVu[0] <= b && b <= BytesUtil.kVu[1] || BytesUtil.kVu[2] <= b && b <= BytesUtil.kVu[3] || BytesUtil.kVu[4] <= b && b <= BytesUtil.kVu[5];
    }

    public static String Wwwww(byte b) {
    }

    public static String Wwwww(byte[] arr_b, int v, int v1) {
        StringBuilder stringBuilder0 = new StringBuilder("");
        if(arr_b == null) {
            return stringBuilder0.toString();
        }
        for(int v2 = v; v2 < v + v1; ++v2) {
            String s = Integer.toHexString(arr_b[v2] & 0xFF);
            if(s.length() == 1) {
                s = "0" + s;
            }
            stringBuilder0.append(" ");
            stringBuilder0.append(s);
        }
        return stringBuilder0.toString();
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
    }

    public static byte[] Wwwwwwwwwwwwwwwwwwwwww(char c) {
    }

    public static double Wwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, int v) {
    }

    public static byte[] Wwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, int v, int v1) {
    }

    public static byte Wwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, int v, int v1) {
    }

    public static double Wwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, int v, int v1) {
    }

    public static float Wwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, int v, int v1) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, String s) {
    }

    public static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, int v, int v1) {
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, int v, int v1) {
    }

    public static byte[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, byte[] arr_b1) {
    }

    public static short Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, int v, int v1) {
    }

    public static byte[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, byte[] arr_b1) {
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, int[] arr_v) {
    }

    public static byte[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(short v) {
        return new byte[]{((byte)(v & 0xFF)), ((byte)((v & 0xFF00) >> 8))};
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte b, byte b1) {
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte b, byte b1, byte b2, byte b3) {
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, byte b) {
        return b <= 0 ? v & ~(1 << v1) : v | 1 << v1;
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, byte[] arr_b1, int v, int v1, int[] arr_v) {
    }

    public static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, int v, ByteOrder byteOrder0) {
    }

    public static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, ByteOrder byteOrder0) {
    }

    public static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, int[] arr_v) {
    }

    public static byte[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TypeId dataFlycGetParamInfo$TypeId0, Number number0) {
    }

    public static byte[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, byte b) {
    }

    public static byte[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, byte[] arr_b1, int v) {
    }

    public static byte[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(char[] arr_c) {
    }

    public static byte[] am(long v) {
    }

    public static byte[] dm(float f) {
    }

    public static byte[] eh(String s) {
    }

    public static byte getByte(int v) {
        return (byte)(v & 0xFF);
    }

    // String Decryptor: 1 succeeded, 0 failed
    public static byte[] getBytes(int v) {
    }

    public static byte[] getBytes(String s) {
        return BytesUtil.getBytes(s, "GBK");
    }

    private static byte[] getBytes(String s, String s1) {
        return s.getBytes(Charset.forName(s1));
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
        return new String(arr_b, Charset.forName(s));
    }

    public static int getUShort(byte[] arr_b, int v) {
    }

    public static String jm(int v) {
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

    public static String toHexString(byte[] arr_b) {
    }

    class dji.midware.util.BytesUtil.1 {
        static final int[] $SwitchMap$dji$midware$data$model$P3$DataFlycGetParamInfo$TypeId;

        static {
        }
    }

}


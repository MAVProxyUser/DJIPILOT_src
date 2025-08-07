package org.bouncycastle.crypto.generators;

import java.io.ByteArrayOutputStream;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.util.Strings;

public class OpenBSDBCrypt {
    private static final byte[] decodingTable;
    private static final byte[] encodingTable;
    private static final String version;

    static {
    }

    public static boolean checkPassword(String s, char[] arr_c) {
    }

    private static String createBcryptString(byte[] arr_b, byte[] arr_b1, int v) {
    }

    private static byte[] decodeSaltString(String s) {
    }

    private static String encodeData(byte[] arr_b) {
        int v;
        switch(arr_b.length) {
            case 16: 
            case 24: {
                break;
            }
            default: {
                throw new DataLengthException("Invalid length: " + arr_b.length + ", 24 for key or 16 for salt expected");
            }
        }
        if(arr_b.length == 16) {
            byte[] arr_b1 = new byte[18];
            System.arraycopy(arr_b, 0, arr_b1, 0, arr_b.length);
            arr_b = arr_b1;
            v = 1;
        }
        else {
            arr_b[arr_b.length - 1] = 0;
            v = 0;
        }
        ByteArrayOutputStream byteArrayOutputStream0 = new ByteArrayOutputStream();
        for(int v1 = 0; v1 < arr_b.length; v1 += 3) {
            int v2 = arr_b[v1] & 0xFF;
            int v3 = arr_b[v1 + 1] & 0xFF;
            int v4 = arr_b[v1 + 2] & 0xFF;
            byteArrayOutputStream0.write(((int)OpenBSDBCrypt.encodingTable[v2 >>> 2 & 0x3F]));
            byteArrayOutputStream0.write(((int)OpenBSDBCrypt.encodingTable[(v2 << 4 | v3 >>> 4) & 0x3F]));
            byteArrayOutputStream0.write(((int)OpenBSDBCrypt.encodingTable[(v3 << 2 | v4 >>> 6) & 0x3F]));
            byteArrayOutputStream0.write(((int)OpenBSDBCrypt.encodingTable[v4 & 0x3F]));
        }
        String s = Strings.fromByteArray(byteArrayOutputStream0.toByteArray());
        return v == 1 ? s.substring(0, 22) : s.substring(0, s.length() - 1);
    }

    public static String generate(char[] arr_c, byte[] arr_b, int v) {
    }
}


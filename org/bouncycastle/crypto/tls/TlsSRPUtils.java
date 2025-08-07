package org.bouncycastle.crypto.tls;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.math.BigInteger;
import java.util.Hashtable;
import org.bouncycastle.util.Integers;

public class TlsSRPUtils {
    public static final Integer EXT_SRP;

    static {
        TlsSRPUtils.EXT_SRP = Integers.valueOf(12);
    }

    public static void addSRPExtension(Hashtable hashtable0, byte[] arr_b) throws IOException {
    }

    public static byte[] createSRPExtension(byte[] arr_b) throws IOException {
    }

    public static byte[] getSRPExtension(Hashtable hashtable0) throws IOException {
        byte[] arr_b = TlsUtils.getExtensionData(hashtable0, TlsSRPUtils.EXT_SRP);
        return arr_b == null ? null : TlsSRPUtils.readSRPExtension(arr_b);
    }

    public static boolean isSRPCipherSuite(int v) {
        switch(v) {
            case 0xC01A: 
            case 0xC01B: 
            case 0xC01C: 
            case 0xC01D: 
            case 0xC01E: 
            case 0xC01F: 
            case 0xC020: 
            case 0xC021: 
            case 0xC022: {
                return true;
            }
            default: {
                return false;
            }
        }
    }

    public static byte[] readSRPExtension(byte[] arr_b) throws IOException {
    }

    public static BigInteger readSRPParameter(InputStream inputStream0) throws IOException {
    }

    public static void writeSRPParameter(BigInteger bigInteger0, OutputStream outputStream0) throws IOException {
    }
}


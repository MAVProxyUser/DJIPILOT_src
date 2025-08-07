package dji.pilot.aes;

import java.math.BigInteger;
import java.util.Locale;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

public class AES {
    private static byte[] iv;
    public static boolean luI;

    static {
        AES.iv = new byte[16];
    }

    public static String H(String s, String s1) throws Exception {
    }

    public static String I(String s, String s1) throws Exception {
    }

    public static String encryptHmacSha256(String s, String s1) {
        try {
            SecretKeySpec secretKeySpec0 = new SecretKeySpec(s1.getBytes(), "HmacSha256");
            Mac mac0 = Mac.getInstance(secretKeySpec0.getAlgorithm());
            mac0.init(secretKeySpec0);
            byte[] arr_b = mac0.doFinal(s.getBytes());
            return String.format(Locale.US, "%0" + arr_b.length * 2 + "X", new BigInteger(1, arr_b));
        }
        catch(Exception exception0) {
            exception0.printStackTrace();
            return "";
        }
    }
}


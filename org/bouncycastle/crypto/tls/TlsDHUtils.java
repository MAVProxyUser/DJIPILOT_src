package org.bouncycastle.crypto.tls;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.math.BigInteger;
import java.security.SecureRandom;
import java.util.Hashtable;
import org.bouncycastle.crypto.AsymmetricCipherKeyPair;
import org.bouncycastle.crypto.params.DHParameters;
import org.bouncycastle.crypto.params.DHPrivateKeyParameters;
import org.bouncycastle.crypto.params.DHPublicKeyParameters;

public class TlsDHUtils {
    public static final Integer EXT_negotiated_ff_dhe_groups;
    static final BigInteger TWO;
    static final DHParameters draft_ffdhe2432;
    private static final String draft_ffdhe2432_p;
    static final DHParameters draft_ffdhe3072;
    private static final String draft_ffdhe3072_p;
    static final DHParameters draft_ffdhe4096;
    private static final String draft_ffdhe4096_p;
    static final DHParameters draft_ffdhe6144;
    private static final String draft_ffdhe6144_p;
    static final DHParameters draft_ffdhe8192;
    private static final String draft_ffdhe8192_p;

    static {
    }

    public static void addNegotiatedDHEGroupsClientExtension(Hashtable hashtable0, short[] arr_v) throws IOException {
    }

    public static void addNegotiatedDHEGroupsServerExtension(Hashtable hashtable0, short v) throws IOException {
    }

    public static boolean areCompatibleParameters(DHParameters dHParameters0, DHParameters dHParameters1) {
    }

    public static byte[] calculateDHBasicAgreement(DHPublicKeyParameters dHPublicKeyParameters0, DHPrivateKeyParameters dHPrivateKeyParameters0) {
    }

    public static boolean containsDHECipherSuites(int[] arr_v) {
    }

    public static byte[] createNegotiatedDHEGroupsClientExtension(short[] arr_v) throws IOException {
    }

    public static byte[] createNegotiatedDHEGroupsServerExtension(short v) throws IOException {
    }

    private static BigInteger fromHex(String s) {
    }

    private static DHParameters fromSafeP(String s) {
    }

    public static AsymmetricCipherKeyPair generateDHKeyPair(SecureRandom secureRandom0, DHParameters dHParameters0) {
    }

    public static DHPrivateKeyParameters generateEphemeralClientKeyExchange(SecureRandom secureRandom0, DHParameters dHParameters0, OutputStream outputStream0) throws IOException {
        AsymmetricCipherKeyPair asymmetricCipherKeyPair0 = TlsDHUtils.generateDHKeyPair(secureRandom0, dHParameters0);
        TlsDHUtils.writeDHParameter(((DHPublicKeyParameters)asymmetricCipherKeyPair0.getPublic()).getY(), outputStream0);
        return (DHPrivateKeyParameters)asymmetricCipherKeyPair0.getPrivate();
    }

    public static DHPrivateKeyParameters generateEphemeralServerKeyExchange(SecureRandom secureRandom0, DHParameters dHParameters0, OutputStream outputStream0) throws IOException {
    }

    public static short[] getNegotiatedDHEGroupsClientExtension(Hashtable hashtable0) throws IOException {
        byte[] arr_b = TlsUtils.getExtensionData(hashtable0, TlsDHUtils.EXT_negotiated_ff_dhe_groups);
        return arr_b == null ? null : TlsDHUtils.readNegotiatedDHEGroupsClientExtension(arr_b);
    }

    public static short getNegotiatedDHEGroupsServerExtension(Hashtable hashtable0) throws IOException {
    }

    public static DHParameters getParametersForDHEGroup(short v) {
        switch(v) {
            case 0: {
                return TlsDHUtils.draft_ffdhe2432;
            }
            case 1: {
                return TlsDHUtils.draft_ffdhe3072;
            }
            case 2: {
                return TlsDHUtils.draft_ffdhe4096;
            }
            case 3: {
                return TlsDHUtils.draft_ffdhe6144;
            }
            case 4: {
                return TlsDHUtils.draft_ffdhe8192;
            }
            default: {
                return null;
            }
        }
    }

    public static boolean isDHECipherSuite(int v) {
    }

    public static BigInteger readDHParameter(InputStream inputStream0) throws IOException {
    }

    public static short[] readNegotiatedDHEGroupsClientExtension(byte[] arr_b) throws IOException {
        if(arr_b != null) {
            ByteArrayInputStream byteArrayInputStream0 = new ByteArrayInputStream(arr_b);
            int v = TlsUtils.readUint8(byteArrayInputStream0);
            if(v >= 1) {
                short[] arr_v = TlsUtils.readUint8Array(v, byteArrayInputStream0);
                TlsProtocol.assertEmpty(byteArrayInputStream0);
                return arr_v;
            }
            throw new TlsFatalAlert(50);
        }
        throw new IllegalArgumentException("\'extensionData\' cannot be null");
    }

    public static short readNegotiatedDHEGroupsServerExtension(byte[] arr_b) throws IOException {
    }

    public static DHParameters validateDHParameters(DHParameters dHParameters0) throws IOException {
        BigInteger bigInteger0 = dHParameters0.getP();
        BigInteger bigInteger1 = dHParameters0.getG();
        if(bigInteger0.isProbablePrime(2)) {
            if(bigInteger1.compareTo(TlsDHUtils.TWO) >= 0 && bigInteger1.compareTo(bigInteger0.subtract(TlsDHUtils.TWO)) <= 0) {
                return dHParameters0;
            }
            throw new TlsFatalAlert(0x2F);
        }
        throw new TlsFatalAlert(0x2F);
    }

    public static DHPublicKeyParameters validateDHPublicKey(DHPublicKeyParameters dHPublicKeyParameters0) throws IOException {
    }

    public static void writeDHParameter(BigInteger bigInteger0, OutputStream outputStream0) throws IOException {
    }
}


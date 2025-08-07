package org.bouncycastle.crypto.tls;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.math.BigInteger;
import java.security.SecureRandom;
import java.util.Hashtable;
import org.bouncycastle.crypto.AsymmetricCipherKeyPair;
import org.bouncycastle.crypto.agreement.ECDHBasicAgreement;
import org.bouncycastle.crypto.generators.ECKeyPairGenerator;
import org.bouncycastle.crypto.params.ECDomainParameters;
import org.bouncycastle.crypto.params.ECKeyGenerationParameters;
import org.bouncycastle.crypto.params.ECPrivateKeyParameters;
import org.bouncycastle.crypto.params.ECPublicKeyParameters;
import org.bouncycastle.math.ec.ECAlgorithms;
import org.bouncycastle.math.ec.ECCurve;
import org.bouncycastle.math.ec.ECFieldElement;
import org.bouncycastle.math.ec.ECPoint;
import org.bouncycastle.util.Arrays;
import org.bouncycastle.util.BigIntegers;

public class TlsECCUtils {
    private static final String[] CURVE_NAMES;
    public static final Integer EXT_ec_point_formats;
    public static final Integer EXT_elliptic_curves;

    static {
    }

    public static void addSupportedEllipticCurvesExtension(Hashtable hashtable0, int[] arr_v) throws IOException {
        byte[] arr_b = TlsECCUtils.createSupportedEllipticCurvesExtension(arr_v);
        hashtable0.put(TlsECCUtils.EXT_elliptic_curves, arr_b);
    }

    public static void addSupportedPointFormatsExtension(Hashtable hashtable0, short[] arr_v) throws IOException {
    }

    public static boolean areOnSameCurve(ECDomainParameters eCDomainParameters0, ECDomainParameters eCDomainParameters1) {
        return eCDomainParameters0 != null && (eCDomainParameters0.equals(eCDomainParameters1));
    }

    public static byte[] calculateECDHBasicAgreement(ECPublicKeyParameters eCPublicKeyParameters0, ECPrivateKeyParameters eCPrivateKeyParameters0) {
        ECDHBasicAgreement eCDHBasicAgreement0 = new ECDHBasicAgreement();
        eCDHBasicAgreement0.init(eCPrivateKeyParameters0);
        BigInteger bigInteger0 = eCDHBasicAgreement0.calculateAgreement(eCPublicKeyParameters0);
        return BigIntegers.asUnsignedByteArray(eCDHBasicAgreement0.getFieldSize(), bigInteger0);
    }

    private static void checkNamedCurve(int[] arr_v, int v) throws IOException {
        if(arr_v != null && !Arrays.contains(arr_v, v)) {
            throw new TlsFatalAlert(0x2F);
        }
    }

    public static boolean containsECCCipherSuites(int[] arr_v) {
        for(int v = 0; v < arr_v.length; ++v) {
            if(TlsECCUtils.isECCCipherSuite(arr_v[v])) {
                return true;
            }
        }
        return false;
    }

    public static byte[] createSupportedEllipticCurvesExtension(int[] arr_v) throws IOException {
    }

    public static byte[] createSupportedPointFormatsExtension(short[] arr_v) throws IOException {
    }

    public static BigInteger deserializeECFieldElement(int v, byte[] arr_b) throws IOException {
    }

    public static ECPoint deserializeECPoint(short[] arr_v, ECCurve eCCurve0, byte[] arr_b) throws IOException {
        if(arr_b != null && arr_b.length >= 1) {
            int v = 0;
            switch(arr_b[0]) {
                case 2: 
                case 3: {
                    if(ECAlgorithms.isF2mCurve(eCCurve0)) {
                        v = 2;
                        break;
                    }
                    if(ECAlgorithms.isFpCurve(eCCurve0)) {
                        v = 1;
                        break;
                    }
                    throw new TlsFatalAlert(0x2F);
                }
                case 4: {
                    break;
                }
                default: {
                    throw new TlsFatalAlert(0x2F);
                }
            }
            if(v != 0 && (arr_v == null || !Arrays.contains(arr_v, ((short)v)))) {
                throw new TlsFatalAlert(0x2F);
            }
            return eCCurve0.decodePoint(arr_b);
        }
        throw new TlsFatalAlert(0x2F);
    }

    public static ECPublicKeyParameters deserializeECPublicKey(short[] arr_v, ECDomainParameters eCDomainParameters0, byte[] arr_b) throws IOException {
    }

    public static AsymmetricCipherKeyPair generateECKeyPair(SecureRandom secureRandom0, ECDomainParameters eCDomainParameters0) {
        ECKeyPairGenerator eCKeyPairGenerator0 = new ECKeyPairGenerator();
        eCKeyPairGenerator0.init(new ECKeyGenerationParameters(eCDomainParameters0, secureRandom0));
        return eCKeyPairGenerator0.generateKeyPair();
    }

    public static ECPrivateKeyParameters generateEphemeralClientKeyExchange(SecureRandom secureRandom0, short[] arr_v, ECDomainParameters eCDomainParameters0, OutputStream outputStream0) throws IOException {
    }

    static ECPrivateKeyParameters generateEphemeralServerKeyExchange(SecureRandom secureRandom0, int[] arr_v, short[] arr_v1, OutputStream outputStream0) throws IOException {
        int v;
        if(arr_v == null) {
            v = 23;
        }
        else {
            int v1 = 0;
            while(v1 < arr_v.length) {
                int v2 = arr_v[v1];
                if((NamedCurve.isValid(v2)) && (TlsECCUtils.isSupportedNamedCurve(v2))) {
                    v = v2;
                    goto label_12;
                }
                ++v1;
            }
            v = -1;
        }
    label_12:
        ECDomainParameters eCDomainParameters0 = null;
        if(v >= 0) {
            eCDomainParameters0 = TlsECCUtils.getParametersForNamedCurve(v);
        }
        else if(Arrays.contains(arr_v, 0xFF01)) {
            eCDomainParameters0 = TlsECCUtils.getParametersForNamedCurve(23);
        }
        else if(Arrays.contains(arr_v, 0xFF02)) {
            eCDomainParameters0 = TlsECCUtils.getParametersForNamedCurve(10);
        }
        if(eCDomainParameters0 != null) {
            if(v < 0) {
                TlsECCUtils.writeExplicitECParameters(arr_v1, eCDomainParameters0, outputStream0);
                return TlsECCUtils.generateEphemeralClientKeyExchange(secureRandom0, arr_v1, eCDomainParameters0, outputStream0);
            }
            TlsECCUtils.writeNamedECParameters(v, outputStream0);
            return TlsECCUtils.generateEphemeralClientKeyExchange(secureRandom0, arr_v1, eCDomainParameters0, outputStream0);
        }
        throw new TlsFatalAlert(80);
    }

    public static String getNameOfNamedCurve(int v) {
        return TlsECCUtils.isSupportedNamedCurve(v) ? TlsECCUtils.CURVE_NAMES[v - 1] : null;
    }

    public static ECDomainParameters getParametersForNamedCurve(int v) {
    }

    public static int[] getSupportedEllipticCurvesExtension(Hashtable hashtable0) throws IOException {
    }

    public static short[] getSupportedPointFormatsExtension(Hashtable hashtable0) throws IOException {
    }

    public static boolean hasAnySupportedNamedCurves() {
    }

    public static boolean isCompressionPreferred(short[] arr_v, short v) {
    }

    public static boolean isECCCipherSuite(int v) {
    }

    public static boolean isSupportedNamedCurve(int v) {
    }

    public static int readECExponent(int v, InputStream inputStream0) throws IOException {
    }

    public static BigInteger readECFieldElement(int v, InputStream inputStream0) throws IOException {
    }

    public static BigInteger readECParameter(InputStream inputStream0) throws IOException {
    }

    public static ECDomainParameters readECParameters(int[] arr_v, short[] arr_v1, InputStream inputStream0) throws IOException {
    }

    public static int[] readSupportedEllipticCurvesExtension(byte[] arr_b) throws IOException {
    }

    public static short[] readSupportedPointFormatsExtension(byte[] arr_b) throws IOException {
        if(arr_b != null) {
            ByteArrayInputStream byteArrayInputStream0 = new ByteArrayInputStream(arr_b);
            int v = TlsUtils.readUint8(byteArrayInputStream0);
            if(v >= 1) {
                short[] arr_v = TlsUtils.readUint8Array(v, byteArrayInputStream0);
                TlsProtocol.assertEmpty(byteArrayInputStream0);
                if(Arrays.contains(arr_v, 0)) {
                    return arr_v;
                }
                throw new TlsFatalAlert(0x2F);
            }
            throw new TlsFatalAlert(50);
        }
        throw new IllegalArgumentException("\'extensionData\' cannot be null");
    }

    public static byte[] serializeECFieldElement(int v, BigInteger bigInteger0) throws IOException {
    }

    public static byte[] serializeECPoint(short[] arr_v, ECPoint eCPoint0) throws IOException {
    }

    public static byte[] serializeECPublicKey(short[] arr_v, ECPublicKeyParameters eCPublicKeyParameters0) throws IOException {
    }

    public static ECPublicKeyParameters validateECPublicKey(ECPublicKeyParameters eCPublicKeyParameters0) throws IOException {
    }

    public static void writeECExponent(int v, OutputStream outputStream0) throws IOException {
    }

    public static void writeECFieldElement(int v, BigInteger bigInteger0, OutputStream outputStream0) throws IOException {
    }

    public static void writeECFieldElement(ECFieldElement eCFieldElement0, OutputStream outputStream0) throws IOException {
    }

    public static void writeECParameter(BigInteger bigInteger0, OutputStream outputStream0) throws IOException {
    }

    public static void writeECPoint(short[] arr_v, ECPoint eCPoint0, OutputStream outputStream0) throws IOException {
    }

    public static void writeExplicitECParameters(short[] arr_v, ECDomainParameters eCDomainParameters0, OutputStream outputStream0) throws IOException {
    }

    public static void writeNamedECParameters(int v, OutputStream outputStream0) throws IOException {
    }
}


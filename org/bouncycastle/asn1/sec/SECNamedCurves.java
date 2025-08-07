package org.bouncycastle.asn1.sec;

import java.math.BigInteger;
import java.util.Enumeration;
import java.util.Hashtable;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.x9.X9ECParameters;
import org.bouncycastle.asn1.x9.X9ECParametersHolder;
import org.bouncycastle.asn1.x9.X9ECPoint;
import org.bouncycastle.math.ec.ECConstants;
import org.bouncycastle.math.ec.ECCurve.F2m;
import org.bouncycastle.math.ec.ECCurve.Fp;
import org.bouncycastle.math.ec.ECCurve;
import org.bouncycastle.math.ec.endo.GLVTypeBParameters;
import org.bouncycastle.util.encoders.Hex;

public class SECNamedCurves {
    static final Hashtable curves;
    static final Hashtable names;
    static final Hashtable objIds;
    static X9ECParametersHolder secp112r1;
    static X9ECParametersHolder secp112r2;
    static X9ECParametersHolder secp128r1;
    static X9ECParametersHolder secp128r2;
    static X9ECParametersHolder secp160k1;
    static X9ECParametersHolder secp160r1;
    static X9ECParametersHolder secp160r2;
    static X9ECParametersHolder secp192k1;
    static X9ECParametersHolder secp192r1;
    static X9ECParametersHolder secp224k1;
    static X9ECParametersHolder secp224r1;
    static X9ECParametersHolder secp256k1;
    static X9ECParametersHolder secp256r1;
    static X9ECParametersHolder secp384r1;
    static X9ECParametersHolder secp521r1;
    static X9ECParametersHolder sect113r1;
    static X9ECParametersHolder sect113r2;
    static X9ECParametersHolder sect131r1;
    static X9ECParametersHolder sect131r2;
    static X9ECParametersHolder sect163k1;
    static X9ECParametersHolder sect163r1;
    static X9ECParametersHolder sect163r2;
    static X9ECParametersHolder sect193r1;
    static X9ECParametersHolder sect193r2;
    static X9ECParametersHolder sect233k1;
    static X9ECParametersHolder sect233r1;
    static X9ECParametersHolder sect239k1;
    static X9ECParametersHolder sect283k1;
    static X9ECParametersHolder sect283r1;
    static X9ECParametersHolder sect409k1;
    static X9ECParametersHolder sect409r1;
    static X9ECParametersHolder sect571k1;
    static X9ECParametersHolder sect571r1;

    static {
    }

    static BigInteger access$000(String s) {
    }

    static ECCurve access$100(ECCurve eCCurve0) {
    }

    static ECCurve access$200(ECCurve eCCurve0, GLVTypeBParameters gLVTypeBParameters0) {
    }

    private static ECCurve configureCurve(ECCurve eCCurve0) {
        return eCCurve0;
    }

    private static ECCurve configureCurveGLV(ECCurve eCCurve0, GLVTypeBParameters gLVTypeBParameters0) {
    }

    static void defineCurve(String s, ASN1ObjectIdentifier aSN1ObjectIdentifier0, X9ECParametersHolder x9ECParametersHolder0) {
        SECNamedCurves.objIds.put(s, aSN1ObjectIdentifier0);
        SECNamedCurves.names.put(aSN1ObjectIdentifier0, s);
        SECNamedCurves.curves.put(aSN1ObjectIdentifier0, x9ECParametersHolder0);
    }

    private static BigInteger fromHex(String s) {
    }

    public static X9ECParameters getByName(String s) {
    }

    public static X9ECParameters getByOID(ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
    }

    public static String getName(ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
        return (String)SECNamedCurves.names.get(aSN1ObjectIdentifier0);
    }

    public static Enumeration getNames() {
        return SECNamedCurves.names.elements();
    }

    public static ASN1ObjectIdentifier getOID(String s) {
    }

    final class org.bouncycastle.asn1.sec.SECNamedCurves.10 extends X9ECParametersHolder {
        @Override  // org.bouncycastle.asn1.x9.X9ECParametersHolder
        public X9ECParameters createParameters() {
        }
    }


    final class org.bouncycastle.asn1.sec.SECNamedCurves.11 extends X9ECParametersHolder {
        @Override  // org.bouncycastle.asn1.x9.X9ECParametersHolder
        public X9ECParameters createParameters() {
        }
    }


    final class org.bouncycastle.asn1.sec.SECNamedCurves.12 extends X9ECParametersHolder {
        @Override  // org.bouncycastle.asn1.x9.X9ECParametersHolder
        public X9ECParameters createParameters() {
        }
    }


    final class org.bouncycastle.asn1.sec.SECNamedCurves.13 extends X9ECParametersHolder {
        @Override  // org.bouncycastle.asn1.x9.X9ECParametersHolder
        public X9ECParameters createParameters() {
            BigInteger bigInteger0 = SECNamedCurves.access$000("FFFFFFFF00000001000000000000000000000000FFFFFFFFFFFFFFFFFFFFFFFF");
            BigInteger bigInteger1 = SECNamedCurves.access$000("FFFFFFFF00000001000000000000000000000000FFFFFFFFFFFFFFFFFFFFFFFC");
            BigInteger bigInteger2 = SECNamedCurves.access$000("5AC635D8AA3A93E7B3EBBD55769886BC651D06B0CC53B0F63BCE3C3E27D2604B");
            byte[] arr_b = Hex.decode("C49D360886E704936A6678E1139D26B7819F7E90");
            BigInteger bigInteger3 = SECNamedCurves.access$000("FFFFFFFF00000000FFFFFFFFFFFFFFFFBCE6FAADA7179E84F3B9CAC2FC632551");
            BigInteger bigInteger4 = BigInteger.valueOf(1L);
            ECCurve eCCurve0 = SECNamedCurves.access$100(new Fp(bigInteger0, bigInteger1, bigInteger2, bigInteger3, bigInteger4));
            return new X9ECParameters(eCCurve0, new X9ECPoint(eCCurve0, Hex.decode("046B17D1F2E12C4247F8BCE6E563A440F277037D812DEB33A0F4A13945D898C2964FE342E2FE1A7F9B8EE7EB4A7C0F9E162BCE33576B315ECECBB6406837BF51F5")), bigInteger3, bigInteger4, arr_b);
        }
    }


    final class org.bouncycastle.asn1.sec.SECNamedCurves.14 extends X9ECParametersHolder {
        org.bouncycastle.asn1.sec.SECNamedCurves.14() {
            super();
        }

        @Override  // org.bouncycastle.asn1.x9.X9ECParametersHolder
        public X9ECParameters createParameters() {
        }
    }


    final class org.bouncycastle.asn1.sec.SECNamedCurves.15 extends X9ECParametersHolder {
        org.bouncycastle.asn1.sec.SECNamedCurves.15() {
            super();
        }

        @Override  // org.bouncycastle.asn1.x9.X9ECParametersHolder
        public X9ECParameters createParameters() {
        }
    }


    final class org.bouncycastle.asn1.sec.SECNamedCurves.16 extends X9ECParametersHolder {
        @Override  // org.bouncycastle.asn1.x9.X9ECParametersHolder
        public X9ECParameters createParameters() {
        }
    }


    final class org.bouncycastle.asn1.sec.SECNamedCurves.17 extends X9ECParametersHolder {
        org.bouncycastle.asn1.sec.SECNamedCurves.17() {
            super();
        }

        @Override  // org.bouncycastle.asn1.x9.X9ECParametersHolder
        public X9ECParameters createParameters() {
        }
    }


    final class org.bouncycastle.asn1.sec.SECNamedCurves.18 extends X9ECParametersHolder {
        org.bouncycastle.asn1.sec.SECNamedCurves.18() {
            super();
        }

        @Override  // org.bouncycastle.asn1.x9.X9ECParametersHolder
        public X9ECParameters createParameters() {
        }
    }


    final class org.bouncycastle.asn1.sec.SECNamedCurves.19 extends X9ECParametersHolder {
        @Override  // org.bouncycastle.asn1.x9.X9ECParametersHolder
        public X9ECParameters createParameters() {
            BigInteger bigInteger0 = SECNamedCurves.access$000("03E5A88919D7CAFCBF415F07C2176573B2");
            BigInteger bigInteger1 = SECNamedCurves.access$000("04B8266A46C55657AC734CE38F018F2192");
            BigInteger bigInteger2 = SECNamedCurves.access$000("0400000000000000016954A233049BA98F");
            BigInteger bigInteger3 = BigInteger.valueOf(2L);
            ECCurve eCCurve0 = SECNamedCurves.access$100(new F2m(0x83, 2, 3, 8, bigInteger0, bigInteger1, bigInteger2, bigInteger3));
            return new X9ECParameters(eCCurve0, new X9ECPoint(eCCurve0, new byte[]{4, 3, 86, -36, -40, -14, -7, 80, 49, -83, 101, 45, 35, -107, 27, -77, 102, -88, 6, 72, -16, 109, (byte)0x86, 0x79, 0x40, -91, 54, 109, -98, 38, 93, -23, -21, 36, 15}), bigInteger2, bigInteger3, new byte[]{-104, 91, -45, -83, -70, -44, -42, -106, -26, 0x76, (byte)0x87, 86, 21, 23, 90, 33, -76, 58, -105, -29});
        }
    }


    final class org.bouncycastle.asn1.sec.SECNamedCurves.1 extends X9ECParametersHolder {
        @Override  // org.bouncycastle.asn1.x9.X9ECParametersHolder
        public X9ECParameters createParameters() {
        }
    }


    final class org.bouncycastle.asn1.sec.SECNamedCurves.20 extends X9ECParametersHolder {
        @Override  // org.bouncycastle.asn1.x9.X9ECParametersHolder
        public X9ECParameters createParameters() {
            BigInteger bigInteger0 = BigInteger.valueOf(1L);
            BigInteger bigInteger1 = BigInteger.valueOf(1L);
            BigInteger bigInteger2 = SECNamedCurves.access$000("04000000000000000000020108A2E0CC0D99F8A5EF");
            BigInteger bigInteger3 = BigInteger.valueOf(2L);
            ECCurve eCCurve0 = SECNamedCurves.access$100(new F2m(0xA3, 3, 6, 7, bigInteger0, bigInteger1, bigInteger2, bigInteger3));
            return new X9ECParameters(eCCurve0, new X9ECPoint(eCCurve0, new byte[]{4, 2, -2, 19, (byte)0xC0, 83, 0x7B, -68, 17, -84, -86, 7, -41, -109, -34, 78, 109, 94, 92, -108, -18, -24, 2, (byte)0x89, 7, 15, -80, 93, 56, -1, 88, 50, 0x1F, 46, (byte)0x80, 5, 54, -43, 56, -52, -38, -93, -39}), bigInteger2, bigInteger3, null);
        }
    }


    final class org.bouncycastle.asn1.sec.SECNamedCurves.21 extends X9ECParametersHolder {
        @Override  // org.bouncycastle.asn1.x9.X9ECParametersHolder
        public X9ECParameters createParameters() {
        }
    }


    final class org.bouncycastle.asn1.sec.SECNamedCurves.22 extends X9ECParametersHolder {
        @Override  // org.bouncycastle.asn1.x9.X9ECParametersHolder
        public X9ECParameters createParameters() {
        }
    }


    final class org.bouncycastle.asn1.sec.SECNamedCurves.23 extends X9ECParametersHolder {
        @Override  // org.bouncycastle.asn1.x9.X9ECParametersHolder
        public X9ECParameters createParameters() {
        }
    }


    final class org.bouncycastle.asn1.sec.SECNamedCurves.24 extends X9ECParametersHolder {
        @Override  // org.bouncycastle.asn1.x9.X9ECParametersHolder
        public X9ECParameters createParameters() {
            BigInteger bigInteger0 = SECNamedCurves.access$000("0163F35A5137C2CE3EA6ED8667190B0BC43ECD69977702709B");
            BigInteger bigInteger1 = SECNamedCurves.access$000("00C9BB9E8927D4D64C377E2AB2856A5B16E3EFB7F61D4316AE");
            byte[] arr_b = Hex.decode("10B7B4D696E676875615175137C8A16FD0DA2211");
            BigInteger bigInteger2 = SECNamedCurves.access$000("010000000000000000000000015AAB561B005413CCD4EE99D5");
            BigInteger bigInteger3 = BigInteger.valueOf(2L);
            ECCurve eCCurve0 = SECNamedCurves.access$100(new F2m(0xC1, 15, bigInteger0, bigInteger1, bigInteger2, bigInteger3));
            return new X9ECParameters(eCCurve0, new X9ECPoint(eCCurve0, Hex.decode("0400D9B67D192E0367C803F39E1A7E82CA14A651350AAE617E8F01CE94335607C304AC29E7DEFBD9CA01F596F927224CDECF6C")), bigInteger2, bigInteger3, arr_b);
        }
    }


    final class org.bouncycastle.asn1.sec.SECNamedCurves.25 extends X9ECParametersHolder {
        @Override  // org.bouncycastle.asn1.x9.X9ECParametersHolder
        public X9ECParameters createParameters() {
        }
    }


    final class org.bouncycastle.asn1.sec.SECNamedCurves.26 extends X9ECParametersHolder {
        @Override  // org.bouncycastle.asn1.x9.X9ECParametersHolder
        public X9ECParameters createParameters() {
        }
    }


    final class org.bouncycastle.asn1.sec.SECNamedCurves.27 extends X9ECParametersHolder {
        org.bouncycastle.asn1.sec.SECNamedCurves.27() {
            super();
        }

        @Override  // org.bouncycastle.asn1.x9.X9ECParametersHolder
        public X9ECParameters createParameters() {
        }
    }


    final class org.bouncycastle.asn1.sec.SECNamedCurves.28 extends X9ECParametersHolder {
        @Override  // org.bouncycastle.asn1.x9.X9ECParametersHolder
        public X9ECParameters createParameters() {
            BigInteger bigInteger0 = BigInteger.valueOf(1L);
            BigInteger bigInteger1 = SECNamedCurves.access$000("01FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFE9AE2ED07577265DFF7F94451E061E163C61");
            BigInteger bigInteger2 = BigInteger.valueOf(4L);
            ECCurve eCCurve0 = SECNamedCurves.access$100(new F2m(283, 5, 7, 12, ECConstants.ZERO, bigInteger0, bigInteger1, bigInteger2));
            return new X9ECParameters(eCCurve0, new X9ECPoint(eCCurve0, Hex.decode("040503213F78CA44883F1A3B8162F188E553CD265F23C1567A16876913B0C2AC245849283601CCDA380F1C9E318D90F95D07E5426FE87E45C0E8184698E45962364E34116177DD2259")), bigInteger1, bigInteger2, null);
        }
    }


    final class org.bouncycastle.asn1.sec.SECNamedCurves.29 extends X9ECParametersHolder {
        @Override  // org.bouncycastle.asn1.x9.X9ECParametersHolder
        public X9ECParameters createParameters() {
            BigInteger bigInteger0 = BigInteger.valueOf(1L);
            BigInteger bigInteger1 = SECNamedCurves.access$000("027B680AC8B8596DA5A4AF8A19A0303FCA97FD7645309FA2A581485AF6263E313B79A2F5");
            byte[] arr_b = Hex.decode("77E2B07370EB0F832A6DD5B62DFC88CD06BB84BE");
            BigInteger bigInteger2 = SECNamedCurves.access$000("03FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEF90399660FC938A90165B042A7CEFADB307");
            BigInteger bigInteger3 = BigInteger.valueOf(2L);
            ECCurve eCCurve0 = SECNamedCurves.access$100(new F2m(283, 5, 7, 12, bigInteger0, bigInteger1, bigInteger2, bigInteger3));
            return new X9ECParameters(eCCurve0, new X9ECPoint(eCCurve0, Hex.decode("0405F939258DB7DD90E1934F8C70B0DFEC2EED25B8557EAC9C80E2E198F8CDBECD86B1205303676854FE24141CB98FE6D4B20D02B4516FF702350EDDB0826779C813F0DF45BE8112F4")), bigInteger2, bigInteger3, arr_b);
        }
    }


    final class org.bouncycastle.asn1.sec.SECNamedCurves.2 extends X9ECParametersHolder {
        @Override  // org.bouncycastle.asn1.x9.X9ECParametersHolder
        public X9ECParameters createParameters() {
        }
    }


    final class org.bouncycastle.asn1.sec.SECNamedCurves.30 extends X9ECParametersHolder {
        @Override  // org.bouncycastle.asn1.x9.X9ECParametersHolder
        public X9ECParameters createParameters() {
            BigInteger bigInteger0 = BigInteger.valueOf(1L);
            BigInteger bigInteger1 = SECNamedCurves.access$000("7FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFE5F83B2D4EA20400EC4557D5ED3E3E7CA5B4B5C83B8E01E5FCF");
            BigInteger bigInteger2 = BigInteger.valueOf(4L);
            ECCurve eCCurve0 = SECNamedCurves.access$100(new F2m(409, 87, ECConstants.ZERO, bigInteger0, bigInteger1, bigInteger2));
            return new X9ECParameters(eCCurve0, new X9ECPoint(eCCurve0, Hex.decode("040060F05F658F49C1AD3AB1890F7184210EFD0987E307C84C27ACCFB8F9F67CC2C460189EB5AAAA62EE222EB1B35540CFE902374601E369050B7C4E42ACBA1DACBF04299C3460782F918EA427E6325165E9EA10E3DA5F6C42E9C55215AA9CA27A5863EC48D8E0286B")), bigInteger1, bigInteger2, null);
        }
    }


    final class org.bouncycastle.asn1.sec.SECNamedCurves.31 extends X9ECParametersHolder {
        @Override  // org.bouncycastle.asn1.x9.X9ECParametersHolder
        public X9ECParameters createParameters() {
        }
    }


    final class org.bouncycastle.asn1.sec.SECNamedCurves.32 extends X9ECParametersHolder {
        @Override  // org.bouncycastle.asn1.x9.X9ECParametersHolder
        public X9ECParameters createParameters() {
            BigInteger bigInteger0 = BigInteger.valueOf(1L);
            BigInteger bigInteger1 = SECNamedCurves.access$000("020000000000000000000000000000000000000000000000000000000000000000000000131850E1F19A63E4B391A8DB917F4138B630D84BE5D639381E91DEB45CFE778F637C1001");
            BigInteger bigInteger2 = BigInteger.valueOf(4L);
            ECCurve eCCurve0 = SECNamedCurves.access$100(new F2m(571, 2, 5, 10, ECConstants.ZERO, bigInteger0, bigInteger1, bigInteger2));
            return new X9ECParameters(eCCurve0, new X9ECPoint(eCCurve0, new byte[]{4, 2, 110, -73, -88, 89, -110, 0x3F, -68, (byte)0x82, 24, -106, 49, -8, 16, 0x3F, -28, -84, -100, -94, -105, 0, 18, -43, -44, 0x60, 36, (byte)0x80, 72, 1, (byte)0x84, 28, -92, 67, 0x70, -107, (byte)0x84, -109, -78, 5, -26, 71, -38, 0x30, 77, -76, -50, -80, (byte)0x8C, -69, (byte)0xD1, -70, 57, 73, 71, 0x76, -5, -104, (byte)0x8B, 71, 23, 77, -54, -120, -57, -30, -108, 82, (byte)0x83, (byte)0xA0, 28, (byte)0x89, 0x72, 3, 73, -36, (byte)0x80, 0x7F, 0x4F, -65, 55, 0x4F, 74, -22, -34, 59, -54, -107, 49, 77, -43, (byte)0x8C, -20, -97, 0x30, 0x7A, 84, -1, -58, 30, -4, 0, 109, (byte)0x8A, 44, -99, 73, 0x79, (byte)0xC0, -84, 68, -82, -89, 0x4F, -66, -69, -71, -9, 0x72, -82, -36, -74, 0x20, -80, 26, 0x7B, -89, -81, 27, 50, 4, 0x30, -56, 89, 25, (byte)0x84, -10, 1, -51, 76, 20, 62, -15, -57, -93}), bigInteger1, bigInteger2, null);
        }
    }


    final class org.bouncycastle.asn1.sec.SECNamedCurves.33 extends X9ECParametersHolder {
        org.bouncycastle.asn1.sec.SECNamedCurves.33() {
            super();
        }

        @Override  // org.bouncycastle.asn1.x9.X9ECParametersHolder
        public X9ECParameters createParameters() {
        }
    }


    final class org.bouncycastle.asn1.sec.SECNamedCurves.3 extends X9ECParametersHolder {
        @Override  // org.bouncycastle.asn1.x9.X9ECParametersHolder
        public X9ECParameters createParameters() {
        }
    }


    final class org.bouncycastle.asn1.sec.SECNamedCurves.4 extends X9ECParametersHolder {
        @Override  // org.bouncycastle.asn1.x9.X9ECParametersHolder
        public X9ECParameters createParameters() {
        }
    }


    final class org.bouncycastle.asn1.sec.SECNamedCurves.5 extends X9ECParametersHolder {
        @Override  // org.bouncycastle.asn1.x9.X9ECParametersHolder
        public X9ECParameters createParameters() {
            BigInteger bigInteger0 = SECNamedCurves.access$000("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFAC73");
            BigInteger bigInteger1 = BigInteger.valueOf(7L);
            BigInteger bigInteger2 = SECNamedCurves.access$000("0100000000000000000001B8FA16DFAB9ACA16B6B3");
            BigInteger bigInteger3 = BigInteger.valueOf(1L);
            GLVTypeBParameters gLVTypeBParameters0 = new GLVTypeBParameters(new BigInteger("9ba48cba5ebcb9b6bd33b92830b2a2e0e192f10a", 16), new BigInteger("c39c6c3b3a36d7701b9c71a1f5804ae5d0003f4", 16), new BigInteger[]{new BigInteger("9162fbe73984472a0a9e", 16), new BigInteger("-96341f1138933bc2f505", 16)}, new BigInteger[]{new BigInteger("127971af8721782ecffa3", 16), new BigInteger("9162fbe73984472a0a9e", 16)}, new BigInteger("9162fbe73984472a0a9d0590", 16), new BigInteger("96341f1138933bc2f503fd44", 16), 0xB0);
            ECCurve eCCurve0 = SECNamedCurves.access$200(new Fp(bigInteger0, ECConstants.ZERO, bigInteger1, bigInteger2, bigInteger3), gLVTypeBParameters0);
            return new X9ECParameters(eCCurve0, new X9ECPoint(eCCurve0, Hex.decode("043B4C382CE37AA192A4019E763036F4F5DD4D7EBB938CF935318FDCED6BC28286531733C3F03C4FEE")), bigInteger2, bigInteger3, null);
        }
    }


    final class org.bouncycastle.asn1.sec.SECNamedCurves.6 extends X9ECParametersHolder {
        org.bouncycastle.asn1.sec.SECNamedCurves.6() {
            super();
        }

        @Override  // org.bouncycastle.asn1.x9.X9ECParametersHolder
        public X9ECParameters createParameters() {
        }
    }


    final class org.bouncycastle.asn1.sec.SECNamedCurves.7 extends X9ECParametersHolder {
        @Override  // org.bouncycastle.asn1.x9.X9ECParametersHolder
        public X9ECParameters createParameters() {
            BigInteger bigInteger0 = SECNamedCurves.access$000("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFAC73");
            BigInteger bigInteger1 = SECNamedCurves.access$000("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFAC70");
            BigInteger bigInteger2 = SECNamedCurves.access$000("B4E134D3FB59EB8BAB57274904664D5AF50388BA");
            byte[] arr_b = Hex.decode("B99B99B099B323E02709A4D696E6768756151751");
            BigInteger bigInteger3 = SECNamedCurves.access$000("0100000000000000000000351EE786A818F3A1A16B");
            BigInteger bigInteger4 = BigInteger.valueOf(1L);
            ECCurve eCCurve0 = SECNamedCurves.access$100(new Fp(bigInteger0, bigInteger1, bigInteger2, bigInteger3, bigInteger4));
            return new X9ECParameters(eCCurve0, new X9ECPoint(eCCurve0, Hex.decode("0452DCB034293A117E1F4FF11B30F7199D3144CE6DFEAFFEF2E331F296E071FA0DF9982CFEA7D43F2E")), bigInteger3, bigInteger4, arr_b);
        }
    }


    final class org.bouncycastle.asn1.sec.SECNamedCurves.8 extends X9ECParametersHolder {
        @Override  // org.bouncycastle.asn1.x9.X9ECParametersHolder
        public X9ECParameters createParameters() {
        }
    }


    final class org.bouncycastle.asn1.sec.SECNamedCurves.9 extends X9ECParametersHolder {
        @Override  // org.bouncycastle.asn1.x9.X9ECParametersHolder
        public X9ECParameters createParameters() {
        }
    }

}


package org.bouncycastle.crypto.ec;

import java.math.BigInteger;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.x9.X9ECParameters;
import org.bouncycastle.asn1.x9.X9ECParametersHolder;
import org.bouncycastle.asn1.x9.X9ECPoint;
import org.bouncycastle.math.ec.ECCurve;
import org.bouncycastle.math.ec.custom.sec.SecP128R1Curve;
import org.bouncycastle.math.ec.custom.sec.SecP224K1Curve;
import org.bouncycastle.math.ec.custom.sec.SecT131R2Curve;
import org.bouncycastle.math.ec.custom.sec.SecT163R1Curve;
import org.bouncycastle.math.ec.custom.sec.SecT193R2Curve;
import org.bouncycastle.math.ec.custom.sec.SecT233R1Curve;
import org.bouncycastle.math.ec.custom.sec.SecT571R1Curve;
import org.bouncycastle.math.ec.endo.GLVTypeBParameters;
import org.bouncycastle.util.Strings;
import org.bouncycastle.util.encoders.Hex;

public class CustomNamedCurves {
    static X9ECParametersHolder curve25519;
    static final Hashtable nameToCurve;
    static final Hashtable nameToOID;
    static final Vector names;
    static final Hashtable oidToCurve;
    static final Hashtable oidToName;
    static X9ECParametersHolder secp128r1;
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

    static ECCurve access$000(ECCurve eCCurve0) {
    }

    private static ECCurve configureCurve(ECCurve eCCurve0) {
        return eCCurve0;
    }

    private static ECCurve configureCurveGLV(ECCurve eCCurve0, GLVTypeBParameters gLVTypeBParameters0) {
    }

    static void defineCurve(String s, X9ECParametersHolder x9ECParametersHolder0) {
    }

    static void defineCurveAlias(String s, ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
    }

    static void defineCurveWithOID(String s, ASN1ObjectIdentifier aSN1ObjectIdentifier0, X9ECParametersHolder x9ECParametersHolder0) {
        CustomNamedCurves.names.addElement(s);
        CustomNamedCurves.oidToName.put(aSN1ObjectIdentifier0, s);
        CustomNamedCurves.oidToCurve.put(aSN1ObjectIdentifier0, x9ECParametersHolder0);
        String s1 = Strings.toLowerCase(s);
        CustomNamedCurves.nameToOID.put(s1, aSN1ObjectIdentifier0);
        CustomNamedCurves.nameToCurve.put(s1, x9ECParametersHolder0);
    }

    public static X9ECParameters getByName(String s) {
    }

    public static X9ECParameters getByOID(ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
    }

    public static String getName(ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
    }

    public static Enumeration getNames() {
    }

    public static ASN1ObjectIdentifier getOID(String s) {
    }

    final class org.bouncycastle.crypto.ec.CustomNamedCurves.10 extends X9ECParametersHolder {
        org.bouncycastle.crypto.ec.CustomNamedCurves.10() {
            super();
        }

        @Override  // org.bouncycastle.asn1.x9.X9ECParametersHolder
        public X9ECParameters createParameters() {
        }
    }


    final class org.bouncycastle.crypto.ec.CustomNamedCurves.11 extends X9ECParametersHolder {
        org.bouncycastle.crypto.ec.CustomNamedCurves.11() {
            super();
        }

        @Override  // org.bouncycastle.asn1.x9.X9ECParametersHolder
        public X9ECParameters createParameters() {
        }
    }


    final class org.bouncycastle.crypto.ec.CustomNamedCurves.12 extends X9ECParametersHolder {
        @Override  // org.bouncycastle.asn1.x9.X9ECParametersHolder
        public X9ECParameters createParameters() {
        }
    }


    final class org.bouncycastle.crypto.ec.CustomNamedCurves.13 extends X9ECParametersHolder {
        org.bouncycastle.crypto.ec.CustomNamedCurves.13() {
            super();
        }

        @Override  // org.bouncycastle.asn1.x9.X9ECParametersHolder
        public X9ECParameters createParameters() {
        }
    }


    final class org.bouncycastle.crypto.ec.CustomNamedCurves.14 extends X9ECParametersHolder {
        org.bouncycastle.crypto.ec.CustomNamedCurves.14() {
            super();
        }

        @Override  // org.bouncycastle.asn1.x9.X9ECParametersHolder
        public X9ECParameters createParameters() {
        }
    }


    final class org.bouncycastle.crypto.ec.CustomNamedCurves.15 extends X9ECParametersHolder {
        @Override  // org.bouncycastle.asn1.x9.X9ECParametersHolder
        public X9ECParameters createParameters() {
        }
    }


    final class org.bouncycastle.crypto.ec.CustomNamedCurves.16 extends X9ECParametersHolder {
        @Override  // org.bouncycastle.asn1.x9.X9ECParametersHolder
        public X9ECParameters createParameters() {
        }
    }


    final class org.bouncycastle.crypto.ec.CustomNamedCurves.17 extends X9ECParametersHolder {
        org.bouncycastle.crypto.ec.CustomNamedCurves.17() {
            super();
        }

        @Override  // org.bouncycastle.asn1.x9.X9ECParametersHolder
        public X9ECParameters createParameters() {
            byte[] arr_b = Hex.decode("985BD3ADBAD4D696E676875615175A21B43A97E3");
            ECCurve eCCurve0 = CustomNamedCurves.access$000(new SecT131R2Curve());
            return new X9ECParameters(eCCurve0, new X9ECPoint(eCCurve0, Hex.decode("040356DCD8F2F95031AD652D23951BB366A80648F06D867940A5366D9E265DE9EB240F")), eCCurve0.getOrder(), eCCurve0.getCofactor(), arr_b);
        }
    }


    final class org.bouncycastle.crypto.ec.CustomNamedCurves.18 extends X9ECParametersHolder {
        @Override  // org.bouncycastle.asn1.x9.X9ECParametersHolder
        public X9ECParameters createParameters() {
        }
    }


    final class org.bouncycastle.crypto.ec.CustomNamedCurves.19 extends X9ECParametersHolder {
        @Override  // org.bouncycastle.asn1.x9.X9ECParametersHolder
        public X9ECParameters createParameters() {
            byte[] arr_b = Hex.decode("24B7B137C8A14D696E6768756151756FD0DA2E5C");
            ECCurve eCCurve0 = CustomNamedCurves.access$000(new SecT163R1Curve());
            return new X9ECParameters(eCCurve0, new X9ECPoint(eCCurve0, Hex.decode("040369979697AB43897789566789567F787A7876A65400435EDB42EFAFB2989D51FEFCE3C80988F41FF883")), eCCurve0.getOrder(), eCCurve0.getCofactor(), arr_b);
        }
    }


    final class org.bouncycastle.crypto.ec.CustomNamedCurves.1 extends X9ECParametersHolder {
        @Override  // org.bouncycastle.asn1.x9.X9ECParametersHolder
        public X9ECParameters createParameters() {
        }
    }


    final class org.bouncycastle.crypto.ec.CustomNamedCurves.20 extends X9ECParametersHolder {
        org.bouncycastle.crypto.ec.CustomNamedCurves.20() {
            super();
        }

        @Override  // org.bouncycastle.asn1.x9.X9ECParametersHolder
        public X9ECParameters createParameters() {
        }
    }


    final class org.bouncycastle.crypto.ec.CustomNamedCurves.21 extends X9ECParametersHolder {
        @Override  // org.bouncycastle.asn1.x9.X9ECParametersHolder
        public X9ECParameters createParameters() {
        }
    }


    final class org.bouncycastle.crypto.ec.CustomNamedCurves.22 extends X9ECParametersHolder {
        org.bouncycastle.crypto.ec.CustomNamedCurves.22() {
            super();
        }

        @Override  // org.bouncycastle.asn1.x9.X9ECParametersHolder
        public X9ECParameters createParameters() {
            byte[] arr_b = Hex.decode("10B7B4D696E676875615175137C8A16FD0DA2211");
            ECCurve eCCurve0 = CustomNamedCurves.access$000(new SecT193R2Curve());
            return new X9ECParameters(eCCurve0, new X9ECPoint(eCCurve0, Hex.decode("0400D9B67D192E0367C803F39E1A7E82CA14A651350AAE617E8F01CE94335607C304AC29E7DEFBD9CA01F596F927224CDECF6C")), eCCurve0.getOrder(), eCCurve0.getCofactor(), arr_b);
        }
    }


    final class org.bouncycastle.crypto.ec.CustomNamedCurves.23 extends X9ECParametersHolder {
        @Override  // org.bouncycastle.asn1.x9.X9ECParametersHolder
        public X9ECParameters createParameters() {
        }
    }


    final class org.bouncycastle.crypto.ec.CustomNamedCurves.24 extends X9ECParametersHolder {
        org.bouncycastle.crypto.ec.CustomNamedCurves.24() {
            super();
        }

        @Override  // org.bouncycastle.asn1.x9.X9ECParametersHolder
        public X9ECParameters createParameters() {
            ECCurve eCCurve0 = CustomNamedCurves.access$000(new SecT233R1Curve());
            return new X9ECParameters(eCCurve0, new X9ECPoint(eCCurve0, new byte[]{4, 0, -6, -55, -33, -53, -84, (byte)0x83, 19, -69, 33, 57, -15, -69, 0x75, 0x5F, -17, 101, -68, 57, 0x1F, (byte)0x8B, 54, -8, -8, -21, 0x73, 0x71, -3, 85, (byte)0x8B, 1, 0, 106, 8, -92, 25, 3, 53, 6, 120, -27, (byte)0x85, 40, -66, -65, (byte)0x8A, 11, -17, -8, 103, -89, -54, 54, 0x71, 0x6F, 0x7E, 1, -8, 16, 82}), eCCurve0.getOrder(), eCCurve0.getCofactor(), new byte[]{0x74, -43, -97, -16, 0x7F, 107, 65, 61, 14, (byte)0xA1, 75, 52, 75, 0x20, -94, -37, 4, -101, 80, -61});
        }
    }


    final class org.bouncycastle.crypto.ec.CustomNamedCurves.25 extends X9ECParametersHolder {
        @Override  // org.bouncycastle.asn1.x9.X9ECParametersHolder
        public X9ECParameters createParameters() {
        }
    }


    final class org.bouncycastle.crypto.ec.CustomNamedCurves.26 extends X9ECParametersHolder {
        @Override  // org.bouncycastle.asn1.x9.X9ECParametersHolder
        public X9ECParameters createParameters() {
        }
    }


    final class org.bouncycastle.crypto.ec.CustomNamedCurves.27 extends X9ECParametersHolder {
        @Override  // org.bouncycastle.asn1.x9.X9ECParametersHolder
        public X9ECParameters createParameters() {
        }
    }


    final class org.bouncycastle.crypto.ec.CustomNamedCurves.28 extends X9ECParametersHolder {
        @Override  // org.bouncycastle.asn1.x9.X9ECParametersHolder
        public X9ECParameters createParameters() {
        }
    }


    final class org.bouncycastle.crypto.ec.CustomNamedCurves.29 extends X9ECParametersHolder {
        @Override  // org.bouncycastle.asn1.x9.X9ECParametersHolder
        public X9ECParameters createParameters() {
        }
    }


    final class org.bouncycastle.crypto.ec.CustomNamedCurves.2 extends X9ECParametersHolder {
        @Override  // org.bouncycastle.asn1.x9.X9ECParametersHolder
        public X9ECParameters createParameters() {
            byte[] arr_b = Hex.decode("000E0D4D696E6768756151750CC03A4473D03679");
            ECCurve eCCurve0 = CustomNamedCurves.access$000(new SecP128R1Curve());
            return new X9ECParameters(eCCurve0, new X9ECPoint(eCCurve0, Hex.decode("04161FF7528B899B2D0C28607CA52C5B86CF5AC8395BAFEB13C02DA292DDED7A83")), eCCurve0.getOrder(), eCCurve0.getCofactor(), arr_b);
        }
    }


    final class org.bouncycastle.crypto.ec.CustomNamedCurves.30 extends X9ECParametersHolder {
        @Override  // org.bouncycastle.asn1.x9.X9ECParametersHolder
        public X9ECParameters createParameters() {
        }
    }


    final class org.bouncycastle.crypto.ec.CustomNamedCurves.31 extends X9ECParametersHolder {
        @Override  // org.bouncycastle.asn1.x9.X9ECParametersHolder
        public X9ECParameters createParameters() {
            byte[] arr_b = Hex.decode("2AA058F73A0E33AB486B0F610410C53A7F132310");
            ECCurve eCCurve0 = CustomNamedCurves.access$000(new SecT571R1Curve());
            return new X9ECParameters(eCCurve0, new X9ECPoint(eCCurve0, Hex.decode("040303001D34B856296C16C0D40D3CD7750A93D1D2955FA80AA5F40FC8DB7B2ABDBDE53950F4C0D293CDD711A35B67FB1499AE60038614F1394ABFA3B4C850D927E1E7769C8EEC2D19037BF27342DA639B6DCCFFFEB73D69D78C6C27A6009CBBCA1980F8533921E8A684423E43BAB08A576291AF8F461BB2A8B3531D2F0485C19B16E2F1516E23DD3C1A4827AF1B8AC15B")), eCCurve0.getOrder(), eCCurve0.getCofactor(), arr_b);
        }
    }


    final class org.bouncycastle.crypto.ec.CustomNamedCurves.3 extends X9ECParametersHolder {
        org.bouncycastle.crypto.ec.CustomNamedCurves.3() {
            super();
        }

        @Override  // org.bouncycastle.asn1.x9.X9ECParametersHolder
        public X9ECParameters createParameters() {
        }
    }


    final class org.bouncycastle.crypto.ec.CustomNamedCurves.4 extends X9ECParametersHolder {
        @Override  // org.bouncycastle.asn1.x9.X9ECParametersHolder
        public X9ECParameters createParameters() {
        }
    }


    final class org.bouncycastle.crypto.ec.CustomNamedCurves.5 extends X9ECParametersHolder {
        @Override  // org.bouncycastle.asn1.x9.X9ECParametersHolder
        public X9ECParameters createParameters() {
        }
    }


    final class org.bouncycastle.crypto.ec.CustomNamedCurves.6 extends X9ECParametersHolder {
        @Override  // org.bouncycastle.asn1.x9.X9ECParametersHolder
        public X9ECParameters createParameters() {
        }
    }


    final class org.bouncycastle.crypto.ec.CustomNamedCurves.7 extends X9ECParametersHolder {
        @Override  // org.bouncycastle.asn1.x9.X9ECParametersHolder
        public X9ECParameters createParameters() {
        }
    }


    final class org.bouncycastle.crypto.ec.CustomNamedCurves.8 extends X9ECParametersHolder {
        org.bouncycastle.crypto.ec.CustomNamedCurves.8() {
            super();
        }

        @Override  // org.bouncycastle.asn1.x9.X9ECParametersHolder
        public X9ECParameters createParameters() {
            GLVTypeBParameters gLVTypeBParameters0 = new GLVTypeBParameters(new BigInteger("fe0e87005b4e83761908c5131d552a850b3f58b749c37cf5b84d6768", 16), new BigInteger("60dcd2104c4cbc0be6eeefc2bdd610739ec34e317f9b33046c9e4788", 16), new BigInteger[]{new BigInteger("6b8cf07d4ca75c88957d9d670591", 16), new BigInteger("-b8adf1378a6eb73409fa6c9c637d", 16)}, new BigInteger[]{new BigInteger("1243ae1b4d71613bc9f780a03690e", 16), new BigInteger("6b8cf07d4ca75c88957d9d670591", 16)}, new BigInteger("6b8cf07d4ca75c88957d9d67059037a4", 16), new BigInteger("b8adf1378a6eb73409fa6c9c637ba7f5", 16), 0xF0);
            ECCurve eCCurve0 = CustomNamedCurves.configureCurveGLV(new SecP224K1Curve(), gLVTypeBParameters0);
            return new X9ECParameters(eCCurve0, new X9ECPoint(eCCurve0, Hex.decode("04A1455B334DF099DF30FC28A169A467E9E47075A90F7E650EB6B7A45C7E089FED7FBA344282CAFBD6F7E319F7C0B0BD59E2CA4BDB556D61A5")), eCCurve0.getOrder(), eCCurve0.getCofactor(), null);
        }
    }


    final class org.bouncycastle.crypto.ec.CustomNamedCurves.9 extends X9ECParametersHolder {
        @Override  // org.bouncycastle.asn1.x9.X9ECParametersHolder
        public X9ECParameters createParameters() {
        }
    }

}


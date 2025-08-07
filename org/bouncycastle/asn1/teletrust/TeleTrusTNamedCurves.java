package org.bouncycastle.asn1.teletrust;

import java.math.BigInteger;
import java.util.Enumeration;
import java.util.Hashtable;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.x9.X9ECParameters;
import org.bouncycastle.asn1.x9.X9ECParametersHolder;
import org.bouncycastle.asn1.x9.X9ECPoint;
import org.bouncycastle.math.ec.ECCurve.Fp;
import org.bouncycastle.math.ec.ECCurve;
import org.bouncycastle.util.Strings;
import org.bouncycastle.util.encoders.Hex;

public class TeleTrusTNamedCurves {
    static X9ECParametersHolder brainpoolP160r1;
    static X9ECParametersHolder brainpoolP160t1;
    static X9ECParametersHolder brainpoolP192r1;
    static X9ECParametersHolder brainpoolP192t1;
    static X9ECParametersHolder brainpoolP224r1;
    static X9ECParametersHolder brainpoolP224t1;
    static X9ECParametersHolder brainpoolP256r1;
    static X9ECParametersHolder brainpoolP256t1;
    static X9ECParametersHolder brainpoolP320r1;
    static X9ECParametersHolder brainpoolP320t1;
    static X9ECParametersHolder brainpoolP384r1;
    static X9ECParametersHolder brainpoolP384t1;
    static X9ECParametersHolder brainpoolP512r1;
    static X9ECParametersHolder brainpoolP512t1;
    static final Hashtable curves;
    static final Hashtable names;
    static final Hashtable objIds;

    static {
    }

    private static ECCurve configureCurve(ECCurve eCCurve0) {
    }

    static void defineCurve(String s, ASN1ObjectIdentifier aSN1ObjectIdentifier0, X9ECParametersHolder x9ECParametersHolder0) {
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
        String s1 = Strings.toLowerCase(s);
        return (ASN1ObjectIdentifier)TeleTrusTNamedCurves.objIds.get(s1);
    }

    public static ASN1ObjectIdentifier getOID(short v, boolean z) {
    }

    final class org.bouncycastle.asn1.teletrust.TeleTrusTNamedCurves.10 extends X9ECParametersHolder {
        @Override  // org.bouncycastle.asn1.x9.X9ECParametersHolder
        public X9ECParameters createParameters() {
            BigInteger bigInteger0 = new BigInteger("D35E472036BC4FB7E13C785ED201E065F98FCFA5B68F12A32D482EC7EE8658E98691555B44C59311", 16);
            BigInteger bigInteger1 = new BigInteger("01", 16);
            ECCurve eCCurve0 = TeleTrusTNamedCurves.configureCurve(new Fp(new BigInteger("D35E472036BC4FB7E13C785ED201E065F98FCFA6F6F40DEF4F92B9EC7893EC28FCD412B1F1B32E27", 16), new BigInteger("D35E472036BC4FB7E13C785ED201E065F98FCFA6F6F40DEF4F92B9EC7893EC28FCD412B1F1B32E24", 16), new BigInteger("A7F561E038EB1ED560B3D147DB782013064C19F27ED27C6780AAF77FB8A547CEB5B4FEF422340353", 16), bigInteger0, bigInteger1));
            return new X9ECParameters(eCCurve0, new X9ECPoint(eCCurve0, Hex.decode("04925BE9FB01AFC6FB4D3E7D4990010F813408AB106C4F09CB7EE07868CC136FFF3357F624A21BED5263BA3A7A27483EBF6671DBEF7ABB30EBEE084E58A0B077AD42A5A0989D1EE71B1B9BC0455FB0D2C3")), bigInteger0, bigInteger1);
        }
    }


    final class org.bouncycastle.asn1.teletrust.TeleTrusTNamedCurves.11 extends X9ECParametersHolder {
        @Override  // org.bouncycastle.asn1.x9.X9ECParametersHolder
        public X9ECParameters createParameters() {
        }
    }


    final class org.bouncycastle.asn1.teletrust.TeleTrusTNamedCurves.12 extends X9ECParametersHolder {
        @Override  // org.bouncycastle.asn1.x9.X9ECParametersHolder
        public X9ECParameters createParameters() {
        }
    }


    final class org.bouncycastle.asn1.teletrust.TeleTrusTNamedCurves.13 extends X9ECParametersHolder {
        org.bouncycastle.asn1.teletrust.TeleTrusTNamedCurves.13() {
            super();
        }

        @Override  // org.bouncycastle.asn1.x9.X9ECParametersHolder
        public X9ECParameters createParameters() {
        }
    }


    final class org.bouncycastle.asn1.teletrust.TeleTrusTNamedCurves.14 extends X9ECParametersHolder {
        @Override  // org.bouncycastle.asn1.x9.X9ECParametersHolder
        public X9ECParameters createParameters() {
        }
    }


    final class org.bouncycastle.asn1.teletrust.TeleTrusTNamedCurves.1 extends X9ECParametersHolder {
        @Override  // org.bouncycastle.asn1.x9.X9ECParametersHolder
        public X9ECParameters createParameters() {
        }
    }


    final class org.bouncycastle.asn1.teletrust.TeleTrusTNamedCurves.2 extends X9ECParametersHolder {
        @Override  // org.bouncycastle.asn1.x9.X9ECParametersHolder
        public X9ECParameters createParameters() {
        }
    }


    final class org.bouncycastle.asn1.teletrust.TeleTrusTNamedCurves.3 extends X9ECParametersHolder {
        org.bouncycastle.asn1.teletrust.TeleTrusTNamedCurves.3() {
            super();
        }

        @Override  // org.bouncycastle.asn1.x9.X9ECParametersHolder
        public X9ECParameters createParameters() {
        }
    }


    final class org.bouncycastle.asn1.teletrust.TeleTrusTNamedCurves.4 extends X9ECParametersHolder {
        @Override  // org.bouncycastle.asn1.x9.X9ECParametersHolder
        public X9ECParameters createParameters() {
            BigInteger bigInteger0 = new BigInteger("C302F41D932A36CDA7A3462F9E9E916B5BE8F1029AC4ACC1", 16);
            BigInteger bigInteger1 = new BigInteger("01", 16);
            ECCurve eCCurve0 = TeleTrusTNamedCurves.configureCurve(new Fp(new BigInteger("C302F41D932A36CDA7A3463093D18DB78FCE476DE1A86297", 16), new BigInteger("C302F41D932A36CDA7A3463093D18DB78FCE476DE1A86294", 16), new BigInteger("13D56FFAEC78681E68F9DEB43B35BEC2FB68542E27897B79", 16), bigInteger0, bigInteger1));
            return new X9ECParameters(eCCurve0, new X9ECPoint(eCCurve0, new byte[]{4, 58, -23, -27, (byte)0x8C, (byte)0x82, -10, 60, 0x30, 40, 46, 0x1F, -25, -69, -12, 0x3F, -89, 44, 68, 106, -10, -12, 97, (byte)0x81, 41, 9, 0x7E, 44, 86, 103, -62, 34, 58, (byte)0x90, 42, -75, -54, 68, -99, 0, (byte)0x84, -73, -27, -77, -34, 0x7C, -52, 1, -55}), bigInteger0, bigInteger1);
        }
    }


    final class org.bouncycastle.asn1.teletrust.TeleTrusTNamedCurves.5 extends X9ECParametersHolder {
        @Override  // org.bouncycastle.asn1.x9.X9ECParametersHolder
        public X9ECParameters createParameters() {
        }
    }


    final class org.bouncycastle.asn1.teletrust.TeleTrusTNamedCurves.6 extends X9ECParametersHolder {
        @Override  // org.bouncycastle.asn1.x9.X9ECParametersHolder
        public X9ECParameters createParameters() {
        }
    }


    final class org.bouncycastle.asn1.teletrust.TeleTrusTNamedCurves.7 extends X9ECParametersHolder {
        @Override  // org.bouncycastle.asn1.x9.X9ECParametersHolder
        public X9ECParameters createParameters() {
        }
    }


    final class org.bouncycastle.asn1.teletrust.TeleTrusTNamedCurves.8 extends X9ECParametersHolder {
        @Override  // org.bouncycastle.asn1.x9.X9ECParametersHolder
        public X9ECParameters createParameters() {
            BigInteger bigInteger0 = new BigInteger("A9FB57DBA1EEA9BC3E660A909D838D718C397AA3B561A6F7901E0E82974856A7", 16);
            BigInteger bigInteger1 = new BigInteger("01", 16);
            ECCurve eCCurve0 = TeleTrusTNamedCurves.configureCurve(new Fp(new BigInteger("A9FB57DBA1EEA9BC3E660A909D838D726E3BF623D52620282013481D1F6E5377", 16), new BigInteger("A9FB57DBA1EEA9BC3E660A909D838D726E3BF623D52620282013481D1F6E5374", 16), new BigInteger("662C61C430D84EA4FE66A7733D0B76B7BF93EBC4AF2F49256AE58101FEE92B04", 16), bigInteger0, bigInteger1));
            return new X9ECParameters(eCCurve0, new X9ECPoint(eCCurve0, Hex.decode("04A3E8EB3CC1CFE7B7732213B23A656149AFA142C47AAFBC2B79A191562E1305F42D996C823439C56D7F7B22E14644417E69BCB6DE39D027001DABE8F35B25C9BE")), bigInteger0, bigInteger1);
        }
    }


    final class org.bouncycastle.asn1.teletrust.TeleTrusTNamedCurves.9 extends X9ECParametersHolder {
        @Override  // org.bouncycastle.asn1.x9.X9ECParametersHolder
        public X9ECParameters createParameters() {
        }
    }

}


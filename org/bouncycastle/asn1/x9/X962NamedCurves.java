package org.bouncycastle.asn1.x9;

import java.math.BigInteger;
import java.util.Enumeration;
import java.util.Hashtable;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.math.ec.ECCurve.F2m;
import org.bouncycastle.util.Strings;

public class X962NamedCurves {
    static X9ECParametersHolder c2pnb163v1;
    static X9ECParametersHolder c2pnb163v2;
    static X9ECParametersHolder c2pnb163v3;
    static X9ECParametersHolder c2pnb176w1;
    static X9ECParametersHolder c2pnb208w1;
    static X9ECParametersHolder c2pnb272w1;
    static X9ECParametersHolder c2pnb304w1;
    static X9ECParametersHolder c2pnb368w1;
    static X9ECParametersHolder c2tnb191v1;
    static X9ECParametersHolder c2tnb191v2;
    static X9ECParametersHolder c2tnb191v3;
    static X9ECParametersHolder c2tnb239v1;
    static X9ECParametersHolder c2tnb239v2;
    static X9ECParametersHolder c2tnb239v3;
    static X9ECParametersHolder c2tnb359v1;
    static X9ECParametersHolder c2tnb431r1;
    static final Hashtable curves;
    static final Hashtable names;
    static final Hashtable objIds;
    static X9ECParametersHolder prime192v1;
    static X9ECParametersHolder prime192v2;
    static X9ECParametersHolder prime192v3;
    static X9ECParametersHolder prime239v1;
    static X9ECParametersHolder prime239v2;
    static X9ECParametersHolder prime239v3;
    static X9ECParametersHolder prime256v1;

    static {
    }

    static void defineCurve(String s, ASN1ObjectIdentifier aSN1ObjectIdentifier0, X9ECParametersHolder x9ECParametersHolder0) {
        X962NamedCurves.objIds.put(s, aSN1ObjectIdentifier0);
        X962NamedCurves.names.put(aSN1ObjectIdentifier0, s);
        X962NamedCurves.curves.put(aSN1ObjectIdentifier0, x9ECParametersHolder0);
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
        return (ASN1ObjectIdentifier)X962NamedCurves.objIds.get(s1);
    }

    final class org.bouncycastle.asn1.x9.X962NamedCurves.10 extends X9ECParametersHolder {
        @Override  // org.bouncycastle.asn1.x9.X9ECParametersHolder
        protected X9ECParameters createParameters() {
        }
    }


    final class org.bouncycastle.asn1.x9.X962NamedCurves.11 extends X9ECParametersHolder {
        @Override  // org.bouncycastle.asn1.x9.X9ECParametersHolder
        protected X9ECParameters createParameters() {
        }
    }


    final class org.bouncycastle.asn1.x9.X962NamedCurves.12 extends X9ECParametersHolder {
        org.bouncycastle.asn1.x9.X962NamedCurves.12() {
            super();
        }

        @Override  // org.bouncycastle.asn1.x9.X9ECParametersHolder
        protected X9ECParameters createParameters() {
            BigInteger bigInteger0 = new BigInteger("40000000000000000000000004A20E90C39067C893BBB9A5", 16);
            BigInteger bigInteger1 = BigInteger.valueOf(2L);
            F2m eCCurve$F2m0 = new F2m(0xBF, 9, new BigInteger("2866537B676752636A68F56554E12640276B649EF7526267", 16), new BigInteger("2E45EF571F00786F67B0081B9495A3D95462F5DE0AA185EC", 16), bigInteger0, bigInteger1);
            return new X9ECParameters(eCCurve$F2m0, new X9ECPoint(eCCurve$F2m0, new byte[]{2, 54, -77, -38, -8, -94, 50, 6, -7, -60, -14, -103, -41, -78, 26, -100, 54, (byte)0x91, 55, -14, -56, 74, (byte)0xE1, -86, 13}), bigInteger0, bigInteger1, new byte[]{78, 19, -54, 84, 39, 68, -42, -106, -26, 0x76, (byte)0x87, 86, 21, 23, 85, 0x2F, 39, -102, (byte)0x8C, (byte)0x84});
        }
    }


    final class org.bouncycastle.asn1.x9.X962NamedCurves.13 extends X9ECParametersHolder {
        @Override  // org.bouncycastle.asn1.x9.X9ECParametersHolder
        protected X9ECParameters createParameters() {
        }
    }


    final class org.bouncycastle.asn1.x9.X962NamedCurves.14 extends X9ECParametersHolder {
        @Override  // org.bouncycastle.asn1.x9.X9ECParametersHolder
        protected X9ECParameters createParameters() {
        }
    }


    final class org.bouncycastle.asn1.x9.X962NamedCurves.15 extends X9ECParametersHolder {
        org.bouncycastle.asn1.x9.X962NamedCurves.15() {
            super();
        }

        @Override  // org.bouncycastle.asn1.x9.X9ECParametersHolder
        protected X9ECParameters createParameters() {
        }
    }


    final class org.bouncycastle.asn1.x9.X962NamedCurves.16 extends X9ECParametersHolder {
        @Override  // org.bouncycastle.asn1.x9.X9ECParametersHolder
        protected X9ECParameters createParameters() {
        }
    }


    final class org.bouncycastle.asn1.x9.X962NamedCurves.17 extends X9ECParametersHolder {
        @Override  // org.bouncycastle.asn1.x9.X9ECParametersHolder
        protected X9ECParameters createParameters() {
        }
    }


    final class org.bouncycastle.asn1.x9.X962NamedCurves.18 extends X9ECParametersHolder {
        org.bouncycastle.asn1.x9.X962NamedCurves.18() {
            super();
        }

        @Override  // org.bouncycastle.asn1.x9.X9ECParametersHolder
        protected X9ECParameters createParameters() {
        }
    }


    final class org.bouncycastle.asn1.x9.X962NamedCurves.19 extends X9ECParametersHolder {
        org.bouncycastle.asn1.x9.X962NamedCurves.19() {
            super();
        }

        @Override  // org.bouncycastle.asn1.x9.X9ECParametersHolder
        protected X9ECParameters createParameters() {
        }
    }


    final class org.bouncycastle.asn1.x9.X962NamedCurves.1 extends X9ECParametersHolder {
        @Override  // org.bouncycastle.asn1.x9.X9ECParametersHolder
        protected X9ECParameters createParameters() {
        }
    }


    final class org.bouncycastle.asn1.x9.X962NamedCurves.20 extends X9ECParametersHolder {
        org.bouncycastle.asn1.x9.X962NamedCurves.20() {
            super();
        }

        @Override  // org.bouncycastle.asn1.x9.X9ECParametersHolder
        protected X9ECParameters createParameters() {
        }
    }


    final class org.bouncycastle.asn1.x9.X962NamedCurves.21 extends X9ECParametersHolder {
        @Override  // org.bouncycastle.asn1.x9.X9ECParametersHolder
        protected X9ECParameters createParameters() {
            BigInteger bigInteger0 = new BigInteger("01AF286BCA1AF286BCA1AF286BCA1AF286BCA1AF286BC9FB8F6B85C556892C20A7EB964FE7719E74F490758D3B", 16);
            BigInteger bigInteger1 = BigInteger.valueOf(76L);
            F2m eCCurve$F2m0 = new F2m(359, 68, new BigInteger("5667676A654B20754F356EA92017D946567C46675556F19556A04616B567D223A5E05656FB549016A96656A557", 16), new BigInteger("2472E2D0197C49363F1FE7F5B6DB075D52B6947D135D8CA445805D39BC345626089687742B6329E70680231988", 16), bigInteger0, bigInteger1);
            return new X9ECParameters(eCCurve$F2m0, new X9ECPoint(eCCurve$F2m0, new byte[]{3, 60, 37, (byte)0x8E, -13, 4, 0x77, 103, -25, -19, (byte)0xE0, -15, -3, -86, 0x79, -38, -18, 56, 65, 54, 106, 19, 46, 22, 58, -50, -44, -19, 36, 1, -33, -100, 107, -36, -34, -104, -24, -25, 7, (byte)0xC0, 0x7A, 34, 57, (byte)0xB1, -80, -105}), bigInteger0, bigInteger1, null);
        }
    }


    final class org.bouncycastle.asn1.x9.X962NamedCurves.22 extends X9ECParametersHolder {
        @Override  // org.bouncycastle.asn1.x9.X9ECParametersHolder
        protected X9ECParameters createParameters() {
        }
    }


    final class org.bouncycastle.asn1.x9.X962NamedCurves.23 extends X9ECParametersHolder {
        @Override  // org.bouncycastle.asn1.x9.X9ECParametersHolder
        protected X9ECParameters createParameters() {
        }
    }


    final class org.bouncycastle.asn1.x9.X962NamedCurves.2 extends X9ECParametersHolder {
        org.bouncycastle.asn1.x9.X962NamedCurves.2() {
            super();
        }

        @Override  // org.bouncycastle.asn1.x9.X9ECParametersHolder
        protected X9ECParameters createParameters() {
        }
    }


    final class org.bouncycastle.asn1.x9.X962NamedCurves.3 extends X9ECParametersHolder {
        @Override  // org.bouncycastle.asn1.x9.X9ECParametersHolder
        protected X9ECParameters createParameters() {
        }
    }


    final class org.bouncycastle.asn1.x9.X962NamedCurves.4 extends X9ECParametersHolder {
        @Override  // org.bouncycastle.asn1.x9.X9ECParametersHolder
        protected X9ECParameters createParameters() {
        }
    }


    final class org.bouncycastle.asn1.x9.X962NamedCurves.5 extends X9ECParametersHolder {
        @Override  // org.bouncycastle.asn1.x9.X9ECParametersHolder
        protected X9ECParameters createParameters() {
        }
    }


    final class org.bouncycastle.asn1.x9.X962NamedCurves.6 extends X9ECParametersHolder {
        @Override  // org.bouncycastle.asn1.x9.X9ECParametersHolder
        protected X9ECParameters createParameters() {
        }
    }


    final class org.bouncycastle.asn1.x9.X962NamedCurves.7 extends X9ECParametersHolder {
        @Override  // org.bouncycastle.asn1.x9.X9ECParametersHolder
        protected X9ECParameters createParameters() {
        }
    }


    final class org.bouncycastle.asn1.x9.X962NamedCurves.8 extends X9ECParametersHolder {
        @Override  // org.bouncycastle.asn1.x9.X9ECParametersHolder
        protected X9ECParameters createParameters() {
        }
    }


    final class org.bouncycastle.asn1.x9.X962NamedCurves.9 extends X9ECParametersHolder {
        @Override  // org.bouncycastle.asn1.x9.X9ECParametersHolder
        protected X9ECParameters createParameters() {
        }
    }

}


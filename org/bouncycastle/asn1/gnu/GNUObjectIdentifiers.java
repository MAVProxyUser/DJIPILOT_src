package org.bouncycastle.asn1.gnu;

import org.bouncycastle.asn1.ASN1ObjectIdentifier;

public interface GNUObjectIdentifiers {
    public static final ASN1ObjectIdentifier CRC;
    public static final ASN1ObjectIdentifier CRC32;
    public static final ASN1ObjectIdentifier Ed25519;
    public static final ASN1ObjectIdentifier GNU;
    public static final ASN1ObjectIdentifier GnuPG;
    public static final ASN1ObjectIdentifier GnuRadar;
    public static final ASN1ObjectIdentifier Serpent;
    public static final ASN1ObjectIdentifier Serpent_128_CBC;
    public static final ASN1ObjectIdentifier Serpent_128_CFB;
    public static final ASN1ObjectIdentifier Serpent_128_ECB;
    public static final ASN1ObjectIdentifier Serpent_128_OFB;
    public static final ASN1ObjectIdentifier Serpent_192_CBC;
    public static final ASN1ObjectIdentifier Serpent_192_CFB;
    public static final ASN1ObjectIdentifier Serpent_192_ECB;
    public static final ASN1ObjectIdentifier Serpent_192_OFB;
    public static final ASN1ObjectIdentifier Serpent_256_CBC;
    public static final ASN1ObjectIdentifier Serpent_256_CFB;
    public static final ASN1ObjectIdentifier Serpent_256_ECB;
    public static final ASN1ObjectIdentifier Serpent_256_OFB;
    public static final ASN1ObjectIdentifier Tiger_192;
    public static final ASN1ObjectIdentifier digestAlgorithm;
    public static final ASN1ObjectIdentifier ellipticCurve;
    public static final ASN1ObjectIdentifier encryptionAlgorithm;
    public static final ASN1ObjectIdentifier notation;
    public static final ASN1ObjectIdentifier pkaAddress;

    static {
        GNUObjectIdentifiers.GNU = new ASN1ObjectIdentifier("1.3.6.1.4.1.11591.1");
        GNUObjectIdentifiers.GnuPG = new ASN1ObjectIdentifier("1.3.6.1.4.1.11591.2");
        GNUObjectIdentifiers.notation = new ASN1ObjectIdentifier("1.3.6.1.4.1.11591.2.1");
        GNUObjectIdentifiers.pkaAddress = new ASN1ObjectIdentifier("1.3.6.1.4.1.11591.2.1.1");
        GNUObjectIdentifiers.GnuRadar = new ASN1ObjectIdentifier("1.3.6.1.4.1.11591.3");
        GNUObjectIdentifiers.digestAlgorithm = new ASN1ObjectIdentifier("1.3.6.1.4.1.11591.12");
        GNUObjectIdentifiers.Tiger_192 = new ASN1ObjectIdentifier("1.3.6.1.4.1.11591.12.2");
        GNUObjectIdentifiers.encryptionAlgorithm = new ASN1ObjectIdentifier("1.3.6.1.4.1.11591.13");
        GNUObjectIdentifiers.Serpent = new ASN1ObjectIdentifier("1.3.6.1.4.1.11591.13.2");
        GNUObjectIdentifiers.Serpent_128_ECB = new ASN1ObjectIdentifier("1.3.6.1.4.1.11591.13.2.1");
        GNUObjectIdentifiers.Serpent_128_CBC = new ASN1ObjectIdentifier("1.3.6.1.4.1.11591.13.2.2");
        GNUObjectIdentifiers.Serpent_128_OFB = new ASN1ObjectIdentifier("1.3.6.1.4.1.11591.13.2.3");
        GNUObjectIdentifiers.Serpent_128_CFB = new ASN1ObjectIdentifier("1.3.6.1.4.1.11591.13.2.4");
        GNUObjectIdentifiers.Serpent_192_ECB = new ASN1ObjectIdentifier("1.3.6.1.4.1.11591.13.2.21");
        GNUObjectIdentifiers.Serpent_192_CBC = new ASN1ObjectIdentifier("1.3.6.1.4.1.11591.13.2.22");
        GNUObjectIdentifiers.Serpent_192_OFB = new ASN1ObjectIdentifier("1.3.6.1.4.1.11591.13.2.23");
        GNUObjectIdentifiers.Serpent_192_CFB = new ASN1ObjectIdentifier("1.3.6.1.4.1.11591.13.2.24");
        GNUObjectIdentifiers.Serpent_256_ECB = new ASN1ObjectIdentifier("1.3.6.1.4.1.11591.13.2.41");
        GNUObjectIdentifiers.Serpent_256_CBC = new ASN1ObjectIdentifier("1.3.6.1.4.1.11591.13.2.42");
        GNUObjectIdentifiers.Serpent_256_OFB = new ASN1ObjectIdentifier("1.3.6.1.4.1.11591.13.2.43");
        GNUObjectIdentifiers.Serpent_256_CFB = new ASN1ObjectIdentifier("1.3.6.1.4.1.11591.13.2.44");
        GNUObjectIdentifiers.CRC = new ASN1ObjectIdentifier("1.3.6.1.4.1.11591.14");
        GNUObjectIdentifiers.CRC32 = new ASN1ObjectIdentifier("1.3.6.1.4.1.11591.14.1");
        GNUObjectIdentifiers.ellipticCurve = new ASN1ObjectIdentifier("1.3.6.1.4.1.11591.15");
        GNUObjectIdentifiers.Ed25519 = GNUObjectIdentifiers.ellipticCurve.branch("1");
    }
}


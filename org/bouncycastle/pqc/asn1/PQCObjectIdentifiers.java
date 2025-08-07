package org.bouncycastle.pqc.asn1;

import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.bc.BCObjectIdentifiers;

public interface PQCObjectIdentifiers {
    public static final ASN1ObjectIdentifier gmss;
    public static final ASN1ObjectIdentifier gmssWithSha1;
    public static final ASN1ObjectIdentifier gmssWithSha224;
    public static final ASN1ObjectIdentifier gmssWithSha256;
    public static final ASN1ObjectIdentifier gmssWithSha384;
    public static final ASN1ObjectIdentifier gmssWithSha512;
    public static final ASN1ObjectIdentifier mcEliece;
    public static final ASN1ObjectIdentifier mcElieceCca2;
    public static final ASN1ObjectIdentifier mcElieceFujisaki;
    public static final ASN1ObjectIdentifier mcElieceKobara_Imai;
    public static final ASN1ObjectIdentifier mcEliecePointcheval;
    public static final ASN1ObjectIdentifier newHope;
    public static final ASN1ObjectIdentifier rainbow;
    public static final ASN1ObjectIdentifier rainbowWithSha1;
    public static final ASN1ObjectIdentifier rainbowWithSha224;
    public static final ASN1ObjectIdentifier rainbowWithSha256;
    public static final ASN1ObjectIdentifier rainbowWithSha384;
    public static final ASN1ObjectIdentifier rainbowWithSha512;
    public static final ASN1ObjectIdentifier sphincs256;
    public static final ASN1ObjectIdentifier sphincs256_with_BLAKE512;
    public static final ASN1ObjectIdentifier sphincs256_with_SHA3_512;
    public static final ASN1ObjectIdentifier sphincs256_with_SHA512;

    static {
        PQCObjectIdentifiers.rainbow = new ASN1ObjectIdentifier("1.3.6.1.4.1.8301.3.1.3.5.3.2");
        PQCObjectIdentifiers.rainbowWithSha1 = PQCObjectIdentifiers.rainbow.branch("1");
        PQCObjectIdentifiers.rainbowWithSha224 = PQCObjectIdentifiers.rainbow.branch("2");
        PQCObjectIdentifiers.rainbowWithSha256 = PQCObjectIdentifiers.rainbow.branch("3");
        PQCObjectIdentifiers.rainbowWithSha384 = PQCObjectIdentifiers.rainbow.branch("4");
        PQCObjectIdentifiers.rainbowWithSha512 = PQCObjectIdentifiers.rainbow.branch("5");
        PQCObjectIdentifiers.gmss = new ASN1ObjectIdentifier("1.3.6.1.4.1.8301.3.1.3.3");
        PQCObjectIdentifiers.gmssWithSha1 = PQCObjectIdentifiers.gmss.branch("1");
        PQCObjectIdentifiers.gmssWithSha224 = PQCObjectIdentifiers.gmss.branch("2");
        PQCObjectIdentifiers.gmssWithSha256 = PQCObjectIdentifiers.gmss.branch("3");
        PQCObjectIdentifiers.gmssWithSha384 = PQCObjectIdentifiers.gmss.branch("4");
        PQCObjectIdentifiers.gmssWithSha512 = PQCObjectIdentifiers.gmss.branch("5");
        PQCObjectIdentifiers.mcEliece = new ASN1ObjectIdentifier("1.3.6.1.4.1.8301.3.1.3.4.1");
        PQCObjectIdentifiers.mcElieceCca2 = new ASN1ObjectIdentifier("1.3.6.1.4.1.8301.3.1.3.4.2");
        PQCObjectIdentifiers.mcElieceFujisaki = new ASN1ObjectIdentifier("1.3.6.1.4.1.8301.3.1.3.4.2.1");
        PQCObjectIdentifiers.mcEliecePointcheval = new ASN1ObjectIdentifier("1.3.6.1.4.1.8301.3.1.3.4.2.2");
        PQCObjectIdentifiers.mcElieceKobara_Imai = new ASN1ObjectIdentifier("1.3.6.1.4.1.8301.3.1.3.4.2.3");
        PQCObjectIdentifiers.sphincs256 = BCObjectIdentifiers.sphincs256;
        PQCObjectIdentifiers.sphincs256_with_BLAKE512 = BCObjectIdentifiers.sphincs256_with_BLAKE512;
        PQCObjectIdentifiers.sphincs256_with_SHA512 = BCObjectIdentifiers.sphincs256_with_SHA512;
        PQCObjectIdentifiers.sphincs256_with_SHA3_512 = BCObjectIdentifiers.sphincs256_with_SHA3_512;
        PQCObjectIdentifiers.newHope = BCObjectIdentifiers.newHope;
    }
}


package org.bouncycastle.asn1.bc;

import org.bouncycastle.asn1.ASN1ObjectIdentifier;

public interface BCObjectIdentifiers {
    public static final ASN1ObjectIdentifier bc;
    public static final ASN1ObjectIdentifier bc_exch;
    public static final ASN1ObjectIdentifier bc_pbe;
    public static final ASN1ObjectIdentifier bc_pbe_sha1;
    public static final ASN1ObjectIdentifier bc_pbe_sha1_pkcs12;
    public static final ASN1ObjectIdentifier bc_pbe_sha1_pkcs12_aes128_cbc;
    public static final ASN1ObjectIdentifier bc_pbe_sha1_pkcs12_aes192_cbc;
    public static final ASN1ObjectIdentifier bc_pbe_sha1_pkcs12_aes256_cbc;
    public static final ASN1ObjectIdentifier bc_pbe_sha1_pkcs5;
    public static final ASN1ObjectIdentifier bc_pbe_sha224;
    public static final ASN1ObjectIdentifier bc_pbe_sha256;
    public static final ASN1ObjectIdentifier bc_pbe_sha256_pkcs12;
    public static final ASN1ObjectIdentifier bc_pbe_sha256_pkcs12_aes128_cbc;
    public static final ASN1ObjectIdentifier bc_pbe_sha256_pkcs12_aes192_cbc;
    public static final ASN1ObjectIdentifier bc_pbe_sha256_pkcs12_aes256_cbc;
    public static final ASN1ObjectIdentifier bc_pbe_sha256_pkcs5;
    public static final ASN1ObjectIdentifier bc_pbe_sha384;
    public static final ASN1ObjectIdentifier bc_pbe_sha512;
    public static final ASN1ObjectIdentifier bc_sig;
    public static final ASN1ObjectIdentifier newHope;
    public static final ASN1ObjectIdentifier sphincs256;
    public static final ASN1ObjectIdentifier sphincs256_with_BLAKE512;
    public static final ASN1ObjectIdentifier sphincs256_with_SHA3_512;
    public static final ASN1ObjectIdentifier sphincs256_with_SHA512;

    static {
        BCObjectIdentifiers.bc = new ASN1ObjectIdentifier("1.3.6.1.4.1.22554");
        BCObjectIdentifiers.bc_pbe = BCObjectIdentifiers.bc.branch("1");
        BCObjectIdentifiers.bc_pbe_sha1 = BCObjectIdentifiers.bc_pbe.branch("1");
        BCObjectIdentifiers.bc_pbe_sha256 = BCObjectIdentifiers.bc_pbe.branch("2.1");
        BCObjectIdentifiers.bc_pbe_sha384 = BCObjectIdentifiers.bc_pbe.branch("2.2");
        BCObjectIdentifiers.bc_pbe_sha512 = BCObjectIdentifiers.bc_pbe.branch("2.3");
        BCObjectIdentifiers.bc_pbe_sha224 = BCObjectIdentifiers.bc_pbe.branch("2.4");
        BCObjectIdentifiers.bc_pbe_sha1_pkcs5 = BCObjectIdentifiers.bc_pbe_sha1.branch("1");
        BCObjectIdentifiers.bc_pbe_sha1_pkcs12 = BCObjectIdentifiers.bc_pbe_sha1.branch("2");
        BCObjectIdentifiers.bc_pbe_sha256_pkcs5 = BCObjectIdentifiers.bc_pbe_sha256.branch("1");
        BCObjectIdentifiers.bc_pbe_sha256_pkcs12 = BCObjectIdentifiers.bc_pbe_sha256.branch("2");
        BCObjectIdentifiers.bc_pbe_sha1_pkcs12_aes128_cbc = BCObjectIdentifiers.bc_pbe_sha1_pkcs12.branch("1.2");
        BCObjectIdentifiers.bc_pbe_sha1_pkcs12_aes192_cbc = BCObjectIdentifiers.bc_pbe_sha1_pkcs12.branch("1.22");
        BCObjectIdentifiers.bc_pbe_sha1_pkcs12_aes256_cbc = BCObjectIdentifiers.bc_pbe_sha1_pkcs12.branch("1.42");
        BCObjectIdentifiers.bc_pbe_sha256_pkcs12_aes128_cbc = BCObjectIdentifiers.bc_pbe_sha256_pkcs12.branch("1.2");
        BCObjectIdentifiers.bc_pbe_sha256_pkcs12_aes192_cbc = BCObjectIdentifiers.bc_pbe_sha256_pkcs12.branch("1.22");
        BCObjectIdentifiers.bc_pbe_sha256_pkcs12_aes256_cbc = BCObjectIdentifiers.bc_pbe_sha256_pkcs12.branch("1.42");
        BCObjectIdentifiers.bc_sig = BCObjectIdentifiers.bc.branch("2");
        BCObjectIdentifiers.sphincs256 = BCObjectIdentifiers.bc_sig.branch("1");
        BCObjectIdentifiers.sphincs256_with_BLAKE512 = BCObjectIdentifiers.sphincs256.branch("1");
        BCObjectIdentifiers.sphincs256_with_SHA512 = BCObjectIdentifiers.sphincs256.branch("2");
        BCObjectIdentifiers.sphincs256_with_SHA3_512 = BCObjectIdentifiers.sphincs256.branch("3");
        BCObjectIdentifiers.bc_exch = BCObjectIdentifiers.bc.branch("3");
        BCObjectIdentifiers.newHope = BCObjectIdentifiers.bc_exch.branch("1");
    }
}


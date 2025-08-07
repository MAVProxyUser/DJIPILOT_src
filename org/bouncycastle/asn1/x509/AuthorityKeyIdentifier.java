package org.bouncycastle.asn1.x509;

import java.math.BigInteger;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;

public class AuthorityKeyIdentifier extends ASN1Object {
    GeneralNames certissuer;
    ASN1Integer certserno;
    ASN1OctetString keyidentifier;

    protected AuthorityKeyIdentifier(ASN1Sequence aSN1Sequence0) {
    }

    public AuthorityKeyIdentifier(GeneralNames generalNames0, BigInteger bigInteger0) {
    }

    public AuthorityKeyIdentifier(SubjectPublicKeyInfo subjectPublicKeyInfo0) {
    }

    public AuthorityKeyIdentifier(SubjectPublicKeyInfo subjectPublicKeyInfo0, GeneralNames generalNames0, BigInteger bigInteger0) {
    }

    public AuthorityKeyIdentifier(byte[] arr_b) {
        this(arr_b, null, null);
    }

    public AuthorityKeyIdentifier(byte[] arr_b, GeneralNames generalNames0, BigInteger bigInteger0) {
    }

    public static AuthorityKeyIdentifier fromExtensions(Extensions extensions0) {
    }

    public GeneralNames getAuthorityCertIssuer() {
    }

    public BigInteger getAuthorityCertSerialNumber() {
    }

    public static AuthorityKeyIdentifier getInstance(Object object0) {
    }

    public static AuthorityKeyIdentifier getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
    }

    public byte[] getKeyIdentifier() {
        return this.keyidentifier == null ? null : this.keyidentifier.getOctets();
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }

    @Override
    public String toString() {
        return "AuthorityKeyIdentifier: KeyID(" + this.keyidentifier.getOctets() + ")";
    }
}


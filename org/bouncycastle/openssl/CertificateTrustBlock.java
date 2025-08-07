package org.bouncycastle.openssl;

import java.util.Set;
import org.bouncycastle.asn1.ASN1Sequence;

public class CertificateTrustBlock {
    private String alias;
    private ASN1Sequence prohibitions;
    private ASN1Sequence uses;

    public CertificateTrustBlock(String s, Set set0) {
    }

    public CertificateTrustBlock(String s, Set set0, Set set1) {
    }

    public CertificateTrustBlock(Set set0) {
    }

    CertificateTrustBlock(byte[] arr_b) {
    }

    public String getAlias() {
    }

    public Set getProhibitions() {
    }

    public Set getUses() {
    }

    ASN1Sequence toASN1Sequence() {
    }

    private ASN1Sequence toSequence(Set set0) {
    }

    private Set toSet(ASN1Sequence aSN1Sequence0) {
    }
}


package org.bouncycastle.tsp;

import java.io.IOException;
import java.math.BigInteger;
import org.bouncycastle.asn1.ASN1Boolean;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.x509.ExtensionsGenerator;

public class TimeStampRequestGenerator {
    private ASN1Boolean certReq;
    private ExtensionsGenerator extGenerator;
    private ASN1ObjectIdentifier reqPolicy;

    public void addExtension(String s, boolean z, ASN1Encodable aSN1Encodable0) throws IOException {
    }

    public void addExtension(String s, boolean z, byte[] arr_b) {
        this.extGenerator.addExtension(new ASN1ObjectIdentifier(s), z, arr_b);
    }

    public void addExtension(ASN1ObjectIdentifier aSN1ObjectIdentifier0, boolean z, ASN1Encodable aSN1Encodable0) throws TSPIOException {
    }

    public void addExtension(ASN1ObjectIdentifier aSN1ObjectIdentifier0, boolean z, byte[] arr_b) {
    }

    public TimeStampRequest generate(String s, byte[] arr_b) {
    }

    public TimeStampRequest generate(String s, byte[] arr_b, BigInteger bigInteger0) {
    }

    public TimeStampRequest generate(ASN1ObjectIdentifier aSN1ObjectIdentifier0, byte[] arr_b) {
    }

    public TimeStampRequest generate(ASN1ObjectIdentifier aSN1ObjectIdentifier0, byte[] arr_b, BigInteger bigInteger0) {
        return this.generate(aSN1ObjectIdentifier0.getId(), arr_b, bigInteger0);
    }

    public void setCertReq(boolean z) {
    }

    public void setReqPolicy(String s) {
    }

    public void setReqPolicy(ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
        this.reqPolicy = aSN1ObjectIdentifier0;
    }
}


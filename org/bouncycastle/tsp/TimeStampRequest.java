package org.bouncycastle.tsp;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.tsp.TimeStampReq;
import org.bouncycastle.asn1.x509.Extension;
import org.bouncycastle.asn1.x509.Extensions;

public class TimeStampRequest {
    private static Set EMPTY_SET;
    private Extensions extensions;
    private TimeStampReq req;

    static {
        TimeStampRequest.EMPTY_SET = Collections.unmodifiableSet(new HashSet());
    }

    public TimeStampRequest(InputStream inputStream0) throws IOException {
    }

    public TimeStampRequest(TimeStampReq timeStampReq0) {
    }

    public TimeStampRequest(byte[] arr_b) throws IOException {
        this(new ByteArrayInputStream(arr_b));
    }

    private Set convert(Set set0) {
    }

    public boolean getCertReq() {
    }

    public Set getCriticalExtensionOIDs() {
    }

    public byte[] getEncoded() throws IOException {
        return this.req.getEncoded();
    }

    public Extension getExtension(ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
    }

    public List getExtensionOIDs() {
    }

    Extensions getExtensions() {
    }

    public ASN1ObjectIdentifier getMessageImprintAlgOID() {
    }

    public byte[] getMessageImprintDigest() {
    }

    public Set getNonCriticalExtensionOIDs() {
        return this.extensions == null ? TimeStampRequest.EMPTY_SET : Collections.unmodifiableSet(new HashSet(Arrays.asList(this.extensions.getNonCriticalExtensionOIDs())));
    }

    public BigInteger getNonce() {
        return this.req.getNonce() == null ? null : this.req.getNonce().getValue();
    }

    public ASN1ObjectIdentifier getReqPolicy() {
    }

    public int getVersion() {
    }

    public boolean hasExtensions() {
    }

    private static TimeStampReq loadRequest(InputStream inputStream0) throws IOException {
    }

    public void validate(Set set0, Set set1, Set set2) throws TSPException {
    }
}


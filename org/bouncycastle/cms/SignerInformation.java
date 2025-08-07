package org.bouncycastle.cms;

import java.io.IOException;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Set;
import org.bouncycastle.asn1.cms.AttributeTable;
import org.bouncycastle.asn1.cms.SignerInfo;
import org.bouncycastle.asn1.cms.Time;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.util.Arrays;

public class SignerInformation {
    private final CMSProcessable content;
    private final ASN1ObjectIdentifier contentType;
    protected final AlgorithmIdentifier digestAlgorithm;
    protected final AlgorithmIdentifier encryptionAlgorithm;
    protected final SignerInfo info;
    private final boolean isCounterSignature;
    private byte[] resultDigest;
    private final SignerId sid;
    private final byte[] signature;
    protected final ASN1Set signedAttributeSet;
    private AttributeTable signedAttributeValues;
    protected final ASN1Set unsignedAttributeSet;
    private AttributeTable unsignedAttributeValues;

    SignerInformation(SignerInfo signerInfo0, ASN1ObjectIdentifier aSN1ObjectIdentifier0, CMSProcessable cMSProcessable0, byte[] arr_b) {
    }

    protected SignerInformation(SignerInformation signerInformation0) {
    }

    public static SignerInformation addCounterSigners(SignerInformation signerInformation0, SignerInformationStore signerInformationStore0) {
    }

    private boolean doVerify(SignerInformationVerifier signerInformationVerifier0) throws CMSException {
    }

    private byte[] encodeObj(ASN1Encodable aSN1Encodable0) throws IOException {
    }

    public byte[] getContentDigest() {
        byte[] arr_b = this.resultDigest;
        if(arr_b != null) {
            return Arrays.clone(arr_b);
        }
        throw new IllegalStateException("method can only be called after verify.");
    }

    public ASN1ObjectIdentifier getContentType() {
    }

    public SignerInformationStore getCounterSignatures() {
    }

    public String getDigestAlgOID() {
        return this.digestAlgorithm.getAlgorithm().getId();
    }

    public byte[] getDigestAlgParams() {
    }

    public AlgorithmIdentifier getDigestAlgorithmID() {
        return this.digestAlgorithm;
    }

    public byte[] getEncodedSignedAttributes() throws IOException {
        return this.signedAttributeSet == null ? null : this.signedAttributeSet.getEncoded("DER");
    }

    public String getEncryptionAlgOID() {
        return this.encryptionAlgorithm.getAlgorithm().getId();
    }

    public byte[] getEncryptionAlgParams() {
        try {
            return this.encodeObj(this.encryptionAlgorithm.getParameters());
        }
        catch(Exception exception0) {
            throw new RuntimeException("exception getting encryption parameters " + exception0);
        }
    }

    public SignerId getSID() {
        return this.sid;
    }

    public byte[] getSignature() {
    }

    public AttributeTable getSignedAttributes() {
    }

    private Time getSigningTime() throws CMSException {
    }

    private ASN1Primitive getSingleValuedSignedAttribute(ASN1ObjectIdentifier aSN1ObjectIdentifier0, String s) throws CMSException {
    }

    public AttributeTable getUnsignedAttributes() {
    }

    public int getVersion() {
    }

    public boolean isCounterSignature() {
        return this.isCounterSignature;
    }

    public static SignerInformation replaceUnsignedAttributes(SignerInformation signerInformation0, AttributeTable attributeTable0) {
    }

    public SignerInfo toASN1Structure() {
    }

    public boolean verify(SignerInformationVerifier signerInformationVerifier0) throws CMSException {
    }
}


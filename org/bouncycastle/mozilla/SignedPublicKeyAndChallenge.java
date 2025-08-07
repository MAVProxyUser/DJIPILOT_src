package org.bouncycastle.mozilla;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PublicKey;
import java.security.SignatureException;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.mozilla.PublicKeyAndChallenge;
import org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import org.bouncycastle.operator.ContentVerifierProvider;
import org.bouncycastle.operator.OperatorCreationException;
import org.bouncycastle.util.Encodable;

public class SignedPublicKeyAndChallenge implements Encodable {
    protected final org.bouncycastle.asn1.mozilla.SignedPublicKeyAndChallenge spkacSeq;

    protected SignedPublicKeyAndChallenge(org.bouncycastle.asn1.mozilla.SignedPublicKeyAndChallenge signedPublicKeyAndChallenge0) {
        this.spkacSeq = signedPublicKeyAndChallenge0;
    }

    public SignedPublicKeyAndChallenge(byte[] arr_b) {
    }

    public String getChallenge() {
    }

    @Override  // org.bouncycastle.util.Encodable
    public byte[] getEncoded() throws IOException {
    }

    public PublicKey getPublicKey(String s) throws NoSuchAlgorithmException, NoSuchProviderException, InvalidKeyException {
    }

    public PublicKeyAndChallenge getPublicKeyAndChallenge() {
        return this.spkacSeq.getPublicKeyAndChallenge();
    }

    public SubjectPublicKeyInfo getSubjectPublicKeyInfo() {
    }

    public boolean isSignatureValid(ContentVerifierProvider contentVerifierProvider0) throws OperatorCreationException, IOException {
    }

    public ASN1Primitive toASN1Primitive() {
    }

    public org.bouncycastle.asn1.mozilla.SignedPublicKeyAndChallenge toASN1Structure() {
    }

    public boolean verify() throws NoSuchAlgorithmException, SignatureException, NoSuchProviderException, InvalidKeyException {
    }

    public boolean verify(String s) throws NoSuchAlgorithmException, SignatureException, NoSuchProviderException, InvalidKeyException {
    }
}


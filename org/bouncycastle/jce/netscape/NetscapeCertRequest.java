package org.bouncycastle.jce.netscape;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.SignatureException;
import java.security.spec.InvalidKeySpecException;
import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.DERBitString;
import org.bouncycastle.asn1.DERIA5String;
import org.bouncycastle.asn1.DERSequence;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;

public class NetscapeCertRequest extends ASN1Object {
    String challenge;
    DERBitString content;
    AlgorithmIdentifier keyAlg;
    PublicKey pubkey;
    AlgorithmIdentifier sigAlg;
    byte[] sigBits;

    public NetscapeCertRequest(String s, AlgorithmIdentifier algorithmIdentifier0, PublicKey publicKey0) throws NoSuchAlgorithmException, InvalidKeySpecException, NoSuchProviderException {
    }

    public NetscapeCertRequest(ASN1Sequence aSN1Sequence0) {
    }

    public NetscapeCertRequest(byte[] arr_b) throws IOException {
    }

    public String getChallenge() {
    }

    public AlgorithmIdentifier getKeyAlgorithm() {
    }

    private ASN1Primitive getKeySpec() throws NoSuchAlgorithmException, InvalidKeySpecException, NoSuchProviderException {
    }

    public PublicKey getPublicKey() {
    }

    private static ASN1Sequence getReq(byte[] arr_b) throws IOException {
    }

    public AlgorithmIdentifier getSigningAlgorithm() {
    }

    public void setChallenge(String s) {
    }

    public void setKeyAlgorithm(AlgorithmIdentifier algorithmIdentifier0) {
    }

    public void setPublicKey(PublicKey publicKey0) {
    }

    public void setSigningAlgorithm(AlgorithmIdentifier algorithmIdentifier0) {
    }

    public void sign(PrivateKey privateKey0) throws NoSuchAlgorithmException, InvalidKeyException, SignatureException, NoSuchProviderException, InvalidKeySpecException {
        this.sign(privateKey0, null);
    }

    public void sign(PrivateKey privateKey0, SecureRandom secureRandom0) throws NoSuchAlgorithmException, InvalidKeyException, SignatureException, NoSuchProviderException, InvalidKeySpecException {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
        ASN1EncodableVector aSN1EncodableVector0 = new ASN1EncodableVector();
        ASN1EncodableVector aSN1EncodableVector1 = new ASN1EncodableVector();
        try {
            aSN1EncodableVector1.add(this.getKeySpec());
        }
        catch(Exception unused_ex) {
        }
        aSN1EncodableVector1.add(new DERIA5String(this.challenge));
        aSN1EncodableVector0.add(new DERSequence(aSN1EncodableVector1));
        aSN1EncodableVector0.add(this.sigAlg);
        aSN1EncodableVector0.add(new DERBitString(this.sigBits));
        return new DERSequence(aSN1EncodableVector0);
    }

    public boolean verify(String s) throws NoSuchAlgorithmException, InvalidKeyException, SignatureException, NoSuchProviderException {
    }
}


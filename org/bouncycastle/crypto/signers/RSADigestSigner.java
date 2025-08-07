package org.bouncycastle.crypto.signers;

import java.io.IOException;
import java.util.Hashtable;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.asn1.x509.DigestInfo;
import org.bouncycastle.crypto.AsymmetricBlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.CryptoException;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.Signer;

public class RSADigestSigner implements Signer {
    private final AlgorithmIdentifier algId;
    private final Digest digest;
    private boolean forSigning;
    private static final Hashtable oidMap;
    private final AsymmetricBlockCipher rsaEngine;

    static {
    }

    public RSADigestSigner(Digest digest0) {
    }

    public RSADigestSigner(Digest digest0, ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
    }

    private byte[] derEncode(byte[] arr_b) throws IOException {
        return new DigestInfo(this.algId, arr_b).getEncoded("DER");
    }

    @Override  // org.bouncycastle.crypto.Signer
    public byte[] generateSignature() throws CryptoException, DataLengthException {
        if(this.forSigning) {
            byte[] arr_b = new byte[this.digest.getDigestSize()];
            this.digest.doFinal(arr_b, 0);
            try {
                byte[] arr_b1 = this.derEncode(arr_b);
                return this.rsaEngine.processBlock(arr_b1, 0, arr_b1.length);
            }
            catch(IOException iOException0) {
                throw new CryptoException("unable to encode signature: " + iOException0.getMessage(), iOException0);
            }
        }
        throw new IllegalStateException("RSADigestSigner not initialised for signature generation.");
    }

    public String getAlgorithmName() {
    }

    @Override  // org.bouncycastle.crypto.Signer
    public void init(boolean z, CipherParameters cipherParameters0) {
    }

    @Override  // org.bouncycastle.crypto.Signer
    public void reset() {
    }

    @Override  // org.bouncycastle.crypto.Signer
    public void update(byte b) {
    }

    @Override  // org.bouncycastle.crypto.Signer
    public void update(byte[] arr_b, int v, int v1) {
    }

    @Override  // org.bouncycastle.crypto.Signer
    public boolean verifySignature(byte[] arr_b) {
    }
}


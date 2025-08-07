package org.bouncycastle.crypto.agreement.kdf;

import java.io.IOException;
import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.DEROctetString;
import org.bouncycastle.asn1.DERSequence;
import org.bouncycastle.asn1.DERTaggedObject;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.DerivationFunction;
import org.bouncycastle.crypto.DerivationParameters;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.util.Pack;

public class DHKEKGenerator implements DerivationFunction {
    private ASN1ObjectIdentifier algorithm;
    private final Digest digest;
    private int keySize;
    private byte[] partyAInfo;
    private byte[] z;

    public DHKEKGenerator(Digest digest0) {
    }

    @Override  // org.bouncycastle.crypto.DerivationFunction
    public int generateBytes(byte[] arr_b, int v, int v1) throws DataLengthException, IllegalArgumentException {
        if(arr_b.length - v1 >= v) {
            int v2 = this.digest.getDigestSize();
            if(((long)v1) <= 0x1FFFFFFFFL) {
                byte[] arr_b1 = new byte[this.digest.getDigestSize()];
                int v3 = v1;
                int v4 = v;
                int v6 = 1;
                for(int v5 = 0; v5 < ((int)((((long)v1) + ((long)v2) - 1L) / ((long)v2))); ++v5) {
                    this.digest.update(this.z, 0, this.z.length);
                    ASN1EncodableVector aSN1EncodableVector0 = new ASN1EncodableVector();
                    ASN1EncodableVector aSN1EncodableVector1 = new ASN1EncodableVector();
                    aSN1EncodableVector1.add(this.algorithm);
                    aSN1EncodableVector1.add(new DEROctetString(Pack.intToBigEndian(v6)));
                    aSN1EncodableVector0.add(new DERSequence(aSN1EncodableVector1));
                    byte[] arr_b2 = this.partyAInfo;
                    if(arr_b2 != null) {
                        aSN1EncodableVector0.add(new DERTaggedObject(true, 0, new DEROctetString(arr_b2)));
                    }
                    aSN1EncodableVector0.add(new DERTaggedObject(true, 2, new DEROctetString(Pack.intToBigEndian(this.keySize))));
                    try {
                        byte[] arr_b3 = new DERSequence(aSN1EncodableVector0).getEncoded("DER");
                        this.digest.update(arr_b3, 0, arr_b3.length);
                    }
                    catch(IOException iOException0) {
                        throw new IllegalArgumentException("unable to encode parameter info: " + iOException0.getMessage());
                    }
                    this.digest.doFinal(arr_b1, 0);
                    if(v3 > v2) {
                        System.arraycopy(arr_b1, 0, arr_b, v4, v2);
                        v4 += v2;
                        v3 -= v2;
                    }
                    else {
                        System.arraycopy(arr_b1, 0, arr_b, v4, v3);
                    }
                    ++v6;
                }
                this.digest.reset();
                return (int)(((long)v1));
            }
            throw new IllegalArgumentException("Output length too large");
        }
        throw new DataLengthException("output buffer too small");
    }

    public Digest getDigest() {
        return this.digest;
    }

    @Override  // org.bouncycastle.crypto.DerivationFunction
    public void init(DerivationParameters derivationParameters0) {
    }
}


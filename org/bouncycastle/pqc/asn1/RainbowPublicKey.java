package org.bouncycastle.pqc.asn1;

import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.pqc.crypto.rainbow.util.RainbowUtil;

public class RainbowPublicKey extends ASN1Object {
    private byte[][] coeffQuadratic;
    private byte[] coeffScalar;
    private byte[][] coeffSingular;
    private ASN1Integer docLength;
    private ASN1ObjectIdentifier oid;
    private ASN1Integer version;

    public RainbowPublicKey(int v, short[][] arr2_v, short[][] arr2_v1, short[] arr_v) {
    }

    private RainbowPublicKey(ASN1Sequence aSN1Sequence0) {
        if((aSN1Sequence0.getObjectAt(0) instanceof ASN1Integer)) {
            this.version = ASN1Integer.getInstance(aSN1Sequence0.getObjectAt(0));
        }
        else {
            this.oid = ASN1ObjectIdentifier.getInstance(aSN1Sequence0.getObjectAt(0));
        }
        this.docLength = ASN1Integer.getInstance(aSN1Sequence0.getObjectAt(1));
        ASN1Sequence aSN1Sequence1 = ASN1Sequence.getInstance(aSN1Sequence0.getObjectAt(2));
        this.coeffQuadratic = new byte[aSN1Sequence1.size()][];
        for(int v = 0; v < aSN1Sequence1.size(); ++v) {
            byte[][] arr2_b = this.coeffQuadratic;
            arr2_b[v] = ASN1OctetString.getInstance(aSN1Sequence1.getObjectAt(v)).getOctets();
        }
        ASN1Sequence aSN1Sequence2 = (ASN1Sequence)aSN1Sequence0.getObjectAt(3);
        this.coeffSingular = new byte[aSN1Sequence2.size()][];
        for(int v1 = 0; v1 < aSN1Sequence2.size(); ++v1) {
            byte[][] arr2_b1 = this.coeffSingular;
            arr2_b1[v1] = ASN1OctetString.getInstance(aSN1Sequence2.getObjectAt(v1)).getOctets();
        }
        this.coeffScalar = ASN1OctetString.getInstance(((ASN1Sequence)aSN1Sequence0.getObjectAt(4)).getObjectAt(0)).getOctets();
    }

    public short[][] getCoeffQuadratic() {
    }

    public short[] getCoeffScalar() {
        return RainbowUtil.convertArray(this.coeffScalar);
    }

    public short[][] getCoeffSingular() {
    }

    public int getDocLength() {
    }

    public static RainbowPublicKey getInstance(Object object0) {
    }

    public ASN1Integer getVersion() {
        return this.version;
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}


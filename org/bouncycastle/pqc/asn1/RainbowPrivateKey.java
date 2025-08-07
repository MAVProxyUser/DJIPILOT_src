package org.bouncycastle.pqc.asn1;

import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.pqc.crypto.rainbow.Layer;

public class RainbowPrivateKey extends ASN1Object {
    private byte[] b1;
    private byte[] b2;
    private byte[][] invA1;
    private byte[][] invA2;
    private Layer[] layers;
    private ASN1ObjectIdentifier oid;
    private ASN1Integer version;
    private byte[] vi;

    private RainbowPrivateKey(ASN1Sequence aSN1Sequence0) {
    }

    public RainbowPrivateKey(short[][] arr2_v, short[] arr_v, short[][] arr2_v1, short[] arr_v1, int[] arr_v2, Layer[] arr_layer) {
    }

    public short[] getB1() {
    }

    public short[] getB2() {
    }

    public static RainbowPrivateKey getInstance(Object object0) {
    }

    public short[][] getInvA1() {
    }

    public short[][] getInvA2() {
    }

    public Layer[] getLayers() {
    }

    public ASN1Integer getVersion() {
    }

    public int[] getVi() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}


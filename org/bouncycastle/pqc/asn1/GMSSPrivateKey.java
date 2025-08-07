package org.bouncycastle.pqc.asn1;

import java.util.Vector;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.pqc.crypto.gmss.GMSSLeaf;
import org.bouncycastle.pqc.crypto.gmss.GMSSParameters;
import org.bouncycastle.pqc.crypto.gmss.GMSSRootCalc;
import org.bouncycastle.pqc.crypto.gmss.GMSSRootSig;
import org.bouncycastle.pqc.crypto.gmss.Treehash;

public class GMSSPrivateKey extends ASN1Object {
    private ASN1Primitive primitive;

    private GMSSPrivateKey(ASN1Sequence aSN1Sequence0) {
    }

    public GMSSPrivateKey(int[] arr_v, byte[][] arr2_b, byte[][] arr2_b1, byte[][][] arr3_b, byte[][][] arr3_b1, Treehash[][] arr2_treehash, Treehash[][] arr2_treehash1, Vector[] arr_vector, Vector[] arr_vector1, Vector[][] arr2_vector, Vector[][] arr2_vector1, byte[][][] arr3_b2, GMSSLeaf[] arr_gMSSLeaf, GMSSLeaf[] arr_gMSSLeaf1, GMSSLeaf[] arr_gMSSLeaf2, int[] arr_v1, byte[][] arr2_b2, GMSSRootCalc[] arr_gMSSRootCalc, byte[][] arr2_b3, GMSSRootSig[] arr_gMSSRootSig, GMSSParameters gMSSParameters0, AlgorithmIdentifier algorithmIdentifier0) {
        this.primitive = this.encode(arr_v, arr2_b, arr2_b1, arr3_b, arr3_b1, arr3_b2, arr2_treehash, arr2_treehash1, arr_vector, arr_vector1, arr2_vector, arr2_vector1, arr_gMSSLeaf, arr_gMSSLeaf1, arr_gMSSLeaf2, arr_v1, arr2_b2, arr_gMSSRootCalc, arr2_b3, arr_gMSSRootSig, gMSSParameters0, new AlgorithmIdentifier[]{algorithmIdentifier0});
    }

    private static int checkBigIntegerInIntRange(ASN1Encodable aSN1Encodable0) {
    }

    private ASN1Primitive encode(int[] arr_v, byte[][] arr2_b, byte[][] arr2_b1, byte[][][] arr3_b, byte[][][] arr3_b1, byte[][][] arr3_b2, Treehash[][] arr2_treehash, Treehash[][] arr2_treehash1, Vector[] arr_vector, Vector[] arr_vector1, Vector[][] arr2_vector, Vector[][] arr2_vector1, GMSSLeaf[] arr_gMSSLeaf, GMSSLeaf[] arr_gMSSLeaf1, GMSSLeaf[] arr_gMSSLeaf2, int[] arr_v1, byte[][] arr2_b2, GMSSRootCalc[] arr_gMSSRootCalc, byte[][] arr2_b3, GMSSRootSig[] arr_gMSSRootSig, GMSSParameters gMSSParameters0, AlgorithmIdentifier[] arr_algorithmIdentifier) {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}


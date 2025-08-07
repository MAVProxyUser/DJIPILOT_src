package org.bouncycastle.asn1.x509;

import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.DERSequence;

public class ExtendedKeyUsage extends ASN1Object {
    ASN1Sequence seq;
    Hashtable usageTable;

    public ExtendedKeyUsage(Vector vector0) {
    }

    private ExtendedKeyUsage(ASN1Sequence aSN1Sequence0) {
    }

    public ExtendedKeyUsage(KeyPurposeId keyPurposeId0) {
        this.usageTable = new Hashtable();
        this.seq = new DERSequence(keyPurposeId0);
        this.usageTable.put(keyPurposeId0, keyPurposeId0);
    }

    public ExtendedKeyUsage(KeyPurposeId[] arr_keyPurposeId) {
    }

    public static ExtendedKeyUsage fromExtensions(Extensions extensions0) {
    }

    public static ExtendedKeyUsage getInstance(Object object0) {
        if((object0 instanceof ExtendedKeyUsage)) {
            return (ExtendedKeyUsage)object0;
        }
        return object0 == null ? null : new ExtendedKeyUsage(ASN1Sequence.getInstance(object0));
    }

    public static ExtendedKeyUsage getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
    }

    public KeyPurposeId[] getUsages() {
        KeyPurposeId[] arr_keyPurposeId = new KeyPurposeId[this.seq.size()];
        Enumeration enumeration0 = this.seq.getObjects();
        for(int v = 0; enumeration0.hasMoreElements(); ++v) {
            arr_keyPurposeId[v] = KeyPurposeId.getInstance(enumeration0.nextElement());
        }
        return arr_keyPurposeId;
    }

    public boolean hasKeyPurposeId(KeyPurposeId keyPurposeId0) {
    }

    public int size() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}


package org.bouncycastle.asn1.bc;

import java.io.IOException;
import org.bouncycastle.asn1.ASN1Choice;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;

public class ObjectStoreIntegrityCheck extends ASN1Object implements ASN1Choice {
    public static final int PBKD_MAC_CHECK;
    private final ASN1Object integrityCheck;
    private final int type;

    private ObjectStoreIntegrityCheck(ASN1Encodable aSN1Encodable0) {
        if(!(aSN1Encodable0 instanceof ASN1Sequence) && !(aSN1Encodable0 instanceof PbkdMacIntegrityCheck)) {
            throw new IllegalArgumentException("Unknown check object in integrity check.");
        }
        this.type = 0;
        this.integrityCheck = PbkdMacIntegrityCheck.getInstance(aSN1Encodable0);
    }

    public ObjectStoreIntegrityCheck(PbkdMacIntegrityCheck pbkdMacIntegrityCheck0) {
    }

    public static ObjectStoreIntegrityCheck getInstance(Object object0) {
        if((object0 instanceof ObjectStoreIntegrityCheck)) {
            return (ObjectStoreIntegrityCheck)object0;
        }
        if((object0 instanceof byte[])) {
            try {
                return new ObjectStoreIntegrityCheck(ASN1Primitive.fromByteArray(((byte[])object0)));
            }
            catch(IOException unused_ex) {
                throw new IllegalArgumentException("Unable to parse integrity check details.");
            }
        }
        return object0 == null ? null : new ObjectStoreIntegrityCheck(((ASN1Encodable)object0));
    }

    public ASN1Object getIntegrityCheck() {
        return this.integrityCheck;
    }

    public int getType() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
        return this.integrityCheck.toASN1Primitive();
    }
}


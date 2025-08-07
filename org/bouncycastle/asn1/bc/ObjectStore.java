package org.bouncycastle.asn1.bc;

import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;

public class ObjectStore extends ASN1Object {
    private final ObjectStoreIntegrityCheck integrityCheck;
    private final ASN1Encodable storeData;

    private ObjectStore(ASN1Sequence aSN1Sequence0) {
    }

    public ObjectStore(EncryptedObjectStoreData encryptedObjectStoreData0, ObjectStoreIntegrityCheck objectStoreIntegrityCheck0) {
    }

    public ObjectStore(ObjectStoreData objectStoreData0, ObjectStoreIntegrityCheck objectStoreIntegrityCheck0) {
    }

    public static ObjectStore getInstance(Object object0) {
    }

    public ObjectStoreIntegrityCheck getIntegrityCheck() {
        return this.integrityCheck;
    }

    public ASN1Encodable getStoreData() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}


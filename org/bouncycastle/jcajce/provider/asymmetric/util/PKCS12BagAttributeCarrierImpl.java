package org.bouncycastle.jcajce.provider.asymmetric.util;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1InputStream;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.jce.interfaces.PKCS12BagAttributeCarrier;

public class PKCS12BagAttributeCarrierImpl implements PKCS12BagAttributeCarrier {
    private Hashtable pkcs12Attributes;
    private Vector pkcs12Ordering;

    public PKCS12BagAttributeCarrierImpl() {
    }

    PKCS12BagAttributeCarrierImpl(Hashtable hashtable0, Vector vector0) {
    }

    Hashtable getAttributes() {
    }

    @Override  // org.bouncycastle.jce.interfaces.PKCS12BagAttributeCarrier
    public ASN1Encodable getBagAttribute(ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
    }

    @Override  // org.bouncycastle.jce.interfaces.PKCS12BagAttributeCarrier
    public Enumeration getBagAttributeKeys() {
    }

    Vector getOrdering() {
    }

    public void readObject(ObjectInputStream objectInputStream0) throws IOException, ClassNotFoundException {
        Object object0 = objectInputStream0.readObject();
        if((object0 instanceof Hashtable)) {
            this.pkcs12Attributes = (Hashtable)object0;
            this.pkcs12Ordering = (Vector)objectInputStream0.readObject();
            return;
        }
        ASN1InputStream aSN1InputStream0 = new ASN1InputStream(((byte[])object0));
        while(true) {
            ASN1ObjectIdentifier aSN1ObjectIdentifier0 = (ASN1ObjectIdentifier)aSN1InputStream0.readObject();
            if(aSN1ObjectIdentifier0 == null) {
                return;
            }
            this.setBagAttribute(aSN1ObjectIdentifier0, aSN1InputStream0.readObject());
        }
    }

    @Override  // org.bouncycastle.jce.interfaces.PKCS12BagAttributeCarrier
    public void setBagAttribute(ASN1ObjectIdentifier aSN1ObjectIdentifier0, ASN1Encodable aSN1Encodable0) {
    }

    int size() {
    }

    public void writeObject(ObjectOutputStream objectOutputStream0) throws IOException {
    }
}


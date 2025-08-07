package org.bouncycastle.asn1.smime;

import java.util.Vector;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.cms.Attribute;

public class SMIMECapabilities extends ASN1Object {
    public static final ASN1ObjectIdentifier aes128_CBC;
    public static final ASN1ObjectIdentifier aes192_CBC;
    public static final ASN1ObjectIdentifier aes256_CBC;
    public static final ASN1ObjectIdentifier canNotDecryptAny;
    private ASN1Sequence capabilities;
    public static final ASN1ObjectIdentifier cast5_CBC;
    public static final ASN1ObjectIdentifier dES_CBC;
    public static final ASN1ObjectIdentifier dES_EDE3_CBC;
    public static final ASN1ObjectIdentifier idea_CBC;
    public static final ASN1ObjectIdentifier preferSignedData;
    public static final ASN1ObjectIdentifier rC2_CBC;
    public static final ASN1ObjectIdentifier sMIMECapabilitesVersions;

    static {
    }

    public SMIMECapabilities(ASN1Sequence aSN1Sequence0) {
    }

    public Vector getCapabilities(ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
    }

    public static SMIMECapabilities getInstance(Object object0) {
        if(object0 != null && !(object0 instanceof SMIMECapabilities)) {
            if((object0 instanceof ASN1Sequence)) {
                return new SMIMECapabilities(((ASN1Sequence)object0));
            }
            if((object0 instanceof Attribute)) {
                return new SMIMECapabilities(((ASN1Sequence)((Attribute)object0).getAttrValues().getObjectAt(0)));
            }
            throw new IllegalArgumentException("unknown object in factory: " + object0.getClass().getName());
        }
        return (SMIMECapabilities)object0;
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
        return this.capabilities;
    }
}


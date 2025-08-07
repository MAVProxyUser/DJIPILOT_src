package org.bouncycastle.cms;

import java.util.Date;
import java.util.Hashtable;
import java.util.Map;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.DEROctetString;
import org.bouncycastle.asn1.DERSet;
import org.bouncycastle.asn1.cms.Attribute;
import org.bouncycastle.asn1.cms.AttributeTable;
import org.bouncycastle.asn1.cms.CMSAlgorithmProtection;
import org.bouncycastle.asn1.cms.CMSAttributes;
import org.bouncycastle.asn1.cms.Time;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;

public class DefaultSignedAttributeTableGenerator implements CMSAttributeTableGenerator {
    private final Hashtable table;

    public DefaultSignedAttributeTableGenerator() {
    }

    public DefaultSignedAttributeTableGenerator(AttributeTable attributeTable0) {
    }

    private static Hashtable copyHashTable(Hashtable hashtable0) {
    }

    protected Hashtable createStandardAttributeTable(Map map0) {
        Hashtable hashtable0 = DefaultSignedAttributeTableGenerator.copyHashTable(this.table);
        if(!hashtable0.containsKey(CMSAttributes.contentType)) {
            ASN1ObjectIdentifier aSN1ObjectIdentifier0 = ASN1ObjectIdentifier.getInstance(map0.get("contentType"));
            if(aSN1ObjectIdentifier0 != null) {
                DERSet dERSet0 = new DERSet(aSN1ObjectIdentifier0);
                Attribute attribute0 = new Attribute(CMSAttributes.contentType, dERSet0);
                hashtable0.put(attribute0.getAttrType(), attribute0);
            }
        }
        if(!hashtable0.containsKey(CMSAttributes.signingTime)) {
            DERSet dERSet1 = new DERSet(new Time(new Date()));
            Attribute attribute1 = new Attribute(CMSAttributes.signingTime, dERSet1);
            hashtable0.put(attribute1.getAttrType(), attribute1);
        }
        if(!hashtable0.containsKey(CMSAttributes.messageDigest)) {
            DERSet dERSet2 = new DERSet(new DEROctetString(((byte[])map0.get("digest"))));
            Attribute attribute2 = new Attribute(CMSAttributes.messageDigest, dERSet2);
            hashtable0.put(attribute2.getAttrType(), attribute2);
        }
        if(!hashtable0.contains(CMSAttributes.cmsAlgorithmProtect)) {
            DERSet dERSet3 = new DERSet(new CMSAlgorithmProtection(((AlgorithmIdentifier)map0.get("digestAlgID")), 1, ((AlgorithmIdentifier)map0.get("signatureAlgID"))));
            Attribute attribute3 = new Attribute(CMSAttributes.cmsAlgorithmProtect, dERSet3);
            hashtable0.put(attribute3.getAttrType(), attribute3);
        }
        return hashtable0;
    }

    @Override  // org.bouncycastle.cms.CMSAttributeTableGenerator
    public AttributeTable getAttributes(Map map0) {
    }
}


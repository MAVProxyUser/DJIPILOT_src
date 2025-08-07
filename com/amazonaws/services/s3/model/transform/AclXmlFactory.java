package com.amazonaws.services.s3.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.services.s3.internal.XmlWriter;
import com.amazonaws.services.s3.model.AccessControlList;
import com.amazonaws.services.s3.model.CanonicalGrantee;
import com.amazonaws.services.s3.model.EmailAddressGrantee;
import com.amazonaws.services.s3.model.Grantee;
import com.amazonaws.services.s3.model.GroupGrantee;

public class AclXmlFactory {
    protected XmlWriter convertToXml(CanonicalGrantee canonicalGrantee0, XmlWriter xmlWriter0) {
    }

    protected XmlWriter convertToXml(EmailAddressGrantee emailAddressGrantee0, XmlWriter xmlWriter0) {
        xmlWriter0.start("Grantee", new String[]{"xmlns:xsi", "xsi:type"}, new String[]{"http://www.w3.org/2001/XMLSchema-instance", "AmazonCustomerByEmail"});
        xmlWriter0.start("EmailAddress").value(emailAddressGrantee0.getIdentifier()).end();
        xmlWriter0.end();
        return xmlWriter0;
    }

    protected XmlWriter convertToXml(Grantee grantee0, XmlWriter xmlWriter0) throws AmazonClientException {
        if((grantee0 instanceof CanonicalGrantee)) {
            return this.convertToXml(((CanonicalGrantee)grantee0), xmlWriter0);
        }
        if((grantee0 instanceof EmailAddressGrantee)) {
            return this.convertToXml(((EmailAddressGrantee)grantee0), xmlWriter0);
        }
        if((grantee0 instanceof GroupGrantee)) {
            return this.convertToXml(((GroupGrantee)grantee0), xmlWriter0);
        }
        throw new AmazonClientException("Unknown Grantee type: " + grantee0.getClass().getName());
    }

    protected XmlWriter convertToXml(GroupGrantee groupGrantee0, XmlWriter xmlWriter0) {
    }

    public byte[] convertToXmlByteArray(AccessControlList accessControlList0) throws AmazonClientException {
    }
}


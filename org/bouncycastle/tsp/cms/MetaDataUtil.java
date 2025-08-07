package org.bouncycastle.tsp.cms;

import org.bouncycastle.asn1.ASN1String;
import org.bouncycastle.asn1.cms.Attributes;
import org.bouncycastle.asn1.cms.MetaData;
import org.bouncycastle.cms.CMSException;
import org.bouncycastle.operator.DigestCalculator;

class MetaDataUtil {
    private final MetaData metaData;

    MetaDataUtil(MetaData metaData0) {
    }

    private String convertString(ASN1String aSN1String0) {
    }

    String getFileName() {
        return this.metaData == null ? null : this.convertString(this.metaData.getFileName());
    }

    String getMediaType() {
    }

    Attributes getOtherMetaData() {
        return this.metaData == null ? null : this.metaData.getOtherMetaData();
    }

    void initialiseMessageImprintDigestCalculator(DigestCalculator digestCalculator0) throws CMSException {
    }
}


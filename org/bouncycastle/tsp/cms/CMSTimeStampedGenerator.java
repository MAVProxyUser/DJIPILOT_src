package org.bouncycastle.tsp.cms;

import java.net.URI;
import org.bouncycastle.asn1.DERIA5String;
import org.bouncycastle.asn1.DERUTF8String;
import org.bouncycastle.asn1.cms.Attributes;
import org.bouncycastle.asn1.cms.MetaData;
import org.bouncycastle.cms.CMSException;
import org.bouncycastle.operator.DigestCalculator;

public class CMSTimeStampedGenerator {
    protected URI dataUri;
    protected MetaData metaData;

    public void initialiseMessageImprintDigestCalculator(DigestCalculator digestCalculator0) throws CMSException {
    }

    public void setDataUri(URI uRI0) {
    }

    private void setMetaData(boolean z, DERUTF8String dERUTF8String0, DERIA5String dERIA5String0, Attributes attributes0) {
    }

    public void setMetaData(boolean z, String s, String s1) {
    }

    public void setMetaData(boolean z, String s, String s1, Attributes attributes0) {
    }
}


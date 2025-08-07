package org.bouncycastle.cms;

import java.util.Map;
import org.bouncycastle.asn1.cms.AttributeTable;

public interface CMSAttributeTableGenerator {
    public static final String CONTENT_TYPE;
    public static final String DIGEST;
    public static final String DIGEST_ALGORITHM_IDENTIFIER;
    public static final String MAC_ALGORITHM_IDENTIFIER;
    public static final String SIGNATURE;
    public static final String SIGNATURE_ALGORITHM_IDENTIFIER;

    AttributeTable getAttributes(Map arg1) throws CMSAttributeTableGenerationException;
}


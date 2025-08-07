package org.bouncycastle.cms;

import java.util.ArrayList;
import java.util.List;
import org.bouncycastle.asn1.cms.OriginatorInfo;

public class CMSEnvelopedGenerator {
    public static final String AES128_CBC;
    public static final String AES128_WRAP;
    public static final String AES192_CBC;
    public static final String AES192_WRAP;
    public static final String AES256_CBC;
    public static final String AES256_WRAP;
    public static final String CAMELLIA128_CBC;
    public static final String CAMELLIA128_WRAP;
    public static final String CAMELLIA192_CBC;
    public static final String CAMELLIA192_WRAP;
    public static final String CAMELLIA256_CBC;
    public static final String CAMELLIA256_WRAP;
    public static final String CAST5_CBC;
    public static final String DES_EDE3_CBC;
    public static final String DES_EDE3_WRAP;
    public static final String ECDH_SHA1KDF;
    public static final String ECMQV_SHA1KDF;
    public static final String IDEA_CBC;
    public static final String RC2_CBC;
    public static final String SEED_CBC;
    public static final String SEED_WRAP;
    final List oldRecipientInfoGenerators;
    protected OriginatorInfo originatorInfo;
    final List recipientInfoGenerators;
    protected CMSAttributeTableGenerator unprotectedAttributeGenerator;

    static {
    }

    public CMSEnvelopedGenerator() {
        this.oldRecipientInfoGenerators = new ArrayList();
        this.recipientInfoGenerators = new ArrayList();
        this.unprotectedAttributeGenerator = null;
    }

    public void addRecipientInfoGenerator(RecipientInfoGenerator recipientInfoGenerator0) {
    }

    public void setOriginatorInfo(OriginatorInformation originatorInformation0) {
        this.originatorInfo = originatorInformation0.toASN1Structure();
    }

    public void setUnprotectedAttributeGenerator(CMSAttributeTableGenerator cMSAttributeTableGenerator0) {
    }
}


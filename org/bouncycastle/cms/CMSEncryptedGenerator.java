package org.bouncycastle.cms;

public class CMSEncryptedGenerator {
    protected CMSAttributeTableGenerator unprotectedAttributeGenerator;

    protected CMSEncryptedGenerator() {
        this.unprotectedAttributeGenerator = null;
    }

    public void setUnprotectedAttributeGenerator(CMSAttributeTableGenerator cMSAttributeTableGenerator0) {
    }
}


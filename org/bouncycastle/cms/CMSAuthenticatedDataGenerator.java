package org.bouncycastle.cms;

import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.operator.DigestCalculator;
import org.bouncycastle.operator.DigestCalculatorProvider;
import org.bouncycastle.operator.MacCalculator;
import org.bouncycastle.operator.OperatorCreationException;

public class CMSAuthenticatedDataGenerator extends CMSAuthenticatedGenerator {
    public CMSAuthenticatedData generate(CMSTypedData cMSTypedData0, MacCalculator macCalculator0) throws CMSException {
    }

    public CMSAuthenticatedData generate(CMSTypedData cMSTypedData0, MacCalculator macCalculator0, DigestCalculator digestCalculator0) throws CMSException {

        class org.bouncycastle.cms.CMSAuthenticatedDataGenerator.1 implements DigestCalculatorProvider {
            final DigestCalculator val$digestCalculator;

            org.bouncycastle.cms.CMSAuthenticatedDataGenerator.1(CMSAuthenticatedDataGenerator cMSAuthenticatedDataGenerator0, DigestCalculator digestCalculator0) {
            }

            @Override  // org.bouncycastle.operator.DigestCalculatorProvider
            public DigestCalculator get(AlgorithmIdentifier algorithmIdentifier0) throws OperatorCreationException {
            }
        }

    }
}


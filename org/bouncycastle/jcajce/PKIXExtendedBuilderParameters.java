package org.bouncycastle.jcajce;

import java.security.cert.CertPathParameters;
import java.security.cert.PKIXBuilderParameters;
import java.util.Set;

public class PKIXExtendedBuilderParameters implements CertPathParameters {
    public static class Builder {
        private final PKIXExtendedParameters baseParameters;
        private Set excludedCerts;
        private int maxPathLength;

        public Builder(PKIXBuilderParameters pKIXBuilderParameters0) {
        }

        public Builder(PKIXExtendedParameters pKIXExtendedParameters0) {
        }

        static PKIXExtendedParameters access$100(Builder pKIXExtendedBuilderParameters$Builder0) {
            return pKIXExtendedBuilderParameters$Builder0.baseParameters;
        }

        static Set access$200(Builder pKIXExtendedBuilderParameters$Builder0) {
        }

        static int access$300(Builder pKIXExtendedBuilderParameters$Builder0) {
            return pKIXExtendedBuilderParameters$Builder0.maxPathLength;
        }

        public Builder addExcludedCerts(Set set0) {
        }

        public PKIXExtendedBuilderParameters build() {
            return new PKIXExtendedBuilderParameters(this, null);
        }

        public Builder setMaxPathLength(int v) {
        }
    }

    private final PKIXExtendedParameters baseParameters;
    private final Set excludedCerts;
    private final int maxPathLength;

    private PKIXExtendedBuilderParameters(Builder pKIXExtendedBuilderParameters$Builder0) {
    }

    PKIXExtendedBuilderParameters(Builder pKIXExtendedBuilderParameters$Builder0, org.bouncycastle.jcajce.PKIXExtendedBuilderParameters.1 pKIXExtendedBuilderParameters$10) {
    }

    @Override
    public Object clone() {
    }

    public PKIXExtendedParameters getBaseParameters() {
    }

    public Set getExcludedCerts() {
        return this.excludedCerts;
    }

    public int getMaxPathLength() {
    }

    class org.bouncycastle.jcajce.PKIXExtendedBuilderParameters.1 {
    }

}


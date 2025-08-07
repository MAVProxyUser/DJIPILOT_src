package org.bouncycastle.jcajce;

import java.security.cert.CertPathParameters;
import java.security.cert.CertSelector;
import java.security.cert.PKIXParameters;
import java.security.cert.TrustAnchor;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.bouncycastle.asn1.x509.GeneralName;

public class PKIXExtendedParameters implements CertPathParameters {
    public static class Builder {
        private final PKIXParameters baseParameters;
        private final Date date;
        private List extraCRLStores;
        private List extraCertStores;
        private Map namedCRLStoreMap;
        private Map namedCertificateStoreMap;
        private boolean revocationEnabled;
        private PKIXCertStoreSelector targetConstraints;
        private Set trustAnchors;
        private boolean useDeltas;
        private int validityModel;

        public Builder(PKIXParameters pKIXParameters0) {
            this.extraCertStores = new ArrayList();
            this.namedCertificateStoreMap = new HashMap();
            this.extraCRLStores = new ArrayList();
            this.namedCRLStoreMap = new HashMap();
            this.validityModel = 0;
            this.useDeltas = false;
            this.baseParameters = (PKIXParameters)pKIXParameters0.clone();
            CertSelector certSelector0 = pKIXParameters0.getTargetCertConstraints();
            if(certSelector0 != null) {
                this.targetConstraints = new org.bouncycastle.jcajce.PKIXCertStoreSelector.Builder(certSelector0).build();
            }
            Date date0 = pKIXParameters0.getDate();
            if(date0 == null) {
                date0 = new Date();
            }
            this.date = date0;
            this.revocationEnabled = pKIXParameters0.isRevocationEnabled();
            this.trustAnchors = pKIXParameters0.getTrustAnchors();
        }

        public Builder(PKIXExtendedParameters pKIXExtendedParameters0) {
        }

        static PKIXParameters access$1000(Builder pKIXExtendedParameters$Builder0) {
            return pKIXExtendedParameters$Builder0.baseParameters;
        }

        static Date access$1100(Builder pKIXExtendedParameters$Builder0) {
        }

        static List access$1200(Builder pKIXExtendedParameters$Builder0) {
        }

        static Map access$1300(Builder pKIXExtendedParameters$Builder0) {
        }

        static List access$1400(Builder pKIXExtendedParameters$Builder0) {
        }

        static Map access$1500(Builder pKIXExtendedParameters$Builder0) {
        }

        static PKIXCertStoreSelector access$1600(Builder pKIXExtendedParameters$Builder0) {
        }

        static boolean access$1700(Builder pKIXExtendedParameters$Builder0) {
        }

        static boolean access$1800(Builder pKIXExtendedParameters$Builder0) {
        }

        static int access$1900(Builder pKIXExtendedParameters$Builder0) {
        }

        static Set access$2000(Builder pKIXExtendedParameters$Builder0) {
        }

        public Builder addCRLStore(PKIXCRLStore pKIXCRLStore0) {
            this.extraCRLStores.add(pKIXCRLStore0);
            return this;
        }

        public Builder addCertificateStore(PKIXCertStore pKIXCertStore0) {
        }

        public Builder addNamedCRLStore(GeneralName generalName0, PKIXCRLStore pKIXCRLStore0) {
            this.namedCRLStoreMap.put(generalName0, pKIXCRLStore0);
            return this;
        }

        public Builder addNamedCertificateStore(GeneralName generalName0, PKIXCertStore pKIXCertStore0) {
        }

        public PKIXExtendedParameters build() {
        }

        public void setRevocationEnabled(boolean z) {
        }

        public Builder setTargetConstraints(PKIXCertStoreSelector pKIXCertStoreSelector0) {
        }

        public Builder setTrustAnchor(TrustAnchor trustAnchor0) {
        }

        public Builder setTrustAnchors(Set set0) {
        }

        public Builder setUseDeltasEnabled(boolean z) {
            this.useDeltas = z;
            return this;
        }

        public Builder setValidityModel(int v) {
        }
    }

    public static final int CHAIN_VALIDITY_MODEL;
    public static final int PKIX_VALIDITY_MODEL;
    private final PKIXParameters baseParameters;
    private final Date date;
    private final List extraCRLStores;
    private final List extraCertStores;
    private final Map namedCRLStoreMap;
    private final Map namedCertificateStoreMap;
    private final boolean revocationEnabled;
    private final PKIXCertStoreSelector targetConstraints;
    private final Set trustAnchors;
    private final boolean useDeltas;
    private final int validityModel;

    private PKIXExtendedParameters(Builder pKIXExtendedParameters$Builder0) {
    }

    PKIXExtendedParameters(Builder pKIXExtendedParameters$Builder0, org.bouncycastle.jcajce.PKIXExtendedParameters.1 pKIXExtendedParameters$10) {
    }

    static PKIXParameters access$000(PKIXExtendedParameters pKIXExtendedParameters0) {
        return pKIXExtendedParameters0.baseParameters;
    }

    static Date access$100(PKIXExtendedParameters pKIXExtendedParameters0) {
    }

    static PKIXCertStoreSelector access$200(PKIXExtendedParameters pKIXExtendedParameters0) {
    }

    static List access$300(PKIXExtendedParameters pKIXExtendedParameters0) {
    }

    static Map access$400(PKIXExtendedParameters pKIXExtendedParameters0) {
    }

    static List access$500(PKIXExtendedParameters pKIXExtendedParameters0) {
    }

    static Map access$600(PKIXExtendedParameters pKIXExtendedParameters0) {
    }

    static boolean access$700(PKIXExtendedParameters pKIXExtendedParameters0) {
    }

    static int access$800(PKIXExtendedParameters pKIXExtendedParameters0) {
    }

    @Override
    public Object clone() {
    }

    public List getCRLStores() {
    }

    public List getCertPathCheckers() {
    }

    public List getCertStores() {
        return this.baseParameters.getCertStores();
    }

    public List getCertificateStores() {
    }

    public Date getDate() {
    }

    public Set getInitialPolicies() {
    }

    public Map getNamedCRLStoreMap() {
    }

    public Map getNamedCertificateStoreMap() {
    }

    public String getSigProvider() {
        return this.baseParameters.getSigProvider();
    }

    public PKIXCertStoreSelector getTargetConstraints() {
    }

    public Set getTrustAnchors() {
    }

    public int getValidityModel() {
        return this.validityModel;
    }

    public boolean isAnyPolicyInhibited() {
    }

    public boolean isExplicitPolicyRequired() {
    }

    public boolean isPolicyMappingInhibited() {
        return this.baseParameters.isPolicyMappingInhibited();
    }

    public boolean isRevocationEnabled() {
    }

    public boolean isUseDeltasEnabled() {
        return this.useDeltas;
    }

    class org.bouncycastle.jcajce.PKIXExtendedParameters.1 {
    }

}


package org.bouncycastle.jce;

import java.security.cert.CertStoreParameters;
import java.security.cert.LDAPCertStoreParameters;
import org.bouncycastle.x509.X509StoreParameters;

public class X509LDAPCertStoreParameters implements CertStoreParameters, X509StoreParameters {
    public static class Builder {
        private String aACertificateAttribute;
        private String aACertificateSubjectAttributeName;
        private String attributeAuthorityRevocationListAttribute;
        private String attributeAuthorityRevocationListIssuerAttributeName;
        private String attributeCertificateAttributeAttribute;
        private String attributeCertificateAttributeSubjectAttributeName;
        private String attributeCertificateRevocationListAttribute;
        private String attributeCertificateRevocationListIssuerAttributeName;
        private String attributeDescriptorCertificateAttribute;
        private String attributeDescriptorCertificateSubjectAttributeName;
        private String authorityRevocationListAttribute;
        private String authorityRevocationListIssuerAttributeName;
        private String baseDN;
        private String cACertificateAttribute;
        private String cACertificateSubjectAttributeName;
        private String certificateRevocationListAttribute;
        private String certificateRevocationListIssuerAttributeName;
        private String crossCertificateAttribute;
        private String crossCertificateSubjectAttributeName;
        private String deltaRevocationListAttribute;
        private String deltaRevocationListIssuerAttributeName;
        private String ldapAACertificateAttributeName;
        private String ldapAttributeAuthorityRevocationListAttributeName;
        private String ldapAttributeCertificateAttributeAttributeName;
        private String ldapAttributeCertificateRevocationListAttributeName;
        private String ldapAttributeDescriptorCertificateAttributeName;
        private String ldapAuthorityRevocationListAttributeName;
        private String ldapCACertificateAttributeName;
        private String ldapCertificateRevocationListAttributeName;
        private String ldapCrossCertificateAttributeName;
        private String ldapDeltaRevocationListAttributeName;
        private String ldapURL;
        private String ldapUserCertificateAttributeName;
        private String searchForSerialNumberIn;
        private String userCertificateAttribute;
        private String userCertificateSubjectAttributeName;

        public Builder() {
        }

        public Builder(String s, String s1) {
        }

        static String access$100(Builder x509LDAPCertStoreParameters$Builder0) {
        }

        static String access$1000(Builder x509LDAPCertStoreParameters$Builder0) {
        }

        static String access$1100(Builder x509LDAPCertStoreParameters$Builder0) {
            return x509LDAPCertStoreParameters$Builder0.attributeDescriptorCertificateAttribute;
        }

        static String access$1200(Builder x509LDAPCertStoreParameters$Builder0) {
            return x509LDAPCertStoreParameters$Builder0.attributeCertificateRevocationListAttribute;
        }

        static String access$1300(Builder x509LDAPCertStoreParameters$Builder0) {
        }

        static String access$1400(Builder x509LDAPCertStoreParameters$Builder0) {
        }

        static String access$1500(Builder x509LDAPCertStoreParameters$Builder0) {
        }

        static String access$1600(Builder x509LDAPCertStoreParameters$Builder0) {
        }

        static String access$1700(Builder x509LDAPCertStoreParameters$Builder0) {
        }

        static String access$1800(Builder x509LDAPCertStoreParameters$Builder0) {
            return x509LDAPCertStoreParameters$Builder0.ldapDeltaRevocationListAttributeName;
        }

        static String access$1900(Builder x509LDAPCertStoreParameters$Builder0) {
        }

        static String access$200(Builder x509LDAPCertStoreParameters$Builder0) {
        }

        static String access$2000(Builder x509LDAPCertStoreParameters$Builder0) {
        }

        static String access$2100(Builder x509LDAPCertStoreParameters$Builder0) {
            return x509LDAPCertStoreParameters$Builder0.ldapAACertificateAttributeName;
        }

        static String access$2200(Builder x509LDAPCertStoreParameters$Builder0) {
        }

        static String access$2300(Builder x509LDAPCertStoreParameters$Builder0) {
        }

        static String access$2400(Builder x509LDAPCertStoreParameters$Builder0) {
        }

        static String access$2500(Builder x509LDAPCertStoreParameters$Builder0) {
        }

        static String access$2600(Builder x509LDAPCertStoreParameters$Builder0) {
            return x509LDAPCertStoreParameters$Builder0.cACertificateSubjectAttributeName;
        }

        static String access$2700(Builder x509LDAPCertStoreParameters$Builder0) {
        }

        static String access$2800(Builder x509LDAPCertStoreParameters$Builder0) {
            return x509LDAPCertStoreParameters$Builder0.certificateRevocationListIssuerAttributeName;
        }

        static String access$2900(Builder x509LDAPCertStoreParameters$Builder0) {
            return x509LDAPCertStoreParameters$Builder0.deltaRevocationListIssuerAttributeName;
        }

        static String access$300(Builder x509LDAPCertStoreParameters$Builder0) {
        }

        static String access$3000(Builder x509LDAPCertStoreParameters$Builder0) {
            return x509LDAPCertStoreParameters$Builder0.authorityRevocationListIssuerAttributeName;
        }

        static String access$3100(Builder x509LDAPCertStoreParameters$Builder0) {
        }

        static String access$3200(Builder x509LDAPCertStoreParameters$Builder0) {
            return x509LDAPCertStoreParameters$Builder0.aACertificateSubjectAttributeName;
        }

        static String access$3300(Builder x509LDAPCertStoreParameters$Builder0) {
        }

        static String access$3400(Builder x509LDAPCertStoreParameters$Builder0) {
        }

        static String access$3500(Builder x509LDAPCertStoreParameters$Builder0) {
        }

        static String access$3600(Builder x509LDAPCertStoreParameters$Builder0) {
        }

        static String access$400(Builder x509LDAPCertStoreParameters$Builder0) {
        }

        static String access$500(Builder x509LDAPCertStoreParameters$Builder0) {
        }

        static String access$600(Builder x509LDAPCertStoreParameters$Builder0) {
        }

        static String access$700(Builder x509LDAPCertStoreParameters$Builder0) {
        }

        static String access$800(Builder x509LDAPCertStoreParameters$Builder0) {
        }

        static String access$900(Builder x509LDAPCertStoreParameters$Builder0) {
        }

        public X509LDAPCertStoreParameters build() {
        }

        public Builder setAACertificateAttribute(String s) {
        }

        public Builder setAACertificateSubjectAttributeName(String s) {
        }

        public Builder setAttributeAuthorityRevocationListAttribute(String s) {
        }

        public Builder setAttributeAuthorityRevocationListIssuerAttributeName(String s) {
        }

        public Builder setAttributeCertificateAttributeAttribute(String s) {
        }

        public Builder setAttributeCertificateAttributeSubjectAttributeName(String s) {
            this.attributeCertificateAttributeSubjectAttributeName = s;
            return this;
        }

        public Builder setAttributeCertificateRevocationListAttribute(String s) {
            this.attributeCertificateRevocationListAttribute = s;
            return this;
        }

        public Builder setAttributeCertificateRevocationListIssuerAttributeName(String s) {
        }

        public Builder setAttributeDescriptorCertificateAttribute(String s) {
            this.attributeDescriptorCertificateAttribute = s;
            return this;
        }

        public Builder setAttributeDescriptorCertificateSubjectAttributeName(String s) {
        }

        public Builder setAuthorityRevocationListAttribute(String s) {
            this.authorityRevocationListAttribute = s;
            return this;
        }

        public Builder setAuthorityRevocationListIssuerAttributeName(String s) {
        }

        public Builder setCACertificateAttribute(String s) {
            this.cACertificateAttribute = s;
            return this;
        }

        public Builder setCACertificateSubjectAttributeName(String s) {
        }

        public Builder setCertificateRevocationListAttribute(String s) {
        }

        public Builder setCertificateRevocationListIssuerAttributeName(String s) {
        }

        public Builder setCrossCertificateAttribute(String s) {
        }

        public Builder setCrossCertificateSubjectAttributeName(String s) {
        }

        public Builder setDeltaRevocationListAttribute(String s) {
        }

        public Builder setDeltaRevocationListIssuerAttributeName(String s) {
        }

        public Builder setLdapAACertificateAttributeName(String s) {
            this.ldapAACertificateAttributeName = s;
            return this;
        }

        public Builder setLdapAttributeAuthorityRevocationListAttributeName(String s) {
        }

        public Builder setLdapAttributeCertificateAttributeAttributeName(String s) {
        }

        public Builder setLdapAttributeCertificateRevocationListAttributeName(String s) {
        }

        public Builder setLdapAttributeDescriptorCertificateAttributeName(String s) {
        }

        public Builder setLdapAuthorityRevocationListAttributeName(String s) {
            this.ldapAuthorityRevocationListAttributeName = s;
            return this;
        }

        public Builder setLdapCACertificateAttributeName(String s) {
        }

        public Builder setLdapCertificateRevocationListAttributeName(String s) {
        }

        public Builder setLdapCrossCertificateAttributeName(String s) {
        }

        public Builder setLdapDeltaRevocationListAttributeName(String s) {
        }

        public Builder setLdapUserCertificateAttributeName(String s) {
        }

        public Builder setSearchForSerialNumberIn(String s) {
        }

        public Builder setUserCertificateAttribute(String s) {
        }

        public Builder setUserCertificateSubjectAttributeName(String s) {
        }
    }

    private String aACertificateAttribute;
    private String aACertificateSubjectAttributeName;
    private String attributeAuthorityRevocationListAttribute;
    private String attributeAuthorityRevocationListIssuerAttributeName;
    private String attributeCertificateAttributeAttribute;
    private String attributeCertificateAttributeSubjectAttributeName;
    private String attributeCertificateRevocationListAttribute;
    private String attributeCertificateRevocationListIssuerAttributeName;
    private String attributeDescriptorCertificateAttribute;
    private String attributeDescriptorCertificateSubjectAttributeName;
    private String authorityRevocationListAttribute;
    private String authorityRevocationListIssuerAttributeName;
    private String baseDN;
    private String cACertificateAttribute;
    private String cACertificateSubjectAttributeName;
    private String certificateRevocationListAttribute;
    private String certificateRevocationListIssuerAttributeName;
    private String crossCertificateAttribute;
    private String crossCertificateSubjectAttributeName;
    private String deltaRevocationListAttribute;
    private String deltaRevocationListIssuerAttributeName;
    private String ldapAACertificateAttributeName;
    private String ldapAttributeAuthorityRevocationListAttributeName;
    private String ldapAttributeCertificateAttributeAttributeName;
    private String ldapAttributeCertificateRevocationListAttributeName;
    private String ldapAttributeDescriptorCertificateAttributeName;
    private String ldapAuthorityRevocationListAttributeName;
    private String ldapCACertificateAttributeName;
    private String ldapCertificateRevocationListAttributeName;
    private String ldapCrossCertificateAttributeName;
    private String ldapDeltaRevocationListAttributeName;
    private String ldapURL;
    private String ldapUserCertificateAttributeName;
    private String searchForSerialNumberIn;
    private String userCertificateAttribute;
    private String userCertificateSubjectAttributeName;

    private X509LDAPCertStoreParameters(Builder x509LDAPCertStoreParameters$Builder0) {
    }

    X509LDAPCertStoreParameters(Builder x509LDAPCertStoreParameters$Builder0, org.bouncycastle.jce.X509LDAPCertStoreParameters.1 x509LDAPCertStoreParameters$10) {
    }

    private int addHashCode(int v, Object object0) {
    }

    private boolean checkField(Object object0, Object object1) {
    }

    @Override
    public Object clone() {
    }

    public boolean equal(Object object0) {
        if(object0 == this) {
            return true;
        }
        return !(object0 instanceof X509LDAPCertStoreParameters) ? false : (this.checkField(this.ldapURL, ((X509LDAPCertStoreParameters)object0).ldapURL)) && (this.checkField(this.baseDN, ((X509LDAPCertStoreParameters)object0).baseDN)) && (this.checkField(this.userCertificateAttribute, ((X509LDAPCertStoreParameters)object0).userCertificateAttribute)) && (this.checkField(this.cACertificateAttribute, ((X509LDAPCertStoreParameters)object0).cACertificateAttribute)) && (this.checkField(this.crossCertificateAttribute, ((X509LDAPCertStoreParameters)object0).crossCertificateAttribute)) && (this.checkField(this.certificateRevocationListAttribute, ((X509LDAPCertStoreParameters)object0).certificateRevocationListAttribute)) && (this.checkField(this.deltaRevocationListAttribute, ((X509LDAPCertStoreParameters)object0).deltaRevocationListAttribute)) && (this.checkField(this.authorityRevocationListAttribute, ((X509LDAPCertStoreParameters)object0).authorityRevocationListAttribute)) && (this.checkField(this.attributeCertificateAttributeAttribute, ((X509LDAPCertStoreParameters)object0).attributeCertificateAttributeAttribute)) && (this.checkField(this.aACertificateAttribute, ((X509LDAPCertStoreParameters)object0).aACertificateAttribute)) && (this.checkField(this.attributeDescriptorCertificateAttribute, ((X509LDAPCertStoreParameters)object0).attributeDescriptorCertificateAttribute)) && (this.checkField(this.attributeCertificateRevocationListAttribute, ((X509LDAPCertStoreParameters)object0).attributeCertificateRevocationListAttribute)) && (this.checkField(this.attributeAuthorityRevocationListAttribute, ((X509LDAPCertStoreParameters)object0).attributeAuthorityRevocationListAttribute)) && (this.checkField(this.ldapUserCertificateAttributeName, ((X509LDAPCertStoreParameters)object0).ldapUserCertificateAttributeName)) && (this.checkField(this.ldapCACertificateAttributeName, ((X509LDAPCertStoreParameters)object0).ldapCACertificateAttributeName)) && (this.checkField(this.ldapCrossCertificateAttributeName, ((X509LDAPCertStoreParameters)object0).ldapCrossCertificateAttributeName)) && (this.checkField(this.ldapCertificateRevocationListAttributeName, ((X509LDAPCertStoreParameters)object0).ldapCertificateRevocationListAttributeName)) && (this.checkField(this.ldapDeltaRevocationListAttributeName, ((X509LDAPCertStoreParameters)object0).ldapDeltaRevocationListAttributeName)) && (this.checkField(this.ldapAuthorityRevocationListAttributeName, ((X509LDAPCertStoreParameters)object0).ldapAuthorityRevocationListAttributeName)) && (this.checkField(this.ldapAttributeCertificateAttributeAttributeName, ((X509LDAPCertStoreParameters)object0).ldapAttributeCertificateAttributeAttributeName)) && (this.checkField(this.ldapAACertificateAttributeName, ((X509LDAPCertStoreParameters)object0).ldapAACertificateAttributeName)) && (this.checkField(this.ldapAttributeDescriptorCertificateAttributeName, ((X509LDAPCertStoreParameters)object0).ldapAttributeDescriptorCertificateAttributeName)) && (this.checkField(this.ldapAttributeCertificateRevocationListAttributeName, ((X509LDAPCertStoreParameters)object0).ldapAttributeCertificateRevocationListAttributeName)) && (this.checkField(this.ldapAttributeAuthorityRevocationListAttributeName, ((X509LDAPCertStoreParameters)object0).ldapAttributeAuthorityRevocationListAttributeName)) && (this.checkField(this.userCertificateSubjectAttributeName, ((X509LDAPCertStoreParameters)object0).userCertificateSubjectAttributeName)) && (this.checkField(this.cACertificateSubjectAttributeName, ((X509LDAPCertStoreParameters)object0).cACertificateSubjectAttributeName)) && (this.checkField(this.crossCertificateSubjectAttributeName, ((X509LDAPCertStoreParameters)object0).crossCertificateSubjectAttributeName)) && (this.checkField(this.certificateRevocationListIssuerAttributeName, ((X509LDAPCertStoreParameters)object0).certificateRevocationListIssuerAttributeName)) && (this.checkField(this.deltaRevocationListIssuerAttributeName, ((X509LDAPCertStoreParameters)object0).deltaRevocationListIssuerAttributeName)) && (this.checkField(this.authorityRevocationListIssuerAttributeName, ((X509LDAPCertStoreParameters)object0).authorityRevocationListIssuerAttributeName)) && (this.checkField(this.attributeCertificateAttributeSubjectAttributeName, ((X509LDAPCertStoreParameters)object0).attributeCertificateAttributeSubjectAttributeName)) && (this.checkField(this.aACertificateSubjectAttributeName, ((X509LDAPCertStoreParameters)object0).aACertificateSubjectAttributeName)) && (this.checkField(this.attributeDescriptorCertificateSubjectAttributeName, ((X509LDAPCertStoreParameters)object0).attributeDescriptorCertificateSubjectAttributeName)) && (this.checkField(this.attributeCertificateRevocationListIssuerAttributeName, ((X509LDAPCertStoreParameters)object0).attributeCertificateRevocationListIssuerAttributeName)) && (this.checkField(this.attributeAuthorityRevocationListIssuerAttributeName, ((X509LDAPCertStoreParameters)object0).attributeAuthorityRevocationListIssuerAttributeName)) && (this.checkField(this.searchForSerialNumberIn, ((X509LDAPCertStoreParameters)object0).searchForSerialNumberIn));
    }

    public String getAACertificateAttribute() {
    }

    public String getAACertificateSubjectAttributeName() {
    }

    public String getAttributeAuthorityRevocationListAttribute() {
    }

    public String getAttributeAuthorityRevocationListIssuerAttributeName() {
    }

    public String getAttributeCertificateAttributeAttribute() {
    }

    public String getAttributeCertificateAttributeSubjectAttributeName() {
    }

    public String getAttributeCertificateRevocationListAttribute() {
    }

    public String getAttributeCertificateRevocationListIssuerAttributeName() {
    }

    public String getAttributeDescriptorCertificateAttribute() {
    }

    public String getAttributeDescriptorCertificateSubjectAttributeName() {
        return this.attributeDescriptorCertificateSubjectAttributeName;
    }

    public String getAuthorityRevocationListAttribute() {
    }

    public String getAuthorityRevocationListIssuerAttributeName() {
        return this.authorityRevocationListIssuerAttributeName;
    }

    public String getBaseDN() {
    }

    public String getCACertificateAttribute() {
    }

    public String getCACertificateSubjectAttributeName() {
    }

    public String getCertificateRevocationListAttribute() {
    }

    public String getCertificateRevocationListIssuerAttributeName() {
    }

    public String getCrossCertificateAttribute() {
    }

    public String getCrossCertificateSubjectAttributeName() {
    }

    public String getDeltaRevocationListAttribute() {
    }

    public String getDeltaRevocationListIssuerAttributeName() {
        return this.deltaRevocationListIssuerAttributeName;
    }

    public static X509LDAPCertStoreParameters getInstance(LDAPCertStoreParameters lDAPCertStoreParameters0) {
        return new Builder("ldap://" + lDAPCertStoreParameters0.getServerName() + ":" + lDAPCertStoreParameters0.getPort(), "").build();
    }

    public String getLdapAACertificateAttributeName() {
    }

    public String getLdapAttributeAuthorityRevocationListAttributeName() {
    }

    public String getLdapAttributeCertificateAttributeAttributeName() {
    }

    public String getLdapAttributeCertificateRevocationListAttributeName() {
    }

    public String getLdapAttributeDescriptorCertificateAttributeName() {
    }

    public String getLdapAuthorityRevocationListAttributeName() {
        return this.ldapAuthorityRevocationListAttributeName;
    }

    public String getLdapCACertificateAttributeName() {
    }

    public String getLdapCertificateRevocationListAttributeName() {
    }

    public String getLdapCrossCertificateAttributeName() {
    }

    public String getLdapDeltaRevocationListAttributeName() {
    }

    public String getLdapURL() {
        return this.ldapURL;
    }

    public String getLdapUserCertificateAttributeName() {
        return this.ldapUserCertificateAttributeName;
    }

    public String getSearchForSerialNumberIn() {
    }

    public String getUserCertificateAttribute() {
        return this.userCertificateAttribute;
    }

    public String getUserCertificateSubjectAttributeName() {
    }

    @Override
    public int hashCode() {
    }

    class org.bouncycastle.jce.X509LDAPCertStoreParameters.1 {
    }

}


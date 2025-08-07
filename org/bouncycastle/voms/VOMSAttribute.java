package org.bouncycastle.voms;

import java.util.List;
import org.bouncycastle.cert.X509AttributeCertificateHolder;

public class VOMSAttribute {
    public class FQAN {
        String capability;
        String fqan;
        String group;
        String role;

        public FQAN(String s) {
            this.fqan = s;
        }

        public FQAN(String s, String s1, String s2) {
            this.group = s;
            this.role = s1;
            this.capability = s2;
        }

        public String getCapability() {
            if(this.group == null && this.fqan != null) {
                this.split();
            }
            return this.capability;
        }

        public String getFQAN() {
        }

        public String getGroup() {
        }

        public String getRole() {
        }

        protected void split() {
        }

        @Override
        public String toString() {
        }
    }

    public static final String VOMS_ATTR_OID;
    private X509AttributeCertificateHolder myAC;
    private List myFQANs;
    private String myHostPort;
    private List myStringList;
    private String myVo;

    public VOMSAttribute(X509AttributeCertificateHolder x509AttributeCertificateHolder0) {
    }

    public X509AttributeCertificateHolder getAC() {
    }

    public List getFullyQualifiedAttributes() {
    }

    public String getHostPort() {
    }

    public List getListOfFQAN() {
        return this.myFQANs;
    }

    public String getVO() {
    }

    @Override
    public String toString() {
    }
}


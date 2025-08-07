package org.bouncycastle.x509;

import java.io.IOException;
import java.net.InetAddress;
import java.security.PublicKey;
import java.security.cert.CertPath;
import java.security.cert.PKIXParameters;
import java.security.cert.PolicyNode;
import java.security.cert.TrustAnchor;
import java.security.cert.X509CRL;
import java.security.cert.X509CertSelector;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.Vector;
import javax.security.auth.x500.X500Principal;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.DEROctetString;
import org.bouncycastle.asn1.x509.AuthorityInformationAccess;
import org.bouncycastle.asn1.x509.AuthorityKeyIdentifier;
import org.bouncycastle.asn1.x509.CRLDistPoint;
import org.bouncycastle.asn1.x509.X509Extensions;
import org.bouncycastle.i18n.ErrorBundle;

public class PKIXCertPathReviewer extends CertPathValidatorUtilities {
    private static final String AUTH_INFO_ACCESS;
    private static final String CRL_DIST_POINTS;
    private static final String QC_STATEMENT;
    private static final String RESOURCE_NAME;
    protected CertPath certPath;
    protected List certs;
    protected List[] errors;
    private boolean initialized;
    protected int n;
    protected List[] notifications;
    protected PKIXParameters pkixParams;
    protected PolicyNode policyTree;
    protected PublicKey subjectPublicKey;
    protected TrustAnchor trustAnchor;
    protected Date validDate;

    static {
    }

    public PKIXCertPathReviewer() {
    }

    public PKIXCertPathReviewer(CertPath certPath0, PKIXParameters pKIXParameters0) throws CertPathReviewerException {
    }

    private String IPtoString(byte[] arr_b) {
        try {
            return InetAddress.getByAddress(arr_b).getHostAddress();
        }
        catch(Exception unused_ex) {
            StringBuffer stringBuffer0 = new StringBuffer();
            for(int v = 0; v != arr_b.length; ++v) {
                stringBuffer0.append(Integer.toHexString(arr_b[v] & 0xFF));
                stringBuffer0.append(' ');
            }
            return stringBuffer0.toString();
        }
    }

    protected void addError(ErrorBundle errorBundle0) {
    }

    protected void addError(ErrorBundle errorBundle0, int v) {
    }

    protected void addNotification(ErrorBundle errorBundle0) {
    }

    protected void addNotification(ErrorBundle errorBundle0, int v) {
    }

    protected void checkCRLs(PKIXParameters pKIXParameters0, X509Certificate x509Certificate0, Date date0, X509Certificate x509Certificate1, PublicKey publicKey0, Vector vector0, int v) throws CertPathReviewerException {
    }

    private void checkCriticalExtensions() {
    }

    private void checkNameConstraints() {
    }

    private void checkPathLength() {
    }

    private void checkPolicy() {
    }

    protected void checkRevocation(PKIXParameters pKIXParameters0, X509Certificate x509Certificate0, Date date0, X509Certificate x509Certificate1, PublicKey publicKey0, Vector vector0, Vector vector1, int v) throws CertPathReviewerException {
    }

    private void checkSignatures() {
    }

    protected void doChecks() {
    }

    private X509CRL getCRL(String s) throws CertPathReviewerException {
    }

    protected Vector getCRLDistUrls(CRLDistPoint cRLDistPoint0) {
    }

    public CertPath getCertPath() {
        return this.certPath;
    }

    public int getCertPathSize() {
    }

    public List getErrors(int v) {
    }

    public List[] getErrors() {
    }

    public List getNotifications(int v) {
    }

    public List[] getNotifications() {
    }

    protected Vector getOCSPUrls(AuthorityInformationAccess authorityInformationAccess0) {
    }

    public PolicyNode getPolicyTree() {
    }

    public PublicKey getSubjectPublicKey() {
        this.doChecks();
        return this.subjectPublicKey;
    }

    public TrustAnchor getTrustAnchor() {
    }

    protected Collection getTrustAnchors(X509Certificate x509Certificate0, Set set0) throws CertPathReviewerException {
        Collection collection0 = new ArrayList();
        Iterator iterator0 = set0.iterator();
        X509CertSelector x509CertSelector0 = new X509CertSelector();
        try {
            x509CertSelector0.setSubject(PKIXCertPathReviewer.getEncodedIssuerPrincipal(x509Certificate0).getEncoded());
            byte[] arr_b = x509Certificate0.getExtensionValue(X509Extensions.AuthorityKeyIdentifier.getId());
            if(arr_b != null) {
                AuthorityKeyIdentifier authorityKeyIdentifier0 = AuthorityKeyIdentifier.getInstance(ASN1Primitive.fromByteArray(((ASN1OctetString)ASN1Primitive.fromByteArray(arr_b)).getOctets()));
                x509CertSelector0.setSerialNumber(authorityKeyIdentifier0.getAuthorityCertSerialNumber());
                byte[] arr_b1 = authorityKeyIdentifier0.getKeyIdentifier();
                if(arr_b1 != null) {
                    x509CertSelector0.setSubjectKeyIdentifier(new DEROctetString(arr_b1).getEncoded());
                }
            }
        }
        catch(IOException unused_ex) {
            throw new CertPathReviewerException(new ErrorBundle("org.bouncycastle.x509.CertPathReviewerMessages", "CertPathReviewer.trustAnchorIssuerError"));
        }
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            TrustAnchor trustAnchor0 = (TrustAnchor)object0;
            if(trustAnchor0.getTrustedCert() != null) {
                if(!x509CertSelector0.match(trustAnchor0.getTrustedCert())) {
                    continue;
                }
            }
            else if(trustAnchor0.getCAName() == null || trustAnchor0.getCAPublicKey() == null || !PKIXCertPathReviewer.getEncodedIssuerPrincipal(x509Certificate0).equals(new X500Principal(trustAnchor0.getCAName()))) {
                continue;
            }
            collection0.add(trustAnchor0);
        }
        return collection0;
    }

    public void init(CertPath certPath0, PKIXParameters pKIXParameters0) throws CertPathReviewerException {
    }

    public boolean isValidCertPath() {
        this.doChecks();
        int v = 0;
        while(true) {
        label_2:
            List[] arr_list = this.errors;
            if(v >= arr_list.length) {
                return true;
            }
            if(arr_list[v].isEmpty()) {
                ++v;
                goto label_2;
            }
            return false;
        }
        return true;
    }

    private boolean processQcStatements(X509Certificate x509Certificate0, int v) {
    }
}


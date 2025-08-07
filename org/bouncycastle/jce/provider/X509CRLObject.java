package org.bouncycastle.jce.provider;

import java.math.BigInteger;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Principal;
import java.security.Provider;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.cert.CRLException;
import java.security.cert.Certificate;
import java.security.cert.X509CRL;
import java.security.cert.X509CRLEntry;
import java.util.Date;
import java.util.Set;
import javax.security.auth.x500.X500Principal;
import org.bouncycastle.asn1.x509.CertificateList;

public class X509CRLObject extends X509CRL {
    private CertificateList c;
    private int hashCodeValue;
    private boolean isHashCodeSet;
    private boolean isIndirect;
    private String sigAlgName;
    private byte[] sigAlgParams;

    public X509CRLObject(CertificateList certificateList0) throws CRLException {
    }

    private void doVerify(PublicKey publicKey0, Signature signature0) throws CRLException, NoSuchAlgorithmException, InvalidKeyException, SignatureException {
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override
    public Set getCriticalExtensionOIDs() {
    }

    @Override
    public byte[] getEncoded() throws CRLException {
    }

    private Set getExtensionOIDs(boolean z) {
    }

    @Override
    public byte[] getExtensionValue(String s) {
    }

    @Override
    public Principal getIssuerDN() {
    }

    @Override
    public X500Principal getIssuerX500Principal() {
    }

    @Override
    public Date getNextUpdate() {
    }

    @Override
    public Set getNonCriticalExtensionOIDs() {
    }

    @Override
    public X509CRLEntry getRevokedCertificate(BigInteger bigInteger0) {
    }

    @Override
    public Set getRevokedCertificates() {
    }

    @Override
    public String getSigAlgName() {
    }

    @Override
    public String getSigAlgOID() {
    }

    @Override
    public byte[] getSigAlgParams() {
    }

    @Override
    public byte[] getSignature() {
    }

    @Override
    public byte[] getTBSCertList() throws CRLException {
    }

    @Override
    public Date getThisUpdate() {
    }

    @Override
    public int getVersion() {
    }

    @Override
    public boolean hasUnsupportedCriticalExtension() {
    }

    @Override
    public int hashCode() {
    }

    public static boolean isIndirectCRL(X509CRL x509CRL0) throws CRLException {
    }

    @Override
    public boolean isRevoked(Certificate certificate0) {
    }

    private Set loadCRLEntries() {
    }

    @Override
    public String toString() {
    }

    @Override
    public void verify(PublicKey publicKey0) throws CRLException, NoSuchAlgorithmException, InvalidKeyException, NoSuchProviderException, SignatureException {
    }

    @Override
    public void verify(PublicKey publicKey0, String s) throws CRLException, NoSuchAlgorithmException, InvalidKeyException, NoSuchProviderException, SignatureException {
    }

    @Override
    public void verify(PublicKey publicKey0, Provider provider0) throws CRLException, NoSuchAlgorithmException, InvalidKeyException, SignatureException {
    }
}


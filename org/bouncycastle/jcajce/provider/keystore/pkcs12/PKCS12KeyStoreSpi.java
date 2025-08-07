package org.bouncycastle.jcajce.provider.keystore.pkcs12;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyStore.LoadStoreParameter;
import java.security.KeyStoreException;
import java.security.KeyStoreSpi;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Principal;
import java.security.PrivateKey;
import java.security.Provider;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.UnrecoverableKeyException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.security.spec.InvalidKeySpecException;
import java.util.Date;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Map;
import java.util.Set;
import java.util.Vector;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import org.bouncycastle.asn1.ASN1InputStream;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.pkcs.PKCS12PBEParams;
import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.asn1.x509.AuthorityKeyIdentifier;
import org.bouncycastle.asn1.x509.Extension;
import org.bouncycastle.asn1.x509.SubjectKeyIdentifier;
import org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import org.bouncycastle.asn1.x509.X509ObjectIdentifiers;
import org.bouncycastle.jcajce.util.JcaJceHelper;
import org.bouncycastle.jce.interfaces.BCKeyStore;
import org.bouncycastle.jce.provider.BouncyCastleProvider;

public class PKCS12KeyStoreSpi extends KeyStoreSpi implements PKCSObjectIdentifiers, X509ObjectIdentifiers, BCKeyStore {
    public static class BCPKCS12KeyStore3DES extends PKCS12KeyStoreSpi {
        public BCPKCS12KeyStore3DES() {
            super(new BouncyCastleProvider(), BCPKCS12KeyStore3DES.pbeWithSHAAnd3_KeyTripleDES_CBC, BCPKCS12KeyStore3DES.pbeWithSHAAnd3_KeyTripleDES_CBC);
        }
    }

    public static class BCPKCS12KeyStore extends PKCS12KeyStoreSpi {
        public BCPKCS12KeyStore() {
            super(new BouncyCastleProvider(), BCPKCS12KeyStore.pbeWithSHAAnd3_KeyTripleDES_CBC, BCPKCS12KeyStore.pbeWithSHAAnd40BitRC2_CBC);
        }
    }

    class CertId {
        byte[] id;

        CertId(PKCS12KeyStoreSpi pKCS12KeyStoreSpi0, PublicKey publicKey0) {
        }

        CertId(PKCS12KeyStoreSpi pKCS12KeyStoreSpi0, byte[] arr_b) {
        }

        @Override
        public boolean equals(Object object0) {
        }

        @Override
        public int hashCode() {
        }
    }

    public static class DefPKCS12KeyStore3DES extends PKCS12KeyStoreSpi {
    }

    public static class DefPKCS12KeyStore extends PKCS12KeyStoreSpi {
    }

    static class DefaultSecretKeyProvider {
        private final Map KEY_SIZES;

        public int getKeySize(AlgorithmIdentifier algorithmIdentifier0) {
        }
    }

    static class IgnoresCaseHashtable {
        private Hashtable keys;
        private Hashtable orig;

        private IgnoresCaseHashtable() {
        }

        IgnoresCaseHashtable(org.bouncycastle.jcajce.provider.keystore.pkcs12.PKCS12KeyStoreSpi.1 pKCS12KeyStoreSpi$10) {
        }

        public Enumeration elements() {
        }

        public Object get(String s) {
        }

        public Enumeration keys() {
        }

        public void put(String s, Object object0) {
        }

        public Object remove(String s) {
        }
    }

    static final int CERTIFICATE;
    static final int KEY;
    static final int KEY_PRIVATE;
    static final int KEY_PUBLIC;
    static final int KEY_SECRET;
    private static final int MIN_ITERATIONS;
    static final int NULL;
    private static final int SALT_SIZE;
    static final int SEALED;
    static final int SECRET;
    private ASN1ObjectIdentifier certAlgorithm;
    private CertificateFactory certFact;
    private IgnoresCaseHashtable certs;
    private Hashtable chainCerts;
    private final JcaJceHelper helper;
    private ASN1ObjectIdentifier keyAlgorithm;
    private Hashtable keyCerts;
    private static final DefaultSecretKeyProvider keySizeProvider;
    private IgnoresCaseHashtable keys;
    private Hashtable localIds;
    protected SecureRandom random;

    static {
    }

    public PKCS12KeyStoreSpi(Provider provider0, ASN1ObjectIdentifier aSN1ObjectIdentifier0, ASN1ObjectIdentifier aSN1ObjectIdentifier1) {
    }

    static SubjectKeyIdentifier access$100(PKCS12KeyStoreSpi pKCS12KeyStoreSpi0, PublicKey publicKey0) {
        return pKCS12KeyStoreSpi0.createSubjectKeyId(publicKey0);
    }

    private byte[] calculatePbeMac(ASN1ObjectIdentifier aSN1ObjectIdentifier0, byte[] arr_b, int v, char[] arr_c, boolean z, byte[] arr_b1) throws Exception {
    }

    private Cipher createCipher(int v, char[] arr_c, AlgorithmIdentifier algorithmIdentifier0) throws NoSuchAlgorithmException, InvalidKeySpecException, NoSuchPaddingException, InvalidKeyException, InvalidAlgorithmParameterException, NoSuchProviderException {
    }

    private SubjectKeyIdentifier createSubjectKeyId(PublicKey publicKey0) {
        try {
            return new SubjectKeyIdentifier(PKCS12KeyStoreSpi.getDigest(SubjectPublicKeyInfo.getInstance(publicKey0.getEncoded())));
        }
        catch(Exception unused_ex) {
            throw new RuntimeException("error creating key");
        }
    }

    protected byte[] cryptData(boolean z, AlgorithmIdentifier algorithmIdentifier0, char[] arr_c, boolean z1, byte[] arr_b) throws IOException {
    }

    private void doStore(OutputStream outputStream0, char[] arr_c, boolean z) throws IOException {
    }

    @Override
    public Enumeration engineAliases() {
        Hashtable hashtable0 = new Hashtable();
        Enumeration enumeration0 = this.certs.keys();
        while(enumeration0.hasMoreElements()) {
            hashtable0.put(enumeration0.nextElement(), "cert");
        }
        Enumeration enumeration1 = this.keys.keys();
        while(enumeration1.hasMoreElements()) {
            String s = (String)enumeration1.nextElement();
            if(hashtable0.get(s) != null) {
                continue;
            }
            hashtable0.put(s, "key");
        }
        return hashtable0.keys();
    }

    @Override
    public boolean engineContainsAlias(String s) {
    }

    @Override
    public void engineDeleteEntry(String s) throws KeyStoreException {
    }

    @Override
    public Certificate engineGetCertificate(String s) {
    }

    @Override
    public String engineGetCertificateAlias(Certificate certificate0) {
    }

    @Override
    public Certificate[] engineGetCertificateChain(String s) {
        Certificate certificate1;
        if(s != null) {
            if(!this.engineIsKeyEntry(s)) {
                return null;
            }
            Certificate certificate0 = this.engineGetCertificate(s);
            if(certificate0 != null) {
                Vector vector0 = new Vector();
                while(certificate0 != null) {
                    X509Certificate x509Certificate0 = (X509Certificate)certificate0;
                    byte[] arr_b = x509Certificate0.getExtensionValue(Extension.authorityKeyIdentifier.getId());
                    if(arr_b != null) {
                        try {
                            AuthorityKeyIdentifier authorityKeyIdentifier0 = AuthorityKeyIdentifier.getInstance(new ASN1InputStream(((ASN1OctetString)new ASN1InputStream(arr_b).readObject()).getOctets()).readObject());
                            if(authorityKeyIdentifier0.getKeyIdentifier() == null) {
                                goto label_17;
                            }
                            else {
                                certificate1 = (Certificate)this.chainCerts.get(new CertId(this, authorityKeyIdentifier0.getKeyIdentifier()));
                            }
                            goto label_20;
                        }
                        catch(IOException iOException0) {
                            throw new RuntimeException(iOException0.toString());
                        }
                    }
                label_17:
                    certificate1 = null;
                label_20:
                    if(certificate1 == null) {
                        Principal principal0 = x509Certificate0.getIssuerDN();
                        if(!principal0.equals(x509Certificate0.getSubjectDN())) {
                            Enumeration enumeration0 = this.chainCerts.keys();
                            while(enumeration0.hasMoreElements()) {
                                X509Certificate x509Certificate1 = (X509Certificate)this.chainCerts.get(enumeration0.nextElement());
                                if(!x509Certificate1.getSubjectDN().equals(principal0)) {
                                    continue;
                                }
                                try {
                                    x509Certificate0.verify(x509Certificate1.getPublicKey());
                                }
                                catch(Exception unused_ex) {
                                    continue;
                                }
                                certificate1 = x509Certificate1;
                                break;
                            }
                        }
                    }
                    if(!vector0.contains(certificate0)) {
                        vector0.addElement(certificate0);
                        if(certificate1 == certificate0) {
                            goto label_38;
                        }
                        certificate0 = certificate1;
                        continue;
                    }
                label_38:
                    certificate0 = null;
                }
                Certificate[] arr_certificate = new Certificate[vector0.size()];
                for(int v = 0; v != arr_certificate.length; ++v) {
                    arr_certificate[v] = (Certificate)vector0.elementAt(v);
                }
                return arr_certificate;
            }
            return null;
        }
        throw new IllegalArgumentException("null alias passed to getCertificateChain.");
    }

    @Override
    public Date engineGetCreationDate(String s) {
    }

    @Override
    public Key engineGetKey(String s, char[] arr_c) throws NoSuchAlgorithmException, UnrecoverableKeyException {
    }

    @Override
    public boolean engineIsCertificateEntry(String s) {
    }

    @Override
    public boolean engineIsKeyEntry(String s) {
        return this.keys.get(s) != null;
    }

    @Override
    public void engineLoad(InputStream inputStream0, char[] arr_c) throws IOException {
    }

    @Override
    public void engineSetCertificateEntry(String s, Certificate certificate0) throws KeyStoreException {
        if(this.keys.get(s) == null) {
            this.certs.put(s, certificate0);
            this.chainCerts.put(new CertId(this, certificate0.getPublicKey()), certificate0);
            return;
        }
        throw new KeyStoreException("There is a key entry with the name " + s + ".");
    }

    @Override
    public void engineSetKeyEntry(String s, Key key0, char[] arr_c, Certificate[] arr_certificate) throws KeyStoreException {
        if((key0 instanceof PrivateKey)) {
            if(arr_certificate == null) {
                throw new KeyStoreException("no certificate chain for private key");
            }
            if(this.keys.get(s) != null) {
                this.engineDeleteEntry(s);
            }
            this.keys.put(s, key0);
            if(arr_certificate != null) {
                this.certs.put(s, arr_certificate[0]);
                for(int v = 0; v != arr_certificate.length; ++v) {
                    this.chainCerts.put(new CertId(this, arr_certificate[v].getPublicKey()), arr_certificate[v]);
                }
            }
            return;
        }
        throw new KeyStoreException("PKCS12 does not support non-PrivateKeys");
    }

    @Override
    public void engineSetKeyEntry(String s, byte[] arr_b, Certificate[] arr_certificate) throws KeyStoreException {
    }

    @Override
    public int engineSize() {
    }

    @Override
    public void engineStore(OutputStream outputStream0, char[] arr_c) throws IOException {
    }

    @Override
    public void engineStore(KeyStore.LoadStoreParameter keyStore$LoadStoreParameter0) throws IOException, NoSuchAlgorithmException, CertificateException {
    }

    private static byte[] getDigest(SubjectPublicKeyInfo subjectPublicKeyInfo0) {
    }

    private Set getUsedCertificateSet() {
    }

    @Override  // org.bouncycastle.jce.interfaces.BCKeyStore
    public void setRandom(SecureRandom secureRandom0) {
    }

    protected PrivateKey unwrapKey(AlgorithmIdentifier algorithmIdentifier0, byte[] arr_b, char[] arr_c, boolean z) throws IOException {
    }

    protected byte[] wrapKey(String s, Key key0, PKCS12PBEParams pKCS12PBEParams0, char[] arr_c) throws IOException {
    }

    class org.bouncycastle.jcajce.provider.keystore.pkcs12.PKCS12KeyStoreSpi.1 {
    }

}


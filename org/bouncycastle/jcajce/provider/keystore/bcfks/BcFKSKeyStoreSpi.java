package org.bouncycastle.jcajce.provider.keystore.bcfks;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.math.BigInteger;
import java.security.Key;
import java.security.KeyStoreException;
import java.security.KeyStoreSpi;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.UnrecoverableKeyException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.text.ParseException;
import java.util.Date;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.Map;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.bc.EncryptedPrivateKeyData;
import org.bouncycastle.asn1.bc.ObjectData;
import org.bouncycastle.asn1.bc.PbkdMacIntegrityCheck;
import org.bouncycastle.asn1.pkcs.EncryptedPrivateKeyInfo;
import org.bouncycastle.asn1.pkcs.KeyDerivationFunc;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.bouncycastle.util.Arrays;

class BcFKSKeyStoreSpi extends KeyStoreSpi {
    public static class Def extends BcFKSKeyStoreSpi {
        @Override  // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi
        public Enumeration engineAliases() {
        }

        @Override  // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi
        public boolean engineContainsAlias(String s) {
        }

        @Override  // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi
        public void engineDeleteEntry(String s) throws KeyStoreException {
        }

        @Override  // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi
        public Certificate engineGetCertificate(String s) {
        }

        @Override  // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi
        public String engineGetCertificateAlias(Certificate certificate0) {
        }

        @Override  // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi
        public Certificate[] engineGetCertificateChain(String s) {
        }

        @Override  // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi
        public Date engineGetCreationDate(String s) {
            return super.engineGetCreationDate(s);
        }

        @Override  // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi
        public Key engineGetKey(String s, char[] arr_c) throws NoSuchAlgorithmException, UnrecoverableKeyException {
            return super.engineGetKey(s, arr_c);
        }

        @Override  // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi
        public boolean engineIsCertificateEntry(String s) {
            return super.engineIsCertificateEntry(s);
        }

        @Override  // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi
        public boolean engineIsKeyEntry(String s) {
            return super.engineIsKeyEntry(s);
        }

        @Override  // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi
        public void engineLoad(InputStream inputStream0, char[] arr_c) throws IOException, NoSuchAlgorithmException, CertificateException {
        }

        @Override  // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi
        public void engineSetCertificateEntry(String s, Certificate certificate0) throws KeyStoreException {
        }

        @Override  // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi
        public void engineSetKeyEntry(String s, Key key0, char[] arr_c, Certificate[] arr_certificate) throws KeyStoreException {
            super.engineSetKeyEntry(s, key0, arr_c, arr_certificate);
        }

        @Override  // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi
        public void engineSetKeyEntry(String s, byte[] arr_b, Certificate[] arr_certificate) throws KeyStoreException {
        }

        @Override  // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi
        public int engineSize() {
        }

        @Override  // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi
        public void engineStore(OutputStream outputStream0, char[] arr_c) throws IOException, NoSuchAlgorithmException, CertificateException {
            super.engineStore(outputStream0, arr_c);
        }
    }

    static class ExtKeyStoreException extends KeyStoreException {
        private final Throwable cause;

        ExtKeyStoreException(String s, Throwable throwable0) {
        }

        @Override
        public Throwable getCause() {
            return this.cause;
        }
    }

    public static class Std extends BcFKSKeyStoreSpi {
        @Override  // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi
        public Enumeration engineAliases() {
        }

        @Override  // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi
        public boolean engineContainsAlias(String s) {
            return super.engineContainsAlias(s);
        }

        @Override  // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi
        public void engineDeleteEntry(String s) throws KeyStoreException {
        }

        @Override  // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi
        public Certificate engineGetCertificate(String s) {
        }

        @Override  // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi
        public String engineGetCertificateAlias(Certificate certificate0) {
        }

        @Override  // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi
        public Certificate[] engineGetCertificateChain(String s) {
            return super.engineGetCertificateChain(s);
        }

        @Override  // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi
        public Date engineGetCreationDate(String s) {
        }

        @Override  // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi
        public Key engineGetKey(String s, char[] arr_c) throws NoSuchAlgorithmException, UnrecoverableKeyException {
        }

        @Override  // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi
        public boolean engineIsCertificateEntry(String s) {
        }

        @Override  // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi
        public boolean engineIsKeyEntry(String s) {
        }

        @Override  // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi
        public void engineLoad(InputStream inputStream0, char[] arr_c) throws IOException, NoSuchAlgorithmException, CertificateException {
        }

        @Override  // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi
        public void engineSetCertificateEntry(String s, Certificate certificate0) throws KeyStoreException {
            super.engineSetCertificateEntry(s, certificate0);
        }

        @Override  // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi
        public void engineSetKeyEntry(String s, Key key0, char[] arr_c, Certificate[] arr_certificate) throws KeyStoreException {
            super.engineSetKeyEntry(s, key0, arr_c, arr_certificate);
        }

        @Override  // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi
        public void engineSetKeyEntry(String s, byte[] arr_b, Certificate[] arr_certificate) throws KeyStoreException {
        }

        @Override  // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi
        public int engineSize() {
        }

        @Override  // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi
        public void engineStore(OutputStream outputStream0, char[] arr_c) throws IOException, NoSuchAlgorithmException, CertificateException {
        }
    }

    private static final BigInteger CERTIFICATE;
    private static final BigInteger PRIVATE_KEY;
    private static final BigInteger PROTECTED_PRIVATE_KEY;
    private static final BigInteger PROTECTED_SECRET_KEY;
    private static final BigInteger SECRET_KEY;
    private Date creationDate;
    private final Map entries;
    private AlgorithmIdentifier hmacAlgorithm;
    private KeyDerivationFunc hmacPkbdAlgorithm;
    private Date lastModifiedDate;
    private static final Map oidMap;
    private final Map privateKeyCache;
    private final BouncyCastleProvider provider;
    private static final Map publicAlgMap;

    static {
    }

    BcFKSKeyStoreSpi(BouncyCastleProvider bouncyCastleProvider0) {
    }

    private byte[] calculateMac(byte[] arr_b, AlgorithmIdentifier algorithmIdentifier0, KeyDerivationFunc keyDerivationFunc0, char[] arr_c) throws NoSuchAlgorithmException, IOException {
    }

    private EncryptedPrivateKeyData createPrivateKeySequence(EncryptedPrivateKeyInfo encryptedPrivateKeyInfo0, Certificate[] arr_certificate) throws CertificateEncodingException {
    }

    private Certificate decodeCertificate(Object object0) {
    }

    private byte[] decryptData(String s, AlgorithmIdentifier algorithmIdentifier0, char[] arr_c, byte[] arr_b) throws IOException {
    }

    @Override
    public Enumeration engineAliases() {

        class org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi.1 implements Enumeration {
            final Iterator val$it;

            org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi.1(BcFKSKeyStoreSpi bcFKSKeyStoreSpi0, Iterator iterator0) {
            }

            @Override
            public boolean hasMoreElements() {
            }

            @Override
            public Object nextElement() {
                Object object0 = this.val$it.next();
                return object0;
            }
        }

    }

    @Override
    public boolean engineContainsAlias(String s) {
    }

    @Override
    public void engineDeleteEntry(String s) throws KeyStoreException {
    }

    @Override
    public Certificate engineGetCertificate(String s) {
        ObjectData objectData0 = (ObjectData)this.entries.get(s);
        if(objectData0 != null) {
            if(!objectData0.getType().equals(BcFKSKeyStoreSpi.PRIVATE_KEY) && !objectData0.getType().equals(BcFKSKeyStoreSpi.PROTECTED_PRIVATE_KEY)) {
                return objectData0.getType().equals(BcFKSKeyStoreSpi.CERTIFICATE) ? this.decodeCertificate(objectData0.getData()) : null;
            }
            return this.decodeCertificate(EncryptedPrivateKeyData.getInstance(objectData0.getData()).getCertificateChain()[0]);
        }
        return null;
    }

    @Override
    public String engineGetCertificateAlias(Certificate certificate0) {
    }

    @Override
    public Certificate[] engineGetCertificateChain(String s) {
    }

    @Override
    public Date engineGetCreationDate(String s) {
        ObjectData objectData0 = (ObjectData)this.entries.get(s);
        if(objectData0 != null) {
            try {
                return objectData0.getLastModifiedDate().getDate();
            }
            catch(ParseException unused_ex) {
                return new Date();
            }
        }
        return null;
    }

    @Override
    public Key engineGetKey(String s, char[] arr_c) throws NoSuchAlgorithmException, UnrecoverableKeyException {
    }

    @Override
    public boolean engineIsCertificateEntry(String s) {
        ObjectData objectData0 = (ObjectData)this.entries.get(s);
        return objectData0 == null ? false : objectData0.getType().equals(BcFKSKeyStoreSpi.CERTIFICATE);
    }

    @Override
    public boolean engineIsKeyEntry(String s) {
    }

    @Override
    public void engineLoad(InputStream inputStream0, char[] arr_c) throws IOException, NoSuchAlgorithmException, CertificateException {
    }

    @Override
    public void engineSetCertificateEntry(String s, Certificate certificate0) throws KeyStoreException {
    }

    @Override
    public void engineSetKeyEntry(String s, Key key0, char[] arr_c, Certificate[] arr_certificate) throws KeyStoreException {
    }

    @Override
    public void engineSetKeyEntry(String s, byte[] arr_b, Certificate[] arr_certificate) throws KeyStoreException {
        EncryptedPrivateKeyInfo encryptedPrivateKeyInfo0;
        Date date0 = new Date();
        ObjectData objectData0 = (ObjectData)this.entries.get(s);
        Date date1 = objectData0 == null ? date0 : this.extractCreationDate(objectData0, date0);
        if(arr_certificate == null) {
            try {
                ObjectData objectData2 = new ObjectData(BcFKSKeyStoreSpi.PROTECTED_SECRET_KEY, s, date1, date0, arr_b, null);
                this.entries.put(s, objectData2);
            }
            catch(Exception exception2) {
                throw new ExtKeyStoreException("BCFKS KeyStore exception storing protected private key: " + exception2.toString(), exception2);
            }
        }
        else {
            try {
                encryptedPrivateKeyInfo0 = EncryptedPrivateKeyInfo.getInstance(arr_b);
            }
            catch(Exception exception0) {
                throw new ExtKeyStoreException("BCFKS KeyStore private key encoding must be an EncryptedPrivateKeyInfo.", exception0);
            }
            try {
                this.privateKeyCache.remove(s);
                byte[] arr_b1 = this.createPrivateKeySequence(encryptedPrivateKeyInfo0, arr_certificate).getEncoded();
                ObjectData objectData1 = new ObjectData(BcFKSKeyStoreSpi.PROTECTED_PRIVATE_KEY, s, date1, date0, arr_b1, null);
                this.entries.put(s, objectData1);
            }
            catch(Exception exception1) {
                throw new ExtKeyStoreException("BCFKS KeyStore exception storing protected private key: " + exception1.toString(), exception1);
            }
        }
        this.lastModifiedDate = date0;
    }

    @Override
    public int engineSize() {
    }

    @Override
    public void engineStore(OutputStream outputStream0, char[] arr_c) throws IOException, NoSuchAlgorithmException, CertificateException {
    }

    private Date extractCreationDate(ObjectData objectData0, Date date0) {
    }

    private byte[] generateKey(KeyDerivationFunc keyDerivationFunc0, String s, char[] arr_c) throws IOException {
    }

    private KeyDerivationFunc generatePkbdAlgorithmIdentifier(int v) {
    }

    private SecureRandom getDefaultSecureRandom() {
    }

    private static String getPublicKeyAlg(ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
    }

    private void verifyMac(byte[] arr_b, PbkdMacIntegrityCheck pbkdMacIntegrityCheck0, char[] arr_c) throws NoSuchAlgorithmException, IOException {
        if(Arrays.constantTimeAreEqual(this.calculateMac(arr_b, pbkdMacIntegrityCheck0.getMacAlgorithm(), pbkdMacIntegrityCheck0.getPbkdAlgorithm(), arr_c), pbkdMacIntegrityCheck0.getMac())) {
            return;
        }
        throw new IOException("BCFKS KeyStore corrupted: MAC calculation failed.");
    }
}


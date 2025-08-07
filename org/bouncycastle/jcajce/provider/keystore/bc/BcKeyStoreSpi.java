package org.bouncycastle.jcajce.provider.keystore.bc;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.security.Key;
import java.security.KeyStoreException;
import java.security.KeyStoreSpi;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.Provider;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.Security;
import java.security.UnrecoverableKeyException;
import java.security.cert.Certificate;
import java.util.Date;
import java.util.Enumeration;
import java.util.Hashtable;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.CipherOutputStream;
import org.bouncycastle.crypto.digests.SHA1Digest;
import org.bouncycastle.crypto.io.DigestOutputStream;
import org.bouncycastle.jcajce.util.JcaJceHelper;
import org.bouncycastle.jce.interfaces.BCKeyStore;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.bouncycastle.util.io.TeeOutputStream;

public class BcKeyStoreSpi extends KeyStoreSpi implements BCKeyStore {
    public static class BouncyCastleStore extends BcKeyStoreSpi {
        public BouncyCastleStore() {
            super(1);
        }

        @Override  // org.bouncycastle.jcajce.provider.keystore.bc.BcKeyStoreSpi
        public void engineLoad(InputStream inputStream0, char[] arr_c) throws IOException {
        }

        @Override  // org.bouncycastle.jcajce.provider.keystore.bc.BcKeyStoreSpi
        public void engineStore(OutputStream outputStream0, char[] arr_c) throws IOException {
            DataOutputStream dataOutputStream0 = new DataOutputStream(outputStream0);
            byte[] arr_b = new byte[20];
            int v = (this.random.nextInt() & 0x3FF) + 0x400;
            this.random.nextBytes(arr_b);
            dataOutputStream0.writeInt(this.version);
            dataOutputStream0.writeInt(20);
            dataOutputStream0.write(arr_b);
            dataOutputStream0.writeInt(v);
            CipherOutputStream cipherOutputStream0 = new CipherOutputStream(dataOutputStream0, this.makePBECipher("PBEWithSHAAndTwofish-CBC", 1, arr_c, arr_b, v));
            DigestOutputStream digestOutputStream0 = new DigestOutputStream(new SHA1Digest());
            this.saveStore(new TeeOutputStream(cipherOutputStream0, digestOutputStream0));
            cipherOutputStream0.write(digestOutputStream0.getDigest());
            cipherOutputStream0.close();
        }
    }

    public static class Std extends BcKeyStoreSpi {
        public Std() {
            super(2);
        }
    }

    class StoreEntry {
        String alias;
        Certificate[] certChain;
        Date date;
        Object obj;
        int type;

        StoreEntry(BcKeyStoreSpi bcKeyStoreSpi0, String s, Key key0, char[] arr_c, Certificate[] arr_certificate) throws Exception {
        }

        StoreEntry(BcKeyStoreSpi bcKeyStoreSpi0, String s, Certificate certificate0) {
        }

        StoreEntry(BcKeyStoreSpi bcKeyStoreSpi0, String s, Date date0, int v, Object object0) {
        }

        StoreEntry(BcKeyStoreSpi bcKeyStoreSpi0, String s, Date date0, int v, Object object0, Certificate[] arr_certificate) {
        }

        StoreEntry(BcKeyStoreSpi bcKeyStoreSpi0, String s, byte[] arr_b, Certificate[] arr_certificate) {
        }

        String getAlias() {
        }

        Certificate[] getCertificateChain() {
        }

        Date getDate() {
        }

        Object getObject() {
        }

        Object getObject(char[] arr_c) throws NoSuchAlgorithmException, UnrecoverableKeyException {
            Object object1;
            CipherInputStream cipherInputStream1;
            int v1;
            byte[] arr_b1;
            CipherInputStream cipherInputStream0;
            if(arr_c == null || arr_c.length == 0) {
                Object object0 = this.obj;
                if((object0 instanceof Key)) {
                    return object0;
                }
            }
            if(this.type == 4) {
                DataInputStream dataInputStream0 = new DataInputStream(new ByteArrayInputStream(((byte[])this.obj)));
                try {
                    byte[] arr_b = new byte[dataInputStream0.readInt()];
                    dataInputStream0.readFully(arr_b);
                    int v = dataInputStream0.readInt();
                    cipherInputStream0 = new CipherInputStream(dataInputStream0, BcKeyStoreSpi.this.makePBECipher("PBEWithSHAAnd3-KeyTripleDES-CBC", 2, arr_c, arr_b, v));
                }
                catch(Exception unused_ex) {
                    throw new UnrecoverableKeyException("no match");
                }
                try {
                    DataInputStream dataInputStream1 = new DataInputStream(cipherInputStream0);
                    return BcKeyStoreSpi.access$100(BcKeyStoreSpi.this, dataInputStream1);
                }
                catch(Exception unused_ex) {
                }
                try {
                    DataInputStream dataInputStream2 = new DataInputStream(new ByteArrayInputStream(((byte[])this.obj)));
                    arr_b1 = new byte[dataInputStream2.readInt()];
                    dataInputStream2.readFully(arr_b1);
                    v1 = dataInputStream2.readInt();
                    cipherInputStream1 = new CipherInputStream(dataInputStream2, BcKeyStoreSpi.this.makePBECipher("BrokenPBEWithSHAAnd3-KeyTripleDES-CBC", 2, arr_c, arr_b1, v1));
                }
                catch(Exception unused_ex) {
                    throw new UnrecoverableKeyException("no match");
                }
                try {
                    DataInputStream dataInputStream3 = new DataInputStream(cipherInputStream1);
                    object1 = BcKeyStoreSpi.access$100(BcKeyStoreSpi.this, dataInputStream3);
                    goto label_28;
                }
                catch(Exception unused_ex) {
                }
                try {
                    DataInputStream dataInputStream4 = new DataInputStream(new ByteArrayInputStream(((byte[])this.obj)));
                    arr_b1 = new byte[dataInputStream4.readInt()];
                    dataInputStream4.readFully(arr_b1);
                    v1 = dataInputStream4.readInt();
                    DataInputStream dataInputStream5 = new DataInputStream(new CipherInputStream(dataInputStream4, BcKeyStoreSpi.this.makePBECipher("OldPBEWithSHAAnd3-KeyTripleDES-CBC", 2, arr_c, arr_b1, v1)));
                    object1 = BcKeyStoreSpi.access$100(BcKeyStoreSpi.this, dataInputStream5);
                label_28:
                    if(object1 != null) {
                        ByteArrayOutputStream byteArrayOutputStream0 = new ByteArrayOutputStream();
                        DataOutputStream dataOutputStream0 = new DataOutputStream(byteArrayOutputStream0);
                        dataOutputStream0.writeInt(arr_b1.length);
                        dataOutputStream0.write(arr_b1);
                        dataOutputStream0.writeInt(v1);
                        DataOutputStream dataOutputStream1 = new DataOutputStream(new CipherOutputStream(dataOutputStream0, BcKeyStoreSpi.this.makePBECipher("PBEWithSHAAnd3-KeyTripleDES-CBC", 1, arr_c, arr_b1, v1)));
                        BcKeyStoreSpi.access$000(BcKeyStoreSpi.this, ((Key)object1), dataOutputStream1);
                        dataOutputStream1.close();
                        this.obj = byteArrayOutputStream0.toByteArray();
                        return object1;
                    }
                    throw new UnrecoverableKeyException("no match");
                }
                catch(Exception unused_ex) {
                }
                throw new UnrecoverableKeyException("no match");
            }
            throw new RuntimeException("forget something!");
        }

        int getType() {
        }
    }

    public static class Version1 extends BcKeyStoreSpi {
    }

    static final int CERTIFICATE;
    static final int KEY;
    private static final String KEY_CIPHER;
    static final int KEY_PRIVATE;
    static final int KEY_PUBLIC;
    private static final int KEY_SALT_SIZE;
    static final int KEY_SECRET;
    private static final int MIN_ITERATIONS;
    static final int NULL;
    static final int SEALED;
    static final int SECRET;
    private static final String STORE_CIPHER;
    private static final int STORE_SALT_SIZE;
    private static final int STORE_VERSION;
    private final JcaJceHelper helper;
    protected SecureRandom random;
    protected Hashtable table;
    protected int version;

    public BcKeyStoreSpi(int v) {
    }

    static void access$000(BcKeyStoreSpi bcKeyStoreSpi0, Key key0, DataOutputStream dataOutputStream0) throws IOException {
    }

    static Key access$100(BcKeyStoreSpi bcKeyStoreSpi0, DataInputStream dataInputStream0) throws IOException {
    }

    private Certificate decodeCertificate(DataInputStream dataInputStream0) throws IOException {
    }

    private Key decodeKey(DataInputStream dataInputStream0) throws IOException {
    }

    private void encodeCertificate(Certificate certificate0, DataOutputStream dataOutputStream0) throws IOException {
    }

    private void encodeKey(Key key0, DataOutputStream dataOutputStream0) throws IOException {
        int v;
        byte[] arr_b = key0.getEncoded();
        if((key0 instanceof PrivateKey)) {
            v = 0;
        }
        else {
            v = (key0 instanceof PublicKey) ? 1 : 2;
        }
        dataOutputStream0.write(v);
        dataOutputStream0.writeUTF(key0.getFormat());
        dataOutputStream0.writeUTF(key0.getAlgorithm());
        dataOutputStream0.writeInt(arr_b.length);
        dataOutputStream0.write(arr_b);
    }

    @Override
    public Enumeration engineAliases() {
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
        Enumeration enumeration0 = this.table.elements();
        while(enumeration0.hasMoreElements()) {
            StoreEntry bcKeyStoreSpi$StoreEntry0 = (StoreEntry)enumeration0.nextElement();
            if((bcKeyStoreSpi$StoreEntry0.getObject() instanceof Certificate)) {
                if(!((Certificate)bcKeyStoreSpi$StoreEntry0.getObject()).equals(certificate0)) {
                    continue;
                }
                return bcKeyStoreSpi$StoreEntry0.getAlias();
            }
            Certificate[] arr_certificate = bcKeyStoreSpi$StoreEntry0.getCertificateChain();
            if(arr_certificate == null || !arr_certificate[0].equals(certificate0)) {
                continue;
            }
            return bcKeyStoreSpi$StoreEntry0.getAlias();
        }
        return null;
    }

    @Override
    public Certificate[] engineGetCertificateChain(String s) {
    }

    @Override
    public Date engineGetCreationDate(String s) {
    }

    @Override
    public Key engineGetKey(String s, char[] arr_c) throws NoSuchAlgorithmException, UnrecoverableKeyException {
    }

    @Override
    public boolean engineIsCertificateEntry(String s) {
        StoreEntry bcKeyStoreSpi$StoreEntry0 = (StoreEntry)this.table.get(s);
        return bcKeyStoreSpi$StoreEntry0 != null && bcKeyStoreSpi$StoreEntry0.getType() == 1;
    }

    @Override
    public boolean engineIsKeyEntry(String s) {
    }

    @Override
    public void engineLoad(InputStream inputStream0, char[] arr_c) throws IOException {
    }

    @Override
    public void engineSetCertificateEntry(String s, Certificate certificate0) throws KeyStoreException {
        StoreEntry bcKeyStoreSpi$StoreEntry0 = (StoreEntry)this.table.get(s);
        if(bcKeyStoreSpi$StoreEntry0 != null && bcKeyStoreSpi$StoreEntry0.getType() != 1) {
            throw new KeyStoreException("key store already has a key entry with alias " + s);
        }
        this.table.put(s, new StoreEntry(this, s, certificate0));
    }

    @Override
    public void engineSetKeyEntry(String s, Key key0, char[] arr_c, Certificate[] arr_certificate) throws KeyStoreException {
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

    static Provider getBouncyCastleProvider() {
        return Security.getProvider("BC") != null ? Security.getProvider("BC") : new BouncyCastleProvider();
    }

    protected void loadStore(InputStream inputStream0) throws IOException {
    }

    protected Cipher makePBECipher(String s, int v, char[] arr_c, byte[] arr_b, int v1) throws IOException {
    }

    protected void saveStore(OutputStream outputStream0) throws IOException {
    }

    @Override  // org.bouncycastle.jce.interfaces.BCKeyStore
    public void setRandom(SecureRandom secureRandom0) {
    }
}


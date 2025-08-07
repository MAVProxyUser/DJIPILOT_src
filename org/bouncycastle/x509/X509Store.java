package org.bouncycastle.x509;

import java.security.NoSuchProviderException;
import java.security.Provider;
import java.util.Collection;
import org.bouncycastle.util.Selector;
import org.bouncycastle.util.Store;

public class X509Store implements Store {
    private Provider _provider;
    private X509StoreSpi _spi;

    private X509Store(Provider provider0, X509StoreSpi x509StoreSpi0) {
    }

    private static X509Store createStore(Implementation x509Util$Implementation0, X509StoreParameters x509StoreParameters0) {
    }

    public static X509Store getInstance(String s, X509StoreParameters x509StoreParameters0) throws NoSuchStoreException {
    }

    public static X509Store getInstance(String s, X509StoreParameters x509StoreParameters0, String s1) throws NoSuchStoreException, NoSuchProviderException {
        return X509Store.getInstance(s, x509StoreParameters0, X509Util.getProvider(s1));
    }

    public static X509Store getInstance(String s, X509StoreParameters x509StoreParameters0, Provider provider0) throws NoSuchStoreException {
    }

    @Override  // org.bouncycastle.util.Store
    public Collection getMatches(Selector selector0) {
    }

    public Provider getProvider() {
    }
}


package org.bouncycastle.jce.provider;

import java.util.Collection;
import org.bouncycastle.util.CollectionStore;
import org.bouncycastle.util.Selector;
import org.bouncycastle.x509.X509CollectionStoreParameters;
import org.bouncycastle.x509.X509StoreParameters;
import org.bouncycastle.x509.X509StoreSpi;

public class X509StoreAttrCertCollection extends X509StoreSpi {
    private CollectionStore _store;

    @Override  // org.bouncycastle.x509.X509StoreSpi
    public Collection engineGetMatches(Selector selector0) {
        return this._store.getMatches(selector0);
    }

    @Override  // org.bouncycastle.x509.X509StoreSpi
    public void engineInit(X509StoreParameters x509StoreParameters0) {
        if((x509StoreParameters0 instanceof X509CollectionStoreParameters)) {
            this._store = new CollectionStore(((X509CollectionStoreParameters)x509StoreParameters0).getCollection());
            return;
        }
        throw new IllegalArgumentException(x509StoreParameters0.toString());
    }
}


package org.bouncycastle.jce.provider;

import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import org.bouncycastle.util.Selector;
import org.bouncycastle.util.StoreException;
import org.bouncycastle.x509.X509CRLStoreSelector;
import org.bouncycastle.x509.X509StoreParameters;
import org.bouncycastle.x509.X509StoreSpi;
import org.bouncycastle.x509.util.LDAPStoreHelper;

public class X509StoreLDAPCRLs extends X509StoreSpi {
    private LDAPStoreHelper helper;

    @Override  // org.bouncycastle.x509.X509StoreSpi
    public Collection engineGetMatches(Selector selector0) throws StoreException {
        Collection collection1;
        if(!(selector0 instanceof X509CRLStoreSelector)) {
            return Collections.EMPTY_SET;
        }
        Collection collection0 = new HashSet();
        if(((X509CRLStoreSelector)selector0).isDeltaCRLIndicatorEnabled()) {
            collection1 = this.helper.getDeltaCertificateRevocationLists(((X509CRLStoreSelector)selector0));
        }
        else {
            ((Set)collection0).addAll(this.helper.getDeltaCertificateRevocationLists(((X509CRLStoreSelector)selector0)));
            ((Set)collection0).addAll(this.helper.getAttributeAuthorityRevocationLists(((X509CRLStoreSelector)selector0)));
            ((Set)collection0).addAll(this.helper.getAttributeCertificateRevocationLists(((X509CRLStoreSelector)selector0)));
            ((Set)collection0).addAll(this.helper.getAuthorityRevocationLists(((X509CRLStoreSelector)selector0)));
            collection1 = this.helper.getCertificateRevocationLists(((X509CRLStoreSelector)selector0));
        }
        ((Set)collection0).addAll(collection1);
        return collection0;
    }

    @Override  // org.bouncycastle.x509.X509StoreSpi
    public void engineInit(X509StoreParameters x509StoreParameters0) {
    }
}


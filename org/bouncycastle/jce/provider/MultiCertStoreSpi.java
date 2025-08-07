package org.bouncycastle.jce.provider;

import java.security.InvalidAlgorithmParameterException;
import java.security.cert.CRLSelector;
import java.security.cert.CertSelector;
import java.security.cert.CertStore;
import java.security.cert.CertStoreException;
import java.security.cert.CertStoreParameters;
import java.security.cert.CertStoreSpi;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.bouncycastle.jce.MultiCertStoreParameters;

public class MultiCertStoreSpi extends CertStoreSpi {
    private MultiCertStoreParameters params;

    public MultiCertStoreSpi(CertStoreParameters certStoreParameters0) throws InvalidAlgorithmParameterException {
    }

    @Override
    public Collection engineGetCRLs(CRLSelector cRLSelector0) throws CertStoreException {
        boolean z = this.params.getSearchAllStores();
        Iterator iterator0 = this.params.getCertStores().iterator();
        Collection collection0 = z ? new ArrayList() : Collections.EMPTY_LIST;
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            Collection collection1 = ((CertStore)object0).getCRLs(cRLSelector0);
            if(z) {
                ((List)collection0).addAll(collection1);
                continue;
            }
            if(collection1.isEmpty()) {
                continue;
            }
            return collection1;
        }
        return collection0;
    }

    @Override
    public Collection engineGetCertificates(CertSelector certSelector0) throws CertStoreException {
    }
}


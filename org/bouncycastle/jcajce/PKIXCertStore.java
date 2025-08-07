package org.bouncycastle.jcajce;

import java.util.Collection;
import org.bouncycastle.util.Selector;
import org.bouncycastle.util.Store;
import org.bouncycastle.util.StoreException;

public interface PKIXCertStore extends Store {
    @Override  // org.bouncycastle.util.Store
    Collection getMatches(Selector arg1) throws StoreException;
}


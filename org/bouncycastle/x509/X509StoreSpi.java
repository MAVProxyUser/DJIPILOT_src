package org.bouncycastle.x509;

import java.util.Collection;
import org.bouncycastle.util.Selector;

public abstract class X509StoreSpi {
    public abstract Collection engineGetMatches(Selector arg1);

    public abstract void engineInit(X509StoreParameters arg1);
}


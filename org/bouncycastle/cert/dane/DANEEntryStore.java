package org.bouncycastle.cert.dane;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import org.bouncycastle.util.Selector;
import org.bouncycastle.util.Store;
import org.bouncycastle.util.StoreException;

public class DANEEntryStore implements Store {
    private final Map entries;

    DANEEntryStore(List list0) {
    }

    @Override  // org.bouncycastle.util.Store
    public Collection getMatches(Selector selector0) throws StoreException {
    }

    public Store toCertificateStore() {
    }
}


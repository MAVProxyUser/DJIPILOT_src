package org.bouncycastle.util;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

public class CollectionStore implements Iterable, Store {
    private Collection _local;

    public CollectionStore(Collection collection0) {
    }

    @Override  // org.bouncycastle.util.Store
    public Collection getMatches(Selector selector0) {
        if(selector0 == null) {
            return new ArrayList(this._local);
        }
        Collection collection0 = new ArrayList();
        for(Object object0: this._local) {
            if(!selector0.match(object0)) {
                continue;
            }
            ((List)collection0).add(object0);
        }
        return collection0;
    }

    @Override  // org.bouncycastle.util.Iterable
    public Iterator iterator() {
    }
}


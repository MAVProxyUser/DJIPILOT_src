package org.bouncycastle.asn1.eac;

import java.util.Hashtable;

public class BidirectionalMap extends Hashtable {
    Hashtable reverseMap;
    private static final long serialVersionUID;

    public BidirectionalMap() {
        this.reverseMap = new Hashtable();
    }

    public Object getReverse(Object object0) {
    }

    @Override
    public Object put(Object object0, Object object1) {
    }
}


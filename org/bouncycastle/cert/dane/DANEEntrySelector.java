package org.bouncycastle.cert.dane;

import org.bouncycastle.util.Selector;

public class DANEEntrySelector implements Selector {
    private final String domainName;

    DANEEntrySelector(String s) {
        this.domainName = s;
    }

    @Override  // org.bouncycastle.util.Selector
    public Object clone() {
    }

    public String getDomainName() {
    }

    @Override  // org.bouncycastle.util.Selector
    public boolean match(Object object0) {
    }
}


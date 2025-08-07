package org.bouncycastle.cms;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.bouncycastle.util.Iterable;

public class SignerInformationStore implements Iterable {
    private List all;
    private Map table;

    public SignerInformationStore(Collection collection0) {
    }

    public SignerInformationStore(SignerInformation signerInformation0) {
    }

    public SignerInformation get(SignerId signerId0) {
    }

    public Collection getSigners() {
        return new ArrayList(this.all);
    }

    public Collection getSigners(SignerId signerId0) {
    }

    @Override  // org.bouncycastle.util.Iterable
    public Iterator iterator() {
    }

    public int size() {
    }
}


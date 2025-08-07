package org.bouncycastle.cms;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.bouncycastle.util.Iterable;

public class RecipientInformationStore implements Iterable {
    private final List all;
    private final Map table;

    public RecipientInformationStore(Collection collection0) {
        this.table = new HashMap();
        for(Object object0: collection0) {
            RecipientId recipientId0 = ((RecipientInformation)object0).getRID();
            ArrayList arrayList0 = (ArrayList)this.table.get(recipientId0);
            if(arrayList0 == null) {
                arrayList0 = new ArrayList(1);
                this.table.put(recipientId0, arrayList0);
            }
            arrayList0.add(((RecipientInformation)object0));
        }
        this.all = new ArrayList(collection0);
    }

    public RecipientInformationStore(RecipientInformation recipientInformation0) {
    }

    public RecipientInformation get(RecipientId recipientId0) {
    }

    public Collection getRecipients() {
    }

    public Collection getRecipients(RecipientId recipientId0) {
    }

    @Override  // org.bouncycastle.util.Iterable
    public Iterator iterator() {
    }

    public int size() {
    }
}


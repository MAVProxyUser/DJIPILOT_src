package org.bouncycastle.cms;

import org.bouncycastle.util.Arrays;

public class KEKRecipientId extends RecipientId {
    private byte[] keyIdentifier;

    public KEKRecipientId(byte[] arr_b) {
    }

    @Override  // org.bouncycastle.cms.RecipientId
    public Object clone() {
    }

    @Override
    public boolean equals(Object object0) {
        return (object0 instanceof KEKRecipientId) ? Arrays.areEqual(this.keyIdentifier, ((KEKRecipientId)object0).keyIdentifier) : false;
    }

    public byte[] getKeyIdentifier() {
    }

    @Override
    public int hashCode() {
    }

    @Override  // org.bouncycastle.util.Selector
    public boolean match(Object object0) {
    }
}


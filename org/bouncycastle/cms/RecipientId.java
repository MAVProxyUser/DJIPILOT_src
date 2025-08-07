package org.bouncycastle.cms;

import org.bouncycastle.util.Selector;

public abstract class RecipientId implements Selector {
    public static final int kek;
    public static final int keyAgree;
    public static final int keyTrans;
    public static final int password;
    private final int type;

    protected RecipientId(int v) {
    }

    @Override  // org.bouncycastle.util.Selector
    public abstract Object clone();

    public int getType() {
    }
}


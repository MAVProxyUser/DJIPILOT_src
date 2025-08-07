package com.loc;

public final class bl extends bo {
    private StringBuilder a;
    private boolean b;

    public bl() {
    }

    public bl(bo bo0) {
    }

    @Override  // com.loc.bo
    protected final byte[] a(byte[] arr_b) {
        byte[] arr_b1 = u.a(this.a.toString());
        this.d = arr_b1;
        this.b = true;
        this.a.delete(0, this.a.length());
        return arr_b1;
    }

    @Override  // com.loc.bo
    public final void b(byte[] arr_b) {
    }
}


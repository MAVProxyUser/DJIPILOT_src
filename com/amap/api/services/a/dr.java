package com.amap.api.services.a;

public class dr extends du {
    private StringBuilder a;
    private boolean b;

    public dr() {
    }

    public dr(du du0) {
    }

    @Override  // com.amap.api.services.a.du
    protected byte[] a(byte[] arr_b) {
        byte[] arr_b1 = bq.a(this.a.toString());
        this.c(arr_b1);
        this.b = true;
        this.a.delete(0, this.a.length());
        return arr_b1;
    }

    @Override  // com.amap.api.services.a.du
    public void b(byte[] arr_b) {
    }
}


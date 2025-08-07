package dji.proto.djigo_services;

import android.util.Base64;

public class AbTestRequestWrapper {
    public static final String CONTENT_TYPE;
    public static final String lAb;
    private PostAbFuncsRequest lAc;
    private String lAd;
    private String lAe;
    private byte[] lAf;
    private int productType;

    public AbTestRequestWrapper(String s, String s1, int v) {
    }

    public byte[] dMg() {
    }

    public String dMh() {
        this.lAf = this.dMg();
        return Base64.encodeToString(this.lAf, 2);
    }
}


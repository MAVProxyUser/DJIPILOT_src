package dji.internal.ldm;

import com.google.gson.Gson;

public class LdmLicense {
    private static final String TAG;
    private String appIdentifier;
    private String appKey;
    private String country;
    private long jya;
    private long jyb;
    private int type;

    static {
        LdmLicense.TAG = LdmLicense.class.getName();
    }

    public static String Mmmmm(String s, String s1) {
    }

    public long daa() {
    }

    public long dab() {
    }

    public String getAppIdentifier() {
        return this.appIdentifier;
    }

    public String getAppKey() {
        return this.appKey;
    }

    public String getCountry() {
    }

    public int getType() {
    }

    public void o(long v) {
    }

    public void p(long v) {
        this.jyb = v;
    }

    public void setAppKey(String s) {
    }

    public void setCountry(String s) {
    }

    public void setType(int v) {
    }

    public void vY(String s) {
        this.appIdentifier = s;
    }

    public static LdmLicense vZ(String s) {
        return (LdmLicense)new Gson().fromJson(s, LdmLicense.class);
    }
}


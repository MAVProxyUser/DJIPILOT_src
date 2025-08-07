package androidx.core.provider;

import android.util.Base64;
import java.util.List;

public final class FontRequest {
    private final String TC;
    private final String TF;
    private final List TG;
    private final int TH;
    private final String TI;
    private final String mQuery;

    public FontRequest(String s, String s1, String s2, int v) {
    }

    public FontRequest(String s, String s1, String s2, List list0) {
    }

    public int gI() {
    }

    public List getCertificates() {
    }

    public String getIdentifier() {
    }

    public String getProviderAuthority() {
    }

    public String getProviderPackage() {
    }

    public String getQuery() {
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append("FontRequest {mProviderAuthority: " + this.TC + ", mProviderPackage: " + this.TF + ", mQuery: " + this.mQuery + ", mCertificates:");
        for(int v = 0; v < this.TG.size(); ++v) {
            stringBuilder0.append(" [");
            List list0 = (List)this.TG.get(v);
            for(int v1 = 0; v1 < list0.size(); ++v1) {
                stringBuilder0.append(" \"");
                stringBuilder0.append(Base64.encodeToString(((byte[])list0.get(v1)), 0));
                stringBuilder0.append("\"");
            }
            stringBuilder0.append(" ]");
        }
        stringBuilder0.append("}");
        stringBuilder0.append("mCertificatesArray: " + this.TH);
        return stringBuilder0.toString();
    }
}


package org.bouncycastle.i18n.filter;

public class SQLFilter implements Filter {
    @Override  // org.bouncycastle.i18n.filter.Filter
    public String doFilter(String s) {
        int v1;
        String s1;
        StringBuffer stringBuffer0 = new StringBuffer(s);
        for(int v = 0; v < stringBuffer0.length(); v = v1 + 1) {
            switch(stringBuffer0.charAt(v)) {
                case 10: {
                    v1 = v + 1;
                    s1 = "\\n";
                    stringBuffer0.replace(v, v1, s1);
                    break;
                }
                case 13: {
                    v1 = v + 1;
                    s1 = "\\r";
                    stringBuffer0.replace(v, v1, s1);
                    break;
                }
                case 34: {
                    v1 = v + 1;
                    s1 = "\\\"";
                    stringBuffer0.replace(v, v1, s1);
                    break;
                }
                case 39: {
                    v1 = v + 1;
                    s1 = "\\\'";
                    stringBuffer0.replace(v, v1, s1);
                    break;
                }
                case 45: {
                    v1 = v + 1;
                    s1 = "\\-";
                    stringBuffer0.replace(v, v1, s1);
                    break;
                }
                case 0x2F: {
                    v1 = v + 1;
                    s1 = "\\/";
                    stringBuffer0.replace(v, v1, s1);
                    break;
                }
                case 59: {
                    v1 = v + 1;
                    s1 = "\\;";
                    stringBuffer0.replace(v, v1, s1);
                    break;
                }
                case 61: {
                    v1 = v + 1;
                    s1 = "\\=";
                    stringBuffer0.replace(v, v1, s1);
                    break;
                }
                case 92: {
                    v1 = v + 1;
                    s1 = "\\\\";
                    stringBuffer0.replace(v, v1, s1);
                    break;
                }
                default: {
                    v1 = v;
                }
            }
        }
        return stringBuffer0.toString();
    }

    @Override  // org.bouncycastle.i18n.filter.Filter
    public String doFilterUrl(String s) {
    }
}


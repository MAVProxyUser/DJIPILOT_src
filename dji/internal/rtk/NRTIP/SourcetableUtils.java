package dji.internal.rtk.NRTIP;

import java.util.Locale;

public class SourcetableUtils {
    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, String s1, String s2, boolean z, String s3, double f, double f1, String s4, int v1, String s5, String[] arr_s) {
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append("CAS;");
        stringBuilder0.append(s);
        stringBuilder0.append(";");
        stringBuilder0.append(v);
        stringBuilder0.append(";");
        stringBuilder0.append(s1);
        stringBuilder0.append(";");
        stringBuilder0.append(s2);
        stringBuilder0.append(";");
        stringBuilder0.append((z ? "1" : "0"));
        stringBuilder0.append(";");
        stringBuilder0.append(s3);
        stringBuilder0.append(";");
        Object[] arr_object = new Object[1];
        arr_object[0] = f;
        stringBuilder0.append(String.format(Locale.ENGLISH, "%05.2f", arr_object));
        stringBuilder0.append(";");
        stringBuilder0.append(String.format(Locale.ENGLISH, "%05.2f", f1));
        stringBuilder0.append(";");
        stringBuilder0.append(s4);
        stringBuilder0.append(";");
        stringBuilder0.append(v1);
        stringBuilder0.append(";");
        for(int v2 = 0; v2 < arr_s.length; ++v2) {
            stringBuilder0.append(arr_s[v2]);
            stringBuilder0.append(";");
        }
        stringBuilder0.append(s5);
        return stringBuilder0.toString();
    }
}


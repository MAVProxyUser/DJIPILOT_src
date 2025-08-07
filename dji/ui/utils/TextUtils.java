package dji.ui.utils;

import java.util.regex.Pattern;

public class TextUtils {
    private static final Pattern csh;

    static {
        TextUtils.csh = Pattern.compile("[\uD83C\uDC00-\uD83C\uDFFF]|[\uD83D\uDC00-\uD83D\uDFFF]|[☀-⟿]", 66);
    }

    public static boolean Cd(String s) {
    }

    public static String Kkkkkk(String s, String s1, String s2) {
    }

    public static String Wwww(String s, int v) {
        if(!android.text.TextUtils.isEmpty(s) && v >= 0) {
            StringBuilder stringBuilder0 = new StringBuilder();
            int v1 = s.length();
            int v3 = 0;
            for(int v2 = 0; v2 < v1 && v3 <= v; v2 += Character.charCount(v4)) {
                int v4 = s.codePointAt(v2);
                String s1 = new String(Character.toChars(v4));
                v3 += s1.getBytes().length;
                if(v3 <= v) {
                    stringBuilder0.append(s1);
                }
            }
            return stringBuilder0.toString();
        }
        return "";
    }

    public static boolean aB(String s) {
    }
}


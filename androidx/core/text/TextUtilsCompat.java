package androidx.core.text;

import android.os.Build.VERSION;
import android.text.TextUtils;
import java.util.Locale;

public final class TextUtilsCompat {
    private static final Locale ROOT;
    private static final String Vt;
    private static final String Vu;

    static {
    }

    private static int Wwwwwwwwwwwwwwwwwwwwwwwwwww(Locale locale0) {
        switch(Character.getDirectionality(locale0.getDisplayName(locale0).charAt(0))) {
            case 1: 
            case 2: {
                return 1;
            }
            default: {
                return 0;
            }
        }
    }

    public static int getLayoutDirectionFromLocale(Locale locale0) {
    }

    public static String htmlEncode(String s) {
        if(Build.VERSION.SDK_INT >= 17) {
            return TextUtils.htmlEncode(s);
        }
        StringBuilder stringBuilder0 = new StringBuilder();
        for(int v = 0; v < s.length(); ++v) {
            int v1 = s.charAt(v);
            switch(v1) {
                case 34: {
                    stringBuilder0.append("&quot;");
                    break;
                }
                case 38: {
                    stringBuilder0.append("&amp;");
                    break;
                }
                case 39: {
                    stringBuilder0.append("&#39;");
                    break;
                }
                case 60: {
                    stringBuilder0.append("&lt;");
                    break;
                }
                case 62: {
                    stringBuilder0.append("&gt;");
                    break;
                }
                default: {
                    stringBuilder0.append(((char)v1));
                }
            }
        }
        return stringBuilder0.toString();
    }
}


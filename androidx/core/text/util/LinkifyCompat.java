package androidx.core.text.util;

import android.os.Build.VERSION;
import android.text.Spannable;
import android.text.style.URLSpan;
import android.text.util.Linkify.MatchFilter;
import android.text.util.Linkify.TransformFilter;
import android.text.util.Linkify;
import android.webkit.WebView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class LinkifyCompat {
    static class LinkSpec {
        URLSpan VV;
        int end;
        int start;
        String url;

    }

    public @interface LinkifyMask {
    }

    private static final Comparator COMPARATOR;
    private static final String[] VU;

    static {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArrayList arrayList0, Spannable spannable0) {
    }

    private static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String[] arr_s, Matcher matcher0, Linkify.TransformFilter linkify$TransformFilter0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TextView textView0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, int v1, Spannable spannable0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArrayList arrayList0, Spannable spannable0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArrayList arrayList0, Spannable spannable0, Pattern pattern0, String[] arr_s, Linkify.MatchFilter linkify$MatchFilter0, Linkify.TransformFilter linkify$TransformFilter0) {
    }

    public static void addLinks(TextView textView0, Pattern pattern0, String s) {
    }

    public static void addLinks(TextView textView0, Pattern pattern0, String s, Linkify.MatchFilter linkify$MatchFilter0, Linkify.TransformFilter linkify$TransformFilter0) {
    }

    public static void addLinks(TextView textView0, Pattern pattern0, String s, String[] arr_s, Linkify.MatchFilter linkify$MatchFilter0, Linkify.TransformFilter linkify$TransformFilter0) {
    }

    public static boolean addLinks(Spannable spannable0, int v) {
        return Linkify.addLinks(spannable0, v);
    }

    public static boolean addLinks(Spannable spannable0, Pattern pattern0, String s) {
    }

    public static boolean addLinks(Spannable spannable0, Pattern pattern0, String s, Linkify.MatchFilter linkify$MatchFilter0, Linkify.TransformFilter linkify$TransformFilter0) {
    }

    public static boolean addLinks(Spannable spannable0, Pattern pattern0, String s, String[] arr_s, Linkify.MatchFilter linkify$MatchFilter0, Linkify.TransformFilter linkify$TransformFilter0) {
        if(LinkifyCompat.hc()) {
            return Linkify.addLinks(spannable0, pattern0, s, arr_s, linkify$MatchFilter0, linkify$TransformFilter0);
        }
        if(s == null) {
            s = "";
        }
        if(arr_s == null || arr_s.length < 1) {
            arr_s = LinkifyCompat.VU;
        }
        String[] arr_s1 = new String[arr_s.length + 1];
        arr_s1[0] = s.toLowerCase(Locale.ROOT);
        int v = 0;
        while(v < arr_s.length) {
            String s1 = arr_s[v];
            ++v;
            arr_s1[v] = s1 == null ? "" : s1.toLowerCase(Locale.ROOT);
        }
        Matcher matcher0 = pattern0.matcher(spannable0);
        boolean z = false;
        while(matcher0.find()) {
            int v1 = matcher0.start();
            int v2 = matcher0.end();
            if(!(linkify$MatchFilter0 == null ? true : linkify$MatchFilter0.acceptMatch(spannable0, v1, v2))) {
                continue;
            }
            LinkifyCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LinkifyCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(matcher0.group(0), arr_s1, matcher0, linkify$TransformFilter0), v1, v2, spannable0);
            z = true;
        }
        return z;
    }

    public static boolean addLinks(TextView textView0, int v) {
    }

    private static String findAddress(String s) {
        return Build.VERSION.SDK_INT < 28 ? FindAddress.findAddress(s) : WebView.findAddress(s);
    }

    // String Decryptor: 1 succeeded, 0 failed
    private static boolean hc() {
    }

    class androidx.core.text.util.LinkifyCompat.1 implements Comparator {
        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LinkSpec linkifyCompat$LinkSpec0, LinkSpec linkifyCompat$LinkSpec1) {
        }

        @Override
        public int compare(Object object0, Object object1) {
        }
    }

}


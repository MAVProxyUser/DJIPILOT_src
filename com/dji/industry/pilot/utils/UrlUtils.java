package com.dji.industry.pilot.utils;

import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.method.LinkMovementMethod;
import android.text.style.URLSpan;
import android.webkit.URLUtil;
import android.widget.TextView;
import java.util.Locale;

public class UrlUtils {
    interface FlyRecordUpload {
        public static final String gFV;
        public static final String gFW;
        public static final String gFX;
        public static final String gFY;
        public static final String gFZ;
        public static final String gGa;
        public static final String gGb;
        public static final String gGc;
        public static final String gGd;
        public static final String gGe;
        public static final String gGf;
        public static final String gGg;
        public static final String gGh;

    }

    private static final String bGa;
    private static final String bGb;
    private static final String bGc;
    private static final String bGd;
    private static final String bGe;
    private static final String bGf;
    private static final String bGg;
    private static final String bGh;
    private static final String gFA;
    private static final String gFB;
    public static final String gFC;
    public static final String gFD;
    public static final String gFE;
    public static final String gFF;
    public static final String gFG;
    private static final String gFH;
    private static final String gFI;
    private static final String gFJ;
    private static final String gFK;
    private static final String gFL;
    private static final String gFM;
    private static final String gFN;
    private static final String gFO;
    private static final String gFP;
    private static final String gFQ;
    private static final String gFR;
    private static final String gFS;
    private static final String gFT;
    private static final String gFU;
    static final String gFk;
    private static final String gFl;
    private static final String gFm;
    private static final String gFn;
    private static final String gFo;
    private static final String gFp;
    private static final String gFq;
    private static final String gFr;
    private static final String gFs;
    private static final String gFt;
    private static final String gFu;
    private static final String gFv;
    private static final String gFw;
    private static final String gFx;
    private static final String gFy;
    private static final String gFz;

    public static void Wwwwwwwwwwwwwwwww(TextView textView0) {
        if(textView0 == null) {
            return;
        }
        textView0.setMovementMethod(LinkMovementMethod.getInstance());
        CharSequence charSequence0 = textView0.getText();
        if(!(charSequence0 instanceof Spannable)) {
            return;
        }
        int v = charSequence0.length();
        Spannable spannable0 = (Spannable)textView0.getText();
        URLSpan[] arr_uRLSpan = (URLSpan[])spannable0.getSpans(0, v, URLSpan.class);
        if(arr_uRLSpan.length == 0) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder0 = new SpannableStringBuilder(charSequence0);
        for(int v1 = 0; v1 < arr_uRLSpan.length; ++v1) {
            URLSpan uRLSpan0 = arr_uRLSpan[v1];
            String s = uRLSpan0.getURL();
            if((URLUtil.isNetworkUrl(s)) || (URLUtil.isAssetUrl(s))) {
                LinkClickableSpan linkClickableSpan0 = new LinkClickableSpan(textView0.getContext(), s);
                spannableStringBuilder0.removeSpan(uRLSpan0);
                spannableStringBuilder0.setSpan(linkClickableSpan0, spannable0.getSpanStart(uRLSpan0), spannable0.getSpanEnd(uRLSpan0), 17);
            }
        }
        textView0.setText(spannableStringBuilder0);
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, double f, double f1) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, double f, double f1) {
    }

    public static String aE(String s) {
    }

    public static String afe() {
    }

    public static String bOU() {
        if("CN".equalsIgnoreCase(Locale.getDefault().getCountry())) {
            if("en".equalsIgnoreCase(Locale.getDefault().getLanguage())) {
                return "file:///android_asset/htmls/en/terms_of_use.html";
            }
            "zh".equalsIgnoreCase(Locale.getDefault().getLanguage());
            return "file:///android_asset/htmls/zh/terms_of_use.html";
        }
        if("JP".equalsIgnoreCase(Locale.getDefault().getCountry())) {
            return "file:///android_asset/htmls/ja/terms_of_use.html";
        }
        return "FR".equalsIgnoreCase(Locale.getDefault().getCountry()) ? "file:///android_asset/htmls/fr/terms_of_use.html" : "file:///android_asset/htmls/en/terms_of_use.html";
    }

    public static String bOV() {
    }

    public static String bOW() {
    }

    public static String bOX() {
        return UrlUtils.lq(false);
    }

    public static String bOY() {
    }

    public static String bOZ() {
    }

    public static String bPa() {
    }

    public static String lq(boolean z) {
    }
}


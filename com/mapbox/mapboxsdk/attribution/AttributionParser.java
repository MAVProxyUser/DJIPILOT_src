package com.mapbox.mapboxsdk.attribution;

import android.content.Context;
import android.os.Build.VERSION;
import android.text.Html;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.style.URLSpan;
import java.lang.ref.WeakReference;
import java.util.Set;

public class AttributionParser {
    public static class Options {
        private final WeakReference bOJ;
        private boolean hZf;
        private boolean hZg;
        private boolean hZh;
        private String[] hZi;

        public Options(Context context0) {
        }

        private String Wwwwwwwwww(String[] arr_s) {
        }

        public Options Wwwwwwwwwww(String[] arr_s) {
            this.hZi = arr_s;
            return this;
        }

        public AttributionParser cpN() {
        }

        public Options nd(boolean z) {
        }

        public Options ne(boolean z) {
            this.hZg = z;
            return this;
        }

        public Options nf(boolean z) {
            this.hZh = z;
            return this;
        }
    }

    private final WeakReference bOJ;
    private final Set hZd;
    private final String hZe;
    private final boolean hZf;
    private final boolean hZg;
    private final boolean hZh;

    AttributionParser(WeakReference weakReference0, String s, boolean z, boolean z1, boolean z2) {
    }

    private String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SpannableStringBuilder spannableStringBuilder0, URLSpan uRLSpan0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SpannableStringBuilder spannableStringBuilder0, URLSpan uRLSpan0) {
        String s = uRLSpan0.getURL();
        if(this.pO(s)) {
            Attribution attribution0 = new Attribution(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(spannableStringBuilder0, uRLSpan0), s);
            this.hZd.add(attribution0);
        }
    }

    public Set cpK() {
    }

    public String cpL() {
        return this.nc(false);
    }

    private void cpM() {
    }

    private static Spanned fromHtml(String s) {
        return Build.VERSION.SDK_INT < 24 ? Html.fromHtml(s) : Html.fromHtml(s, 0);
    }

    public String nc(boolean z) {
        StringBuilder stringBuilder0 = new StringBuilder((this.hZg ? "" : "© "));
        int v = 0;
        for(Object object0: this.hZd) {
            Attribution attribution0 = (Attribution)object0;
            ++v;
            stringBuilder0.append((z ? attribution0.cpx() : attribution0.getTitle()));
            if(v == this.hZd.size()) {
                continue;
            }
            stringBuilder0.append(" / ");
        }
        return stringBuilder0.toString();
    }

    private boolean pO(String s) {
    }

    private boolean pP(String s) {
    }

    private boolean pQ(String s) {
    }

    private String pR(String s) {
    }

    protected void parse() {
        this.cpM();
    }
}


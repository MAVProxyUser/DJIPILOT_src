package com.google.android.exoplayer.dash.mpd;

import java.util.Locale;

public final class UrlTemplate {
    private static final String BANDWIDTH;
    private static final int BANDWIDTH_ID;
    private static final String DEFAULT_FORMAT_TAG;
    private static final String ESCAPED_DOLLAR;
    private static final String NUMBER;
    private static final int NUMBER_ID;
    private static final String REPRESENTATION;
    private static final int REPRESENTATION_ID;
    private static final String TIME;
    private static final int TIME_ID;
    private final int identifierCount;
    private final String[] identifierFormatTags;
    private final int[] identifiers;
    private final String[] urlPieces;

    private UrlTemplate(String[] arr_s, int[] arr_v, String[] arr_s1, int v) {
    }

    public String buildUri(String s, int v, int v1, long v2) {
        int v4;
        StringBuilder stringBuilder0 = new StringBuilder();
        for(int v3 = 0; true; ++v3) {
            v4 = this.identifierCount;
            if(v3 >= v4) {
                break;
            }
            stringBuilder0.append(this.urlPieces[v3]);
            int[] arr_v = this.identifiers;
            if(arr_v[v3] == 1) {
                stringBuilder0.append(s);
            }
            else {
                switch(arr_v[v3]) {
                    case 2: {
                        stringBuilder0.append(String.format(Locale.US, this.identifierFormatTags[v3], v));
                        break;
                    }
                    case 3: {
                        stringBuilder0.append(String.format(Locale.US, this.identifierFormatTags[v3], v1));
                        break;
                    }
                    case 4: {
                        stringBuilder0.append(String.format(Locale.US, this.identifierFormatTags[v3], v2));
                    }
                }
            }
        }
        stringBuilder0.append(this.urlPieces[v4]);
        return stringBuilder0.toString();
    }

    public static UrlTemplate compile(String s) {
    }

    private static int parseTemplate(String s, String[] arr_s, int[] arr_v, String[] arr_s1) {
    }
}


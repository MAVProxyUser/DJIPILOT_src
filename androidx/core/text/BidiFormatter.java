package androidx.core.text;

import android.text.SpannableStringBuilder;
import java.util.Locale;

public final class BidiFormatter {
    public static final class Builder {
        private boolean UJ;
        private TextDirectionHeuristicCompat UO;
        private int mFlags;

        public Builder() {
        }

        public Builder(Locale locale0) {
        }

        public Builder(boolean z) {
        }

        private static BidiFormatter Illl(boolean z) {
        }

        public Builder Illll(boolean z) {
        }

        private void Illlll(boolean z) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TextDirectionHeuristicCompat textDirectionHeuristicCompat0) {
        }

        public BidiFormatter gO() {
        }
    }

    static class DirectionalityEstimator {
        private static final int UQ;
        private static final byte[] UR;
        private final boolean US;
        private int UT;
        private char lastChar;
        private final int length;
        private final CharSequence text;

        static {
        }

        DirectionalityEstimator(CharSequence charSequence0, boolean z) {
        }

        private static byte Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(char c) {
        }

        int gP() {
            this.UT = 0;
            int v = 0;
            int v1 = 0;
            int v2 = 0;
        label_4:
            while(0 < this.length && v == 0) {
                switch(this.gR()) {
                    case 0: {
                        goto label_7;
                    }
                    case 1: 
                    case 2: {
                        goto label_9;
                    }
                    case 9: {
                        continue label_4;
                    }
                    case 14: 
                    case 15: {
                        ++v2;
                        v1 = -1;
                        continue;
                    }
                    case 16: 
                    case 17: {
                        ++v2;
                        v1 = 1;
                        continue;
                    }
                    case 18: {
                        goto label_19;
                    }
                }
                v = v2;
                continue;
            label_7:
                if(v2 == 0) {
                    return -1;
                label_9:
                    if(v2 == 0) {
                        return 1;
                    }
                }
                v = v2;
                continue;
            label_19:
                --v2;
                v1 = 0;
            }
            if(v == 0) {
                return 0;
            }
            return v1 == 0 ? 0 : v1;
        }

        int gQ() {
            this.UT = this.length;
            int v = 0;
            int v1 = 0;
        label_3:
            while(this.UT > 0) {
                switch(this.gS()) {
                    case 0: {
                        goto label_7;
                    }
                    case 1: 
                    case 2: {
                        goto label_11;
                    }
                    case 9: {
                        continue label_3;
                    }
                    case 14: 
                    case 15: {
                        goto label_17;
                    }
                    case 16: 
                    case 17: {
                        goto label_19;
                    }
                    case 18: {
                        goto label_23;
                    }
                }
                if(v != 0) {
                    continue;
                }
                v = v1;
                continue;
            label_7:
                if(v1 == 0) {
                    return -1;
                }
                if(v != 0) {
                    continue;
                }
                v = v1;
                continue;
            label_11:
                if(v1 == 0) {
                    return 1;
                }
                if(v != 0) {
                    continue;
                }
                v = v1;
                continue;
            label_17:
                if(v == v1) {
                    return -1;
                label_19:
                    if(v == v1) {
                        return 1;
                    }
                }
                --v1;
                continue;
            label_23:
                ++v1;
            }
            return 0;
        }

        byte gR() {
        }

        byte gS() {
        }

        private byte gT() {
        }

        private byte gU() {
            int v = this.UT;
            do {
                while(true) {
                    int v1 = this.UT;
                    if(v1 <= 0) {
                        this.UT = v;
                        this.lastChar = '>';
                        return 13;
                    }
                    this.UT = v1 - 1;
                    this.lastChar = this.text.charAt(v1 - 1);
                    int v2 = this.lastChar;
                    if(v2 == 60) {
                        return 12;
                    }
                    switch(v2) {
                        case 34: 
                        case 39: {
                            goto label_10;
                        }
                        case 62: {
                            this.UT = v;
                            this.lastChar = '>';
                            return 13;
                        }
                    }
                    break;
                label_10:
                    int v3 = this.lastChar;
                    while(true) {
                    label_11:
                        int v4 = this.UT;
                        if(v4 <= 0) {
                            break;
                        }
                        this.UT = v4 - 1;
                        char c = this.text.charAt(v4 - 1);
                        this.lastChar = c;
                        if(c == v3) {
                            break;
                        }
                    }
                }
            }
            while(true);
            goto label_11;
        }

        private byte gV() {
        }

        private byte gW() {
        }
    }

    private static final String EMPTY_STRING;
    private static final int KU;
    private static final char UA;
    private static final char UB;
    private static final char UC;
    private static final char UD;
    private static final String UE;
    private static final String UF;
    private static final int UG;
    static final BidiFormatter UH;
    static final BidiFormatter UI;
    private final boolean UJ;
    private final TextDirectionHeuristicCompat UK;
    private static final int UL;
    private static final int UM;
    private static final int UN;
    static final TextDirectionHeuristicCompat Uy;
    private static final char Uz;
    private final int mFlags;

    static {
    }

    BidiFormatter(boolean z, int v, TextDirectionHeuristicCompat textDirectionHeuristicCompat0) {
        this.UJ = z;
        this.mFlags = v;
        this.UK = textDirectionHeuristicCompat0;
    }

    private static int Kkkkkkkkkkkkkkkkkkk(CharSequence charSequence0) {
        return new DirectionalityEstimator(charSequence0, false).gP();
    }

    private static int Kkkkkkkkkkkkkkkkkkkk(CharSequence charSequence0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Locale locale0) {
    }

    public CharSequence Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, TextDirectionHeuristicCompat textDirectionHeuristicCompat0) {
    }

    private String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, TextDirectionHeuristicCompat textDirectionHeuristicCompat0) {
    }

    private String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, TextDirectionHeuristicCompat textDirectionHeuristicCompat0) {
    }

    public CharSequence Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, TextDirectionHeuristicCompat textDirectionHeuristicCompat0, boolean z) {
        if(charSequence0 == null) {
            return null;
        }
        boolean z1 = textDirectionHeuristicCompat0.isRtl(charSequence0, 0, charSequence0.length());
        CharSequence charSequence1 = new SpannableStringBuilder();
        if((this.getStereoReset()) && (z)) {
            ((SpannableStringBuilder)charSequence1).append(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(charSequence0, (z1 ? TextDirectionHeuristicsCompat.Vi : TextDirectionHeuristicsCompat.Vh)));
        }
        if(z1 == this.UJ) {
            ((SpannableStringBuilder)charSequence1).append(charSequence0);
        }
        else {
            ((SpannableStringBuilder)charSequence1).append(((char)(z1 ? 0x202B : 0x202A)));
            ((SpannableStringBuilder)charSequence1).append(charSequence0);
            ((SpannableStringBuilder)charSequence1).append('‬');
        }
        if(z) {
            ((SpannableStringBuilder)charSequence1).append(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(charSequence0, (z1 ? TextDirectionHeuristicsCompat.Vi : TextDirectionHeuristicsCompat.Vh)));
        }
        return charSequence1;
    }

    public String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, TextDirectionHeuristicCompat textDirectionHeuristicCompat0) {
    }

    public String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, TextDirectionHeuristicCompat textDirectionHeuristicCompat0, boolean z) {
    }

    public static BidiFormatter getInstance() {
    }

    public static BidiFormatter getInstance(Locale locale0) {
    }

    public static BidiFormatter getInstance(boolean z) {
    }

    public boolean getStereoReset() {
    }

    public boolean isRtl(CharSequence charSequence0) {
    }

    public boolean isRtl(String s) {
    }

    public boolean isRtlContext() {
    }

    public CharSequence unicodeWrap(CharSequence charSequence0) {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(charSequence0, this.UK, true);
    }

    public CharSequence unicodeWrap(CharSequence charSequence0, boolean z) {
    }

    public String unicodeWrap(String s) {
    }

    public String unicodeWrap(String s, boolean z) {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, this.UK, z);
    }
}


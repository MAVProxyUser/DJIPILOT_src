package androidx.core.text;

import android.os.Build.VERSION;
import android.text.PrecomputedText.Params;
import android.text.PrecomputedText;
import android.text.Spannable;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;

public class PrecomputedTextCompat implements Spannable {
    public static final class Params {
        public static class Builder {
            private final TextPaint Vc;
            private TextDirectionHeuristic Vd;
            private int Ve;
            private int Vf;

            public Builder(TextPaint textPaint0) {
            }

            public Builder Cccccccccc(int v) {
            }

            public Builder Ccccccccccc(int v) {
            }

            public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TextDirectionHeuristic textDirectionHeuristic0) {
                this.Vd = textDirectionHeuristic0;
                return this;
            }

            public Params gZ() {
            }
        }

        private final TextPaint Vc;
        private final TextDirectionHeuristic Vd;
        private final int Ve;
        private final int Vf;
        final PrecomputedText.Params Vg;

        public Params(PrecomputedText.Params precomputedText$Params0) {
            this.Vc = precomputedText$Params0.getTextPaint();
            this.Vd = precomputedText$Params0.getTextDirection();
            this.Ve = precomputedText$Params0.getBreakStrategy();
            this.Vf = precomputedText$Params0.getHyphenationFrequency();
            if(Build.VERSION.SDK_INT < 29) {
                precomputedText$Params0 = null;
            }
            this.Vg = precomputedText$Params0;
        }

        Params(TextPaint textPaint0, TextDirectionHeuristic textDirectionHeuristic0, int v, int v1) {
        }

        public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Params precomputedTextCompat$Params0) {
        }

        @Override
        public boolean equals(Object object0) {
        }

        public int getBreakStrategy() {
        }

        public int getHyphenationFrequency() {
        }

        public TextDirectionHeuristic getTextDirection() {
        }

        public TextPaint getTextPaint() {
        }

        @Override
        public int hashCode() {
        }

        @Override
        public String toString() {
        }
    }

    static class PrecomputedTextFutureTask extends FutureTask {
        static class PrecomputedTextCallback implements Callable {
            private Params UZ;
            private CharSequence dI;

            PrecomputedTextCallback(Params precomputedTextCompat$Params0, CharSequence charSequence0) {
                this.UZ = precomputedTextCompat$Params0;
                this.dI = charSequence0;
            }

            @Override
            public Object call() throws Exception {
            }

            public PrecomputedTextCompat ha() throws Exception {
                return PrecomputedTextCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dI, this.UZ);
            }
        }

        PrecomputedTextFutureTask(Params precomputedTextCompat$Params0, CharSequence charSequence0) {
            super(new PrecomputedTextCallback(precomputedTextCompat$Params0, charSequence0));
        }
    }

    private static final char UW;
    private static Executor UX;
    private final Spannable UY;
    private final Params UZ;
    private final int[] Va;
    private final PrecomputedText Vb;
    private static final Object sLock;

    static {
    }

    private PrecomputedTextCompat(PrecomputedText precomputedText0, Params precomputedTextCompat$Params0) {
    }

    private PrecomputedTextCompat(CharSequence charSequence0, Params precomputedTextCompat$Params0, int[] arr_v) {
    }

    public static PrecomputedTextCompat Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, Params precomputedTextCompat$Params0) {
    }

    public static Future Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, Params precomputedTextCompat$Params0, Executor executor0) {
    }

    @Override
    public char charAt(int v) {
    }

    public PrecomputedText gX() {
    }

    public Params gY() {
        return this.UZ;
    }

    public int getParagraphCount() {
    }

    public int getParagraphEnd(int v) {
    }

    public int getParagraphStart(int v) {
    }

    @Override  // android.text.Spanned
    public int getSpanEnd(Object object0) {
    }

    @Override  // android.text.Spanned
    public int getSpanFlags(Object object0) {
        return this.UY.getSpanFlags(object0);
    }

    @Override  // android.text.Spanned
    public int getSpanStart(Object object0) {
    }

    @Override  // android.text.Spanned
    public Object[] getSpans(int v, int v1, Class class0) {
    }

    @Override
    public int length() {
        return this.UY.length();
    }

    @Override  // android.text.Spanned
    public int nextSpanTransition(int v, int v1, Class class0) {
        return this.UY.nextSpanTransition(v, v1, class0);
    }

    @Override  // android.text.Spannable
    public void removeSpan(Object object0) {
    }

    @Override  // android.text.Spannable
    public void setSpan(Object object0, int v, int v1, int v2) {
    }

    @Override
    public CharSequence subSequence(int v, int v1) {
        return this.UY.subSequence(v, v1);
    }

    @Override
    public String toString() {
    }
}


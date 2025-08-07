package androidx.core.text;

public final class TextDirectionHeuristicsCompat {
    static class AnyStrong implements TextDirectionAlgorithm {
        private final boolean Vn;
        static final AnyStrong Vo;

        static {
            AnyStrong.Vo = new AnyStrong(true);
        }

        private AnyStrong(boolean z) {
            this.Vn = z;
        }

        @Override  // androidx.core.text.TextDirectionHeuristicsCompat$TextDirectionAlgorithm
        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, int v, int v1) {
        }
    }

    static class FirstStrong implements TextDirectionAlgorithm {
        static final FirstStrong Vp;

        static {
        }

        @Override  // androidx.core.text.TextDirectionHeuristicsCompat$TextDirectionAlgorithm
        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, int v, int v1) {
        }
    }

    interface TextDirectionAlgorithm {
        int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence arg1, int arg2, int arg3);
    }

    static abstract class TextDirectionHeuristicImpl implements TextDirectionHeuristicCompat {
        private final TextDirectionAlgorithm Vq;

        TextDirectionHeuristicImpl(TextDirectionAlgorithm textDirectionHeuristicsCompat$TextDirectionAlgorithm0) {
            this.Vq = textDirectionHeuristicsCompat$TextDirectionAlgorithm0;
        }

        private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, int v, int v1) {
        }

        protected abstract boolean hb();

        @Override  // androidx.core.text.TextDirectionHeuristicCompat
        public boolean isRtl(CharSequence charSequence0, int v, int v1) {
            if(charSequence0 != null && v >= 0 && v1 >= 0 && charSequence0.length() - v1 >= v) {
                return this.Vq == null ? this.hb() : this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(charSequence0, v, v1);
            }
            throw new IllegalArgumentException();
        }

        @Override  // androidx.core.text.TextDirectionHeuristicCompat
        public boolean isRtl(char[] arr_c, int v, int v1) {
        }
    }

    static class TextDirectionHeuristicInternal extends TextDirectionHeuristicImpl {
        private final boolean Vr;

        TextDirectionHeuristicInternal(TextDirectionAlgorithm textDirectionHeuristicsCompat$TextDirectionAlgorithm0, boolean z) {
            super(textDirectionHeuristicsCompat$TextDirectionAlgorithm0);
            this.Vr = z;
        }

        @Override  // androidx.core.text.TextDirectionHeuristicsCompat$TextDirectionHeuristicImpl
        protected boolean hb() {
        }
    }

    static class TextDirectionHeuristicLocale extends TextDirectionHeuristicImpl {
        static final TextDirectionHeuristicLocale Vs;

        static {
        }

        @Override  // androidx.core.text.TextDirectionHeuristicsCompat$TextDirectionHeuristicImpl
        protected boolean hb() {
        }
    }

    private static final int STATE_FALSE;
    private static final int STATE_TRUE;
    private static final int STATE_UNKNOWN;
    public static final TextDirectionHeuristicCompat Vh;
    public static final TextDirectionHeuristicCompat Vi;
    public static final TextDirectionHeuristicCompat Vj;
    public static final TextDirectionHeuristicCompat Vk;
    public static final TextDirectionHeuristicCompat Vl;
    public static final TextDirectionHeuristicCompat Vm;

    static {
    }

    static int Cccccccc(int v) {
    }

    static int Ccccccccc(int v) {
    }
}


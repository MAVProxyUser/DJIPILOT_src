package me.zhanghai.android.materialprogressbar;

import android.graphics.Path;
import android.view.animation.Interpolator;
import androidx.core.view.animation.PathInterpolatorCompat;

class Interpolators {
    public static class INDETERMINATE_HORIZONTAL_RECT1_SCALE_X {
        public static final Interpolator INSTANCE;
        private static final Path PATH_INDETERMINATE_HORIZONTAL_RECT1_SCALE_X;

        static {
        }
    }

    public static class INDETERMINATE_HORIZONTAL_RECT1_TRANSLATE_X {
        public static final Interpolator INSTANCE;
        private static final Path PATH_INDETERMINATE_HORIZONTAL_RECT1_TRANSLATE_X;

        static {
        }
    }

    public static class INDETERMINATE_HORIZONTAL_RECT2_SCALE_X {
        public static final Interpolator INSTANCE;
        private static final Path PATH_INDETERMINATE_HORIZONTAL_RECT2_SCALE_X;

        static {
            INDETERMINATE_HORIZONTAL_RECT2_SCALE_X.PATH_INDETERMINATE_HORIZONTAL_RECT2_SCALE_X = new Path();
            INDETERMINATE_HORIZONTAL_RECT2_SCALE_X.PATH_INDETERMINATE_HORIZONTAL_RECT2_SCALE_X.moveTo(0.0f, 0.0f);
            INDETERMINATE_HORIZONTAL_RECT2_SCALE_X.PATH_INDETERMINATE_HORIZONTAL_RECT2_SCALE_X.cubicTo(0.068343f, 0.019926f, 0.192203f, 0.158554f, 0.333333f, 0.349262f);
            INDETERMINATE_HORIZONTAL_RECT2_SCALE_X.PATH_INDETERMINATE_HORIZONTAL_RECT2_SCALE_X.cubicTo(0.384104f, 0.414779f, 0.549458f, 0.68136f, 0.666667f, 0.6828f);
            INDETERMINATE_HORIZONTAL_RECT2_SCALE_X.PATH_INDETERMINATE_HORIZONTAL_RECT2_SCALE_X.cubicTo(0.752586f, 0.681796f, 0.737254f, 0.878896f, 1.0f, 1.0f);
            INDETERMINATE_HORIZONTAL_RECT2_SCALE_X.INSTANCE = PathInterpolatorCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(INDETERMINATE_HORIZONTAL_RECT2_SCALE_X.PATH_INDETERMINATE_HORIZONTAL_RECT2_SCALE_X);
        }
    }

    public static class INDETERMINATE_HORIZONTAL_RECT2_TRANSLATE_X {
        public static final Interpolator INSTANCE;
        private static final Path PATH_INDETERMINATE_HORIZONTAL_RECT2_TRANSLATE_X;

        static {
            INDETERMINATE_HORIZONTAL_RECT2_TRANSLATE_X.PATH_INDETERMINATE_HORIZONTAL_RECT2_TRANSLATE_X = new Path();
            INDETERMINATE_HORIZONTAL_RECT2_TRANSLATE_X.PATH_INDETERMINATE_HORIZONTAL_RECT2_TRANSLATE_X.moveTo(0.0f, 0.0f);
            INDETERMINATE_HORIZONTAL_RECT2_TRANSLATE_X.PATH_INDETERMINATE_HORIZONTAL_RECT2_TRANSLATE_X.cubicTo(0.0375f, 0.0f, 0.128765f, 0.089538f, 0.25f, 0.218554f);
            INDETERMINATE_HORIZONTAL_RECT2_TRANSLATE_X.PATH_INDETERMINATE_HORIZONTAL_RECT2_TRANSLATE_X.cubicTo(0.32241f, 0.295611f, 0.436667f, 0.417591f, 0.483333f, 0.489826f);
            INDETERMINATE_HORIZONTAL_RECT2_TRANSLATE_X.PATH_INDETERMINATE_HORIZONTAL_RECT2_TRANSLATE_X.cubicTo(0.69f, 0.809723f, 0.793333f, 0.950016f, 1.0f, 1.0f);
            INDETERMINATE_HORIZONTAL_RECT2_TRANSLATE_X.INSTANCE = PathInterpolatorCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(INDETERMINATE_HORIZONTAL_RECT2_TRANSLATE_X.PATH_INDETERMINATE_HORIZONTAL_RECT2_TRANSLATE_X);
        }
    }

    public static class LINEAR {
        public static final Interpolator INSTANCE;

        static {
        }
    }

    public static class TRIM_PATH_END {
        public static final Interpolator INSTANCE;
        private static final Path PATH_TRIM_PATH_END;

        static {
        }
    }

    public static class TRIM_PATH_START {
        public static final Interpolator INSTANCE;
        private static final Path PATH_TRIM_PATH_START;

        static {
        }
    }

}


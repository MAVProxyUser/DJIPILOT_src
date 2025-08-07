package androidx.core.view;

import android.graphics.Rect;
import android.os.Build.VERSION;
import android.view.WindowInsets.Builder;
import android.view.WindowInsets;
import androidx.core.graphics.Insets;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;

public class WindowInsetsCompat {
    public static final class Builder {
        private final BuilderImpl YX;

        public Builder() {
            if(Build.VERSION.SDK_INT >= 29) {
                this.YX = new BuilderImpl29();
                return;
            }
            if(Build.VERSION.SDK_INT >= 20) {
                this.YX = new BuilderImpl20();
                return;
            }
            this.YX = new BuilderImpl();
        }

        public Builder(WindowInsetsCompat windowInsetsCompat0) {
            if(Build.VERSION.SDK_INT >= 29) {
                this.YX = new BuilderImpl29(windowInsetsCompat0);
                return;
            }
            if(Build.VERSION.SDK_INT >= 20) {
                this.YX = new BuilderImpl20(windowInsetsCompat0);
                return;
            }
            this.YX = new BuilderImpl(windowInsetsCompat0);
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Insets insets0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Insets insets0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Insets insets0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Insets insets0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Insets insets0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DisplayCutoutCompat displayCutoutCompat0) {
        }

        public WindowInsetsCompat hK() {
            return this.YX.hK();
        }
    }

    static class BuilderImpl20 extends BuilderImpl {
        private static Field YZ;
        private static boolean Za;
        private static boolean Zb;
        private WindowInsets Zc;
        private static Constructor sConstructor;

        static {
        }

        BuilderImpl20() {
        }

        BuilderImpl20(WindowInsetsCompat windowInsetsCompat0) {
        }

        @Override  // androidx.core.view.WindowInsetsCompat$BuilderImpl
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Insets insets0) {
        }

        @Override  // androidx.core.view.WindowInsetsCompat$BuilderImpl
        WindowInsetsCompat hK() {
        }

        private static WindowInsets hL() {
        }
    }

    static class BuilderImpl29 extends BuilderImpl {
        final WindowInsets.Builder Zd;

        BuilderImpl29() {
        }

        BuilderImpl29(WindowInsetsCompat windowInsetsCompat0) {
        }

        @Override  // androidx.core.view.WindowInsetsCompat$BuilderImpl
        void Wwwwwwwwwwwwwwwwwwwwwwww(Insets insets0) {
        }

        @Override  // androidx.core.view.WindowInsetsCompat$BuilderImpl
        void Wwwwwwwwwwwwwwwwwwwwwwwww(Insets insets0) {
        }

        @Override  // androidx.core.view.WindowInsetsCompat$BuilderImpl
        void Wwwwwwwwwwwwwwwwwwwwwwwwww(Insets insets0) {
        }

        @Override  // androidx.core.view.WindowInsetsCompat$BuilderImpl
        void Wwwwwwwwwwwwwwwwwwwwwwwwwww(Insets insets0) {
        }

        @Override  // androidx.core.view.WindowInsetsCompat$BuilderImpl
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Insets insets0) {
        }

        @Override  // androidx.core.view.WindowInsetsCompat$BuilderImpl
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DisplayCutoutCompat displayCutoutCompat0) {
        }

        @Override  // androidx.core.view.WindowInsetsCompat$BuilderImpl
        WindowInsetsCompat hK() {
        }
    }

    static class BuilderImpl {
        private final WindowInsetsCompat YY;

        BuilderImpl() {
        }

        BuilderImpl(WindowInsetsCompat windowInsetsCompat0) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwww(Insets insets0) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwww(Insets insets0) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwww(Insets insets0) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwww(Insets insets0) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Insets insets0) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DisplayCutoutCompat displayCutoutCompat0) {
        }

        WindowInsetsCompat hK() {
        }
    }

    static class Impl20 extends Impl {
        final WindowInsets Zf;
        private Insets Zg;

        Impl20(WindowInsetsCompat windowInsetsCompat0, WindowInsets windowInsets0) {
        }

        Impl20(WindowInsetsCompat windowInsetsCompat0, Impl20 windowInsetsCompat$Impl200) {
            this(windowInsetsCompat0, new WindowInsets(windowInsetsCompat$Impl200.Zf));
        }

        @Override  // androidx.core.view.WindowInsetsCompat$Impl
        WindowInsetsCompat Wwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, int v2, int v3) {
            Builder windowInsetsCompat$Builder0 = new Builder(WindowInsetsCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.Zf));
            windowInsetsCompat$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WindowInsetsCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.hE(), v, v1, v2, v3));
            windowInsetsCompat$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(WindowInsetsCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.hF(), v, v1, v2, v3));
            return windowInsetsCompat$Builder0.hK();
        }

        @Override  // androidx.core.view.WindowInsetsCompat$Impl
        final Insets hE() {
            if(this.Zg == null) {
                this.Zg = Insets.Wwwwwwwwwwwwwwwwwwwwwwwwww(this.Zf.getSystemWindowInsetLeft(), this.Zf.getSystemWindowInsetTop(), this.Zf.getSystemWindowInsetRight(), this.Zf.getSystemWindowInsetBottom());
            }
            return this.Zg;
        }

        @Override  // androidx.core.view.WindowInsetsCompat$Impl
        boolean isRound() {
        }
    }

    static class Impl21 extends Impl20 {
        private Insets Zh;

        Impl21(WindowInsetsCompat windowInsetsCompat0, WindowInsets windowInsets0) {
        }

        Impl21(WindowInsetsCompat windowInsetsCompat0, Impl21 windowInsetsCompat$Impl210) {
        }

        @Override  // androidx.core.view.WindowInsetsCompat$Impl
        WindowInsetsCompat hA() {
        }

        @Override  // androidx.core.view.WindowInsetsCompat$Impl
        WindowInsetsCompat hB() {
        }

        @Override  // androidx.core.view.WindowInsetsCompat$Impl
        final Insets hF() {
        }

        @Override  // androidx.core.view.WindowInsetsCompat$Impl
        boolean isConsumed() {
        }
    }

    static class Impl28 extends Impl21 {
        Impl28(WindowInsetsCompat windowInsetsCompat0, WindowInsets windowInsets0) {
        }

        Impl28(WindowInsetsCompat windowInsetsCompat0, Impl28 windowInsetsCompat$Impl280) {
        }

        @Override  // androidx.core.view.WindowInsetsCompat$Impl
        public boolean equals(Object object0) {
        }

        @Override  // androidx.core.view.WindowInsetsCompat$Impl
        DisplayCutoutCompat hC() {
        }

        @Override  // androidx.core.view.WindowInsetsCompat$Impl
        WindowInsetsCompat hD() {
        }

        @Override  // androidx.core.view.WindowInsetsCompat$Impl
        public int hashCode() {
        }
    }

    static class Impl29 extends Impl28 {
        private Insets Zi;
        private Insets Zj;
        private Insets Zk;

        Impl29(WindowInsetsCompat windowInsetsCompat0, WindowInsets windowInsets0) {
        }

        Impl29(WindowInsetsCompat windowInsetsCompat0, Impl29 windowInsetsCompat$Impl290) {
            super(windowInsetsCompat0, windowInsetsCompat$Impl290);
            this.Zi = null;
            this.Zj = null;
            this.Zk = null;
        }

        @Override  // androidx.core.view.WindowInsetsCompat$Impl20
        WindowInsetsCompat Wwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, int v2, int v3) {
        }

        @Override  // androidx.core.view.WindowInsetsCompat$Impl
        Insets hG() {
        }

        @Override  // androidx.core.view.WindowInsetsCompat$Impl
        Insets hH() {
        }

        @Override  // androidx.core.view.WindowInsetsCompat$Impl
        Insets hI() {
        }
    }

    static class Impl {
        final WindowInsetsCompat Ze;

        Impl(WindowInsetsCompat windowInsetsCompat0) {
            this.Ze = windowInsetsCompat0;
        }

        WindowInsetsCompat Wwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, int v2, int v3) {
        }

        @Override
        public boolean equals(Object object0) {
        }

        WindowInsetsCompat hA() {
        }

        WindowInsetsCompat hB() {
        }

        DisplayCutoutCompat hC() {
        }

        WindowInsetsCompat hD() {
        }

        Insets hE() {
        }

        Insets hF() {
        }

        Insets hG() {
        }

        Insets hH() {
        }

        Insets hI() {
            return this.hE();
        }

        @Override
        public int hashCode() {
        }

        boolean isConsumed() {
            return false;
        }

        boolean isRound() {
        }
    }

    private static final String TAG;
    public static final WindowInsetsCompat YV;
    private final Impl YW;

    static {
    }

    private WindowInsetsCompat(WindowInsets windowInsets0) {
    }

    public WindowInsetsCompat(WindowInsetsCompat windowInsetsCompat0) {
    }

    public WindowInsetsCompat Wwwwwwwwwwwwwwwwwwwww(Rect rect0) {
    }

    public WindowInsetsCompat Wwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, int v2, int v3) {
    }

    public WindowInsetsCompat Wwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, int v2, int v3) {
    }

    static Insets Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Insets insets0, int v, int v1, int v2, int v3) {
    }

    public static WindowInsetsCompat Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WindowInsets windowInsets0) {
    }

    public WindowInsetsCompat Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Insets insets0) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public int getStableInsetBottom() {
    }

    public int getStableInsetLeft() {
    }

    public int getStableInsetRight() {
        return this.hF().right;
    }

    public int getStableInsetTop() {
        return this.hF().top;
    }

    public int getSystemWindowInsetBottom() {
    }

    public int getSystemWindowInsetLeft() {
    }

    public int getSystemWindowInsetRight() {
    }

    public int getSystemWindowInsetTop() {
    }

    public WindowInsetsCompat hA() {
    }

    public WindowInsetsCompat hB() {
    }

    public DisplayCutoutCompat hC() {
        return this.YW.hC();
    }

    public WindowInsetsCompat hD() {
    }

    public Insets hE() {
    }

    public Insets hF() {
    }

    public Insets hG() {
    }

    public Insets hH() {
    }

    public Insets hI() {
    }

    public WindowInsets hJ() {
    }

    public boolean hasInsets() {
    }

    public boolean hasStableInsets() {
    }

    public boolean hasSystemWindowInsets() {
    }

    @Override
    public int hashCode() {
    }

    public boolean isConsumed() {
    }

    public boolean isRound() {
    }
}


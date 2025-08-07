package dji.ui.model.base;

public class Appearance {
    public static abstract class Builder {
        private int height;
        private int mLE;
        private int mLF;
        private int mLG;
        private int width;

        public Builder(Appearance appearance0) {
        }

        public Builder Va(int v) {
        }

        public Builder Vb(int v) {
        }

        public Builder Vc(int v) {
            this.width = v;
            return this;
        }

        public Builder Vd(int v) {
            this.height = v;
            return this;
        }

        public Builder Ve(int v) {
            this.mLG = v;
            return this;
        }

        static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder appearance$Builder0) {
            return appearance$Builder0.mLG;
        }

        static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder appearance$Builder0) {
            return appearance$Builder0.height;
        }

        static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder appearance$Builder0) {
            return appearance$Builder0.width;
        }

        static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder appearance$Builder0) {
            return appearance$Builder0.mLF;
        }

        static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder appearance$Builder0) {
        }

        public abstract Appearance eby();
    }

    private int height;
    private int mLE;
    private int mLF;
    private int mLG;
    private int width;

    public Appearance(int v) {
    }

    public Appearance(int v, int v1, int v2, int v3, int v4) {
    }

    protected Appearance(Builder appearance$Builder0) {
    }

    public int ebu() {
    }

    public int ebv() {
    }

    public int ebw() {
    }

    public Builder ebx() {

        class dji.ui.model.base.Appearance.1 extends Builder {
            final Appearance mLH;

            dji.ui.model.base.Appearance.1(Appearance appearance0, Appearance appearance1) {
            }

            @Override  // dji.ui.model.base.Appearance$Builder
            public Appearance eby() {
            }
        }

    }

    public int getHeight() {
    }

    public int getWidth() {
    }
}


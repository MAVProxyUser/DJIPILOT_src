package dji.ui.utils;

public class ConstrainedSvgPathParser extends SvgPathParser {
    public static class Builder {
        private int elO;
        private int elP;
        private int mSy;
        private int mSz;

        public Builder Vm(int v) {
        }

        public Builder Vn(int v) {
        }

        public Builder Vo(int v) {
            this.elO = v;
            return this;
        }

        public Builder Vp(int v) {
        }

        public ConstrainedSvgPathParser ech() {
            return new ConstrainedSvgPathParser(this.mSy, this.mSz, this.elO, this.elP, null);
        }
    }

    private int elO;
    private int elP;
    private int mSy;
    private int mSz;

    private ConstrainedSvgPathParser(int v, int v1, int v2, int v3) {
    }

    ConstrainedSvgPathParser(int v, int v1, int v2, int v3, dji.ui.utils.ConstrainedSvgPathParser.1 constrainedSvgPathParser$10) {
        this(v, v1, v2, v3);
    }

    @Override  // dji.ui.utils.SvgPathParser
    protected float dE(float f) {
    }

    @Override  // dji.ui.utils.SvgPathParser
    protected float dF(float f) {
    }

    class dji.ui.utils.ConstrainedSvgPathParser.1 {
    }

}


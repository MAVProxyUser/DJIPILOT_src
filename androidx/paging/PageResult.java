package androidx.paging;

import java.util.Collections;
import java.util.List;

class PageResult {
    static abstract class Receiver {
        public abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int arg1, PageResult arg2);

        public abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int arg1, Throwable arg2, boolean arg3);
    }

    @interface ResultType {
    }

    static final int APPEND;
    static final int PREPEND;
    static final int axA;
    public final List axB;
    public final int axC;
    public final int axD;
    public final int axE;
    private static final PageResult axx;
    private static final PageResult axy;
    static final int axz;

    static {
        PageResult.axx = new PageResult(Collections.emptyList(), 0);
        PageResult.axy = new PageResult(Collections.emptyList(), 0);
    }

    PageResult(List list0, int v) {
    }

    PageResult(List list0, int v, int v1, int v2) {
        this.axB = list0;
        this.axC = v;
        this.axD = v1;
        this.axE = v2;
    }

    public boolean isInvalid() {
    }

    static PageResult lM() {
        return PageResult.axx;
    }

    static PageResult lN() {
        return PageResult.axy;
    }

    @Override
    public String toString() {
        return "Result " + this.axC + ", " + this.axB + ", " + this.axD + ", offset " + this.axE;
    }
}


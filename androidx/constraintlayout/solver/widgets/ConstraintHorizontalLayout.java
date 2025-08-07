package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.LinearSystem;

public class ConstraintHorizontalLayout extends ConstraintWidgetContainer {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ContentAlignment extends Enum {
        public static final enum ContentAlignment BEGIN;
        public static final enum ContentAlignment BOTTOM;
        public static final enum ContentAlignment END;
        public static final enum ContentAlignment LEFT;
        public static final enum ContentAlignment MIDDLE;
        public static final enum ContentAlignment RIGHT;
        public static final enum ContentAlignment TOP;
        public static final enum ContentAlignment VERTICAL_MIDDLE;
        private static final ContentAlignment[] yN;

        static {
            ContentAlignment.BEGIN = new ContentAlignment("BEGIN", 0);
            ContentAlignment.MIDDLE = new ContentAlignment("MIDDLE", 1);
            ContentAlignment.END = new ContentAlignment("END", 2);
            ContentAlignment.TOP = new ContentAlignment("TOP", 3);
            ContentAlignment.VERTICAL_MIDDLE = new ContentAlignment("VERTICAL_MIDDLE", 4);
            ContentAlignment.BOTTOM = new ContentAlignment("BOTTOM", 5);
            ContentAlignment.LEFT = new ContentAlignment("LEFT", 6);
            ContentAlignment.RIGHT = new ContentAlignment("RIGHT", 7);
            ContentAlignment.yN = new ContentAlignment[]{ContentAlignment.BEGIN, ContentAlignment.MIDDLE, ContentAlignment.END, ContentAlignment.TOP, ContentAlignment.VERTICAL_MIDDLE, ContentAlignment.BOTTOM, ContentAlignment.LEFT, ContentAlignment.RIGHT};
        }

        private ContentAlignment(String s, int v) {
        }

        public static ContentAlignment valueOf(String s) {
        }

        public static ContentAlignment[] values() {
        }
    }

    private ContentAlignment yM;

    public ConstraintHorizontalLayout() {
    }

    public ConstraintHorizontalLayout(int v, int v1) {
    }

    public ConstraintHorizontalLayout(int v, int v1, int v2, int v3) {
    }

    @Override  // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LinearSystem linearSystem0) {
    }
}


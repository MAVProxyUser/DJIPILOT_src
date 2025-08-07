package androidx.customview.widget;

import android.graphics.Rect;
import java.util.ArrayList;
import java.util.Comparator;

class FocusStrategy {
    public interface BoundsAdapter {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object arg1, Rect arg2);
    }

    public interface CollectionAdapter {
        int Wwww(Object arg1);

        Object get(Object arg1, int arg2);
    }

    static class SequentialComparator implements Comparator {
        private final Rect adt;
        private final Rect adu;
        private final boolean adv;
        private final BoundsAdapter adw;

        SequentialComparator(boolean z, BoundsAdapter focusStrategy$BoundsAdapter0) {
        }

        @Override
        public int compare(Object object0, Object object1) {
        }
    }

    private static int Illllllllllllllllllllllllllll(int v, int v1) {
        return v * 13 * v + v1 * v1;
    }

    private static int Wwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Rect rect0, Rect rect1) {
    }

    private static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Rect rect0, Rect rect1) {
        switch(v) {
            case 17: {
                return rect0.left - rect1.left;
            }
            case 33: {
                return rect0.top - rect1.top;
            }
            case 66: {
                return rect1.right - rect0.right;
            }
            case 130: {
                return rect1.bottom - rect0.bottom;
            }
            default: {
                throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
        }
    }

    private static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Rect rect0, Rect rect1) {
    }

    private static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Rect rect0, Rect rect1) {
        switch(v) {
            case 17: {
                return rect0.left - rect1.right;
            }
            case 33: {
                return rect0.top - rect1.bottom;
            }
            case 66: {
                return rect1.left - rect0.right;
            }
            case 130: {
                return rect1.top - rect0.bottom;
            }
            default: {
                throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
        }
    }

    private static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Rect rect0, Rect rect1) {
    }

    private static Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, ArrayList arrayList0, boolean z) {
        int v = arrayList0.size();
        int v1 = object0 == null ? v : arrayList0.indexOf(object0);
        if(v1 - 1 >= 0) {
            return arrayList0.get(v1 - 1);
        }
        return !z || v <= 0 ? null : arrayList0.get(v - 1);
    }

    private static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Rect rect0, Rect rect1) {
    }

    private static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Rect rect0, Rect rect1, Rect rect2) {
    }

    public static Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, CollectionAdapter focusStrategy$CollectionAdapter0, BoundsAdapter focusStrategy$BoundsAdapter0, Object object1, int v, boolean z, boolean z1) {
    }

    public static Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, CollectionAdapter focusStrategy$CollectionAdapter0, BoundsAdapter focusStrategy$BoundsAdapter0, Object object1, Rect rect0, int v) {
    }

    private static Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, ArrayList arrayList0, boolean z) {
        int v = arrayList0.size();
        int v1 = object0 == null ? -1 : arrayList0.lastIndexOf(object0);
        if(v1 + 1 < v) {
            return arrayList0.get(v1 + 1);
        }
        return !z || v <= 0 ? null : arrayList0.get(0);
    }

    private static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Rect rect0, Rect rect1) {
    }

    private static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Rect rect0, Rect rect1, Rect rect2) {
    }

    private static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Rect rect0, Rect rect1, int v) {
    }
}


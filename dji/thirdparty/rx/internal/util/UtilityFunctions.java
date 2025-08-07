package dji.thirdparty.rx.internal.util;

import dji.thirdparty.rx.functions.Func0;
import dji.thirdparty.rx.functions.Func1;
import dji.thirdparty.rx.functions.Func2;
import dji.thirdparty.rx.functions.Func3;
import dji.thirdparty.rx.functions.Func4;
import dji.thirdparty.rx.functions.Func5;
import dji.thirdparty.rx.functions.Func6;
import dji.thirdparty.rx.functions.Func7;
import dji.thirdparty.rx.functions.Func8;
import dji.thirdparty.rx.functions.Func9;
import dji.thirdparty.rx.functions.FuncN;

public final class UtilityFunctions {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    static final class AlwaysFalse extends Enum implements Func1 {
        private static final AlwaysFalse[] $VALUES;
        public static final enum AlwaysFalse INSTANCE;

        static {
        }

        private AlwaysFalse(String s, int v) {
        }

        public Boolean call(Object object0) {
        }

        @Override  // dji.thirdparty.rx.functions.Func1
        public Object call(Object object0) {
            return this.call(object0);
        }

        public static AlwaysFalse valueOf(String s) {
        }

        public static AlwaysFalse[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    static final class AlwaysTrue extends Enum implements Func1 {
        private static final AlwaysTrue[] $VALUES;
        public static final enum AlwaysTrue INSTANCE;

        static {
            AlwaysTrue.INSTANCE = new AlwaysTrue("INSTANCE", 0);
            AlwaysTrue.$VALUES = new AlwaysTrue[]{AlwaysTrue.INSTANCE};
        }

        private AlwaysTrue(String s, int v) {
        }

        public Boolean call(Object object0) {
            return Boolean.valueOf(true);
        }

        @Override  // dji.thirdparty.rx.functions.Func1
        public Object call(Object object0) {
        }

        public static AlwaysTrue valueOf(String s) {
        }

        public static AlwaysTrue[] values() {
        }
    }

    static final class NullFunction implements Func0, Func1, Func2, Func3, Func4, Func5, Func6, Func7, Func8, Func9, FuncN {
        @Override  // dji.thirdparty.rx.functions.Func0
        public Object call() {
        }

        @Override  // dji.thirdparty.rx.functions.Func1
        public Object call(Object object0) {
        }

        @Override  // dji.thirdparty.rx.functions.Func2
        public Object call(Object object0, Object object1) {
        }

        @Override  // dji.thirdparty.rx.functions.Func3
        public Object call(Object object0, Object object1, Object object2) {
        }

        @Override  // dji.thirdparty.rx.functions.Func4
        public Object call(Object object0, Object object1, Object object2, Object object3) {
        }

        @Override  // dji.thirdparty.rx.functions.Func5
        public Object call(Object object0, Object object1, Object object2, Object object3, Object object4) {
        }

        @Override  // dji.thirdparty.rx.functions.Func6
        public Object call(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5) {
        }

        @Override  // dji.thirdparty.rx.functions.Func7
        public Object call(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5, Object object6) {
        }

        @Override  // dji.thirdparty.rx.functions.Func8
        public Object call(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5, Object object6, Object object7) {
        }

        @Override  // dji.thirdparty.rx.functions.Func9
        public Object call(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5, Object object6, Object object7, Object object8) {
        }

        @Override  // dji.thirdparty.rx.functions.FuncN
        public Object call(Object[] arr_object) {
            return null;
        }
    }

    private static final NullFunction NULL_FUNCTION;

    static {
    }

    public static Func1 alwaysFalse() {
    }

    public static Func1 alwaysTrue() {
    }

    public static Func1 identity() {

        final class dji.thirdparty.rx.internal.util.UtilityFunctions.1 implements Func1 {
            @Override  // dji.thirdparty.rx.functions.Func1
            public Object call(Object object0) {
                return object0;
            }
        }

    }

    public static NullFunction returnNull() {
    }
}


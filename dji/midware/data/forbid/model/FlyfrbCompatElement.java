package dji.midware.data.forbid.model;

public class FlyfrbCompatElement extends FlyForbidElement implements IBasicStaticDbTable {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class FlyfrbDbStrategy extends Enum {
        private static final FlyfrbDbStrategy[] $VALUES;
        public static final enum FlyfrbDbStrategy COMMON;
        public static final enum FlyfrbDbStrategy FOR_NEW_PRODUCT;
        public static final enum FlyfrbDbStrategy FOR_OLD_PRODUCT;
        int mValue;

        static {
            FlyfrbDbStrategy.FOR_OLD_PRODUCT = new FlyfrbDbStrategy("FOR_OLD_PRODUCT", 0, 0);
            FlyfrbDbStrategy.COMMON = new FlyfrbDbStrategy("COMMON", 1, 1);
            FlyfrbDbStrategy.FOR_NEW_PRODUCT = new FlyfrbDbStrategy("FOR_NEW_PRODUCT", 2, 2);
            FlyfrbDbStrategy.$VALUES = new FlyfrbDbStrategy[]{FlyfrbDbStrategy.FOR_OLD_PRODUCT, FlyfrbDbStrategy.COMMON, FlyfrbDbStrategy.FOR_NEW_PRODUCT};
        }

        private FlyfrbDbStrategy(String s, int v, int v1) {
            super(s, v);
            this.mValue = v1;
        }

        public int getValue() {
        }

        public static FlyfrbDbStrategy valueOf(String s) {
        }

        public static FlyfrbDbStrategy[] values() {
        }
    }

    public int source;

}


package kotlin.reflect;

public interface KProperty extends KCallable {
    public interface Accessor {
        KProperty esK();
    }

    public static final class DefaultImpls {
        public static void esL() {
        }

        public static void esM() {
        }
    }

    public interface Getter extends KFunction, Accessor {
    }

    Getter getGetter();

    boolean isConst();

    boolean isLateinit();
}


package kotlin.reflect;

import kotlin.Function;

public interface KFunction extends Function, KCallable {
    public static final class DefaultImpls {
        public static void esB() {
        }

        public static void esC() {
        }

        public static void esD() {
        }

        public static void esE() {
        }

        public static void esF() {
        }
    }

    boolean isExternal();

    boolean isInfix();

    boolean isInline();

    boolean isOperator();

    @Override  // kotlin.reflect.KCallable
    boolean isSuspend();
}


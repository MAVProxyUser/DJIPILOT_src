package kotlin.reflect;

import java.util.List;
import java.util.Map;

public interface KCallable extends KAnnotatedElement {
    public static final class DefaultImpls {
        public static void eqC() {
        }

        public static void eqH() {
        }

        public static void eqI() {
        }

        public static void eqJ() {
        }

        public static void eqK() {
        }

        public static void esB() {
        }
    }

    Object call(Object[] arg1);

    Object callBy(Map arg1);

    String getName();

    List getParameters();

    KType getReturnType();

    List getTypeParameters();

    KVisibility getVisibility();

    boolean isAbstract();

    boolean isFinal();

    boolean isOpen();

    boolean isSuspend();
}


package kotlin.reflect;

import java.util.Collection;
import java.util.List;

public interface KClass extends KAnnotatedElement, KClassifier, KDeclarationContainer {
    public static final class DefaultImpls {
        public static void eqC() {
        }

        public static void eqD() {
        }

        public static void eqF() {
        }

        public static void eqH() {
        }

        public static void eqI() {
        }

        public static void eqJ() {
        }

        public static void eqK() {
        }

        public static void eqL() {
        }

        public static void eqM() {
        }

        public static void eqO() {
        }

        public static void eqQ() {
        }

        public static void eqS() {
        }
    }

    Collection eqA();

    Object eqB();

    List eqE();

    List eqG();

    boolean eqN();

    boolean eqP();

    boolean eqR();

    boolean eqT();

    @Override
    boolean equals(Object arg1);

    @Override  // kotlin.reflect.KDeclarationContainer
    Collection eqy();

    Collection eqz();

    String getQualifiedName();

    String getSimpleName();

    List getTypeParameters();

    KVisibility getVisibility();

    @Override
    int hashCode();

    boolean isAbstract();

    boolean isFinal();

    boolean isInstance(Object arg1);

    boolean isOpen();

    boolean isSealed();
}


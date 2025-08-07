package kotlin.reflect;

import java.lang.annotation.Annotation;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;

final class TypeVariableImpl implements TypeVariable, TypeImpl {
    private final KTypeParameter nAE;

    public TypeVariableImpl(KTypeParameter kTypeParameter0) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public final Annotation[] esU() {
    }

    public final Annotation getAnnotation(Class class0) {
    }

    public final Annotation[] getAnnotations() {
    }

    @Override
    public Type[] getBounds() {
    }

    public final Annotation[] getDeclaredAnnotations() {
        return new Annotation[0];
    }

    @Override
    public GenericDeclaration getGenericDeclaration() {
    }

    @Override
    public String getName() {
    }

    @Override  // kotlin.reflect.TypeImpl
    public String getTypeName() {
    }

    @Override
    public int hashCode() {
    }

    @Override
    public String toString() {
        return this.getTypeName();
    }
}


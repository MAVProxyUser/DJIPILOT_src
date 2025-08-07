package kotlin.jvm.internal;

import kotlin.KotlinNothingValueException;
import kotlin.reflect.KDeclarationContainer;

public class LocalVariableReference extends PropertyReference0 {
    @Override  // kotlin.reflect.KProperty0
    public Object get() {
        LocalVariableReferencesKt.ery();
        throw new KotlinNothingValueException();
    }

    @Override  // kotlin.jvm.internal.CallableReference
    public KDeclarationContainer getOwner() {
    }
}


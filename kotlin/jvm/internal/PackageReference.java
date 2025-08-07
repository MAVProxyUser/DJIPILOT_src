package kotlin.jvm.internal;

import java.util.Collection;
import kotlin.jvm.KotlinReflectionNotSupportedError;

public final class PackageReference implements ClassBasedDeclarationContainer {
    private final String moduleName;
    private final Class nzb;

    public PackageReference(Class class0, String s) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override  // kotlin.jvm.internal.ClassBasedDeclarationContainer
    public Class eqx() {
    }

    @Override  // kotlin.reflect.KDeclarationContainer
    public Collection eqy() {
        throw new KotlinReflectionNotSupportedError();
    }

    @Override
    public int hashCode() {
        return this.eqx().hashCode();
    }

    @Override
    public String toString() {
    }
}


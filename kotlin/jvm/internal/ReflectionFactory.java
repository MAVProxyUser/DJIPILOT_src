package kotlin.jvm.internal;

import java.util.List;
import kotlin.reflect.KClass;
import kotlin.reflect.KClassifier;
import kotlin.reflect.KDeclarationContainer;
import kotlin.reflect.KFunction;
import kotlin.reflect.KMutableProperty0;
import kotlin.reflect.KMutableProperty1;
import kotlin.reflect.KMutableProperty2;
import kotlin.reflect.KProperty0;
import kotlin.reflect.KProperty1;
import kotlin.reflect.KProperty2;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeParameter;
import kotlin.reflect.KVariance;

public class ReflectionFactory {
    private static final String nzt;

    public KClass Illlllllll(Class class0) {
        return new ClassReference(class0);
    }

    public KClass Illlllllllll(Class class0) {
    }

    public KClass Wwwwwwwwwwwwwwwwwwwwwwwwww(Class class0, String s) {
    }

    public KDeclarationContainer Wwwwwwwwwwwwwwwwwwwwwwwwwww(Class class0, String s) {
    }

    public KClass Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Class class0, String s) {
    }

    public String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FunctionBase functionBase0) {
        String s = functionBase0.getClass().getGenericInterfaces()[0].toString();
        return s.startsWith("kotlin.jvm.functions.") ? s.substring(21) : s;
    }

    public String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Lambda lambda0) {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(lambda0);
    }

    public KFunction Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FunctionReference functionReference0) {
    }

    public KMutableProperty0 Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MutablePropertyReference0 mutablePropertyReference00) {
    }

    public KMutableProperty1 Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MutablePropertyReference1 mutablePropertyReference10) {
    }

    public KMutableProperty2 Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MutablePropertyReference2 mutablePropertyReference20) {
    }

    public KProperty0 Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PropertyReference0 propertyReference00) {
        return propertyReference00;
    }

    public KProperty1 Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PropertyReference1 propertyReference10) {
    }

    public KProperty2 Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PropertyReference2 propertyReference20) {
        return propertyReference20;
    }

    public KType Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(KClassifier kClassifier0, List list0, boolean z) {
        return new TypeReference(kClassifier0, list0, z);
    }

    public KTypeParameter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, String s, KVariance kVariance0, boolean z) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(KTypeParameter kTypeParameter0, List list0) {
        ((TypeParameterReference)kTypeParameter0).he(list0);
    }
}


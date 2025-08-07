package kotlin.jvm.internal;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import kotlin.collections.ArraysKt;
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
import kotlin.reflect.KTypeProjection;
import kotlin.reflect.KVariance;

public class Reflection {
    private static final ReflectionFactory nzq;
    static final String nzr;
    private static final KClass[] nzs;

    static {
    }

    public static KType Illlllll(Class class0) {
    }

    public static KType Illllllll(Class class0) {
        KClass kClass0 = Reflection.Illlllllll(class0);
        List list0 = Collections.emptyList();
        return Reflection.nzq.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(kClass0, list0, false);
    }

    public static KClass Illlllllll(Class class0) {
    }

    public static KDeclarationContainer Illllllllll(Class class0) {
    }

    public static KClass Illlllllllll(Class class0) {
        return Reflection.nzq.Illlllllllll(class0);
    }

    public static KClass Wwwwwwwwwwwwwwwwwwwwwwwwww(Class class0, String s) {
    }

    public static KDeclarationContainer Wwwwwwwwwwwwwwwwwwwwwwwwwww(Class class0, String s) {
        return Reflection.nzq.Wwwwwwwwwwwwwwwwwwwwwwwwwww(class0, s);
    }

    public static KClass Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Class class0, String s) {
    }

    public static KType Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Class class0, KTypeProjection kTypeProjection0) {
    }

    public static KType Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Class class0, KTypeProjection kTypeProjection0, KTypeProjection kTypeProjection1) {
        KClass kClass0 = Reflection.Illlllllll(class0);
        List list0 = Arrays.asList(new KTypeProjection[]{kTypeProjection0, kTypeProjection1});
        return Reflection.nzq.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(kClass0, list0, true);
    }

    public static KType Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Class class0, KTypeProjection[] arr_kTypeProjection) {
        KClass kClass0 = Reflection.Illlllllll(class0);
        List list0 = ArraysKt.Illllll(arr_kTypeProjection);
        return Reflection.nzq.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(kClass0, list0, true);
    }

    public static KType Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(KClassifier kClassifier0) {
        List list0 = Collections.emptyList();
        return Reflection.nzq.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(kClassifier0, list0, true);
    }

    public static KClass[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Class[] arr_class) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FunctionBase functionBase0) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Lambda lambda0) {
    }

    public static KFunction Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FunctionReference functionReference0) {
    }

    public static KMutableProperty0 Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MutablePropertyReference0 mutablePropertyReference00) {
    }

    public static KMutableProperty1 Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MutablePropertyReference1 mutablePropertyReference10) {
    }

    public static KMutableProperty2 Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MutablePropertyReference2 mutablePropertyReference20) {
    }

    public static KProperty0 Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PropertyReference0 propertyReference00) {
    }

    public static KProperty1 Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PropertyReference1 propertyReference10) {
    }

    public static KProperty2 Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PropertyReference2 propertyReference20) {
    }

    public static KType Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Class class0, KTypeProjection kTypeProjection0) {
    }

    public static KType Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Class class0, KTypeProjection kTypeProjection0, KTypeProjection kTypeProjection1) {
    }

    public static KType Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Class class0, KTypeProjection[] arr_kTypeProjection) {
    }

    public static KType Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(KClassifier kClassifier0) {
        List list0 = Collections.emptyList();
        return Reflection.nzq.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(kClassifier0, list0, false);
    }

    public static KTypeParameter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, String s, KVariance kVariance0, boolean z) {
        return Reflection.nzq.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(object0, s, kVariance0, z);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(KTypeParameter kTypeParameter0, KType kType0) {
        List list0 = Collections.singletonList(kType0);
        Reflection.nzq.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(kTypeParameter0, list0);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(KTypeParameter kTypeParameter0, KType[] arr_kType) {
        List list0 = ArraysKt.Illllll(arr_kType);
        Reflection.nzq.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(kTypeParameter0, list0);
    }
}


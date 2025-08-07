package kotlin.jvm.internal;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map.Entry;
import java.util.Map;
import kotlin.KotlinNothingValueException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function10;
import kotlin.jvm.functions.Function11;
import kotlin.jvm.functions.Function12;
import kotlin.jvm.functions.Function13;
import kotlin.jvm.functions.Function14;
import kotlin.jvm.functions.Function15;
import kotlin.jvm.functions.Function16;
import kotlin.jvm.functions.Function17;
import kotlin.jvm.functions.Function18;
import kotlin.jvm.functions.Function19;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function20;
import kotlin.jvm.functions.Function21;
import kotlin.jvm.functions.Function22;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.functions.Function7;
import kotlin.jvm.functions.Function8;
import kotlin.jvm.functions.Function9;
import kotlin.reflect.KClass;
import kotlin.reflect.KVisibility;
import kotlin.text.StringsKt;

public final class ClassReference implements ClassBasedDeclarationContainer, KClass {
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker0) {
        }

        public final String Illllllllllll(Class class0) {
        }

        public final String Illlllllllllll(Class class0) {
        }

        public final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, Class class0) {
        }
    }

    private final Class nzb;
    private static final Map nzc;
    private static final HashMap nzd;
    private static final HashMap nze;
    private static final HashMap nzf;
    private static final Map nzg;
    public static final Companion nzh;

    static {
        ClassReference.nzh = new Companion(null);
        int v = 0;
        Iterable iterable0 = CollectionsKt.listOf(new Class[]{Function0.class, Function1.class, Function2.class, Function3.class, Function4.class, Function5.class, Function6.class, Function7.class, Function8.class, Function9.class, Function10.class, Function11.class, Function12.class, Function13.class, Function14.class, Function15.class, Function16.class, Function17.class, Function18.class, Function19.class, Function20.class, Function21.class, Function22.class});
        Collection collection0 = new ArrayList(CollectionsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(iterable0, 10));
        for(Object object0: iterable0) {
            if(v < 0) {
                CollectionsKt.eoS();
            }
            collection0.add(TuplesKt.Kkk(((Class)object0), Integer.valueOf(v)));
            ++v;
        }
        ClassReference.nzc = MapsKt.Illllllllll(((List)collection0));
        HashMap hashMap0 = new HashMap();
        hashMap0.put("boolean", "kotlin.Boolean");
        hashMap0.put("char", "kotlin.Char");
        hashMap0.put("byte", "kotlin.Byte");
        hashMap0.put("short", "kotlin.Short");
        hashMap0.put("int", "kotlin.Int");
        hashMap0.put("float", "kotlin.Float");
        hashMap0.put("long", "kotlin.Long");
        hashMap0.put("double", "kotlin.Double");
        ClassReference.nzd = hashMap0;
        HashMap hashMap1 = new HashMap();
        hashMap1.put("java.lang.Boolean", "kotlin.Boolean");
        hashMap1.put("java.lang.Character", "kotlin.Char");
        hashMap1.put("java.lang.Byte", "kotlin.Byte");
        hashMap1.put("java.lang.Short", "kotlin.Short");
        hashMap1.put("java.lang.Integer", "kotlin.Int");
        hashMap1.put("java.lang.Float", "kotlin.Float");
        hashMap1.put("java.lang.Long", "kotlin.Long");
        hashMap1.put("java.lang.Double", "kotlin.Double");
        ClassReference.nze = hashMap1;
        HashMap hashMap2 = new HashMap();
        hashMap2.put("java.lang.Object", "kotlin.Any");
        hashMap2.put("java.lang.String", "kotlin.String");
        hashMap2.put("java.lang.CharSequence", "kotlin.CharSequence");
        hashMap2.put("java.lang.Throwable", "kotlin.Throwable");
        hashMap2.put("java.lang.Cloneable", "kotlin.Cloneable");
        hashMap2.put("java.lang.Number", "kotlin.Number");
        hashMap2.put("java.lang.Comparable", "kotlin.Comparable");
        hashMap2.put("java.lang.Enum", "kotlin.Enum");
        hashMap2.put("java.lang.annotation.Annotation", "kotlin.Annotation");
        hashMap2.put("java.lang.Iterable", "kotlin.collections.Iterable");
        hashMap2.put("java.util.Iterator", "kotlin.collections.Iterator");
        hashMap2.put("java.util.Collection", "kotlin.collections.Collection");
        hashMap2.put("java.util.List", "kotlin.collections.List");
        hashMap2.put("java.util.Set", "kotlin.collections.Set");
        hashMap2.put("java.util.ListIterator", "kotlin.collections.ListIterator");
        hashMap2.put("java.util.Map", "kotlin.collections.Map");
        hashMap2.put("java.util.Map$Entry", "kotlin.collections.Map.Entry");
        hashMap2.put("kotlin.jvm.internal.StringCompanionObject", "kotlin.String.Companion");
        hashMap2.put("kotlin.jvm.internal.EnumCompanionObject", "kotlin.Enum.Companion");
        hashMap2.putAll(ClassReference.nzd);
        hashMap2.putAll(ClassReference.nze);
        Collection collection1 = ClassReference.nzd.values();
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwww(collection1, "primitiveFqNames.values");
        for(Object object1: collection1) {
            Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwww(((String)object1), "kotlinName");
            Pair pair0 = TuplesKt.Kkk(("kotlin.jvm.internal." + StringsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((String)object1), '.', null, 2, null) + "CompanionObject"), ((String)object1) + ".Companion");
            hashMap2.put(pair0.getFirst(), pair0.getSecond());
        }
        for(Object object2: ClassReference.nzc.entrySet()) {
            hashMap2.put(((Class)((Map.Entry)object2).getKey()).getName(), "kotlin.Function" + ((Number)((Map.Entry)object2).getValue()).intValue());
        }
        ClassReference.nzf = hashMap2;
        Map map0 = new LinkedHashMap(MapsKt.XX(ClassReference.nzf.size()));
        for(Object object3: ClassReference.nzf.entrySet()) {
            map0.put(((Map.Entry)object3).getKey(), StringsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((String)((Map.Entry)object3).getValue()), '.', null, 2, null));
        }
        ClassReference.nzg = map0;
    }

    public ClassReference(Class class0) {
    }

    @Override  // kotlin.reflect.KClass
    public Collection eqA() {
    }

    @Override  // kotlin.reflect.KClass
    public Object eqB() {
    }

    public static void eqC() {
    }

    public static void eqD() {
    }

    @Override  // kotlin.reflect.KClass
    public List eqE() {
        this.eqU();
        throw new KotlinNothingValueException();
    }

    public static void eqF() {
    }

    @Override  // kotlin.reflect.KClass
    public List eqG() {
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

    @Override  // kotlin.reflect.KClass
    public boolean eqN() {
    }

    public static void eqO() {
    }

    @Override  // kotlin.reflect.KClass
    public boolean eqP() {
    }

    public static void eqQ() {
    }

    @Override  // kotlin.reflect.KClass
    public boolean eqR() {
    }

    public static void eqS() {
    }

    @Override  // kotlin.reflect.KClass
    public boolean eqT() {
        this.eqU();
        throw new KotlinNothingValueException();
    }

    private final Void eqU() {
    }

    public static final Map eqV() {
        return ClassReference.nzg;
    }

    public static final HashMap eqW() {
    }

    public static final Map eqX() {
        return ClassReference.nzc;
    }

    @Override  // kotlin.reflect.KClass
    public boolean equals(Object object0) {
    }

    @Override  // kotlin.jvm.internal.ClassBasedDeclarationContainer
    public Class eqx() {
    }

    @Override  // kotlin.reflect.KClass, kotlin.reflect.KDeclarationContainer
    public Collection eqy() {
    }

    @Override  // kotlin.reflect.KClass
    public Collection eqz() {
    }

    @Override  // kotlin.reflect.KAnnotatedElement
    public List getAnnotations() {
    }

    @Override  // kotlin.reflect.KClass
    public String getQualifiedName() {
    }

    @Override  // kotlin.reflect.KClass
    public String getSimpleName() {
    }

    @Override  // kotlin.reflect.KClass
    public List getTypeParameters() {
    }

    @Override  // kotlin.reflect.KClass
    public KVisibility getVisibility() {
        this.eqU();
        throw new KotlinNothingValueException();
    }

    @Override  // kotlin.reflect.KClass
    public int hashCode() {
    }

    @Override  // kotlin.reflect.KClass
    public boolean isAbstract() {
        this.eqU();
        throw new KotlinNothingValueException();
    }

    @Override  // kotlin.reflect.KClass
    public boolean isFinal() {
    }

    @Override  // kotlin.reflect.KClass
    public boolean isInstance(Object object0) {
        Class class0 = this.eqx();
        return ClassReference.nzh.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(object0, class0);
    }

    @Override  // kotlin.reflect.KClass
    public boolean isOpen() {
    }

    @Override  // kotlin.reflect.KClass
    public boolean isSealed() {
    }

    @Override
    public String toString() {
    }
}


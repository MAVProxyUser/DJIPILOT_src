package kotlin.jvm.internal;

import java.io.ObjectStreamException;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.jvm.KotlinReflectionNotSupportedError;
import kotlin.reflect.KCallable;
import kotlin.reflect.KDeclarationContainer;
import kotlin.reflect.KType;
import kotlin.reflect.KVisibility;

public abstract class CallableReference implements Serializable, KCallable {
    static class NoReceiver implements Serializable {
        private static final NoReceiver nyY;

        static {
        }

        static NoReceiver eqt() {
        }

        private Object readResolve() throws ObjectStreamException {
        }
    }

    public static final Object NO_RECEIVER;
    private final boolean isTopLevel;
    private final String name;
    private transient KCallable nyX;
    private final Class owner;
    protected final Object receiver;
    private final String signature;

    static {
    }

    public CallableReference() {
        this(CallableReference.NO_RECEIVER);
    }

    protected CallableReference(Object object0) {
    }

    protected CallableReference(Object object0, Class class0, String s, String s1, boolean z) {
        this.receiver = object0;
        this.owner = class0;
        this.name = s;
        this.signature = s1;
        this.isTopLevel = z;
    }

    @Override  // kotlin.reflect.KCallable
    public Object call(Object[] arr_object) {
    }

    @Override  // kotlin.reflect.KCallable
    public Object callBy(Map map0) {
    }

    public KCallable compute() {
    }

    protected abstract KCallable eqr();

    protected KCallable eqs() {
        KCallable kCallable0 = this.compute();
        if(kCallable0 != this) {
            return kCallable0;
        }
        throw new KotlinReflectionNotSupportedError();
    }

    @Override  // kotlin.reflect.KAnnotatedElement
    public List getAnnotations() {
    }

    public Object getBoundReceiver() {
    }

    @Override  // kotlin.reflect.KCallable
    public String getName() {
    }

    public KDeclarationContainer getOwner() {
        Class class0 = this.owner;
        if(class0 == null) {
            return null;
        }
        return this.isTopLevel ? Reflection.Illllllllll(class0) : Reflection.Illlllllll(class0);
    }

    @Override  // kotlin.reflect.KCallable
    public List getParameters() {
    }

    @Override  // kotlin.reflect.KCallable
    public KType getReturnType() {
    }

    public String getSignature() {
    }

    @Override  // kotlin.reflect.KCallable
    public List getTypeParameters() {
    }

    @Override  // kotlin.reflect.KCallable
    public KVisibility getVisibility() {
    }

    @Override  // kotlin.reflect.KCallable
    public boolean isAbstract() {
    }

    @Override  // kotlin.reflect.KCallable
    public boolean isFinal() {
    }

    @Override  // kotlin.reflect.KCallable
    public boolean isOpen() {
    }

    @Override  // kotlin.reflect.KCallable
    public boolean isSuspend() {
    }
}


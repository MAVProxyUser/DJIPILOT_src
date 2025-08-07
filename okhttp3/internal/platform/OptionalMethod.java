package okhttp3.internal.platform;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

class OptionalMethod {
    private final String methodName;
    private final Class[] methodParams;
    private final Class returnType;

    OptionalMethod(Class class0, String s, Class[] arr_class) {
    }

    private Method getMethod(Class class0) {
    }

    private static Method getPublicMethod(Class class0, String s, Class[] arr_class) {
        Method method0;
        try {
            method0 = class0.getMethod(s, arr_class);
        }
        catch(NoSuchMethodException unused_ex) {
            return null;
        }
        try {
            return (method0.getModifiers() & 1) == 0 ? null : method0;
        }
        catch(NoSuchMethodException unused_ex) {
            return method0;
        }
    }

    public Object invoke(Object object0, Object[] arr_object) throws InvocationTargetException {
    }

    public Object invokeOptional(Object object0, Object[] arr_object) throws InvocationTargetException {
    }

    public Object invokeOptionalWithoutCheckedException(Object object0, Object[] arr_object) {
    }

    public Object invokeWithoutCheckedException(Object object0, Object[] arr_object) {
    }

    public boolean isSupported(Object object0) {
        return this.getMethod(object0.getClass()) != null;
    }
}


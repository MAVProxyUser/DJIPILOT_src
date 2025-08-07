package dji.thirdparty.okhttp3.internal.platform;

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
    }

    public Object invoke(Object object0, Object[] arr_object) throws InvocationTargetException {
    }

    public Object invokeOptional(Object object0, Object[] arr_object) throws InvocationTargetException {
    }

    public Object invokeOptionalWithoutCheckedException(Object object0, Object[] arr_object) {
    }

    public Object invokeWithoutCheckedException(Object object0, Object[] arr_object) {
        try {
            return this.invoke(object0, arr_object);
        }
        catch(InvocationTargetException invocationTargetException0) {
            Throwable throwable0 = invocationTargetException0.getTargetException();
            if((throwable0 instanceof RuntimeException)) {
                throw (RuntimeException)throwable0;
            }
            AssertionError assertionError0 = new AssertionError("Unexpected exception");
            assertionError0.initCause(throwable0);
            throw assertionError0;
        }
    }

    public boolean isSupported(Object object0) {
    }
}


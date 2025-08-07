package com.facebook.stetho.inspector.elements.android;

import com.facebook.stetho.common.LogUtil;
import com.facebook.stetho.common.Util;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.List;

public class MethodInvoker {
    static class BooleanMethodInvoker extends TypedMethodInvoker {
        Boolean convertArgument(String s) {
            return Boolean.valueOf(Boolean.parseBoolean(s));
        }

        @Override  // com.facebook.stetho.inspector.elements.android.MethodInvoker$TypedMethodInvoker
        Object convertArgument(String s) {
        }
    }

    static class CharSequenceMethodInvoker extends TypedMethodInvoker {
        CharSequence convertArgument(String s) {
        }

        @Override  // com.facebook.stetho.inspector.elements.android.MethodInvoker$TypedMethodInvoker
        Object convertArgument(String s) {
        }
    }

    static class FloatMethodInvoker extends TypedMethodInvoker {
        FloatMethodInvoker() {
            super(Float.TYPE);
        }

        Float convertArgument(String s) {
        }

        @Override  // com.facebook.stetho.inspector.elements.android.MethodInvoker$TypedMethodInvoker
        Object convertArgument(String s) {
        }
    }

    static class IntegerMethodInvoker extends TypedMethodInvoker {
        IntegerMethodInvoker() {
            super(Integer.TYPE);
        }

        Integer convertArgument(String s) {
        }

        @Override  // com.facebook.stetho.inspector.elements.android.MethodInvoker$TypedMethodInvoker
        Object convertArgument(String s) {
            return this.convertArgument(s);
        }
    }

    static class StringMethodInvoker extends TypedMethodInvoker {
        StringMethodInvoker() {
            super(String.class);
        }

        @Override  // com.facebook.stetho.inspector.elements.android.MethodInvoker$TypedMethodInvoker
        Object convertArgument(String s) {
        }

        String convertArgument(String s) {
            return s;
        }
    }

    static abstract class TypedMethodInvoker {
        private final Class mArgType;

        TypedMethodInvoker(Class class0) {
        }

        abstract Object convertArgument(String arg1);

        boolean invoke(Object object0, String s, String s1) {
            try {
                object0.getClass().getMethod(s, this.mArgType).invoke(object0, this.convertArgument(s1));
                return true;
            }
            catch(NoSuchMethodException unused_ex) {
                return false;
            }
            catch(InvocationTargetException invocationTargetException0) {
            }
            catch(IllegalAccessException illegalAccessException0) {
                LogUtil.w(("IllegalAccessException: " + illegalAccessException0.getMessage()));
                return false;
            }
            catch(IllegalArgumentException illegalArgumentException0) {
                LogUtil.w(("IllegalArgumentException: " + illegalArgumentException0.getMessage()));
                return false;
            }
            LogUtil.w(("InvocationTargetException: " + invocationTargetException0.getMessage()));
            return false;
        }
    }

    private static final List invokers;

    static {
        MethodInvoker.invokers = Arrays.asList(new TypedMethodInvoker[]{new StringMethodInvoker(), new CharSequenceMethodInvoker(), new IntegerMethodInvoker(), new FloatMethodInvoker(), new BooleanMethodInvoker()});
    }

    public void invoke(Object object0, String s, String s1) {
        Util.throwIfNull(object0, s, s1);
        int v = MethodInvoker.invokers.size();
        for(int v1 = 0; v1 < v; ++v1) {
            if(((TypedMethodInvoker)MethodInvoker.invokers.get(v1)).invoke(object0, s, s1)) {
                return;
            }
        }
        LogUtil.w(("Method with name " + s + " not found for any of the MethodInvoker supported argument types."));
    }
}


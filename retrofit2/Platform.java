package retrofit2;

import android.os.Handler;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.concurrent.Executor;
import javax.annotation.Nullable;

class Platform {
    static class Android extends Platform {
        static class MainThreadExecutor implements Executor {
            private final Handler handler;

            @Override
            public void execute(Runnable runnable0) {
            }
        }

        @Override  // retrofit2.Platform
        Factory defaultCallAdapterFactory(@Nullable Executor executor0) {
            if(executor0 != null) {
                return new ExecutorCallAdapterFactory(executor0);
            }
            throw new AssertionError();
        }

        @Override  // retrofit2.Platform
        public Executor defaultCallbackExecutor() {
        }
    }

    static class Java8 extends Platform {
        @Override  // retrofit2.Platform
        Object invokeDefaultMethod(Method method0, Class class0, Object object0, @Nullable Object[] arr_object) throws Throwable {
            Constructor constructor0 = MethodHandles.Lookup.class.getDeclaredConstructor(Class.class, Integer.TYPE);
            constructor0.setAccessible(true);
            return ((MethodHandles.Lookup)constructor0.newInstance(class0, ((int)-1))).unreflectSpecial(method0, class0).bindTo(object0).invokeWithArguments(arr_object);
        }

        @Override  // retrofit2.Platform
        boolean isDefaultMethod(Method method0) {
        }
    }

    private static final Platform PLATFORM;

    static {
    }

    Factory defaultCallAdapterFactory(Executor executor0) {
    }

    @Nullable
    Executor defaultCallbackExecutor() {
        return null;
    }

    private static Platform findPlatform() {
    }

    static Platform get() {
    }

    Object invokeDefaultMethod(Method method0, Class class0, Object object0, Object[] arr_object) throws Throwable {
    }

    boolean isDefaultMethod(Method method0) {
    }
}


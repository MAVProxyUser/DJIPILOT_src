package dji.thirdparty.retrofit2;

import android.os.Handler;
import java.lang.reflect.Method;
import java.util.concurrent.Executor;

class Platform {
    static class Android extends Platform {
        static class MainThreadExecutor implements Executor {
            private final Handler handler;

            @Override
            public void execute(Runnable runnable0) {
            }
        }

        @Override  // dji.thirdparty.retrofit2.Platform
        Factory defaultCallAdapterFactory(Executor executor0) {
        }

        @Override  // dji.thirdparty.retrofit2.Platform
        public Executor defaultCallbackExecutor() {
        }
    }

    static class Java8 extends Platform {
        @Override  // dji.thirdparty.retrofit2.Platform
        Object invokeDefaultMethod(Method method0, Class class0, Object object0, Object[] arr_object) throws Throwable {
        }

        @Override  // dji.thirdparty.retrofit2.Platform
        boolean isDefaultMethod(Method method0) {
        }
    }

    private static final Platform PLATFORM;

    static {
        Platform.PLATFORM = Platform.findPlatform();
    }

    Factory defaultCallAdapterFactory(Executor executor0) {
        return executor0 != null ? new ExecutorCallAdapterFactory(executor0) : DefaultCallAdapterFactory.INSTANCE;
    }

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


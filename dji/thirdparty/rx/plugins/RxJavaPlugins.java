package dji.thirdparty.rx.plugins;

import java.util.Properties;
import java.util.concurrent.atomic.AtomicReference;

public class RxJavaPlugins {
    static final RxJavaErrorHandler DEFAULT_ERROR_HANDLER;
    private static final RxJavaPlugins INSTANCE;
    private final AtomicReference errorHandler;
    private final AtomicReference observableExecutionHook;
    private final AtomicReference schedulersHook;
    private final AtomicReference singleExecutionHook;

    static {
    }

    public RxJavaErrorHandler getErrorHandler() {
        if(this.errorHandler.get() == null) {
            Object object0 = RxJavaPlugins.getPluginImplementationViaProperty(RxJavaErrorHandler.class, System.getProperties());
            if(object0 == null) {
                this.errorHandler.compareAndSet(null, RxJavaPlugins.DEFAULT_ERROR_HANDLER);
                return (RxJavaErrorHandler)this.errorHandler.get();
            }
            this.errorHandler.compareAndSet(null, ((RxJavaErrorHandler)object0));
        }
        return (RxJavaErrorHandler)this.errorHandler.get();
    }

    public static RxJavaPlugins getInstance() {
        return RxJavaPlugins.INSTANCE;
    }

    public RxJavaObservableExecutionHook getObservableExecutionHook() {
    }

    static Object getPluginImplementationViaProperty(Class class0, Properties properties0) {
    }

    public RxJavaSchedulersHook getSchedulersHook() {
    }

    public RxJavaSingleExecutionHook getSingleExecutionHook() {
    }

    public void registerErrorHandler(RxJavaErrorHandler rxJavaErrorHandler0) {
    }

    public void registerObservableExecutionHook(RxJavaObservableExecutionHook rxJavaObservableExecutionHook0) {
    }

    public void registerSchedulersHook(RxJavaSchedulersHook rxJavaSchedulersHook0) {
    }

    public void registerSingleExecutionHook(RxJavaSingleExecutionHook rxJavaSingleExecutionHook0) {
    }

    void reset() {
    }

    final class dji.thirdparty.rx.plugins.RxJavaPlugins.1 extends RxJavaErrorHandler {
    }

}


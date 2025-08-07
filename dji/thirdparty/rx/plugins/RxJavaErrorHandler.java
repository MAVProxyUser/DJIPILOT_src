package dji.thirdparty.rx.plugins;

public abstract class RxJavaErrorHandler {
    protected static final String ERROR_IN_RENDERING_SUFFIX;

    public void handleError(Throwable throwable0) {
    }

    public final String handleOnNextValueRendering(Object object0) {
        return null;
    }

    protected String render(Object object0) throws InterruptedException {
    }
}


package dji.thirdparty.rx.plugins;

class RxJavaObservableExecutionHookDefault extends RxJavaObservableExecutionHook {
    private static RxJavaObservableExecutionHookDefault INSTANCE;

    static {
        RxJavaObservableExecutionHookDefault.INSTANCE = new RxJavaObservableExecutionHookDefault();
    }

    public static RxJavaObservableExecutionHook getInstance() {
    }
}


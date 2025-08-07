package dji.thirdparty.rx.plugins;

class RxJavaSingleExecutionHookDefault extends RxJavaSingleExecutionHook {
    private static final RxJavaSingleExecutionHookDefault INSTANCE;

    static {
        RxJavaSingleExecutionHookDefault.INSTANCE = new RxJavaSingleExecutionHookDefault();
    }

    public static RxJavaSingleExecutionHook getInstance() {
    }
}


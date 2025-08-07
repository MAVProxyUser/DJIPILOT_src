package dji.thirdparty.okhttp3.internal;

public abstract class NamedRunnable implements Runnable {
    protected final String name;

    public NamedRunnable(String s, Object[] arr_object) {
    }

    protected abstract void execute();

    @Override
    public final void run() {
    }
}


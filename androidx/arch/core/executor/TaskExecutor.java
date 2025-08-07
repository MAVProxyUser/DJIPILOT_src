package androidx.arch.core.executor;

public abstract class TaskExecutor {
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Runnable runnable0) {
        if(this.isMainThread()) {
            runnable0.run();
            return;
        }
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(runnable0);
    }

    public abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Runnable arg1);

    public abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Runnable arg1);

    public abstract boolean isMainThread();
}


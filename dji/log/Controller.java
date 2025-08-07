package dji.log;

public class Controller {
    public static final int WARN_CONSOLE;
    public static final int WARN_NONE;
    public static final int WARN_TOAST;
    boolean encrypt;
    boolean print;
    int priority;
    boolean save;
    int warn;

    public Controller encrypt(boolean z) {
    }

    public Controller print(boolean z) {
    }

    public Controller priority(int v) {
        this.priority = v;
        return this;
    }

    public Controller save(boolean z) {
    }

    public Controller warn(int v) {
        this.warn = v;
        return this;
    }
}


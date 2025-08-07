package dji.tools.sm;

import android.os.Message;

public interface IState {
    public static final boolean HANDLED;
    public static final boolean NOT_HANDLED;

    void enter();

    void exit();

    String getName();

    boolean processMessage(Message arg1);
}


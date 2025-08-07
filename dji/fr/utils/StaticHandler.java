package dji.fr.utils;

import android.os.Handler.Callback;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;

public final class StaticHandler extends Handler {
    public interface StaticHoler {
        boolean isFinished();
    }

    private final Handler.Callback callback;
    private final WeakReference jiN;

    public StaticHandler(Looper looper0, StaticHoler staticHandler$StaticHoler0, Handler.Callback handler$Callback0) {
    }

    public StaticHandler(StaticHoler staticHandler$StaticHoler0, Handler.Callback handler$Callback0) {
    }

    @Override  // android.os.Handler
    public void dispatchMessage(Message message0) {
    }

    @Override  // android.os.Handler
    public void handleMessage(Message message0) {
    }
}


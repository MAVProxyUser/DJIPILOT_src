package dji.midware.ar.min3d.interfaces;

import android.os.Handler;

public interface ISceneController {
    void djJ();

    void djK();

    Handler getInitSceneHandler();

    Runnable getInitSceneRunnable();

    Handler getUpdateSceneHandler();

    Runnable getUpdateSceneRunnable();
}


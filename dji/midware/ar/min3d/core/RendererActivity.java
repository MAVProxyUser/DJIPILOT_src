package dji.midware.ar.min3d.core;

import android.app.Activity;
import android.opengl.GLSurfaceView;
import android.os.Bundle;
import android.os.Handler;
import dji.midware.ar.min3d.interfaces.ISceneController;

public class RendererActivity extends Activity implements ISceneController {
    public Scene jWl;
    protected Handler jWn;
    protected Handler jWo;
    private boolean jWp;
    final Runnable jWq;
    final Runnable jWr;
    protected GLSurfaceView jXW;

    @Override  // dji.midware.ar.min3d.interfaces.ISceneController
    public void djJ() {
    }

    @Override  // dji.midware.ar.min3d.interfaces.ISceneController
    public void djK() {
    }

    protected void djR() {
    }

    public void djS() {
    }

    public void djT() {
    }

    protected GLSurfaceView dlt() {
    }

    protected void dlu() {
    }

    @Override  // dji.midware.ar.min3d.interfaces.ISceneController
    public Handler getInitSceneHandler() {
    }

    @Override  // dji.midware.ar.min3d.interfaces.ISceneController
    public Runnable getInitSceneRunnable() {
    }

    @Override  // dji.midware.ar.min3d.interfaces.ISceneController
    public Handler getUpdateSceneHandler() {
        return this.jWo;
    }

    @Override  // dji.midware.ar.min3d.interfaces.ISceneController
    public Runnable getUpdateSceneRunnable() {
        return this.jWr;
    }

    @Override  // android.app.Activity
    protected void onCreate(Bundle bundle0) {
    }

    @Override  // android.app.Activity
    protected void onPause() {
    }

    @Override  // android.app.Activity
    protected void onResume() {
    }

    public void qF(boolean z) {
    }

    class dji.midware.ar.min3d.core.RendererActivity.1 implements Runnable {
        final RendererActivity jXX;

        dji.midware.ar.min3d.core.RendererActivity.1(RendererActivity rendererActivity0) {
        }

        @Override
        public void run() {
        }
    }


    class dji.midware.ar.min3d.core.RendererActivity.2 implements Runnable {
        final RendererActivity jXX;

        dji.midware.ar.min3d.core.RendererActivity.2() {
            RendererActivity.this = rendererActivity0;
            super();
        }

        @Override
        public void run() {
        }
    }

}


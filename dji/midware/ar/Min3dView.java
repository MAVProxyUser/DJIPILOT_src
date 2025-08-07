package dji.midware.ar;

import android.content.Context;
import android.opengl.GLSurfaceView;
import android.os.Handler;
import dji.midware.ar.min3d.Shared;
import dji.midware.ar.min3d.core.Renderer;
import dji.midware.ar.min3d.core.Scene;
import dji.midware.ar.min3d.interfaces.ISceneController;

public abstract class Min3dView extends GLSurfaceView implements ISceneController {
    private boolean bIK;
    public Scene jWl;
    private Renderer jWm;
    protected Handler jWn;
    protected Handler jWo;
    private boolean jWp;
    final Runnable jWq;
    final Runnable jWr;

    public Min3dView(Context context0) {
        super(context0);
        this.jWq = new Runnable() {
            final Min3dView jWs;

            @Override
            public void run() {
            }
        };
        this.jWr = new Runnable() {
            final Min3dView jWs;

            {
                Min3dView.this = min3dView0;
                super();
            }

            @Override
            public void run() {
            }
        };
        this.bIK = false;
    }

    @Override  // dji.midware.ar.min3d.interfaces.ISceneController
    public abstract void djJ();

    @Override  // dji.midware.ar.min3d.interfaces.ISceneController
    public abstract void djK();

    public boolean djQ() {
    }

    protected void djR() {
    }

    public void djS() {
    }

    public void djT() {
    }

    @Override  // dji.midware.ar.min3d.interfaces.ISceneController
    public Handler getInitSceneHandler() {
    }

    @Override  // dji.midware.ar.min3d.interfaces.ISceneController
    public Runnable getInitSceneRunnable() {
    }

    public Renderer getRenderer() {
        return this.jWm;
    }

    @Override  // dji.midware.ar.min3d.interfaces.ISceneController
    public Handler getUpdateSceneHandler() {
    }

    @Override  // dji.midware.ar.min3d.interfaces.ISceneController
    public Runnable getUpdateSceneRunnable() {
    }

    public void init() {
        this.jWn = new Handler();
        this.jWo = new Handler();
        Shared.cP(this.getContext().getApplicationContext());
        this.jWl = new Scene(this);
        this.jWm = new Renderer(this.jWl);
        Shared.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jWm);
        this.djR();
        this.setRenderer(this.jWm);
        this.setRenderMode(1);
        this.bIK = true;
    }

    @Override  // android.opengl.GLSurfaceView
    protected void onAttachedToWindow() {
    }

    public void unInit() {
    }
}


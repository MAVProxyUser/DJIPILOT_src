package dji.midware.ar;

import android.content.Context;
import dji.midware.ar.min3d.core.Object3dContainer;
import dji.midware.ar.min3d.core.Scene;
import dji.midware.ar.min3d.vos.Color4;
import dji.midware.ar.min3d.vos.Light;
import dji.midware.data.model.P3.DataEyeObjectDetectionPushInfo;
import java.io.InputStream;
import java.util.List;
import javax.microedition.khronos.opengles.GL10;

public class ArPathController {
    private static final String TAG;
    private boolean isPaused;
    private boolean isResume;
    private Min3dView jUP;
    private Scene jUQ;
    private GL10 jUS;
    private static final float jVV;
    private static final float jVW;
    private static final float jVX;
    private static float[] jVY;
    private static ArPathController jVZ;
    private Object3dContainer jWa;
    private List jWb;
    private int jWc;
    private float[] jWd;
    private float[] jWe;
    private float[] jWf;
    private float[] jWg;
    private float[] jWh;
    private float[] jWi;
    private Color4[] jWj;
    private Context mContext;

    static {
    }

    public void HQ(int v) {
    }

    public void IIllllllll(float f, float f1) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArPathController arPathController0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArPathController arPathController0) {
        arPathController0.djO();
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArPathController arPathController0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArPathController arPathController0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArPathController arPathController0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float[] arr_f, float[] arr_f1, float[] arr_f2) {
    }

    static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArPathController arPathController0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArPathController arPathController0, boolean z) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, InputStream inputStream0, float f, float f1) {

        class dji.midware.ar.ArPathController.1 extends Min3dView {
            final float jVM;
            final float jVN;
            final ArPathController jWk;

            dji.midware.ar.ArPathController.1(Context context0, float f, float f1) {
                ArPathController.this = arPathController0;
                this.jVM = f;
                this.jVN = f1;
                super(context0);
            }

            @Override  // dji.midware.ar.Min3dView
            public void djJ() {
                ArPathController.this.jUQ = this.jWl;
                GL10 gL100 = this.getRenderer().dll();
                ArPathController.this.jUS = gL100;
                this.jWl.dlx().N(0L);
                this.jWl.dly().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new Light());
                this.jWl.dlw().kaq.Wwwwwwwwwwwwwww(0.0f, 0.0f, 0.0f);
                this.jWl.dlw().kar.z = -1.0f;
                this.jWl.dlw().kat.cK(0.1f);
                ArPathController.this.IIllllllll(this.jVM, this.jVN);
            }

            @Override  // dji.midware.ar.Min3dView
            public void djK() {
                for(Object object0: ArPathController.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArPathController.this)) {
                    this.jWl.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((Object3dContainer)object0));
                }
                ArPathController.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArPathController.this, false);
                if(ArPathController.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArPathController.this)) {
                    for(Object object1: ArPathController.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArPathController.this)) {
                        this.jWl.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((Object3dContainer)object1));
                    }
                    ArPathController.this.isPaused = false;
                }
                ArPathController.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArPathController.this);
                ArPathController.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArPathController.this);
                ArPathController.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArPathController.this);
                ArPathController.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArPathController.this);
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float[] arr_f, float[] arr_f1, float[] arr_f2) {
        if(arr_f != null) {
            this.jWd = new float[arr_f.length];
            System.arraycopy(arr_f, 0, this.jWd, 0, arr_f.length);
        }
        if(arr_f1 != null) {
            this.jWe = new float[arr_f1.length];
            System.arraycopy(arr_f1, 0, this.jWe, 0, arr_f1.length);
        }
        if(arr_f2 != null) {
            this.jWf = new float[arr_f2.length];
            System.arraycopy(arr_f2, 0, this.jWf, 0, arr_f2.length);
        }
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Color4[] arr_color4) {
    }

    public void cp(int v, int v1) {
    }

    public void cy(float f) {
        Scene scene0 = this.jUQ;
        if(scene0 != null) {
            float f1 = (float)ArUtil.IIlllllll(f, this.jUQ.dlw().kat.dmf());
            scene0.dlw().kat.cH(f1);
        }
    }

    public void destroy() {
    }

    private void djM() {
    }

    private void djN() {
    }

    private void djO() {
    }

    private void djP() {
    }

    public Min3dView djy() {
    }

    public static ArPathController getInstance() {
    }

    public void onEvent3BackgroundThread(DataEyeObjectDetectionPushInfo dataEyeObjectDetectionPushInfo0) {
    }

    public void onResume() {
    }
}


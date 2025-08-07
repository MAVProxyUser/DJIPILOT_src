package dji.ui.internal;

import android.content.Context;
import android.os.Vibrator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import dji.common.error.DJIError;
import dji.common.gimbal.Rotation.Builder;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.log.DJILog;
import dji.sdk.gimbal.Gimbal;
import dji.thirdparty.rx.Subscription;
import dji.thirdparty.rx.functions.Action1;

public class GimbalControlPoint extends FrameLayout {
    private static final String TAG;
    private Gimbal gimbal;
    private ImageView mwk;
    private ImageView mwl;
    private ImageView mwm;
    private Vibrator mwn;
    private Builder mwo;
    private static final float mwp;
    private float mwq;
    private float mwr;
    private int mws;
    private int mwt;
    private float mwu;
    private float mwv;
    private Subscription mww;

    public GimbalControlPoint(Context context0) {
    }

    public void O0(float f, float f1) {
    }

    private void OO00000000(float f, float f1) {

        class dji.ui.internal.GimbalControlPoint.2 implements CompletionCallback {
            final GimbalControlPoint mwx;

            dji.ui.internal.GimbalControlPoint.2(GimbalControlPoint gimbalControlPoint0) {
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallback
            public void onResult(DJIError dJIError0) {
                if(dJIError0 != null) {
                    DJILog.d("GimbalControlPoint", "Gimbal rotation failed: " + dJIError0, new Object[0]);
                }
            }
        }

    }

    private void OO000000000(float f, float f1) {
    }

    public void OO000000000(Context context0) {
    }

    static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GimbalControlPoint gimbalControlPoint0) {
    }

    static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GimbalControlPoint gimbalControlPoint0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GimbalControlPoint gimbalControlPoint0, float f, float f1) {
    }

    public void bWd() {
        if(this.mww != null && !this.mww.isUnsubscribed()) {
            this.mww.unsubscribe();
            this.mww = null;
        }
        this.mwu = 0.0f;
        this.mwv = 0.0f;
    }

    private boolean bfM() {
    }

    private void bfd() {

        class dji.ui.internal.GimbalControlPoint.1 implements Action1 {
            final GimbalControlPoint mwx;

            dji.ui.internal.GimbalControlPoint.1(GimbalControlPoint gimbalControlPoint0) {
            }

            public void QQOOOOOOO(Long long0) {
                float f = GimbalControlPoint.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mwx) / 16.0f;
                float f1 = GimbalControlPoint.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mwx) / 16.0f;
                if(((Math.abs(f) >= 1.0f)) || ((Math.abs(f1) >= 1.0f))) {
                    GimbalControlPoint.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mwx, f, -f1);
                }
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        }

    }

    private Gimbal getGimbalInstance() {
    }

    public void hide() {
    }

    public boolean isVisible() {
    }

    public void show(float f, float f1) {
    }
}


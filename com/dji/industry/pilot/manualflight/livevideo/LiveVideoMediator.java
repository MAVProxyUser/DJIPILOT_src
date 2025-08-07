package com.dji.industry.pilot.manualflight.livevideo;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import com.dji.industry.pandora.logger.LogUtil;
import com.dji.industry.pandora.uikit.gesture.TranslateGestureDetector;
import com.dji.industry.pandora.utils.Size;
import com.dji.industry.pilot.domain.model.RectF;
import dji.common.camera.SettingsDefinitions.FocusMode;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;

public class LiveVideoMediator {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class TapMode extends Enum {
        public static final enum TapMode FOCUS;
        public static final enum TapMode NEW_EXPOSE;
        public static final enum TapMode NEW_EXPOSE_FOCUS;
        public static final enum TapMode NEW_FOCUS;
        public static final enum TapMode NONE;
        public static final enum TapMode NORMAL;
        public static final enum TapMode TAP_MOVE_CENTER;
        public static final enum TapMode TAP_ZOOM;
        private static final TapMode[] fao;

        static {
            TapMode.NORMAL = new TapMode("NORMAL", 0);
            TapMode.TAP_ZOOM = new TapMode("TAP_ZOOM", 1);
            TapMode.TAP_MOVE_CENTER = new TapMode("TAP_MOVE_CENTER", 2);
            TapMode.FOCUS = new TapMode("FOCUS", 3);
            TapMode.NEW_EXPOSE_FOCUS = new TapMode("NEW_EXPOSE_FOCUS", 4);
            TapMode.NEW_FOCUS = new TapMode("NEW_FOCUS", 5);
            TapMode.NEW_EXPOSE = new TapMode("NEW_EXPOSE", 6);
            TapMode.NONE = new TapMode("NONE", 7);
            TapMode.fao = new TapMode[]{TapMode.NORMAL, TapMode.TAP_ZOOM, TapMode.TAP_MOVE_CENTER, TapMode.FOCUS, TapMode.NEW_EXPOSE_FOCUS, TapMode.NEW_FOCUS, TapMode.NEW_EXPOSE, TapMode.NONE};
        }

        private TapMode(String s, int v) {
        }

        public static TapMode valueOf(String s) {
            return (TapMode)Enum.valueOf(TapMode.class, s);
        }

        public static TapMode[] values() {
            return (TapMode[])TapMode.fao.clone();
        }
    }

    private Presenter eWD;
    private static final int fab;
    private int fac;
    private int fad;
    private boolean fae;
    private boolean faf;
    private boolean fag;
    private boolean fah;
    private Rect fai;
    private Size faj;
    private LiveVideoPanel fak;
    private Disposable fal;
    private TapMode fam;
    private CompositeDisposable mCompositeDisposable;
    private ImageView mIvTrackSendRect;

    LiveVideoMediator(LiveVideoPanel liveVideoPanel0, Presenter liveVideoContract$Presenter0) {
    }

    private void Kkkkkkkkkk(float f, float f1) {

        class com.dji.industry.pilot.manualflight.livevideo.LiveVideoMediator.2 implements Consumer {
            final LiveVideoMediator fan;

            com.dji.industry.pilot.manualflight.livevideo.LiveVideoMediator.2(LiveVideoMediator liveVideoMediator0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0) throws Exception {
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((Boolean)object0));
            }
        }


        class com.dji.industry.pilot.manualflight.livevideo.LiveVideoMediator.3 implements Consumer {
            final LiveVideoMediator fan;

            com.dji.industry.pilot.manualflight.livevideo.LiveVideoMediator.3(LiveVideoMediator liveVideoMediator0) {
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }

            public void accept(Throwable throwable0) throws Exception {
                LogUtil.e(("setLensFocusTarget " + throwable0.getMessage()), new Object[0]);
            }
        }

    }

    private void Kkkkkkkkkkk(float f, float f1) {
    }

    public boolean Wwww(MotionEvent motionEvent0) {
    }

    public boolean Wwwww(MotionEvent motionEvent0) {
        LogUtil.i(("onSingleTap " + this.fam.name()), new Object[0]);
        if(this.fak.getTextureSize().getWidth() > 0 && this.fak.getTextureSize().getHeight() > 0) {
            float f = this.fak.Ccccc(motionEvent0.getX()) / ((float)this.fak.getTextureSize().getWidth());
            float f1 = this.fak.Cccc(motionEvent0.getY()) / ((float)this.fak.getTextureSize().getHeight());
            if(TapMode.TAP_ZOOM != this.fam && TapMode.TAP_MOVE_CENTER != this.fam) {
                if(TapMode.FOCUS != this.fam && TapMode.NEW_FOCUS != this.fam) {
                    if(TapMode.NORMAL != this.fam && TapMode.NEW_EXPOSE != this.fam) {
                        if(TapMode.NEW_EXPOSE_FOCUS == this.fam) {
                            this.Kkkkkkkkkkk(f, f1);
                            this.Kkkkkkkkkk(f, f1);
                            return true;
                        }
                        return false;
                    }
                    this.Kkkkkkkkkkk(f, f1);
                    return true;
                }
                this.Kkkkkkkkkk(f, f1);
                return true;
            }
            this.eWD.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(f, f1, this.fam).subscribe();
            return true;
        }
        return false;
    }

    void Wwwwwwwwwwwwwwwwwwwwwwww(ImageView imageView0) {
    }

    Rect Wwwwwwwwwwwwwwwwwwwwwwwwwww(TranslateGestureDetector translateGestureDetector0) {
    }

    private double Wwwwwwwwwwwwwwwwwwwwwwwwwwww(TranslateGestureDetector translateGestureDetector0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(TranslateGestureDetector translateGestureDetector0) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TranslateGestureDetector translateGestureDetector0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TranslateGestureDetector translateGestureDetector0) {
        if(this.isTracking()) {
            this.fah = false;
        }
    }

    static Presenter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LiveVideoMediator liveVideoMediator0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FocusMode settingsDefinitions$FocusMode0) throws Exception {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LiveVideoMediator liveVideoMediator0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LiveVideoMediator liveVideoMediator0) {
    }

    private RectF Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, TranslateGestureDetector translateGestureDetector0) {
        RectF rectF0 = new RectF();
        RectF rectF1 = new RectF();
        rectF1.left = ((float)view0.getLeft()) + view0.getX();
        rectF1.top = ((float)view0.getTop()) + view0.getY();
        rectF1.right = ((float)view0.getRight()) * view0.getScaleX() + view0.getX();
        rectF1.bottom = ((float)view0.getBottom()) * view0.getScaleY() + view0.getY();
        RectF rectF2 = this.eWD.Wwwwwwwwwwwwwwwwwwww(rectF1);
        Size size0 = this.eWD.getTextureSize();
        if(this.fah) {
            rectF0.left = rectF2.left * 1.0f / ((float)size0.getWidth());
            rectF0.top = rectF2.top * 1.0f / ((float)size0.getHeight());
            rectF0.right = rectF2.right * 1.0f / ((float)size0.getWidth());
            rectF0.bottom = rectF2.bottom * 1.0f / ((float)size0.getHeight());
            return rectF0;
        }
        float f = this.eWD.Ccccc(translateGestureDetector0.Ri());
        float f1 = this.eWD.Cccc(translateGestureDetector0.Rj());
        rectF0.left = f / ((float)size0.getWidth());
        rectF0.top = f1 / ((float)size0.getHeight());
        rectF0.right = rectF0.left;
        rectF0.bottom = rectF0.top;
        return rectF0;
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TapMode liveVideoMediator$TapMode0) {
    }

    boolean bfa() {
    }

    public boolean bfb() {
    }

    TapMode bfc() {
        return this.fam;
    }

    private void bfd() {

        class com.dji.industry.pilot.manualflight.livevideo.LiveVideoMediator.1 implements Consumer {
            final LiveVideoMediator fan;

            com.dji.industry.pilot.manualflight.livevideo.LiveVideoMediator.1() {
                LiveVideoMediator.this = liveVideoMediator0;
                super();
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwww(Long long0) throws Exception {
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }
        }

    }

    private void bfe() throws Exception {
    }

    public void destroy() {
    }

    void hT(boolean z) {
    }

    public void hU(boolean z) {
    }

    public void hV(boolean z) {
    }

    public boolean isTracking() {
    }

    public static void lambda$E1wv9O5d1e0DWaZrZ4BHTjbi0Ac(FocusMode settingsDefinitions$FocusMode0) {
    }

    public static void lambda$WxIrfLRfUzEBUNJDniJfe3sNGbA(LiveVideoMediator liveVideoMediator0) {
    }
}


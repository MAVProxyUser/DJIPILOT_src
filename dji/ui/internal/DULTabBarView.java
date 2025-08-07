package dji.ui.internal;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View.OnClickListener;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;

public class DULTabBarView extends FrameLayout {
    public interface OnStageChangeCallback {
        void Uj(int arg1);
    }

    static final String TAG;
    private ImageView mvS;
    protected ImageView[] mvT;
    protected OnStageChangeCallback mvU;
    protected View.OnClickListener mvV;
    protected int mvW;
    private int mvX;
    private int mvY;
    private int mvZ;
    protected boolean mwa;

    public DULTabBarView(Context context0) {
    }

    public DULTabBarView(Context context0, AttributeSet attributeSet0) {
    }

    public DULTabBarView(Context context0, AttributeSet attributeSet0, int v) {
    }

    protected void Uh(int v) {
        if(this.mwa) {
            this.mvS.animate().translationX(((float)(this.mvZ * v))).setDuration(((long)(this.mvX * this.mvY))).setInterpolator(new AccelerateDecelerateInterpolator()).start();
            this.mvS.setTranslationX(((float)(v * this.mvZ)));
            return;
        }
        this.mvS.setTranslationX(((float)(v * this.mvZ)));
    }

    public void Ui(int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ImageView[] arr_imageView, ImageView imageView0, boolean z) {
    }

    protected void bhX() {

        class dji.ui.internal.DULTabBarView.1 implements View.OnClickListener {
            final DULTabBarView mwb;

            dji.ui.internal.DULTabBarView.1(DULTabBarView dULTabBarView0) {
            }

            @Override  // android.view.View$OnClickListener
            public void onClick(View view0) {
            }
        }

    }

    protected void dp(int v, int v1) {
    }

    public int getCurrentTabIndex() {
    }

    private void init(Context context0) {
    }

    @Override  // android.widget.FrameLayout
    protected void onMeasure(int v, int v1) {
    }

    @Override  // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent0) {
    }

    public void setStageChangedCallback(OnStageChangeCallback dULTabBarView$OnStageChangeCallback0) {
    }
}


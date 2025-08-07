package dji.ui.base;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import dji.keysdk.DJIKey;
import dji.thirdparty.rx.Observable.OnSubscribe;
import dji.thirdparty.rx.Observable;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.functions.Func1;
import java.util.List;

public abstract class OldFrameLayoutWidget extends FrameLayout implements DULWidget, TrackableWidget {
    protected static final String TAG;
    private List cBP;
    public Context context;
    public int keyIndex;
    protected int lensIndex;
    private DULUIStyle msH;
    public boolean mtX;

    public OldFrameLayoutWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    protected void Wwwwwwwwwwwwwwwwwww(DJIKey dJIKey0) {
    }

    @Override  // dji.ui.base.DULWidget
    public Observable Wwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0) {

        class dji.ui.base.OldFrameLayoutWidget.2 implements OnSubscribe {
            final DJIKey cNT;
            final OldFrameLayoutWidget mtY;

            dji.ui.base.OldFrameLayoutWidget.2(DJIKey dJIKey0) {
                OldFrameLayoutWidget.this = oldFrameLayoutWidget0;
                this.cNT = dJIKey0;
                super();
            }

            public void call(Subscriber subscriber0) {
                OldFrameLayoutWidget.this.Wwwwwwwwwwwwwwwwwwwwwwwww(this.cNT);
                if(!subscriber0.isUnsubscribed()) {
                    subscriber0.onNext(Boolean.valueOf(true));
                    subscriber0.onCompleted();
                }
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        }

    }

    @Override  // dji.ui.base.DULWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0) {
    }

    @Override  // dji.ui.base.DULWidget
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, DJIKey dJIKey0) {

        class dji.ui.base.OldFrameLayoutWidget.1 implements Func1 {
            final DJIKey cNT;
            final OldFrameLayoutWidget mtY;
            final Object val$value;

            dji.ui.base.OldFrameLayoutWidget.1(OldFrameLayoutWidget oldFrameLayoutWidget0, Object object0, DJIKey dJIKey0) {
            }

            public Observable Wwwwwwwwwwwwwwwwww(DJIKey dJIKey0) {
            }

            @Override  // dji.thirdparty.rx.functions.Func1
            public Object call(Object object0) {
            }
        }

    }

    @Override  // dji.ui.base.TrackableWidget
    public boolean dXU() {
        return false;
    }

    @Override  // dji.ui.base.DULWidget
    public float dXV() {
    }

    @Override  // dji.ui.base.DULWidget
    public void dXW() {
    }

    @Override  // dji.ui.base.DULWidget
    public void destroy() {
    }

    public void do(int v, int v1) {
        int v2 = v1 == this.lensIndex ? 0 : 1;
        this.lensIndex = v1;
        this.keyIndex = v;
        if(v2 != 0) {
            this.destroy();
            this.ajs();
            this.dXW();
        }
    }

    @Override  // dji.ui.base.DULWidget
    public List getDependentKeys() {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    public void setKeyIndex(int v) {
    }

    public void setWidgetStyle(DULUIStyle dULUIStyle0) {
    }
}


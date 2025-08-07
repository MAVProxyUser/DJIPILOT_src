package dji.ui.base;

import android.content.Context;
import android.util.AttributeSet;
import dji.keysdk.DJIKey;
import dji.thirdparty.rx.Observable.OnSubscribe;
import dji.thirdparty.rx.Observable;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.functions.Func1;
import java.util.List;

public abstract class DULDynamicFrameLayoutWidget extends BaseDynamicFrameLayout implements DULWidget {
    protected static final String TAG;
    private List cBP;
    private DULUIStyle msH;

    public DULDynamicFrameLayoutWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    protected void Wwwwwwwwwwwwwwwwwww(DJIKey dJIKey0) {
    }

    @Override  // dji.ui.base.DULWidget
    public Observable Wwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0) {
        return Observable.create(new OnSubscribe(dJIKey0) {
            final DJIKey cNT;
            final DULDynamicFrameLayoutWidget msI;

            {
                DULDynamicFrameLayoutWidget.this = dULDynamicFrameLayoutWidget0;
                this.cNT = dJIKey0;
                super();
            }

            public void call(Subscriber subscriber0) {
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        });
    }

    @Override  // dji.ui.base.DULWidget
    public abstract void Wwwwwwwwwwwwwwwwwwwwwwwww(DJIKey arg1);

    @Override  // dji.ui.base.DULWidget
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, DJIKey dJIKey0) {

        class dji.ui.base.DULDynamicFrameLayoutWidget.1 implements Func1 {
            final DJIKey cNT;
            final DULDynamicFrameLayoutWidget msI;
            final Object val$value;

            dji.ui.base.DULDynamicFrameLayoutWidget.1(Object object0, DJIKey dJIKey0) {
                DULDynamicFrameLayoutWidget.this = dULDynamicFrameLayoutWidget0;
                this.val$value = object0;
                this.cNT = dJIKey0;
                super();
            }

            public Observable Wwwwwwwwwwwwwwwwww(DJIKey dJIKey0) {
                DULDynamicFrameLayoutWidget.this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.val$value, this.cNT);
                return Observable.just(Boolean.valueOf(true));
            }

            @Override  // dji.thirdparty.rx.functions.Func1
            public Object call(Object object0) {
            }
        }

    }

    @Override  // dji.ui.base.DULWidget
    public void dXW() {
    }

    @Override  // dji.ui.base.DULWidget
    public void destroy() {
    }

    @Override  // dji.ui.base.DULWidget
    public List getDependentKeys() {
        return this.cBP;
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if(this.isInEditMode()) {
            return;
        }
        this.dXW();
    }

    @Override  // dji.ui.base.BaseFrameLayout
    protected void onDetachedFromWindow() {
    }

    public void setWidgetStyle(DULUIStyle dULUIStyle0) {
    }
}


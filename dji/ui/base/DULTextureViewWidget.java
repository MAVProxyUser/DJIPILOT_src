package dji.ui.base;

import android.content.Context;
import android.util.AttributeSet;
import android.view.TextureView;
import dji.keysdk.DJIKey;
import dji.thirdparty.rx.Observable.OnSubscribe;
import dji.thirdparty.rx.Observable;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.functions.Func1;
import dji.ui.utils.DJISDKModel;
import java.util.List;

public abstract class DULTextureViewWidget extends TextureView implements DULWidget, TrackableWidget {
    private List cBP;
    protected int keyIndex;

    public DULTextureViewWidget(Context context0) {
    }

    public DULTextureViewWidget(Context context0, AttributeSet attributeSet0) {
    }

    public DULTextureViewWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    protected void Wwwwwwwwwwwwwwwwwww(DJIKey dJIKey0) {
    }

    @Override  // dji.ui.base.DULWidget
    public Observable Wwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0) {

        class dji.ui.base.DULTextureViewWidget.2 implements OnSubscribe {
            final DJIKey cNT;
            final DULTextureViewWidget msZ;

            dji.ui.base.DULTextureViewWidget.2(DULTextureViewWidget dULTextureViewWidget0, DJIKey dJIKey0) {
            }

            public void call(Subscriber subscriber0) {
                this.msZ.Wwwwwwwwwwwwwwwwwwwwwwwww(this.cNT);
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
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, DJIKey dJIKey0) {

        class dji.ui.base.DULTextureViewWidget.1 implements Func1 {
            final DJIKey cNT;
            final DULTextureViewWidget msZ;
            final Object val$value;

            dji.ui.base.DULTextureViewWidget.1(Object object0, DJIKey dJIKey0) {
                DULTextureViewWidget.this = dULTextureViewWidget0;
                this.val$value = object0;
                this.cNT = dJIKey0;
                super();
            }

            public Observable Wwwwwwwwwwwwwwwwww(DJIKey dJIKey0) {
            }

            @Override  // dji.thirdparty.rx.functions.Func1
            public Object call(Object object0) {
            }
        }

    }

    @Override  // dji.ui.base.DULWidget
    public float dXV() {
    }

    @Override  // dji.ui.base.DULWidget
    public void dXW() {
        DJISDKModel.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.getDependentKeys(), this);
    }

    @Override  // dji.ui.base.DULWidget
    public void destroy() {
    }

    @Override  // dji.ui.base.DULWidget
    public List getDependentKeys() {
    }

    @Override  // android.view.TextureView
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if(this.isInEditMode()) {
            return;
        }
        this.ajs();
        this.dXW();
    }

    @Override  // android.view.View
    protected void onDetachedFromWindow() {
    }

    public void setKeyIndex(int v) {
        this.keyIndex = v;
    }
}


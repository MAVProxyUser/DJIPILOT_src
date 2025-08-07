package dji.ui.base;

import android.content.Context;
import android.util.AttributeSet;
import dji.common.error.DJIError;
import dji.internal.logics.CommonUtil;
import dji.keysdk.DJIKey;
import dji.keysdk.callback.ActionCallback;
import dji.keysdk.callback.SetCallback;
import dji.thirdparty.rx.Observable.OnSubscribe;
import dji.thirdparty.rx.Observable;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.android.schedulers.AndroidSchedulers;
import dji.thirdparty.rx.functions.Func1;
import java.util.List;

public abstract class DULFrameLayoutWidget extends BaseFrameLayout implements DULWidget {
    protected static final String TAG;
    private List cBP;
    public int keyIndex;
    protected int lensIndex;
    private DULUIStyle msH;
    private boolean msJ;
    private volatile boolean msK;

    public DULFrameLayoutWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    public void Kkkkkkk(int v, boolean z) {
        if(z) {
            int v1 = CommonUtil.getCurrentLensIndex(v);
            this.keyIndex = v;
            this.lensIndex = v1;
            if(z) {
                this.dXX();
                return;
            }
        }
        else {
            this.setKeyIndex(v);
        }
    }

    public Observable Wwwwwwwwwwwwwwwww(DJIKey dJIKey0) {

        class dji.ui.base.DULFrameLayoutWidget.3 implements OnSubscribe {
            final DJIKey cNT;
            final DULFrameLayoutWidget msL;

            dji.ui.base.DULFrameLayoutWidget.3(DULFrameLayoutWidget dULFrameLayoutWidget0, DJIKey dJIKey0) {
            }

            public void call(Subscriber subscriber0) {

                class dji.ui.base.DULFrameLayoutWidget.3.1 implements ActionCallback {
                    final dji.ui.base.DULFrameLayoutWidget.3 msM;
                    final Subscriber val$subscriber;

                    dji.ui.base.DULFrameLayoutWidget.3.1(dji.ui.base.DULFrameLayoutWidget.3 dULFrameLayoutWidget$30, Subscriber subscriber0) {
                    }

                    @Override  // dji.keysdk.callback.ActionCallback
                    public void onFailure(DJIError dJIError0) {
                    }

                    @Override  // dji.keysdk.callback.ActionCallback
                    public void onSuccess() {
                    }
                }

            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        }

    }

    protected void Wwwwwwwwwwwwwwwwwww(DJIKey dJIKey0) {
    }

    @Override  // dji.ui.base.DULWidget
    public Observable Wwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0) {

        class dji.ui.base.DULFrameLayoutWidget.2 implements OnSubscribe {
            final DJIKey cNT;
            final DULFrameLayoutWidget msL;

            dji.ui.base.DULFrameLayoutWidget.2(DJIKey dJIKey0) {
                DULFrameLayoutWidget.this = dULFrameLayoutWidget0;
                this.cNT = dJIKey0;
                super();
            }

            public void call(Subscriber subscriber0) {
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        }

    }

    protected Observable Wwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0, Object object0) {

        class dji.ui.base.DULFrameLayoutWidget.4 implements OnSubscribe {
            final DJIKey cNT;
            final DULFrameLayoutWidget msL;
            final Object val$value;

            dji.ui.base.DULFrameLayoutWidget.4(DJIKey dJIKey0, Object object0) {
                DULFrameLayoutWidget.this = dULFrameLayoutWidget0;
                this.cNT = dJIKey0;
                this.val$value = object0;
                super();
            }

            public void call(Subscriber subscriber0) {

                class dji.ui.base.DULFrameLayoutWidget.4.1 implements SetCallback {
                    final dji.ui.base.DULFrameLayoutWidget.4 msN;
                    final Subscriber val$subscriber;

                    dji.ui.base.DULFrameLayoutWidget.4.1(dji.ui.base.DULFrameLayoutWidget.4 dULFrameLayoutWidget$40, Subscriber subscriber0) {
                    }

                    @Override  // dji.keysdk.callback.SetCallback
                    public void onFailure(DJIError dJIError0) {
                    }

                    @Override  // dji.keysdk.callback.SetCallback
                    public void onSuccess() {
                    }
                }

            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
                this.call(((Subscriber)object0));
            }
        }

    }

    @Override  // dji.ui.base.DULWidget
    public abstract void Wwwwwwwwwwwwwwwwwwwwwwwww(DJIKey arg1);

    @Override  // dji.ui.base.DULWidget
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, DJIKey dJIKey0) {
        return Observable.just(dJIKey0).flatMap(new Func1(object0, dJIKey0) {
            final DJIKey cNT;
            final DULFrameLayoutWidget msL;
            final Object val$value;

            public Observable Wwwwwwwwwwwwwwwwww(DJIKey dJIKey0) {
            }

            @Override  // dji.thirdparty.rx.functions.Func1
            public Object call(Object object0) {
            }
        }).observeOn(AndroidSchedulers.mainThread());
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DULFrameLayoutWidget dULFrameLayoutWidget0) {
    }

    @Override  // dji.ui.base.DULWidget
    public void dXW() {
    }

    protected void dXX() {
    }

    @Override  // dji.ui.base.DULWidget
    public void destroy() {
    }

    public void do(int v, int v1) {
        int v2 = v1 == this.lensIndex ? 0 : 1;
        this.lensIndex = v1;
        this.keyIndex = v;
        if(v2 != 0) {
            this.dXX();
        }
    }

    @Override  // dji.ui.base.DULWidget
    public List getDependentKeys() {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // dji.ui.base.BaseFrameLayout
    protected void onDetachedFromWindow() {
    }

    public void setKeyIndex(int v) {
    }

    public void setWidgetStyle(DULUIStyle dULUIStyle0) {
    }
}


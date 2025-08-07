package com.dji.industry.pilot.common.keyprovider.internal;

import com.dji.industry.pilot.common.keyprovider.KeyView;
import dji.common.error.DJIError;
import dji.keysdk.DJIKey;
import dji.keysdk.KeyManager;
import dji.keysdk.callback.ActionCallback;
import dji.keysdk.callback.GetCallback;
import dji.keysdk.callback.SetCallback;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableSource;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;

public class ProxyKeyManager {
    static class SingletonHolder {
        private static ProxyKeyManager cBO;

        static {
        }

        static ProxyKeyManager UV() {
        }
    }

    private static final String TAG;
    private volatile Disposable cBD;
    private Observable cBE;
    private Map cBF;
    private Map cBG;
    private Set cBH;
    private final Object cBI;

    static {
    }

    private ProxyKeyManager() {
    }

    ProxyKeyManager(com.dji.industry.pilot.common.keyprovider.internal.ProxyKeyManager.1 proxyKeyManager$10) {
    }

    private void US() {
    }

    private void UT() {
    }

    private void UU() {
    }

    protected Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0) {
    }

    private Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(KeyView keyView0) {
    }

    private Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, KeyView keyView0) {

        class com.dji.industry.pilot.common.keyprovider.internal.ProxyKeyManager.1 implements Function {
            final KeyView cBJ;
            final ProxyKeyManager cBK;

            com.dji.industry.pilot.common.keyprovider.internal.ProxyKeyManager.1(ProxyKeyManager proxyKeyManager0, KeyView keyView0) {
            }

            public ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0) throws Exception {
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        }

    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Disposable disposable0) throws Exception {
    }

    protected Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0, ObservableEmitter observableEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, KeyView keyView0) {
    }

    protected Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0) {
    }

    protected Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0, Object object0) {
    }

    protected Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0, Object[] arr_object) {
        return Observable.create(new -..Lambda.ProxyKeyManager.YI3w5kbSDAynKPd0zxvL_Fe8w3g(this, dJIKey0, arr_object)).subscribeOn(Schedulers.ekL());
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(KeyView keyView0) {
    }

    private Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(KeyView keyView0, DJIKey dJIKey0, Object object0) {
        return Observable.create(new -..Lambda.ProxyKeyManager.vHpGcmIhbCi3rcKUMswF2q3lwNs(this, keyView0, dJIKey0, object0)).subscribeOn(AndroidSchedulers.eiu());
    }

    static Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProxyKeyManager proxyKeyManager0, KeyView keyView0, DJIKey dJIKey0, Object object0) {
    }

    static Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProxyKeyManager proxyKeyManager0, DJIKey dJIKey0, KeyView keyView0) {
    }

    private Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0, KeyView keyView0) {

        class com.dji.industry.pilot.common.keyprovider.internal.ProxyKeyManager.2 implements Function {
            final KeyView cBJ;
            final ProxyKeyManager cBK;

            com.dji.industry.pilot.common.keyprovider.internal.ProxyKeyManager.2(KeyView keyView0) {
                ProxyKeyManager.this = proxyKeyManager0;
                this.cBJ = keyView0;
                super();
            }

            public ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0) throws Exception {
                if(dJIKey0 != null) {
                    KeyManager.getInstance().getValue(dJIKey0, new GetCallback(dJIKey0) {
                        final DJIKey cBL;
                        final com.dji.industry.pilot.common.keyprovider.internal.ProxyKeyManager.2 cBM;

                        @Override  // dji.keysdk.callback.GetCallback
                        public void onFailure(DJIError dJIError0) {
                        }

                        @Override  // dji.keysdk.callback.GetCallback
                        public void onSuccess(Object object0) {
                        }
                    });
                    -..Lambda.ProxyKeyManager.2.NUic1FAOmjWZyQAPcqtiSqig2yc -$$Lambda$ProxyKeyManager$2$NUic1FAOmjWZyQAPcqtiSqig2yc0 = new -..Lambda.ProxyKeyManager.2.NUic1FAOmjWZyQAPcqtiSqig2yc(this, this.cBJ, dJIKey0);
                    KeyManager.getInstance().addListener(dJIKey0, -$$Lambda$ProxyKeyManager$2$NUic1FAOmjWZyQAPcqtiSqig2yc0);
                    List list0 = (List)ProxyKeyManager.this.cBG.get(this.cBJ);
                    if(list0 == null) {
                        list0 = new CopyOnWriteArrayList();
                        ProxyKeyManager.this.cBG.put(this.cBJ, list0);
                    }
                    list0.add(-$$Lambda$ProxyKeyManager$2$NUic1FAOmjWZyQAPcqtiSqig2yc0);
                }
                return Observable.just(Boolean.valueOf(true));
            }

            private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(KeyView keyView0, DJIKey dJIKey0, Object object0, Object object1) {
                if(object1 != null) {
                    keyView0.transformValue(dJIKey0, object1);
                    ProxyKeyManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProxyKeyManager.this, keyView0, dJIKey0, object1).subscribe();
                }
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }

            public static void lambda$NUic1FAOmjWZyQAPcqtiSqig2yc(com.dji.industry.pilot.common.keyprovider.internal.ProxyKeyManager.2 proxyKeyManager$20, KeyView keyView0, DJIKey dJIKey0, Object object0, Object object1) {
            }
        }

    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(KeyView keyView0, DJIKey dJIKey0, Object object0, ObservableEmitter observableEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(KeyView keyView0, Disposable disposable0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0, ObservableEmitter observableEmitter0) throws Exception {

        class com.dji.industry.pilot.common.keyprovider.internal.ProxyKeyManager.3 implements GetCallback {
            final ProxyKeyManager cBK;
            final ObservableEmitter cBN;

            com.dji.industry.pilot.common.keyprovider.internal.ProxyKeyManager.3(ProxyKeyManager proxyKeyManager0, ObservableEmitter observableEmitter0) {
            }

            @Override  // dji.keysdk.callback.GetCallback
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.keysdk.callback.GetCallback
            public void onSuccess(Object object0) {
                if(!this.cBN.isDisposed()) {
                    this.cBN.onNext(object0);
                    this.cBN.onComplete();
                }
            }
        }

    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0, Object object0, ObservableEmitter observableEmitter0) throws Exception {

        class com.dji.industry.pilot.common.keyprovider.internal.ProxyKeyManager.4 implements SetCallback {
            final ProxyKeyManager cBK;
            final ObservableEmitter cBN;

            com.dji.industry.pilot.common.keyprovider.internal.ProxyKeyManager.4(ProxyKeyManager proxyKeyManager0, ObservableEmitter observableEmitter0) {
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onSuccess() {
                if(!this.cBN.isDisposed()) {
                    this.cBN.onNext(Boolean.valueOf(true));
                    this.cBN.onComplete();
                }
            }
        }

    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0, Object[] arr_object, ObservableEmitter observableEmitter0) throws Exception {

        class com.dji.industry.pilot.common.keyprovider.internal.ProxyKeyManager.5 implements ActionCallback {
            final ProxyKeyManager cBK;
            final ObservableEmitter cBN;

            com.dji.industry.pilot.common.keyprovider.internal.ProxyKeyManager.5(ProxyKeyManager proxyKeyManager0, ObservableEmitter observableEmitter0) {
            }

            @Override  // dji.keysdk.callback.ActionCallback
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.keysdk.callback.ActionCallback
            public void onSuccess() {
                if(!this.cBN.isDisposed()) {
                    this.cBN.onNext(Boolean.valueOf(true));
                    this.cBN.onComplete();
                }
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, KeyView keyView0) {
    }

    static String access$200() {
    }

    public static ProxyKeyManager getInstance() {
    }

    public static void lambda$GERMofyzkIc3GcXMqykazJL84D0(ProxyKeyManager proxyKeyManager0, Disposable disposable0) {
    }

    public static void lambda$PbkrmB6l3-RoPq1Gxi5p0pokAYI(ProxyKeyManager proxyKeyManager0, KeyView keyView0, Disposable disposable0) {
    }

    public static void lambda$YI3w5kbSDAynKPd0zxvL_Fe8w3g(ProxyKeyManager proxyKeyManager0, DJIKey dJIKey0, Object[] arr_object, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$gRg6DLa6JTWfk5lz9cT3xTdr9Yg(DJIKey dJIKey0, ObservableEmitter observableEmitter0) {
        ProxyKeyManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJIKey0, observableEmitter0);
    }

    public static void lambda$mYekJ9ftR6_5jViffWOpBx2zbSo(ProxyKeyManager proxyKeyManager0, DJIKey dJIKey0, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$rDyePA-4froalF3KqdB7UbE2fKg(ProxyKeyManager proxyKeyManager0, DJIKey dJIKey0, Object object0, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$vHpGcmIhbCi3rcKUMswF2q3lwNs(ProxyKeyManager proxyKeyManager0, KeyView keyView0, DJIKey dJIKey0, Object object0, ObservableEmitter observableEmitter0) {
    }
}


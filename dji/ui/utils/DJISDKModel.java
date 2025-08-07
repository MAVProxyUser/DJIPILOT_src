package dji.ui.utils;

import dji.common.error.DJIError;
import dji.keysdk.DJIKey;
import dji.keysdk.KeyManager;
import dji.keysdk.callback.GetCallback;
import dji.keysdk.callback.KeyListener;
import dji.thirdparty.io.reactivex.Observable;
import dji.thirdparty.io.reactivex.ObservableSource;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.functions.Consumer;
import dji.thirdparty.io.reactivex.functions.Function;
import dji.ui.base.DULWidget;
import java.util.List;
import java.util.Map;

public class DJISDKModel {
    static class SingletonHolder {
        private static DJISDKModel mSI;

        static {
        }

        static DJISDKModel eci() {
        }
    }

    private static final String TAG;
    private Map cBF;
    private Map cBG;
    private volatile Disposable mSA;
    private Observable mSB;

    private DJISDKModel() {
    }

    DJISDKModel(dji.ui.utils.DJISDKModel.1 dJISDKModel$10) {
    }

    private void US() {
    }

    private void UT() {
    }

    private void UU() {
    }

    private Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DULWidget dULWidget0) {

        class dji.ui.utils.DJISDKModel.4 implements Consumer {
            final DJISDKModel mSC;
            final DULWidget mSG;

            dji.ui.utils.DJISDKModel.4(DJISDKModel dJISDKModel0, DULWidget dULWidget0) {
            }

            public void accept(Disposable disposable0) throws Exception {
            }

            @Override  // dji.thirdparty.io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
                this.accept(((Disposable)object0));
            }
        }

    }

    private Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0, DULWidget dULWidget0) {

        class dji.ui.utils.DJISDKModel.5 implements Function {
            final DJISDKModel mSC;
            final DULWidget mSD;

            dji.ui.utils.DJISDKModel.5(DJISDKModel dJISDKModel0, DULWidget dULWidget0) {
            }

            public ObservableSource Wwwwwwwwwwwwwww(DJIKey dJIKey0) {

                class dji.ui.utils.DJISDKModel.5.1 implements GetCallback {
                    final DJIKey mSE;
                    final dji.ui.utils.DJISDKModel.5 mSH;

                    dji.ui.utils.DJISDKModel.5.1(dji.ui.utils.DJISDKModel.5 dJISDKModel$50, DJIKey dJIKey0) {
                    }

                    @Override  // dji.keysdk.callback.GetCallback
                    public void onFailure(DJIError dJIError0) {
                    }

                    @Override  // dji.keysdk.callback.GetCallback
                    public void onSuccess(Object object0) {
                    }
                }

            }

            @Override  // dji.thirdparty.io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        }

    }

    private Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, DULWidget dULWidget0) {

        class dji.ui.utils.DJISDKModel.2 implements Function {
            final DJISDKModel mSC;
            final DULWidget mSD;

            dji.ui.utils.DJISDKModel.2(DJISDKModel dJISDKModel0, DULWidget dULWidget0) {
            }

            public ObservableSource Wwwwwwwwwwwwwww(DJIKey dJIKey0) throws Exception {
            }

            @Override  // dji.thirdparty.io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DULWidget dULWidget0) {
    }

    private Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0, DULWidget dULWidget0) {

        class dji.ui.utils.DJISDKModel.3 implements Function {
            final DJISDKModel mSC;
            final DULWidget mSD;

            dji.ui.utils.DJISDKModel.3(DJISDKModel dJISDKModel0, DULWidget dULWidget0) {
            }

            public ObservableSource Wwwwwwwwwwwwwww(DJIKey dJIKey0) {

                class dji.ui.utils.DJISDKModel.3.1 implements GetCallback {
                    final DJIKey mSE;
                    final dji.ui.utils.DJISDKModel.3 mSF;

                    dji.ui.utils.DJISDKModel.3.1(dji.ui.utils.DJISDKModel.3 dJISDKModel$30, DJIKey dJIKey0) {
                    }

                    @Override  // dji.keysdk.callback.GetCallback
                    public void onFailure(DJIError dJIError0) {
                    }

                    @Override  // dji.keysdk.callback.GetCallback
                    public void onSuccess(Object object0) {
                    }
                }


                class dji.ui.utils.DJISDKModel.3.2 implements KeyListener {
                    final DJIKey mSE;
                    final dji.ui.utils.DJISDKModel.3 mSF;

                    dji.ui.utils.DJISDKModel.3.2(dji.ui.utils.DJISDKModel.3 dJISDKModel$30, DJIKey dJIKey0) {
                    }

                    @Override  // dji.keysdk.callback.KeyListener
                    public void onValueChange(Object object0, Object object1) {
                    }
                }

            }

            @Override  // dji.thirdparty.io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        }

    }

    static Map Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISDKModel dJISDKModel0) {
        return dJISDKModel0.cBG;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, DULWidget dULWidget0) {
    }

    static Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISDKModel dJISDKModel0, DJIKey dJIKey0, DULWidget dULWidget0) {
        return dJISDKModel0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJIKey0, dULWidget0);
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISDKModel dJISDKModel0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0, DULWidget dULWidget0) {
        if(KeyManager.getInstance() != null) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJIKey0, dULWidget0);
        }
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, DULWidget dULWidget0) {
        if(KeyManager.getInstance() == null) {
            this.cBF.put(dULWidget0, list0);
            this.UT();
            return;
        }
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(list0, dULWidget0);
    }

    public static DJISDKModel getInstance() {
    }

    class dji.ui.utils.DJISDKModel.1 implements Consumer {
        final DJISDKModel mSC;

        dji.ui.utils.DJISDKModel.1(DJISDKModel dJISDKModel0) {
        }

        public void accept(Disposable disposable0) throws Exception {
        }

        @Override  // dji.thirdparty.io.reactivex.functions.Consumer
        public void accept(Object object0) throws Exception {
        }
    }

}


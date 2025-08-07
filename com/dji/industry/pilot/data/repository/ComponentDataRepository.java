package com.dji.industry.pilot.data.repository;

import com.dji.industry.pandora.logger.LogUtil;
import com.dji.industry.pilot.data.exception.ComponentException;
import com.dji.industry.pilot.domain.model.CameraIndex;
import dji.common.error.DJIError;
import dji.keysdk.DJIKey;
import dji.keysdk.KeyManager;
import dji.keysdk.callback.ActionCallback;
import dji.keysdk.callback.GetCallback;
import dji.keysdk.callback.KeyListener;
import dji.keysdk.callback.SetCallback;
import io.reactivex.Emitter;
import io.reactivex.FlowableEmitter;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;

public class ComponentDataRepository extends BaseDataRepository {
    public class CompletionCallback implements dji.common.util.CommonCallbacks.CompletionCallback {
        final ComponentDataRepository cNU;
        private WeakReference cOa;
        private String methodName;

        public CompletionCallback(ComponentDataRepository componentDataRepository0, ObservableEmitter observableEmitter0) {
        }

        public CompletionCallback(ComponentDataRepository componentDataRepository0, ObservableEmitter observableEmitter0, String s) {
        }

        @Override  // dji.common.util.CommonCallbacks$CompletionCallback
        public void onResult(DJIError dJIError0) {
        }
    }

    public class CompletionCallbackWith implements dji.common.util.CommonCallbacks.CompletionCallbackWith {
        final ComponentDataRepository cNU;
        private ObservableEmitter emitter;
        private String methodName;

        public CompletionCallbackWith(ObservableEmitter observableEmitter0) {
            this.emitter = observableEmitter0;
        }

        public CompletionCallbackWith(ComponentDataRepository componentDataRepository0, ObservableEmitter observableEmitter0, String s) {
        }

        @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWith
        public void onFailure(DJIError dJIError0) {
        }

        @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWith
        public void onSuccess(Object object0) {
        }
    }

    private static final String TAG;
    private static final String cNP;
    private static final String cNQ;
    private static final String cNR;
    private static final String cNS;

    protected int Ooooooo(CameraIndex cameraIndex0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwww(DJIError dJIError0) {
    }

    protected Observable Wwwwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0) {
        return Observable.create(new -..Lambda.ComponentDataRepository.ceytrOZ54-ntAb6VcIiL1cxkaqA(this, dJIKey0)).subscribeOn(Schedulers.ekL());
    }

    protected Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0) {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJIKey0, true, false);
    }

    protected Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0, Object object0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0, ObservableEmitter observableEmitter0) throws Exception {

        class com.dji.industry.pilot.data.repository.ComponentDataRepository.5 implements ActionCallback {
            final ObservableEmitter cBN;
            final ComponentDataRepository cNU;

            com.dji.industry.pilot.data.repository.ComponentDataRepository.5(ComponentDataRepository componentDataRepository0, ObservableEmitter observableEmitter0) {
            }

            @Override  // dji.keysdk.callback.ActionCallback
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.keysdk.callback.ActionCallback
            public void onSuccess() {
            }
        }

    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0, Object[] arr_object, ObservableEmitter observableEmitter0) throws Exception {

        class com.dji.industry.pilot.data.repository.ComponentDataRepository.6 implements ActionCallback {
            final ObservableEmitter cBN;
            final DJIKey cNT;
            final ComponentDataRepository cNU;
            final KeyManager cNZ;

            com.dji.industry.pilot.data.repository.ComponentDataRepository.6(ComponentDataRepository componentDataRepository0, KeyManager keyManager0, DJIKey dJIKey0, ObservableEmitter observableEmitter0) {
            }

            @Override  // dji.keysdk.callback.ActionCallback
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.keysdk.callback.ActionCallback
            public void onSuccess() {
            }
        }

    }

    protected Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0) {

        class com.dji.industry.pilot.data.repository.ComponentDataRepository.2 implements ObservableOnSubscribe {
            final DJIKey cNT;
            final ComponentDataRepository cNU;

            com.dji.industry.pilot.data.repository.ComponentDataRepository.2(DJIKey dJIKey0) {
                ComponentDataRepository.this = componentDataRepository0;
                this.cNT = dJIKey0;
                super();
            }

            @Override  // io.reactivex.ObservableOnSubscribe
            public void subscribe(ObservableEmitter observableEmitter0) throws Exception {

                class com.dji.industry.pilot.data.repository.ComponentDataRepository.2.1 implements GetCallback {
                    final ObservableEmitter cBN;
                    final com.dji.industry.pilot.data.repository.ComponentDataRepository.2 cNV;

                    com.dji.industry.pilot.data.repository.ComponentDataRepository.2.1(ObservableEmitter observableEmitter0) {
                        com.dji.industry.pilot.data.repository.ComponentDataRepository.2.this = componentDataRepository$20;
                        this.cBN = observableEmitter0;
                        super();
                    }

                    @Override  // dji.keysdk.callback.GetCallback
                    public void onFailure(DJIError dJIError0) {
                    }

                    @Override  // dji.keysdk.callback.GetCallback
                    public void onSuccess(Object object0) {
                    }
                }

            }
        }

    }

    protected Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0, Object[] arr_object) {
        return Observable.create(new -..Lambda.ComponentDataRepository.CzzvMeoyccx_S73DrxWw2UlqKGo(this, dJIKey0, arr_object)).subscribeOn(Schedulers.ekL());
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0, Object object0, ObservableEmitter observableEmitter0) throws Exception {

        class com.dji.industry.pilot.data.repository.ComponentDataRepository.4 implements SetCallback {
            final ObservableEmitter cBN;
            final ComponentDataRepository cNU;

            com.dji.industry.pilot.data.repository.ComponentDataRepository.4(ObservableEmitter observableEmitter0) {
                ComponentDataRepository.this = componentDataRepository0;
                this.cBN = observableEmitter0;
                super();
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onSuccess() {
            }
        }

    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0, Object[] arr_object, ObservableEmitter observableEmitter0) throws Exception {

        class com.dji.industry.pilot.data.repository.ComponentDataRepository.7 implements ActionCallback {
            final ObservableEmitter cBN;
            final ComponentDataRepository cNU;

            com.dji.industry.pilot.data.repository.ComponentDataRepository.7(ObservableEmitter observableEmitter0) {
                ComponentDataRepository.this = componentDataRepository0;
                this.cBN = observableEmitter0;
                super();
            }

            @Override  // dji.keysdk.callback.ActionCallback
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.keysdk.callback.ActionCallback
            public void onSuccess() {
            }
        }

    }

    protected Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0) {

        class com.dji.industry.pilot.data.repository.ComponentDataRepository.1 implements ObservableOnSubscribe {
            final DJIKey cNT;
            final ComponentDataRepository cNU;

            com.dji.industry.pilot.data.repository.ComponentDataRepository.1(ComponentDataRepository componentDataRepository0, DJIKey dJIKey0) {
            }

            @Override  // io.reactivex.ObservableOnSubscribe
            public void subscribe(ObservableEmitter observableEmitter0) throws Exception {
            }
        }

    }

    protected Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0, Object object0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ComponentDataRepository componentDataRepository0, DJIError dJIError0) {
        return componentDataRepository0.Wwwwwwwwwwwwwwwwwwwwwwwwww(dJIError0);
    }

    protected Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0, boolean z) {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJIKey0, z, false);
    }

    protected Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0, boolean z, boolean z1) {

        class com.dji.industry.pilot.data.repository.ComponentDataRepository.3 implements ObservableOnSubscribe {
            final DJIKey cNT;
            final ComponentDataRepository cNU;
            final boolean cNW;
            final boolean cNX;

            com.dji.industry.pilot.data.repository.ComponentDataRepository.3(ComponentDataRepository componentDataRepository0, boolean z, DJIKey dJIKey0, boolean z1) {
            }

            private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(KeyListener keyListener0) {
            }

            private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(KeyListener keyListener0) throws Exception {
            }

            public static void lambda$7p1LdyyH6XeWzNEpwcCFKerMqr8(KeyListener keyListener0) {
            }

            public static void lambda$a7uZjcDAYLy0i-WMjfGJJd4J1Rg(KeyListener keyListener0) {
            }

            @Override  // io.reactivex.ObservableOnSubscribe
            public void subscribe(ObservableEmitter observableEmitter0) throws Exception {

                class com.dji.industry.pilot.data.repository.ComponentDataRepository.3.1 implements KeyListener {
                    final ObservableEmitter cBN;
                    final com.dji.industry.pilot.data.repository.ComponentDataRepository.3 cNY;

                    com.dji.industry.pilot.data.repository.ComponentDataRepository.3.1(com.dji.industry.pilot.data.repository.ComponentDataRepository.3 componentDataRepository$30, ObservableEmitter observableEmitter0) {
                    }

                    @Override  // dji.keysdk.callback.KeyListener
                    public void onValueChange(Object object0, Object object1) {
                        if(!this.cBN.isDisposed() && object1 != null) {
                            this.cBN.onNext(object1);
                        }
                    }
                }


                class com.dji.industry.pilot.data.repository.ComponentDataRepository.3.2 implements GetCallback {
                    final ObservableEmitter cBN;
                    final com.dji.industry.pilot.data.repository.ComponentDataRepository.3 cNY;

                    com.dji.industry.pilot.data.repository.ComponentDataRepository.3.2(com.dji.industry.pilot.data.repository.ComponentDataRepository.3 componentDataRepository$30, ObservableEmitter observableEmitter0) {
                    }

                    @Override  // dji.keysdk.callback.GetCallback
                    public void onFailure(DJIError dJIError0) {
                    }

                    @Override  // dji.keysdk.callback.GetCallback
                    public void onSuccess(Object object0) {
                    }
                }

            }
        }

    }

    protected Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0, Object[] arr_object) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Emitter emitter0, DJIError dJIError0) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Emitter emitter0, DJIError dJIError0, Class class0) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Emitter emitter0, Class class0) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Emitter emitter0, String s) {
        LogUtil.e(s, new Object[0]);
        if((emitter0 instanceof ObservableEmitter)) {
            if(!((ObservableEmitter)emitter0).isDisposed()) {
                emitter0.onError(new ComponentException(s));
                return;
            }
        }
        else if(((emitter0 instanceof FlowableEmitter)) && !((FlowableEmitter)emitter0).isCancelled()) {
            emitter0.onError(new ComponentException(s));
        }
    }

    public static void lambda$Al6wUEjII40whNvsucKQ537bxQA(ComponentDataRepository componentDataRepository0, DJIKey dJIKey0, Object[] arr_object, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$CzzvMeoyccx_S73DrxWw2UlqKGo(ComponentDataRepository componentDataRepository0, DJIKey dJIKey0, Object[] arr_object, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$ceytrOZ54-ntAb6VcIiL1cxkaqA(ComponentDataRepository componentDataRepository0, DJIKey dJIKey0, ObservableEmitter observableEmitter0) {
    }
}


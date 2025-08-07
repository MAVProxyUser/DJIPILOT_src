package com.dji.industry.pilot.playback.data.repository.impl;

import com.dji.industry.pilot.playback.data.error.ComponentUnavailableException;
import dji.common.error.DJIError;
import dji.keysdk.DJIKey;
import dji.keysdk.KeyManager;
import dji.keysdk.callback.ActionCallback;
import dji.keysdk.callback.GetCallback;
import dji.keysdk.callback.KeyListener;
import dji.keysdk.callback.SetCallback;
import dji.sdk.accessory.AccessoryAggregation;
import dji.sdk.accessory.speaker.Speaker;
import dji.sdk.airlink.AirLink;
import dji.sdk.base.BaseProduct;
import io.reactivex.Completable;
import io.reactivex.CompletableEmitter;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import java.util.ArrayList;
import java.util.List;

public class ComponentRepository {
    public class CompletionCallback implements dji.common.util.CommonCallbacks.CompletionCallback {
        final ComponentRepository gfF;
        private CompletableEmitter gfG;

        public CompletionCallback(ComponentRepository componentRepository0, CompletableEmitter completableEmitter0) {
        }

        @Override  // dji.common.util.CommonCallbacks$CompletionCallback
        public void onResult(DJIError dJIError0) {
        }
    }

    public class CompletionCallbackWith implements dji.common.util.CommonCallbacks.CompletionCallbackWith {
        final ComponentRepository gfF;
        private SingleEmitter gfH;

        public CompletionCallbackWith(ComponentRepository componentRepository0, SingleEmitter singleEmitter0) {
        }

        @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWith
        public void onFailure(DJIError dJIError0) {
        }

        @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWith
        public void onSuccess(Object object0) {
        }
    }

    private void Kkkkkkkkkkkkk(SingleEmitter singleEmitter0) throws Exception {
        if(this.getAirLink() != null) {
            singleEmitter0.onSuccess(this.getAirLink());
            return;
        }
        singleEmitter0.onError(new Throwable("AirLink not available"));
    }

    protected Observable Wwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0) {
    }

    protected Single Wwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0) {
    }

    protected Completable Wwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0, Object object0) {
    }

    protected Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0, Object object0) {
        if(KeyManager.getInstance() != null) {
            return KeyManager.getInstance().getValue(dJIKey0) == null ? object0 : KeyManager.getInstance().getValue(dJIKey0);
        }
        return object0;
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0, ObservableEmitter observableEmitter0) throws Exception {
        if(KeyManager.getInstance() != null) {
            Object object0 = KeyManager.getInstance().getValue(dJIKey0);
            if(object0 != null) {
                observableEmitter0.onNext(object0);
            }
            -..Lambda.ComponentRepository.sLtZA-mmVk8g2buqUJPEnVpwSLw -$$Lambda$ComponentRepository$sLtZA-mmVk8g2buqUJPEnVpwSLw0 = new -..Lambda.ComponentRepository.sLtZA-mmVk8g2buqUJPEnVpwSLw(observableEmitter0);
            KeyManager.getInstance().addListener(dJIKey0, -$$Lambda$ComponentRepository$sLtZA-mmVk8g2buqUJPEnVpwSLw0);
            observableEmitter0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.ComponentRepository.zItiLKfNN9zTdgkoO1RBIqqBLKA(-$$Lambda$ComponentRepository$sLtZA-mmVk8g2buqUJPEnVpwSLw0));
            return;
        }
        observableEmitter0.onError(new ComponentUnavailableException(KeyManager.class));
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(KeyListener keyListener0) throws Exception {
    }

    protected Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0, Object[] arr_object) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObservableEmitter observableEmitter0, Object object0, Object object1) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0, SingleEmitter singleEmitter0) throws Exception {

        class com.dji.industry.pilot.playback.data.repository.impl.ComponentRepository.1 implements GetCallback {
            final SingleEmitter ewS;
            final ComponentRepository gfF;

            com.dji.industry.pilot.playback.data.repository.impl.ComponentRepository.1(SingleEmitter singleEmitter0) {
                ComponentRepository.this = componentRepository0;
                this.ewS = singleEmitter0;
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

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0, Object object0, CompletableEmitter completableEmitter0) throws Exception {
        if(KeyManager.getInstance() != null) {
            KeyManager.getInstance().setValue(dJIKey0, object0, new SetCallback(completableEmitter0, dJIKey0, object0) {
                final DJIKey cNT;
                final CompletableEmitter cQv;
                final ComponentRepository gfF;
                final Object val$value;

                @Override  // dji.keysdk.callback.SetCallback
                public void onFailure(DJIError dJIError0) {
                }

                @Override  // dji.keysdk.callback.SetCallback
                public void onSuccess() {
                }
            });
            return;
        }
        completableEmitter0.onError(new ComponentUnavailableException(KeyManager.class));
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0, Object[] arr_object, CompletableEmitter completableEmitter0) throws Exception {

        class com.dji.industry.pilot.playback.data.repository.impl.ComponentRepository.3 implements ActionCallback {
            final CompletableEmitter cQv;
            final ComponentRepository gfF;

            com.dji.industry.pilot.playback.data.repository.impl.ComponentRepository.3(ComponentRepository componentRepository0, CompletableEmitter completableEmitter0) {
            }

            @Override  // dji.keysdk.callback.ActionCallback
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.keysdk.callback.ActionCallback
            public void onSuccess() {
            }
        }

    }

    protected Single bAJ() {
    }

    protected Speaker bAK() {
    }

    protected AccessoryAggregation getAccessoryAggregation() {
    }

    protected AirLink getAirLink() {
    }

    protected List getCameras() {
        List list2;
        List list1;
        List list0;
        synchronized(this) {
            if(this.getProduct() != null) {
                if(this.getProduct().getCameras() != null) {
                    list1 = this.getProduct().getCameras();
                    return list1;
                }
                list0 = new ArrayList();
                return list0;
            }
            list2 = new ArrayList();
            return list2;
        }
        return list0;
    }

    protected BaseProduct getProduct() {
    }

    public static void lambda$Ln1xIojO4xqQkZ19pKaGN-YY_xA(ComponentRepository componentRepository0, SingleEmitter singleEmitter0) {
    }

    public static void lambda$RrZhLMkZ7mNOyh1HeTE4LZypw-Y(ComponentRepository componentRepository0, DJIKey dJIKey0, SingleEmitter singleEmitter0) {
    }

    public static void lambda$XH0aML0nvN211e6b-VMjWy6HJ5w(ComponentRepository componentRepository0, DJIKey dJIKey0, Object object0, CompletableEmitter completableEmitter0) {
    }

    public static void lambda$joJOBfi2a5CtIaEN5da1LyJcPw4(DJIKey dJIKey0, ObservableEmitter observableEmitter0) {
        ComponentRepository.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJIKey0, observableEmitter0);
    }

    public static void lambda$lZvtV8PfNdCKlxw7XQxnnlYgoLQ(ComponentRepository componentRepository0, DJIKey dJIKey0, Object[] arr_object, CompletableEmitter completableEmitter0) {
    }

    public static void lambda$sLtZA-mmVk8g2buqUJPEnVpwSLw(ObservableEmitter observableEmitter0, Object object0, Object object1) {
    }

    public static void lambda$zItiLKfNN9zTdgkoO1RBIqqBLKA(KeyListener keyListener0) {
    }
}


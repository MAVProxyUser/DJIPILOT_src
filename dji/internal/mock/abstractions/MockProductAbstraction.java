package dji.internal.mock.abstractions;

import dji.common.product.Model;
import dji.midware.component.DJIComponentManager.PlatformType;
import dji.sdksharedlib.hardware.abstractions.product.DJIProductAbstraction;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.thirdparty.rx.Observable;
import dji.thirdparty.rx.functions.Func1;

public class MockProductAbstraction extends DJIProductAbstraction {
    private boolean isConnected;
    private boolean jFO;
    private Model jFP;
    private PlatformType jFQ;

    public MockProductAbstraction() {
        this.isConnected = false;
        this.jFO = true;
        this.jFP = Model.MAVIC_PRO;
        this.jFQ = PlatformType.FoldingDrone;
        this.deq();
    }

    static PlatformType Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MockProductAbstraction mockProductAbstraction0) {
    }

    static Model Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MockProductAbstraction mockProductAbstraction0) {
        return mockProductAbstraction0.jFP;
    }

    static DJISDKCacheKey Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MockProductAbstraction mockProductAbstraction0, String s) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MockProductAbstraction mockProductAbstraction0, Object object0, DJISDKCacheKey dJISDKCacheKey0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MockProductAbstraction mockProductAbstraction0, Object object0, String s) {
    }

    static DJISDKCacheKey Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MockProductAbstraction mockProductAbstraction0, String s) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MockProductAbstraction mockProductAbstraction0, Object object0, DJISDKCacheKey dJISDKCacheKey0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MockProductAbstraction mockProductAbstraction0, Object object0, String s) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MockProductAbstraction mockProductAbstraction0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MockProductAbstraction mockProductAbstraction0, boolean z) {
    }

    private void deq() {

        class dji.internal.mock.abstractions.MockProductAbstraction.1 implements Func1 {
            final MockProductAbstraction jFR;

            dji.internal.mock.abstractions.MockProductAbstraction.1(MockProductAbstraction mockProductAbstraction0) {
            }

            public Observable QQOOOOOOOO(Long long0) {
            }

            @Override  // dji.thirdparty.rx.functions.Func1
            public Object call(Object object0) {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.product.DJIProductAbstraction
    public void der() {

        class dji.internal.mock.abstractions.MockProductAbstraction.2 implements Func1 {
            final MockProductAbstraction jFR;

            dji.internal.mock.abstractions.MockProductAbstraction.2(MockProductAbstraction mockProductAbstraction0) {
            }

            public Observable QQOOOOOOOO(Long long0) {
            }

            @Override  // dji.thirdparty.rx.functions.Func1
            public Object call(Object object0) {
            }
        }

    }
}


package com.dji.industry.pilot.logics;

import com.dji.industry.pandora.utils.RxUtils;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import dji.common.product.Model;
import dji.keysdk.DJIKey;
import dji.log.DJILog;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;

public class ProductSupportLogic implements KeyView, IBusinessLogic {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class SupportEvent extends Enum {
        public static final enum SupportEvent NONSUPPORT;
        public static final enum SupportEvent SUPPORT;
        private static final SupportEvent[] eNV;

        static {
        }

        private SupportEvent(String s, int v) {
        }

        public static SupportEvent valueOf(String s) {
        }

        public static SupportEvent[] values() {
        }
    }

    private static final String TAG;
    private Disposable csu;
    private KeyPresenter drg;
    private DJIKey dtR;
    private static boolean eNT;
    private Model eNU;

    static {
    }

    private boolean Wwwwwwwwwwwwwwwwwwww(Model model0) {
    }

    private void aXa() {
    }

    @Override  // com.dji.industry.pilot.logics.IBusinessLogic
    public void destroy() {
    }

    public static void lambda$EU09EqB20MMPAOfO_Qj17pJkh9I(ProductSupportLogic productSupportLogic0) {
    }

    @Override  // com.dji.industry.pilot.logics.IBusinessLogic
    public void start() {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
        if(dJIKey0.equals(this.dtR)) {
            DJILog.d(ProductSupportLogic.TAG, "model=" + ((Model)object0) + " isSupport=" + this.Wwwwwwwwwwwwwwwwwwww(((Model)object0)), new Object[]{ProductSupportLogic.TAG});
            if(((Model)object0) != null && ((Model)object0) != this.eNU) {
                this.eNU = (Model)object0;
                RxUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.csu);
                this.csu = AndroidSchedulers.eiu().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.ProductSupportLogic.EU09EqB20MMPAOfO_Qj17pJkh9I(this), 4000L, TimeUnit.MILLISECONDS);
            }
        }
    }

    class com.dji.industry.pilot.logics.ProductSupportLogic.1 {
        static final int[] cZP;

        static {
        }
    }

}


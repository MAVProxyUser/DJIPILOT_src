package dji.sdksharedlib.hardware.abstractions;

import android.text.TextUtils;
import dji.common.error.DJIError;
import dji.common.error.DJISDKCacheError;
import dji.log.DJILog;
import dji.sdksharedlib.hardware.extension.DJISDKCacheCollectorCharacteristics;
import dji.sdksharedlib.hardware.extension.DJISDKMergeHandler.DJISDKMergeSignal;
import dji.sdksharedlib.hardware.extension.DJISDKMergeHandler;
import dji.sdksharedlib.hardware.module.BaseModule;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey.Builder;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIActionCallback;
import dji.sdksharedlib.listener.DJIGetCallback;
import dji.sdksharedlib.listener.DJISetCallback;
import dji.sdksharedlib.store.DJISDKCacheParamValue;
import dji.sdksharedlib.store.DJISDKCacheStoreLayer;
import dji.sdksharedlib.util.DJISDKCacheThreadManager;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public abstract class DJISDKCacheHWAbstraction {
    public class DefaultActionInnerCallback implements InnerCallback {
        private String key;
        private DJIActionCallback lNm;
        private Object[] lNn;
        final DJISDKCacheHWAbstraction lNo;

        public DefaultActionInnerCallback(DJISDKCacheHWAbstraction dJISDKCacheHWAbstraction0, String s, DJIActionCallback dJIActionCallback0, Object[] arr_object) {
        }

        static DJIActionCallback Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DefaultActionInnerCallback dJISDKCacheHWAbstraction$DefaultActionInnerCallback0) {
        }

        @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
        public void onFails(DJIError dJIError0) {
            if(this.lNm != null) {
                DJISDKCacheThreadManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new Runnable(dJIError0) {
                    final DefaultActionInnerCallback lNq;
                    final DJIError val$error;

                    @Override
                    public void run() {
                    }
                }, true);
            }
        }

        @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
        public void onSuccess(Object object0) {

            class dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.DefaultActionInnerCallback.1 implements Runnable {
                final Object lNp;
                final DefaultActionInnerCallback lNq;

                dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.DefaultActionInnerCallback.1(Object object0) {
                    DefaultActionInnerCallback.this = dJISDKCacheHWAbstraction$DefaultActionInnerCallback0;
                    this.lNp = object0;
                    super();
                }

                @Override
                public void run() {
                }
            }

        }
    }

    public class DefaultGetInnerCallback implements GetterInnerCallback {
        final DJISDKCacheHWAbstraction lNo;
        private DJISDKCacheKey lNr;
        private DJIGetCallback lNs;

        public DefaultGetInnerCallback(DJISDKCacheHWAbstraction dJISDKCacheHWAbstraction0, DJISDKCacheKey dJISDKCacheKey0, DJIGetCallback dJIGetCallback0) {
        }

        static DJIGetCallback Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DefaultGetInnerCallback dJISDKCacheHWAbstraction$DefaultGetInnerCallback0) {
        }

        @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$GetterInnerCallback
        public boolean dSj() {
        }

        @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
        public void onFails(DJIError dJIError0) {

            class dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.DefaultGetInnerCallback.1 implements Runnable {
                final DefaultGetInnerCallback lNt;
                final DJIError val$error;

                dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.DefaultGetInnerCallback.1(DefaultGetInnerCallback dJISDKCacheHWAbstraction$DefaultGetInnerCallback0, DJIError dJIError0) {
                }

                @Override
                public void run() {
                    DefaultGetInnerCallback.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lNt).onFails(this.val$error);
                }
            }

        }

        @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
        public void onSuccess(Object object0) {
        }
    }

    public class DefaultSetInnerCallback implements InnerCallback {
        final DJISDKCacheHWAbstraction lNo;
        private DJISDKCacheKey lNr;
        private DJISetCallback lNu;
        private Object value;

        public DefaultSetInnerCallback(DJISDKCacheHWAbstraction dJISDKCacheHWAbstraction0, DJISDKCacheKey dJISDKCacheKey0, Object object0, DJISetCallback dJISetCallback0) {
        }

        static DJISetCallback Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DefaultSetInnerCallback dJISDKCacheHWAbstraction$DefaultSetInnerCallback0) {
        }

        @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
        public void onFails(DJIError dJIError0) {
            if(this.lNu != null) {
                DJISDKCacheThreadManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new Runnable(dJIError0) {
                    final DefaultSetInnerCallback lNv;
                    final DJIError val$error;

                    {
                        DefaultSetInnerCallback.this = dJISDKCacheHWAbstraction$DefaultSetInnerCallback0;
                        this.val$error = dJIError0;
                        super();
                    }

                    @Override
                    public void run() {
                    }
                }, true);
            }
        }

        @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
        public void onSuccess(Object object0) {

            class dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.DefaultSetInnerCallback.2 implements Runnable {
                final DefaultSetInnerCallback lNv;

                dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.DefaultSetInnerCallback.2(DefaultSetInnerCallback dJISDKCacheHWAbstraction$DefaultSetInnerCallback0) {
                }

                @Override
                public void run() {
                }
            }

        }
    }

    public interface GetterInnerCallback extends InnerCallback {
        boolean dSj();
    }

    public interface InnerCallback {
        void onFails(DJIError arg1);

        void onSuccess(Object arg1);
    }

    public interface OnValueChangeListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object arg1, DJISDKCacheKey arg2);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object arg1, DJISDKCacheKey arg2);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object arg1, DJISDKCacheKey arg2, UpdateStoreForGetterCallback arg3);
    }

    public class UpdateStoreForGetterCallback implements GetterInnerCallback {
        final DJISDKCacheHWAbstraction lNo;
        private DJISDKCacheKey lNr;
        private DJIGetCallback lNs;

        public UpdateStoreForGetterCallback(DJISDKCacheHWAbstraction dJISDKCacheHWAbstraction0, DJISDKCacheKey dJISDKCacheKey0, DJIGetCallback dJIGetCallback0) {
        }

        public UpdateStoreForGetterCallback(DJISDKCacheHWAbstraction dJISDKCacheHWAbstraction0, DJIGetCallback dJIGetCallback0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISDKCacheParamValue dJISDKCacheParamValue0) {

            class dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.UpdateStoreForGetterCallback.1 implements Runnable {
                final DJISDKCacheParamValue lNw;
                final UpdateStoreForGetterCallback lNx;

                dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.UpdateStoreForGetterCallback.1(UpdateStoreForGetterCallback dJISDKCacheHWAbstraction$UpdateStoreForGetterCallback0, DJISDKCacheParamValue dJISDKCacheParamValue0) {
                }

                @Override
                public void run() {
                    UpdateStoreForGetterCallback.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lNx).onSuccess(this.lNw);
                }
            }

        }

        static DJIGetCallback Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpdateStoreForGetterCallback dJISDKCacheHWAbstraction$UpdateStoreForGetterCallback0) {
        }

        @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$GetterInnerCallback
        public boolean dSj() {
        }

        @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
        public void onFails(DJIError dJIError0) {

            class dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.UpdateStoreForGetterCallback.3 implements Runnable {
                final UpdateStoreForGetterCallback lNx;
                final DJIError val$error;

                dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.UpdateStoreForGetterCallback.3(UpdateStoreForGetterCallback dJISDKCacheHWAbstraction$UpdateStoreForGetterCallback0, DJIError dJIError0) {
                }

                @Override
                public void run() {
                }
            }

        }

        @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
        public void onSuccess(Object object0) {

            class dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.UpdateStoreForGetterCallback.2 implements Runnable {
                final DJISDKCacheParamValue lNw;
                final UpdateStoreForGetterCallback lNx;

                dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.UpdateStoreForGetterCallback.2(DJISDKCacheParamValue dJISDKCacheParamValue0) {
                    UpdateStoreForGetterCallback.this = dJISDKCacheHWAbstraction$UpdateStoreForGetterCallback0;
                    this.lNw = dJISDKCacheParamValue0;
                    super();
                }

                @Override
                public void run() {
                }
            }

        }
    }

    protected static final int FULL_SERIAL_NUM;
    protected static final int LEGACY_SERIAL_NUM;
    protected static final int SHORT_SERIAL_NUM;
    private static final String TAG;
    public int index;
    protected int lIJ;
    protected static final int lMX;
    protected DJISDKCacheKey lMY;
    protected String lMZ;
    private Builder lNa;
    protected static final DJISDKMergeHandler lNb;
    protected Map lNc;
    private Map lNd;
    private Map lNe;
    private Map lNf;
    protected Map lNg;
    protected Map lNh;
    protected List lNi;
    private Map lNj;
    private Map lNk;
    private Map lNl;
    protected OnValueChangeListener onValueChangeListener;

    static {
    }

    public DJISDKCacheKey AY(String s) {
    }

    private void AZ(String s) {
    }

    private void Ba(String s) {
        this.lNc.remove(s);
        this.lNg.remove(s);
    }

    private List Kkkk(Class class0) {
    }

    public DJISDKCacheHWAbstraction Wwwwwwwwwwwwww(DJISDKCacheKey dJISDKCacheKey0) {
    }

    public DJISDKCacheKeyCharacteristics Wwwwwwwwwwwwwww(DJISDKCacheKey dJISDKCacheKey0) {
        return dJISDKCacheKey0 == null || dJISDKCacheKey0.dXy() != null ? ((DJISDKCacheKeyCharacteristics)this.lNc.get(dJISDKCacheKey0.dXy())) : null;
    }

    private int Wwwwwwwwwwwwwwww(DJISDKCacheKey dJISDKCacheKey0) {
    }

    public int Wwwwwwwwwwwwwwwww(DJISDKCacheKey dJISDKCacheKey0) {
    }

    public boolean Wwwwwwwwwwwwwwwwww(DJISDKCacheKey dJISDKCacheKey0) {
        return this.lNc.containsKey(dJISDKCacheKey0.dXy());
    }

    public boolean Wwwwwwwwwwwwwwwwwww(DJISDKCacheKey dJISDKCacheKey0) {
    }

    protected DJISDKCacheKey Wwwwwwwwwwwwwwwwwwww(DJISDKCacheKey dJISDKCacheKey0) {
    }

    public DJISDKCacheUpdateType Wwwwwwwwwwwwwwwwwwwww(DJISDKCacheKey dJISDKCacheKey0) {
        if(dJISDKCacheKey0 != null && dJISDKCacheKey0.dXy() != null && (this.lNg.containsKey(dJISDKCacheKey0.dXy()))) {
            return ((DJISDKCacheKeyCharacteristics)this.lNg.get(dJISDKCacheKey0.dXy())).lNz;
        }
        DJILog.d("DJISDKCacheHWAbstraction", "getUpdatType is null! keyPath=" + dJISDKCacheKey0.toString(), new Object[0]);
        return null;
    }

    protected void Wwwwwwwwwwwwwwwwwwwwww(Class class0, Class class1) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwww(DJISDKCacheKey dJISDKCacheKey0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, String s) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, String s) {
        if(this.onValueChangeListener != null) {
            DJISDKCacheKey dJISDKCacheKey0 = this.AY(s);
            this.onValueChangeListener.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(object0, dJISDKCacheKey0);
        }
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, DJISDKCacheKey dJISDKCacheKey0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISDKCacheKey dJISDKCacheKey0, DJIActionCallback dJIActionCallback0, Object[] arr_object) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISDKCacheKey dJISDKCacheKey0, DJIGetCallback dJIGetCallback0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISDKCacheKey dJISDKCacheKey0, Object object0, DJISetCallback dJISetCallback0) {
        String s = dJISDKCacheKey0.dXw();
        DJISDKCacheKey dJISDKCacheKey1 = dJISDKCacheKey0.dXA();
        ((DJISDKCacheHWAbstraction)((Map)this.lNh.get(s)).get(Integer.valueOf(dJISDKCacheKey0.dXx()))).setValue(dJISDKCacheKey1, object0, dJISetCallback0);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Method method0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, DJISDKCacheKey dJISDKCacheKey0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISDKCacheKey dJISDKCacheKey0, DJIActionCallback dJIActionCallback0, Object[] arr_object) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISDKCacheKey dJISDKCacheKey0, Object object0, DJISetCallback dJISetCallback0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Method method0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISDKCacheKey dJISDKCacheKey0, DJIGetCallback dJIGetCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, DJISDKCacheKey dJISDKCacheKey0, UpdateStoreForGetterCallback dJISDKCacheHWAbstraction$UpdateStoreForGetterCallback0) {
        OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0 = this.onValueChangeListener;
        if(dJISDKCacheHWAbstraction$OnValueChangeListener0 != null) {
            dJISDKCacheHWAbstraction$OnValueChangeListener0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(object0, this.Wwwwwwwwwwwwwwwwwwww(dJISDKCacheKey0), dJISDKCacheHWAbstraction$UpdateStoreForGetterCallback0);
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISDKCacheKeyCharacteristics dJISDKCacheKeyCharacteristics0, DJISDKCacheError dJISDKCacheError0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, DJISDKCacheKeyCharacteristics dJISDKCacheKeyCharacteristics0, DJIGetCallback dJIGetCallback0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, int v) {
        if(s != null && s1 != null) {
            ((DJISDKCacheCollectorCharacteristics)this.lNc.get(s)).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((DJISDKCacheKeyCharacteristics)this.lNc.get(s1)), dJISDKCacheHWAbstraction$InnerCallback0);
            DJISDKMergeSignal dJISDKMergeHandler$DJISDKMergeSignal0 = new DJISDKMergeSignal(this, ((DJISDKCacheCollectorCharacteristics)this.lNc.get(s)));
            DJISDKCacheHWAbstraction.lNb.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJISDKMergeHandler$DJISDKMergeSignal0, v);
            return;
        }
        throw new RuntimeException("Logic error");
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Method method0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISDKCacheKey dJISDKCacheKey0, DJIActionCallback dJIActionCallback0, Object[] arr_object) {
        return false;
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISDKCacheKey dJISDKCacheKey0, Object object0, DJISetCallback dJISetCallback0) {
    }

    private Object[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object[] arr_object, Object object0) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISDKCacheHWAbstraction dJISDKCacheHWAbstraction0, String s, int v, DJISDKCacheStoreLayer dJISDKCacheStoreLayer0) {
        synchronized(this) {
            if(dJISDKCacheHWAbstraction0 != null) {
                if((dJISDKCacheHWAbstraction0 instanceof DJISubComponentHWAbstraction)) {
                    ((DJISubComponentHWAbstraction)dJISDKCacheHWAbstraction0).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lMY.dXv(), this.lMY.getIndex(), s, v, dJISDKCacheStoreLayer0, this.onValueChangeListener);
                }
                else {
                    dJISDKCacheHWAbstraction0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, v, dJISDKCacheStoreLayer0, this.onValueChangeListener);
                }
                Map map0 = this.lNh.containsKey(s) ? ((Map)this.lNh.get(s)) : new ConcurrentHashMap();
                map0.put(Integer.valueOf(v), dJISDKCacheHWAbstraction0);
                this.lNh.put(s, map0);
            }
        }
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseModule baseModule0) {
        synchronized(this) {
            if(!this.lNi.contains(baseModule0)) {
                baseModule0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.index, this.lIJ, this.lMY, this, this.onValueChangeListener);
                this.lNi.add(baseModule0);
            }
        }
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISDKCacheStoreLayer dJISDKCacheStoreLayer0) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, DJISDKCacheUpdateType dJISDKCacheUpdateType0, int v1, int v2, int v3, Class[] arr_class) {
        if(this.lNc.containsKey(s)) {
            return;
        }
        DJISDKCacheKeyCharacteristics dJISDKCacheKeyCharacteristics0 = new DJISDKCacheKeyCharacteristics(s, v, dJISDKCacheUpdateType0, v1, v2, v3, arr_class);
        dJISDKCacheKeyCharacteristics0.Tb(v3);
        this.lNc.put(s, dJISDKCacheKeyCharacteristics0);
        this.lNg.put(s, dJISDKCacheKeyCharacteristics0);
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, DJISDKCacheStoreLayer dJISDKCacheStoreLayer0) {
        synchronized(this) {
            if(this.lNh != null && this.lNh.size() > 0 && (this.lNh.containsKey(s))) {
                Map map0 = (Map)this.lNh.get(s);
                if(map0.containsKey(Integer.valueOf(v))) {
                    DJISDKCacheHWAbstraction dJISDKCacheHWAbstraction0 = (DJISDKCacheHWAbstraction)map0.get(Integer.valueOf(v));
                    if(dJISDKCacheHWAbstraction0 != null) {
                        dJISDKCacheHWAbstraction0.destroy();
                        if(dJISDKCacheStoreLayer0 != null) {
                            dJISDKCacheStoreLayer0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lMZ, this.index, s, v);
                        }
                    }
                    map0.remove(Integer.valueOf(v));
                }
            }
        }
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, DJISDKCacheStoreLayer dJISDKCacheStoreLayer0, OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, DJISDKCacheStoreLayer dJISDKCacheStoreLayer0) {
    }

    public int dRW() {
    }

    protected void dRX() {
    }

    protected void dRY() {
    }

    protected void dRZ() {
    }

    private ArrayList dSa() {
    }

    protected void dSb() {
    }

    private void dSc() {
        this.lNc = new HashMap();
    }

    private DJISDKCacheKeyCharacteristics dSd() {
    }

    private ArrayList dSe() {
    }

    public Map dSf() {
        return this.lNd;
    }

    private Map dSg() {
    }

    protected void dSh() {
    }

    public Map dSi() {
    }

    protected abstract void deb();

    public void dej() {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean.valueOf(true), this.AY("Connection"));
        this.dSh();
        for(Object object0: this.lNi) {
            ((BaseModule)object0).dej();
        }
    }

    public void destroy() {
    }

    public String getHashSerialNum(String s, int v) {
    }

    private String getMD5Full(String s) {
    }

    private String getMD5Legacy(String s) {
    }

    public void getValue(DJISDKCacheKey dJISDKCacheKey0, DJIGetCallback dJIGetCallback0) {
    }

    public boolean isKeySupported(DJISDKCacheKey dJISDKCacheKey0) {
        String s = dJISDKCacheKey0.dXw();
        if(TextUtils.isEmpty(s)) {
            return this.lNc.containsKey(dJISDKCacheKey0.dXy());
        }
        if(this.lNh.containsKey(s)) {
            DJISDKCacheHWAbstraction dJISDKCacheHWAbstraction0 = (DJISDKCacheHWAbstraction)((Map)this.lNh.get(s)).get(Integer.valueOf(dJISDKCacheKey0.dXx()));
            return dJISDKCacheHWAbstraction0 == null ? false : dJISDKCacheHWAbstraction0.isKeySupported(dJISDKCacheKey0);
        }
        return false;
    }

    public void performAction(DJISDKCacheKey dJISDKCacheKey0, DJIActionCallback dJIActionCallback0, Object[] arr_object) {
    }

    public void setValue(DJISDKCacheKey dJISDKCacheKey0, Object object0, DJISetCallback dJISetCallback0) {
    }
}


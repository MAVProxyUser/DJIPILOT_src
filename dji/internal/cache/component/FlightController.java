package dji.internal.cache.component;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import dji.internal.cache.SdkCacheComponent;
import dji.internal.cache.base.SdkBaseCache.ReadResultCallback;
import dji.internal.cache.base.SdkBaseCache.WriteResultCallback;
import dji.midware.component.DJIComponentManager.PlatformType;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.manager.P3.DJIFlycParamInfoManager;
import dji.midware.data.model.P3.DataFlycGetParams;
import dji.midware.data.params.P3.ParamInfo;
import dji.midware.interfaces.DJIDataCallBack;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map.Entry;
import java.util.Set;

public class FlightController extends SdkCacheComponent {
    class GetterDJIDataCallBack implements DJIDataCallBack {
        final FlightController jpt;
        private HashMap jpu;

        public GetterDJIDataCallBack(HashMap hashMap0) {
            this.jpu = hashMap0;
        }

        @Override  // dji.midware.interfaces.DJIDataCallBack
        public void onFailure(Ccode ccode0) {
        }

        @Override  // dji.midware.interfaces.DJIDataCallBack
        public void onSuccess(Object object0) {
        }
    }

    static class GetterItem {
        public ReadResultCallback jpk;
        public Key jpv;

        public GetterItem(Key flightController$Key0, ReadResultCallback sdkBaseCache$ReadResultCallback0) {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Key extends Enum {
        public static final enum Key LimitHeight;
        private static final Key[] jpw;
        private String name;
        private boolean supportGetter;
        private boolean supportPush;
        private boolean supportSetter;
        private Class valueClass;

        static {
        }

        private Key(String s, int v, String s1) {
            super(s, v);
            this.supportPush = false;
            this.supportGetter = true;
            this.supportSetter = true;
            this.valueClass = Number.class;
            this.name = s1;
        }

        public String getName() {
        }

        public Class getValueClass() {
        }

        public boolean isSupportGetter() {
        }

        public boolean isSupportPush() {
        }

        public boolean isSupportSetter() {
        }

        public static Key valueOf(String s) {
        }

        public static Key[] values() {
        }
    }

    public static class Range {
        public Number max;
        public Number min;

        public Range(Number number0, Number number1) {
        }
    }

    class SetterDJIDataCallBack implements DJIDataCallBack {
        private WriteResultCallback jpl;
        final FlightController jpt;
        private Key jpv;
        private Object value;

        public SetterDJIDataCallBack(FlightController flightController0, Key flightController$Key0, Object object0, WriteResultCallback sdkBaseCache$WriteResultCallback0) {
        }

        @Override  // dji.midware.interfaces.DJIDataCallBack
        public void onFailure(Ccode ccode0) {
        }

        @Override  // dji.midware.interfaces.DJIDataCallBack
        public void onSuccess(Object object0) {
        }
    }

    private HashMap jpp;
    private static final int jpq;
    private static final int jpr;
    private Handler jps;

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightController flightController0, Object object0, Object object1) {
        flightController0.Kkkkkkkkkk(object0, object1);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Key flightController$Key0, ReadResultCallback sdkBaseCache$ReadResultCallback0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Key flightController$Key0, Object object0, WriteResultCallback sdkBaseCache$WriteResultCallback0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightController flightController0, Object object0, Object object1) {
    }

    public Range Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Key flightController$Key0) {
        if(flightController$Key0 != null && flightController$Key0.getValueClass() != Boolean.class) {
            ParamInfo paramInfo0 = DJIFlycParamInfoManager.read(flightController$Key0.getName());
            return paramInfo0 == null ? null : new Range(paramInfo0.range.kKf, paramInfo0.range.kKg);
        }
        return null;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GetterItem flightController$GetterItem0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightController flightController0) {
        flightController0.aKY();
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightController flightController0, GetterItem flightController$GetterItem0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightController flightController0, Object object0, Object object1) {
        flightController0.Kkkkkkkkkkk(object0, object1);
    }

    public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Key flightController$Key0) {
        if(flightController$Key0 == null) {
            return null;
        }
        if(!flightController$Key0.isSupportPush()) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(flightController$Key0, null);
        }
        return super.getValue(flightController$Key0);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Key flightController$Key0, ReadResultCallback sdkBaseCache$ReadResultCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Key flightController$Key0, Object object0, WriteResultCallback sdkBaseCache$WriteResultCallback0) {
    }

    @Override  // dji.internal.cache.base.SdkDefaultCache
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, ReadResultCallback sdkBaseCache$ReadResultCallback0) {
    }

    @Override  // dji.internal.cache.base.SdkDefaultCache
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, Object object1, WriteResultCallback sdkBaseCache$WriteResultCallback0) {
    }

    private void aKY() {
        Set set0 = this.jpp.entrySet();
        HashSet hashSet0 = new HashSet();
        for(Object object0: set0) {
            Map.Entry map$Entry0 = (Map.Entry)object0;
            if(hashSet0.contains(map$Entry0.getKey())) {
                continue;
            }
            hashSet0.add(map$Entry0.getKey());
        }
        String[] arr_s = new String[hashSet0.size()];
        hashSet0.toArray(arr_s);
        DataFlycGetParams.getInstance().setInfos(arr_s).start(new GetterDJIDataCallBack(this, this.jpp));
        this.jpp = new HashMap();
    }

    public static FlightController cXJ() {
    }

    @Override  // dji.internal.cache.base.SdkDefaultCache
    public Object getValue(Object object0) {
    }

    public void onEvent3BackgroundThread(PlatformType dJIComponentManager$PlatformType0) {
    }

    class dji.internal.cache.component.FlightController.1 extends Handler {
        final FlightController jpt;

        dji.internal.cache.component.FlightController.1(Looper looper0) {
            FlightController.this = flightController0;
            super(looper0);
        }

        @Override  // android.os.Handler
        public void handleMessage(Message message0) {
        }
    }

}


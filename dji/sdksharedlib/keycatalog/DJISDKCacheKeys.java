package dji.sdksharedlib.keycatalog;

import dji.log.DJILog;
import dji.sdksharedlib.keycatalog.extension.ComplexKey;
import dji.sdksharedlib.keycatalog.extension.Key;
import dji.sdksharedlib.keycatalog.extension.Utils;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

public class DJISDKCacheKeys {
    public static class KeyInfo {
        private ComplexKey miH;
        private Key miI;
        private Set miJ;
        private Map miK;
        private Key miL;

        public KeyInfo(String s, ComplexKey complexKey0, Key key0) {
            this.miH = complexKey0;
            this.miI = key0;
            Key[] arr_key = Utils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(complexKey0, key0);
            this.miJ = new HashSet();
            this.miK = new LinkedHashMap();
            if(arr_key != null && arr_key.length > 0) {
                for(int v = 0; v < arr_key.length; ++v) {
                    Key key1 = arr_key[v];
                    Class[] arr_class = Utils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(key1.excludedAbstractions());
                    Class[] arr_class1 = Utils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(key1.includedAbstractions());
                    if(arr_class != null) {
                        for(int v1 = 0; v1 < arr_class.length; ++v1) {
                            Class class0 = arr_class[v1];
                            if(!this.miJ.contains(class0)) {
                                this.miJ.add(class0);
                            }
                        }
                    }
                    if(arr_class1 == null) {
                        this.miL = key1;
                    }
                    if(arr_class1 != null) {
                        for(int v2 = 0; v2 < arr_class1.length; ++v2) {
                            Class class1 = arr_class1[v2];
                            if(this.miK.containsKey(class1)) {
                                DJILog.e("DJISDKCacheKeys", "repeat include key, please check your code : " + class1.toString() + ", key : " + key1, new Object[0]);
                            }
                            else {
                                this.miK.put(class1, key1);
                            }
                        }
                    }
                }
            }
            for(Object object0: this.miJ) {
                Class class2 = (Class)object0;
                if(!this.miK.containsKey(class2)) {
                    continue;
                }
                this.miK.remove(class2);
            }
        }

        public Key Illllllllllllllllllllllllllll(Class class0) {
        }

        public boolean Kk(Class class0) {
        }
    }

    public static final String CONNECTION;
    public static final String FIRMWARE_VERSION;
    public static final String NONE;
    public static final String SERIAL_NUMBER;
    private static final String TAG;
    private static Map miG;
    private final String name;

    public DJISDKCacheKeys(String s) {
    }

    public static Map Kkk(Class class0) {
        if(class0 == null) {
            return null;
        }
        if(DJISDKCacheKeys.miG == null) {
            DJISDKCacheKeys.miG = new HashMap();
        }
        if(!DJISDKCacheKeys.miG.containsKey(class0)) {
            HashMap hashMap0 = new HashMap();
            Field[] arr_field = class0.getFields();
            for(int v = 0; v < arr_field.length; ++v) {
                Field field0 = arr_field[v];
                if(field0.getType() == String.class && (DJISDKCacheKeys.isStatic(field0.getModifiers())) && ((field0.isAnnotationPresent(ComplexKey.class)) || (field0.isAnnotationPresent(Key.class)))) {
                    try {
                        String s = (String)field0.get(null);
                        hashMap0.put(s, new KeyInfo(s, ((ComplexKey)field0.getAnnotation(ComplexKey.class)), ((Key)field0.getAnnotation(Key.class))));
                    }
                    catch(Exception exception0) {
                        DJILog.e("DJISDKCacheKeys", DJILog.exceptionToString(exception0), new Object[0]);
                    }
                }
            }
            DJISDKCacheKeys.miG.put(class0, hashMap0);
        }
        return (Map)DJISDKCacheKeys.miG.get(class0);
    }

    public String dXC() {
    }

    protected String dXt() {
    }

    public static boolean isStatic(int v) {
        return (v & 8) != 0;
    }
}


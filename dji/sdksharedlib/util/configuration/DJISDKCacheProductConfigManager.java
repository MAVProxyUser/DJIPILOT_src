package dji.sdksharedlib.util.configuration;

import dji.common.error.DJIError;
import dji.common.util.CallbackUtils;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.manager.P3.DJIFlycParamInfoManager;
import dji.midware.data.model.P3.DataFlycGetParamInfoByHash;
import dji.midware.data.params.P3.ParamInfo;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import java.util.ArrayList;
import java.util.HashMap;

public class DJISDKCacheProductConfigManager {
    public class ConfigRange {
        public Number kKf;
        public Number kKg;
        public Number kKh;
        final DJISDKCacheProductConfigManager mrf;

        public ConfigRange(DJISDKCacheProductConfigManager dJISDKCacheProductConfigManager0, Number number0, Number number1, Number number2) {
        }
    }

    class ConfigValueStructure {
        public Number[] kvC;
        final DJISDKCacheProductConfigManager mrf;
        public String[] mri;

        public ConfigValueStructure(DJISDKCacheProductConfigManager dJISDKCacheProductConfigManager0, String[] arr_s, Number[] arr_number) {
        }
    }

    private HashMap mrc;
    private int mrd;
    private static DJISDKCacheProductConfigManager mre;

    public boolean BA(String s) {
    }

    public boolean BB(String s) {
    }

    public boolean BC(String s) {
    }

    public String BD(String s) {
    }

    public ParamInfo By(String s) {
        if(!this.Bz(s)) {
            return null;
        }
        String s1 = this.BD(s);
        DJIFlycParamInfoManager.getInstance();
        return DJIFlycParamInfoManager.read(s1);
    }

    public boolean Bz(String s) {
    }

    private int Illllllllllllll(String s, int v) {
    }

    private int Illlllllllllllllllllllllllll(Class class0) {
    }

    public boolean Kkkkkkkkkkkkkkkkkk(ArrayList arrayList0) {
    }

    public void Wwwwwwwww(String s, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.util.configuration.DJISDKCacheProductConfigManager.4 implements DJIDataCallBack {
            final DJISDKCacheProductConfigManager mrf;
            final DataFlycGetParamInfoByHash mrh;
            final InnerCallback val$callback;

            dji.sdksharedlib.util.configuration.DJISDKCacheProductConfigManager.4(DJISDKCacheProductConfigManager dJISDKCacheProductConfigManager0, DataFlycGetParamInfoByHash dataFlycGetParamInfoByHash0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Wwwwwwwwww(String s, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArrayList arrayList0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.util.configuration.DJISDKCacheProductConfigManager.5 implements DJIDataCallBack {
            final DJISDKCacheProductConfigManager mrf;
            final InnerCallback val$callback;

            dji.sdksharedlib.util.configuration.DJISDKCacheProductConfigManager.5(DJISDKCacheProductConfigManager dJISDKCacheProductConfigManager0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                CallbackUtils.onSuccess(this.val$callback, null);
            }
        }

    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Number number0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArrayList arrayList0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.util.configuration.DJISDKCacheProductConfigManager.2 implements DJIDataCallBack {
            final DJISDKCacheProductConfigManager mrf;
            final String[] mrg;
            final InnerCallback val$callback;

            dji.sdksharedlib.util.configuration.DJISDKCacheProductConfigManager.2(String[] arr_s, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                DJISDKCacheProductConfigManager.this = dJISDKCacheProductConfigManager0;
                this.mrg = arr_s;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                super();
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                ArrayList arrayList0 = new ArrayList();
                String[] arr_s = this.mrg;
                int v1 = 0;
                for(int v = 0; v < arr_s.length; ++v) {
                    String s = arr_s[v];
                    DJIFlycParamInfoManager.getInstance();
                    ParamInfo paramInfo0 = DJIFlycParamInfoManager.read(s);
                    if(paramInfo0 != null) {
                        arrayList0.add(paramInfo0);
                        v1 = 1;
                    }
                }
                if(v1 != 0) {
                    CallbackUtils.onSuccess(this.val$callback, arrayList0);
                    return;
                }
                CallbackUtils.onFailure(this.val$callback, DJIError.COMMON_UNKNOWN);
            }
        }

    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISDKCacheProductConfigManager dJISDKCacheProductConfigManager0, int v) {
    }

    private ConfigValueStructure Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArrayList arrayList0, ArrayList arrayList1, boolean z) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Number number0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArrayList arrayList0, ArrayList arrayList1, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.util.configuration.DJISDKCacheProductConfigManager.3 implements DJIDataCallBack {
            final DJISDKCacheProductConfigManager mrf;
            final String[] mrg;
            final InnerCallback val$callback;

            dji.sdksharedlib.util.configuration.DJISDKCacheProductConfigManager.3(DJISDKCacheProductConfigManager dJISDKCacheProductConfigManager0, String[] arr_s, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                ArrayList arrayList0 = new ArrayList();
                String[] arr_s = this.mrg;
                for(int v = 0; v < arr_s.length; ++v) {
                    ParamInfo paramInfo0 = DJIFlycParamInfoManager.read(arr_s[v]);
                    if(paramInfo0 != null) {
                        arrayList0.add(paramInfo0);
                    }
                }
                this.val$callback.onSuccess(arrayList0);
            }
        }

    }

    private void dXK() {
    }

    public static DJISDKCacheProductConfigManager getInstance() {
        DJISDKCacheProductConfigManager dJISDKCacheProductConfigManager0;
        Class class0 = DJISDKCacheProductConfigManager.class;
        synchronized(class0) {
            if(DJISDKCacheProductConfigManager.mre == null) {
                DJISDKCacheProductConfigManager.mre = new DJISDKCacheProductConfigManager();
            }
            dJISDKCacheProductConfigManager0 = DJISDKCacheProductConfigManager.mre;
        }
        return dJISDKCacheProductConfigManager0;
    }
}


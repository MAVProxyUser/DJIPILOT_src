package dji.common.util;

import dji.common.error.DJIError;
import dji.midware.data.config.P3.Ccode;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.extension.CacheHelper;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.extension.DJISDKCacheCommonMergeCallback;
import dji.sdksharedlib.listener.DJIActionCallback;
import dji.sdksharedlib.listener.DJIGetCallback;
import dji.sdksharedlib.listener.DJISetCallback;
import dji.sdksharedlib.store.DJISDKCacheParamValue;

public class CallbackUtils {
    public interface ResultPicker {
        int getResult();
    }

    public static DJIDataCallBack defaultCB(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        final class dji.common.util.CallbackUtils.1 implements DJIDataCallBack {
            final InnerCallback val$callback;

            dji.common.util.CallbackUtils.1(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public static DJIDataCallBack defaultCB(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, Class class0) {

        final class dji.common.util.CallbackUtils.2 implements DJIDataCallBack {
            final InnerCallback val$callback;
            final Class val$clazz;

            dji.common.util.CallbackUtils.2(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, Class class0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public static DJIActionCallback getActionCallback(CompletionCallback commonCallbacks$CompletionCallback0) {

        final class dji.common.util.CallbackUtils.3 implements DJIActionCallback {
            final CompletionCallback val$callback;

            dji.common.util.CallbackUtils.3(CompletionCallback commonCallbacks$CompletionCallback0) {
                this.val$callback = commonCallbacks$CompletionCallback0;
                super();
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onSuccess(Object object0) {
            }
        }

    }

    public static DJIActionCallback getActionCallback(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        final class dji.common.util.CallbackUtils.4 implements DJIActionCallback {
            final CompletionCallbackWith val$callback;

            dji.common.util.CallbackUtils.4(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onFails(DJIError dJIError0) {
                CallbackUtils.onFailure(this.val$callback, dJIError0);
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onSuccess(Object object0) {
            }
        }

    }

    public static DJIDataCallBack getDJIDataCallback(CompletionCallback commonCallbacks$CompletionCallback0) {

        final class dji.common.util.CallbackUtils.9 implements DJIDataCallBack {
            final CompletionCallback val$callback;

            dji.common.util.CallbackUtils.9(CompletionCallback commonCallbacks$CompletionCallback0) {
                this.val$callback = commonCallbacks$CompletionCallback0;
                super();
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                CallbackUtils.onSuccess(this.val$callback);
            }
        }

    }

    public static DJIDataCallBack getFChannelCallback(ResultPicker callbackUtils$ResultPicker0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        final class dji.common.util.CallbackUtils.13 implements DJIDataCallBack {
            final InnerCallback val$callback;
            final ResultPicker val$picker;

            dji.common.util.CallbackUtils.13(ResultPicker callbackUtils$ResultPicker0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public static DJISDKCacheCommonMergeCallback getFlightControllerDefaultMergeSetCallback(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        final class dji.common.util.CallbackUtils.11 implements DJISDKCacheCommonMergeCallback {
            final InnerCallback val$callback;

            dji.common.util.CallbackUtils.11(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.sdksharedlib.hardware.extension.DJISDKCacheCommonMergeCallback
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.hardware.extension.DJISDKCacheCommonMergeCallback
            public void onSuccess(Object object0) {
                CallbackUtils.onSuccess(this.val$callback, null);
            }
        }

    }

    public static DJISDKCacheCommonMergeCallback getFlightControllerDetaultMergeGetCallback(Class class0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        final class dji.common.util.CallbackUtils.12 implements DJISDKCacheCommonMergeCallback {
            final InnerCallback val$callback;
            final Class val$type;

            dji.common.util.CallbackUtils.12(Class class0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.sdksharedlib.hardware.extension.DJISDKCacheCommonMergeCallback
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.hardware.extension.DJISDKCacheCommonMergeCallback
            public void onSuccess(Object object0) {
                Class class0 = this.val$type;
                if(class0 == Boolean.class) {
                    CallbackUtils.onSuccess(this.val$callback, Boolean.valueOf(CacheHelper.toInt(object0) == 1));
                    return;
                }
                if(class0 == Integer.class) {
                    CallbackUtils.onSuccess(this.val$callback, Integer.valueOf(CacheHelper.toInt(object0)));
                    return;
                }
                if(class0 == Short.class) {
                    CallbackUtils.onSuccess(this.val$callback, Short.valueOf(CacheHelper.toShort(object0)));
                    return;
                }
                if(class0 == Double.class) {
                    CallbackUtils.onSuccess(this.val$callback, Double.valueOf(CacheHelper.toDouble(object0)));
                    return;
                }
                if(class0 == Float.class) {
                    CallbackUtils.onSuccess(this.val$callback, Float.valueOf(CacheHelper.toFloat(object0)));
                }
            }
        }

    }

    public static DJIGetCallback getGetCallback(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        final class dji.common.util.CallbackUtils.6 implements DJIGetCallback {
            final CompletionCallbackWith val$callback;

            dji.common.util.CallbackUtils.6(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
                CallbackUtils.onFailure(this.val$callback, dJIError0);
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        }

    }

    public static DJIDataCallBack getMissionManagerDJIDataCallback(int v, CompletionCallback commonCallbacks$CompletionCallback0, Runnable runnable0) {

        final class dji.common.util.CallbackUtils.10 implements DJIDataCallBack {
            final CompletionCallback val$callback;
            final Runnable val$runnable;
            final int val$value;

            dji.common.util.CallbackUtils.10(int v, CompletionCallback commonCallbacks$CompletionCallback0, Runnable runnable0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public static DJISetCallback getSetCallback(CompletionCallback commonCallbacks$CompletionCallback0) {

        final class dji.common.util.CallbackUtils.5 implements DJISetCallback {
            final CompletionCallback val$callback;

            dji.common.util.CallbackUtils.5(CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
                CallbackUtils.onFailure(this.val$callback, dJIError0);
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
            }
        }

    }

    public static DJIDataCallBack getSetterDJIDataCallback(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        final class dji.common.util.CallbackUtils.7 implements DJIDataCallBack {
            final InnerCallback val$callback;

            dji.common.util.CallbackUtils.7(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public static DJIDataCallBack getSetterDataLogCallback(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, String s, String s1, boolean z) {

        final class dji.common.util.CallbackUtils.8 implements DJIDataCallBack {
            final InnerCallback val$callback;
            final boolean val$debug;
            final String val$msg;
            final String val$tag;

            dji.common.util.CallbackUtils.8(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, boolean z, String s, String s1) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public static void onFailure(CompletionCallback commonCallbacks$CompletionCallback0, DJIError dJIError0) {
    }

    public static void onFailure(CompletionCallback commonCallbacks$CompletionCallback0, Ccode ccode0) {
    }

    public static void onFailure(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0, DJIError dJIError0) {
    }

    public static void onFailure(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0, Ccode ccode0) {
        if(commonCallbacks$CompletionCallbackWith0 != null) {
            commonCallbacks$CompletionCallbackWith0.onFailure(DJIError.getDJIError(ccode0));
        }
    }

    public static void onFailure(CompletionCallbackWithTwoParam commonCallbacks$CompletionCallbackWithTwoParam0, Ccode ccode0) {
    }

    public static void onFailure(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public static void onFailure(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, DJIError dJIError0) {
    }

    public static void onFailure(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, Ccode ccode0) {
    }

    public static void onResult(CompletionCallback commonCallbacks$CompletionCallback0, DJIError dJIError0) {
    }

    public static void onSuccess(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public static void onSuccess(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0, Object object0) {
    }

    public static void onSuccess(CompletionCallbackWithTwoParam commonCallbacks$CompletionCallbackWithTwoParam0, Object object0, Object object1) {
    }

    public static void onSuccess(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, Object object0) {
    }
}


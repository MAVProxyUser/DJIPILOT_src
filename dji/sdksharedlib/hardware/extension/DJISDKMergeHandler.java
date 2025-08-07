package dji.sdksharedlib.hardware.extension;

import android.os.Handler;
import dji.common.error.DJISDKCacheError;
import dji.log.DJILog;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map.Entry;

public class DJISDKMergeHandler {
    public static class DJISDKMergeSignal implements Runnable {
        public DJISDKCacheHWAbstraction mfn;
        public DJISDKCacheCollectorCharacteristics mfo;

        public DJISDKMergeSignal(DJISDKCacheHWAbstraction dJISDKCacheHWAbstraction0, DJISDKCacheCollectorCharacteristics dJISDKCacheCollectorCharacteristics0) {
        }

        private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISDKCacheError dJISDKCacheError0) {
            Iterator iterator0 = this.mfo.dWi().entrySet().iterator();
        label_1:
            while(iterator0.hasNext()) {
                Object object0 = iterator0.next();
                Map.Entry map$Entry0 = (Map.Entry)object0;
                if(map$Entry0.getValue() == null) {
                    continue;
                }
                Iterator iterator1 = ((ArrayList)map$Entry0.getValue()).iterator();
                while(true) {
                label_6:
                    if(!iterator1.hasNext()) {
                        continue label_1;
                    }
                    Object object1 = iterator1.next();
                    InnerCallback dJISDKCacheHWAbstraction$InnerCallback0 = (InnerCallback)object1;
                    if(dJISDKCacheHWAbstraction$InnerCallback0 == null) {
                        goto label_6;
                    }
                    dJISDKCacheHWAbstraction$InnerCallback0.onFails(dJISDKCacheError0);
                }
            }
        }

        @Override
        public void run() {
            if(this.mfn == null) {
                DJILog.d("DJISDKMergeHandler", "abstraction is null", new Object[0]);
                return;
            }
            if(this.mfo == null) {
                DJILog.d("DJISDKMergeHandler", "characteristics is null.", new Object[0]);
                return;
            }
            try {
                HashMap hashMap0 = new HashMap();
                for(Object object0: this.mfo.dWi().entrySet()) {
                    hashMap0.put(((Map.Entry)object0).getKey(), ((Map.Entry)object0).getValue());
                }
                this.mfo.dWh();
                ((Method)this.mfn.dSf().get(this.mfo.key)).invoke(this.mfn, hashMap0);
            }
            catch(Exception unused_ex) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISDKCacheError.INVALID_KEY_FOR_COMPONENT);
            }
        }
    }

    private static final String TAG;
    private Handler handler;
    private HashMap mfk;

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISDKMergeSignal dJISDKMergeHandler$DJISDKMergeSignal0) {
        this.mfk.remove(dJISDKMergeHandler$DJISDKMergeSignal0.mfo.key);
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISDKMergeHandler dJISDKMergeHandler0, DJISDKMergeSignal dJISDKMergeHandler$DJISDKMergeSignal0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISDKMergeSignal dJISDKMergeHandler$DJISDKMergeSignal0, int v) {

        class dji.sdksharedlib.hardware.extension.DJISDKMergeHandler.1 implements Runnable {
            final DJISDKMergeSignal mfl;
            final DJISDKMergeHandler mfm;

            dji.sdksharedlib.hardware.extension.DJISDKMergeHandler.1(DJISDKMergeHandler dJISDKMergeHandler0, DJISDKMergeSignal dJISDKMergeHandler$DJISDKMergeSignal0) {
            }

            @Override
            public void run() {
            }
        }

    }

    public void destroy() {
    }
}


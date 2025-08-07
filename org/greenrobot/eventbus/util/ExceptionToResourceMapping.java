package org.greenrobot.eventbus.util;

import android.util.Log;
import java.util.Map;

public class ExceptionToResourceMapping {
    public final Map throwableToMsgIdMap;

    public ExceptionToResourceMapping addMapping(Class class0, int v) {
        this.throwableToMsgIdMap.put(class0, Integer.valueOf(v));
        return this;
    }

    public Integer mapThrowable(Throwable throwable0) {
        Throwable throwable1 = throwable0;
        int v = 20;
        do {
            Integer integer0 = this.mapThrowableFlat(throwable1);
            if(integer0 != null) {
                return integer0;
            }
            throwable1 = throwable1.getCause();
            --v;
        }
        while(v > 0 && throwable1 != throwable0 && throwable1 != null);
        Log.d("EventBus", "No specific message ressource ID found for " + throwable0);
        return null;
    }

    protected Integer mapThrowableFlat(Throwable throwable0) {
    }
}


package com.google.firebase.iid;

import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import java.io.IOException;

final class zzu implements Continuation {
    private final zzt zza;

    zzu(zzt zzt0) {
    }

    @Override  // com.google.android.gms.tasks.Continuation
    public final Object then(Task task0) {
        Bundle bundle0 = (Bundle)task0.getResult(IOException.class);
        if(bundle0 != null) {
            Object object0 = bundle0.getString("registration_id");
            if(object0 != null) {
                return object0;
            }
            Object object1 = bundle0.getString("unregistered");
            if(object1 != null) {
                return object1;
            }
            String s = bundle0.getString("error");
            if(!"RST".equals(s)) {
                if(s != null) {
                    throw new IOException(s);
                }
                Log.w("FirebaseInstanceId", "Unexpected response: " + bundle0, new Throwable());
                throw new IOException("SERVICE_NOT_AVAILABLE");
            }
            throw new IOException("INSTANCE_ID_RESET");
        }
        throw new IOException("SERVICE_NOT_AVAILABLE");
    }
}


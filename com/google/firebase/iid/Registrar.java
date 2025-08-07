package com.google.firebase.iid;

import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.iid.internal.FirebaseInstanceIdInternal;
import java.util.List;

public final class Registrar implements ComponentRegistrar {
    static final class zza implements FirebaseInstanceIdInternal {
        private final FirebaseInstanceId zza;

        public zza(FirebaseInstanceId firebaseInstanceId0) {
            this.zza = firebaseInstanceId0;
        }

        @Override  // com.google.firebase.iid.internal.FirebaseInstanceIdInternal
        public final String getId() {
        }

        @Override  // com.google.firebase.iid.internal.FirebaseInstanceIdInternal
        public final String getToken() {
        }
    }

    @Override  // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
    }
}


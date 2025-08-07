package com.google.firebase.components;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class ComponentDiscovery {
    static class MetadataRegistrarNameRetriever implements RegistrarNameRetriever {
        private final Class discoveryService;

        private MetadataRegistrarNameRetriever(Class class0) {
        }

        MetadataRegistrarNameRetriever(Class class0, com.google.firebase.components.ComponentDiscovery.1 componentDiscovery$10) {
        }

        private Bundle getMetadata(Context context0) {
        }

        public List retrieve(Context context0) {
            Bundle bundle0 = this.getMetadata(context0);
            if(bundle0 == null) {
                Log.w("ComponentDiscovery", "Could not retrieve metadata, returning empty list of registrars.");
                return Collections.emptyList();
            }
            List list0 = new ArrayList();
            for(Object object0: bundle0.keySet()) {
                String s = (String)object0;
                if(!"com.google.firebase.components.ComponentRegistrar".equals(bundle0.get(s)) || !s.startsWith("com.google.firebase.components:")) {
                    continue;
                }
                list0.add(s.substring(0x1F));
            }
            return list0;
        }

        @Override  // com.google.firebase.components.ComponentDiscovery$RegistrarNameRetriever
        public List retrieve(Object object0) {
        }
    }

    interface RegistrarNameRetriever {
        List retrieve(Object arg1);
    }

    private static final String COMPONENT_KEY_PREFIX;
    private static final String COMPONENT_SENTINEL_VALUE;
    private static final String TAG;
    private final Object context;
    private final RegistrarNameRetriever retriever;

    ComponentDiscovery(Object object0, RegistrarNameRetriever componentDiscovery$RegistrarNameRetriever0) {
    }

    public List discover() {
        return ComponentDiscovery.instantiate(this.retriever.retrieve(this.context));
    }

    public static ComponentDiscovery forContext(Context context0, Class class0) {
    }

    private static List instantiate(List list0) {
    }

    class com.google.firebase.components.ComponentDiscovery.1 {
    }

}


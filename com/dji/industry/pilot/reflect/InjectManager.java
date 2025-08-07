package com.dji.industry.pilot.reflect;

import com.dji.mapkit.core.offlinemaps.OfflineMapView;
import com.dji.mapkit.core.reject.SpecificOfflineMapInjector;

public class InjectManager {
    private static InjectManager gnE;

    static {
    }

    public static InjectManager getInstance() {
        if(InjectManager.gnE == null) {
            InjectManager.gnE = new InjectManager();
        }
        return InjectManager.gnE;
    }

    public void init() {

        class com.dji.industry.pilot.reflect.InjectManager.1 implements SpecificOfflineMapInjector {
            final InjectManager gnF;

            com.dji.industry.pilot.reflect.InjectManager.1(InjectManager injectManager0) {
            }

            @Override  // com.dji.mapkit.core.reject.SpecificOfflineMapInjector
            public OfflineMapView bCR() {
            }

            @Override  // com.dji.mapkit.core.reject.SpecificOfflineMapInjector
            public OfflineMapView bCS() {
            }
        }

    }
}


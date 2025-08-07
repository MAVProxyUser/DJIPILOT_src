package com.dji.industry.pilot.gimbalontop;

import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import dji.keysdk.DJIKey;

public class GimbalOnTopDetector implements KeyView {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class GimbalOnTopEvent extends Enum {
        public static final enum GimbalOnTopEvent GIMBAL_ON_TOP_DETECTED;
        private static final GimbalOnTopEvent[] eEC;

        static {
        }

        private GimbalOnTopEvent(String s, int v) {
        }

        public static GimbalOnTopEvent valueOf(String s) {
        }

        public static GimbalOnTopEvent[] values() {
        }
    }

    static final class Holder {
        private static final GimbalOnTopDetector eED;

        static {
        }

        static GimbalOnTopDetector aRo() {
        }
    }

    private KeyPresenter drg;
    private DJIKey eEA;
    private boolean eEB;

    private GimbalOnTopDetector() {
    }

    GimbalOnTopDetector(com.dji.industry.pilot.gimbalontop.GimbalOnTopDetector.1 gimbalOnTopDetector$10) {
    }

    public void destroy() {
    }

    public static GimbalOnTopDetector getInstance() {
        return Holder.aRo();
    }

    public void start() {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }

    class com.dji.industry.pilot.gimbalontop.GimbalOnTopDetector.1 {
    }

}


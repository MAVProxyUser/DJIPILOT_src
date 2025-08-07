package com.mapbox.mapboxsdk.maps.renderer.egl;

import android.opengl.GLSurfaceView.EGLConfigChooser;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import com.mapbox.mapboxsdk.log.Logger;
import java.util.ArrayList;
import java.util.Collections;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLDisplay;

public class EGLConfigChooser implements GLSurfaceView.EGLConfigChooser {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    static final class BufferFormat extends Enum {
        public static final enum BufferFormat ikK;
        public static final enum BufferFormat ikL;
        public static final enum BufferFormat ikM;
        public static final enum BufferFormat ikN;
        public static final enum BufferFormat ikO;
        private static final BufferFormat[] ikP;
        int value;

        static {
        }

        private BufferFormat(String s, int v, int v1) {
        }

        public static BufferFormat valueOf(String s) {
        }

        public static BufferFormat[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    static final class DepthStencilFormat extends Enum {
        public static final enum DepthStencilFormat ikQ;
        public static final enum DepthStencilFormat ikR;
        private static final DepthStencilFormat[] ikS;
        int value;

        static {
        }

        private DepthStencilFormat(String s, int v, int v1) {
        }

        public static DepthStencilFormat valueOf(String s) {
        }

        public static DepthStencilFormat[] values() {
        }
    }

    private static final int EGL_CONFORMANT;
    private static final int EGL_OPENGL_ES2_BIT;
    private static final String TAG;
    private boolean ikD;

    public EGLConfigChooser() {
    }

    public EGLConfigChooser(boolean z) {
        this.ikD = z;
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EGL10 eGL100, EGLDisplay eGLDisplay0, EGLConfig eGLConfig0, int v) {
    }

    private EGLConfig Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EGL10 eGL100, EGLDisplay eGLDisplay0, EGLConfig[] arr_eGLConfig) {
        class 1Config implements Comparable {
            private final BufferFormat ikE;
            private final DepthStencilFormat ikF;
            private final boolean ikG;
            private final boolean ikH;
            private final EGLConfig ikI;
            final EGLConfigChooser ikJ;
            private final int index;

            public 1Config(EGLConfigChooser eGLConfigChooser0, BufferFormat eGLConfigChooser$BufferFormat0, DepthStencilFormat eGLConfigChooser$DepthStencilFormat0, boolean z, boolean z1, int v, EGLConfig eGLConfig0) {
            }

            static EGLConfig Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(1Config eGLConfigChooser$1Config0) {
            }

            static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(1Config eGLConfigChooser$1Config0) {
            }

            static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(1Config eGLConfigChooser$1Config0) {
            }

            public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(1Config eGLConfigChooser$1Config0) {
            }

            @Override
            public int compareTo(Object object0) {
            }
        }

        BufferFormat eGLConfigChooser$BufferFormat0;
        int v16;
        int v4;
        int v3;
        EGLConfigChooser eGLConfigChooser0 = this;
        EGL10 eGL101 = eGL100;
        EGLConfig[] arr_eGLConfig1 = arr_eGLConfig;
        ArrayList arrayList0 = new ArrayList();
        int v = arr_eGLConfig1.length;
        int v1 = 0;
        int v2 = 0;
        while(v2 < v) {
            EGLConfig eGLConfig0 = arr_eGLConfig1[v2];
            if(eGLConfig0 == null) {
                v3 = v;
                v4 = v2;
            }
            else {
                int v5 = eGLConfigChooser0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(eGL101, eGLDisplay0, eGLConfig0, 0x3027);
                int v6 = eGLConfigChooser0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(eGL101, eGLDisplay0, eGLConfig0, 0x3042);
                int v7 = eGLConfigChooser0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(eGL101, eGLDisplay0, eGLConfig0, 0x3020);
                int v8 = eGLConfigChooser0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(eGL101, eGLDisplay0, eGLConfig0, 0x3024);
                int v9 = eGLConfigChooser0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(eGL101, eGLDisplay0, eGLConfig0, 0x3023);
                int v10 = eGLConfigChooser0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(eGL101, eGLDisplay0, eGLConfig0, 0x3022);
                int v11 = eGLConfigChooser0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(eGL101, eGLDisplay0, eGLConfig0, 0x3021);
                eGLConfigChooser0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(eGL101, eGLDisplay0, eGLConfig0, 0x303E);
                int v12 = eGLConfigChooser0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(eGL101, eGLDisplay0, eGLConfig0, 0x3025);
                int v13 = eGLConfigChooser0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(eGL101, eGLDisplay0, eGLConfig0, 0x3026);
                v3 = v;
                int v14 = eGLConfigChooser0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(eGL101, eGLDisplay0, eGLConfig0, 0x3032);
                v4 = v2;
                int v15 = eGLConfigChooser0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(eGL101, eGLDisplay0, eGLConfig0, 0x3031);
                switch(v12) {
                    case 16: 
                    case 24: {
                        v16 = 1;
                        break;
                    }
                    default: {
                        v16 = 0;
                    }
                }
                if((v16 & (v13 == 8 ? 1 : 0) & (v14 == 0 ? 1 : 0) & (v15 == 0 ? 1 : 0)) != 0) {
                    if(v7 == 16 && v8 == 5 && v9 == 6 && v10 == 5 && v11 == 0) {
                        eGLConfigChooser$BufferFormat0 = BufferFormat.ikK;
                    }
                    else if(v7 == 0x20 && v8 == 8 && v9 == 8 && v10 == 8 && v11 == 0) {
                        eGLConfigChooser$BufferFormat0 = BufferFormat.ikL;
                    }
                    else if(v7 == 0x20 && v8 == 8 && v9 == 8 && v10 == 8 && v11 == 8) {
                        eGLConfigChooser$BufferFormat0 = BufferFormat.ikM;
                    }
                    else {
                        eGLConfigChooser$BufferFormat0 = v7 != 24 || v8 != 8 || v9 != 8 || v10 != 8 || v11 != 0 ? BufferFormat.ikO : BufferFormat.ikN;
                    }
                    DepthStencilFormat eGLConfigChooser$DepthStencilFormat0 = v12 != 16 || v13 != 8 ? DepthStencilFormat.ikR : DepthStencilFormat.ikQ;
                    if(eGLConfigChooser$BufferFormat0 != BufferFormat.ikO) {
                        arrayList0.add(new 1Config(this, eGLConfigChooser$BufferFormat0, eGLConfigChooser$DepthStencilFormat0, (v6 & 4) != 4, v5 != 0x3038, v1 + 1, eGLConfig0));
                    }
                }
                ++v1;
            }
            v2 = v4 + 1;
            eGLConfigChooser0 = this;
            eGL101 = eGL100;
            arr_eGLConfig1 = arr_eGLConfig;
            v = v3;
        }
        Collections.sort(arrayList0);
        if(arrayList0.size() == 0) {
            Logger.e("Mbgl-EGLConfigChooser", "No matching configurations after filtering");
            return null;
        }
        1Config eGLConfigChooser$1Config0 = (1Config)arrayList0.get(0);
        if(1Config.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(eGLConfigChooser$1Config0)) {
            Logger.w("Mbgl-EGLConfigChooser", "Chosen config has a caveat.");
        }
        if(1Config.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(eGLConfigChooser$1Config0)) {
            Logger.w("Mbgl-EGLConfigChooser", "Chosen config is not conformant.");
        }
        return 1Config.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(eGLConfigChooser$1Config0);
    }

    private int[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EGL10 eGL100, EGLDisplay eGLDisplay0, int[] arr_v) {
    }

    private EGLConfig[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EGL10 eGL100, EGLDisplay eGLDisplay0, int[] arr_v, int[] arr_v1) {
        EGLConfig[] arr_eGLConfig = new EGLConfig[arr_v1[0]];
        if(!eGL100.eglChooseConfig(eGLDisplay0, arr_v, arr_eGLConfig, arr_v1[0], arr_v1)) {
            Object[] arr_object = {eGL100.eglGetError()};
            Logger.e("Mbgl-EGLConfigChooser", String.format(MapboxConstants.hZz, "eglChooseConfig() returned error %d", arr_object));
        }
        return arr_eGLConfig;
    }

    @Override  // android.opengl.GLSurfaceView$EGLConfigChooser
    public EGLConfig chooseConfig(EGL10 eGL100, EGLDisplay eGLDisplay0) {
    }

    private int[] cwo() {
    }

    private boolean cwp() {
    }

    private boolean cwq() {
    }
}


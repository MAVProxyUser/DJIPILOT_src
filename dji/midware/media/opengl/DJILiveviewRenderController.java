package dji.midware.media.opengl;

import dji.midware.data.model.P3.DataCameraGetPushShotParams;
import dji.midware.data.model.P3.DataCameraGetPushStateInfo;
import dji.midware.media.DJIVideoDecoder;

public class DJILiveviewRenderController {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class DlogRenderEvent extends Enum {
        public static final enum DlogRenderEvent Close;
        public static final enum DlogRenderEvent Open;
        private static final DlogRenderEvent[] kXy;

        static {
        }

        private DlogRenderEvent(String s, int v) {
        }

        public static DlogRenderEvent valueOf(String s) {
        }

        public static DlogRenderEvent[] values() {
        }
    }

    private static DJILiveviewRenderController kXw;
    private boolean kXx;

    public void destroy() {
    }

    private DJIVideoDecoder dpM() {
    }

    public static DJILiveviewRenderController getInstance() {
    }

    public void init() {
    }

    public void onEvent3BackgroundThread(DataCameraGetPushShotParams dataCameraGetPushShotParams0) {
    }

    public void onEvent3BackgroundThread(DataCameraGetPushStateInfo dataCameraGetPushStateInfo0) {
    }

    public boolean uN(boolean z) {
    }

    private boolean uO(boolean z) {
        DJIVideoDecoder dJIVideoDecoder0 = this.dpM();
        return dJIVideoDecoder0 == null ? false : dJIVideoDecoder0.enableDlogRender(z);
    }
}


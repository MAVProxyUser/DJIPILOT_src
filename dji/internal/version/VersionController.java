package dji.internal.version;

import android.content.Context;
import dji.midware.util.DJIEventBusUtil;
import java.util.List;

public class VersionController {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Key extends Enum {
        public static final enum Key Product;
        private static final Key[] jOv;

        static {
        }

        private Key(String s, int v) {
        }

        public static Key valueOf(String s) {
            return (Key)Enum.valueOf(Key.class, s);
        }

        public static Key[] values() {
        }
    }

    public interface VersionChangeObserver {
        void m(String arg1, String arg2);
    }

    private static final String TAG;
    private DJIVersionPlatform jOo;
    private DJIVersionRC jOp;
    private DJIVersionCamera jOq;
    private DJIVersionRTKBs jOr;
    private static VersionController jOs;
    private List jOt;
    private String jOu;

    static {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VersionChangeObserver versionController$VersionChangeObserver0) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VersionChangeObserver versionController$VersionChangeObserver0) {
    }

    public void destroy() {
    }

    public String dhn() {
    }

    public void dho() {
        this.jOt.clear();
    }

    public DJIVersionRC dhp() {
    }

    public DJIVersionRTKBs dhq() {
    }

    public String getFirmwarePackageVersion() {
        return this.jOu;
    }

    public static VersionController getInstance() {
    }

    public void init(Context context0) {
        DJIEventBusUtil.register(this);
        this.jOo = new DJIVersionPlatform();
        this.jOo.init(context0);
        this.jOp = new DJIVersionRC();
        this.jOp.init(context0);
        this.jOq = new DJIVersionCamera();
        this.jOq.init(context0);
        this.jOr = new DJIVersionRTKBs();
        this.jOr.init(context0);
    }

    private void k(String s, String s1) {
        for(Object object0: this.jOt) {
            ((VersionChangeObserver)object0).m(s, s1);
        }
    }

    public static void l(String s, String s1) {
    }

    public void onEvent3BackgroundThread(DJIVersionCamera dJIVersionCamera0) {
    }

    public void onEvent3BackgroundThread(DJIVersionPlatform dJIVersionPlatform0) {
    }

    public void onEvent3BackgroundThread(DJIVersionRC dJIVersionRC0) {
    }

    private void wZ(String s) {
    }
}


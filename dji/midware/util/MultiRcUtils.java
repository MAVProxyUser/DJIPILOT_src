package dji.midware.util;

import java.util.ArrayList;
import java.util.List;

public class MultiRcUtils {
    public interface MultiRcEnableListener {
        void hS(boolean arg1);
    }

    static class SingleHolder {
        private static final MultiRcUtils lqx;

        static {
        }

        static MultiRcUtils dJm() {
            return SingleHolder.lqx;
        }
    }

    private final List listeners;
    private boolean lqw;

    private MultiRcUtils() {
        this.lqw = true;
        this.listeners = new ArrayList();
    }

    MultiRcUtils(dji.midware.util.MultiRcUtils.1 multiRcUtils$10) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultiRcEnableListener multiRcUtils$MultiRcEnableListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultiRcEnableListener multiRcUtils$MultiRcEnableListener0) {
    }

    public boolean dJl() {
    }

    public static MultiRcUtils getInstance() {
        return SingleHolder.dJm();
    }

    public void vn(boolean z) {
    }

    private void vo(boolean z) {
    }

    class dji.midware.util.MultiRcUtils.1 {
    }

}


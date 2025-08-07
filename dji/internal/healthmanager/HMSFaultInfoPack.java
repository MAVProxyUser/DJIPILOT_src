package dji.internal.healthmanager;

import dji.common.healthmanager.FaultInfoPack;
import java.util.List;

public class HMSFaultInfoPack implements FaultInfoPack {
    public static final class Builder {
        private List data;
        private int id;
        private int jxX;
        private boolean jxY;
        private int msgIndex;

        public Builder GA(int v) {
        }

        public Builder Gy(int v) {
            this.id = v;
            return this;
        }

        public Builder Gz(int v) {
        }

        static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder hMSFaultInfoPack$Builder0) {
        }

        static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder hMSFaultInfoPack$Builder0) {
        }

        static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder hMSFaultInfoPack$Builder0) {
        }

        static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder hMSFaultInfoPack$Builder0) {
        }

        static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder hMSFaultInfoPack$Builder0) {
        }

        public HMSFaultInfoPack cZZ() {
        }

        public Builder fm(List list0) {
        }

        public Builder pR(boolean z) {
        }
    }

    private List data;
    private int id;
    private static final long jxW;
    private int jxX;
    private boolean jxY;
    private long jxZ;
    private int msgIndex;

    private HMSFaultInfoPack(Builder hMSFaultInfoPack$Builder0) {
    }

    HMSFaultInfoPack(Builder hMSFaultInfoPack$Builder0, dji.internal.healthmanager.HMSFaultInfoPack.1 hMSFaultInfoPack$10) {
    }

    public void Gx(int v) {
    }

    public int cZW() {
    }

    public boolean cZX() {
    }

    public void cZY() {
    }

    @Override  // dji.common.healthmanager.FaultInfoPack
    public List getFaultInfo() {
    }

    public int getId() {
    }

    public int getMsgIndex() {
    }

    public boolean isExpired() {
    }

    public void pQ(boolean z) {
    }

    class dji.internal.healthmanager.HMSFaultInfoPack.1 {
    }

}


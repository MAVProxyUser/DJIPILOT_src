package dji.internal.remotecontroller;

import dji.common.remotecontroller.C3SDRUsersConfig;
import dji.common.remotecontroller.ProfessionalRC.ProRCConfigBean;
import dji.common.remotecontroller.ProfessionalRC.ProRCFuncMapBean;
import dji.common.remotecontroller.ProfessionalRC.ProRCUserBean;
import java.util.List;
import org.bouncycastle.util.Arrays;

public class PM430UsersConfig extends C3SDRUsersConfig {
    public static class PM430RcConfigBean extends ProRCConfigBean {
        private int keyCount;
        private String name;

        public byte[] deY() {
        }

        public int getKeyCount() {
        }

        public String getName() {
        }

        public void setKeyCount(int v) {
        }

        public void setName(String s) {
        }

        @Override  // dji.common.remotecontroller.ProfessionalRC$ProRCConfigBean
        public byte[] toBytes() {
            if(this.getFuncMaps() != null) {
                List list0 = this.getFuncMaps();
                int v = list0.size();
                this.setKeyCount(v);
                byte[] arr_b = new byte[v * 3];
                for(int v1 = 0; v1 < v; ++v1) {
                    int v2 = ((ProRCFuncMapBean)list0.get(v1)).getBtnID();
                    int v3 = ((ProRCFuncMapBean)list0.get(v1)).getFuncValue();
                    arr_b[v1 * 3] = (byte)v2;
                    arr_b[v1 * 3 + 1] = (byte)((v2 & 0xF00) >> 8 | (v3 & 15) << 4);
                    arr_b[v1 * 3 + 2] = (byte)(v3 >> 4);
                }
                return Arrays.concatenate(this.deY(), arr_b);
            }
            return this.deY();
        }
    }

    public static class PM430RcUserBean extends ProRCUserBean {
        private static final String TAG;

        public PM430RcUserBean() {
            super(null);
        }

        public PM430RcUserBean(byte[] arr_b, int v) {
        }

        private void Wwwwwwwwwwwwwwww(byte[] arr_b, int v) {
        }

        private void Wwwwwwwwwwwwwwwww(byte[] arr_b, int v) {
        }

        public int getDataLen() {
        }

        public byte[] toBytes() {
            List list0 = this.getConfigs();
            if(list0 != null && !list0.isEmpty()) {
                ((PM430RcConfigBean)list0.get(0)).setName(this.getUsername());
                return Arrays.concatenate(((ProRCConfigBean)list0.get(0)).toBytes(), ((ProRCConfigBean)list0.get(1)).toBytes(), ((ProRCConfigBean)list0.get(2)).toBytes());
            }
            PM430RcConfigBean pM430UsersConfig$PM430RcConfigBean0 = (PM430RcConfigBean)this.getConfigNow();
            pM430UsersConfig$PM430RcConfigBean0.setName(this.getUsername());
            return Arrays.concatenate(pM430UsersConfig$PM430RcConfigBean0.toBytes(), new byte[26]);
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    static final class Version extends Enum {
        public static final enum Version jHt;
        public static final enum Version jHu;
        private static final Version[] jHv;
        private int version;

        static {
        }

        private Version(String s, int v, int v1) {
        }

        private boolean _equals(int v) {
            return this.version == v;
        }

        public static Version find(int v) {
        }

        public int value() {
        }

        public static Version valueOf(String s) {
        }

        public static Version[] values() {
        }
    }

    private static final int jHp;
    private static final int jHq;
    private static final int jHr;
    private static final int jHs;

    private int deX() {
    }

    @Override  // dji.common.remotecontroller.C3SDRUsersConfig
    public ProRCUserBean getCurrentUser() {
    }

    @Override  // dji.common.remotecontroller.C3SDRUsersConfig
    public byte[] toBytes(boolean z) {
    }

    private byte[] user2Bytes(ProRCUserBean professionalRC$ProRCUserBean0) {
    }
}


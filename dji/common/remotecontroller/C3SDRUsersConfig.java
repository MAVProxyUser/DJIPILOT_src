package dji.common.remotecontroller;

import dji.midware.data.model.P3.DataRcSetCustomFuction.C3SDRExtCustomButton;
import dji.midware.data.model.P3.DataRcSetCustomFuction.ProCustomButton;
import dji.midware.util.BytesUtil;
import java.util.LinkedList;
import java.util.List;

public class C3SDRUsersConfig {
    public static class C3SDRConfigBean extends ProRCConfigBean {
        private List extraMaps;

        public C3SDRConfigBean() {
        }

        public C3SDRConfigBean(byte[] arr_b) {
            super(BytesUtil.Wwwwwwwwwwwwwwwwwwwwwwww(arr_b, 0, 22));
            this.extraMaps = this.extraBtns(BytesUtil.Wwwwwwwwwwwwwwwwwwwwwwww(arr_b, 22, 26));
        }

        private List extraBtns(byte[] arr_b) {
            int v = ProCustomButton.values().length;
            C3SDRExtCustomButton[] arr_dataRcSetCustomFuction$C3SDRExtCustomButton = C3SDRExtCustomButton.values();
            List list0 = new LinkedList();
            for(int v1 = 0; v1 < arr_dataRcSetCustomFuction$C3SDRExtCustomButton.length; ++v1) {
                list0.add(new ProRCFuncMapBean(arr_dataRcSetCustomFuction$C3SDRExtCustomButton[v1].ordinal() + v, ((int)arr_b[v1])));
            }
            return list0;
        }

        public List getExtraMaps() {
            return this.extraMaps;
        }
    }

    private static final int CONFIG_COUNT;
    private static final int USER_CONFIG_LEN;
    protected int userBeanIndex;
    protected List users;

    private byte[] config2Bytes(C3SDRConfigBean c3SDRUsersConfig$C3SDRConfigBean0) {
    }

    public int getCurrentConfigIndex() {
    }

    public ProRCUserBean getCurrentUser() {
    }

    public int getCurrentUserBeanIndex() {
    }

    public int getCurrentUserIndex() {
        return this.userBeanIndex / 3;
    }

    public List getUsers() {
    }

    public void setConfigIndex(int v, int v1) {
    }

    public void setCurrentUserBeanIndex(int v) {
    }

    public void setCurrentUserIndex(int v) {
    }

    // String Decryptor: 1 succeeded, 0 failed
    public byte[] toBytes(boolean z) {
    }

    private byte[] user2Bytes(ProRCUserBean professionalRC$ProRCUserBean0) {
    }

    private int userBeanIndex2ConfigIndex(int v) {
    }

    private int userBeanIndex2UserIndex(int v) {
    }
}


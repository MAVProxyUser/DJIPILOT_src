package dji.common.remotecontroller;

import dji.midware.natives.GroudStation;
import dji.midware.util.BytesUtil;
import java.util.List;

public class RcProUsersConfig {
    private String username_now;
    private List users;

    public void calcCrc(byte[] arr_b) {
        byte[] arr_b1 = BytesUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GroudStation.native_calcCrc16(arr_b, arr_b.length - 2));
        arr_b[arr_b.length - 2] = arr_b1[0];
        arr_b[arr_b.length - 1] = arr_b1[1];
    }

    @Override
    public boolean equals(Object object0) {
    }

    private byte[] getConfigBytes(ProRCUserBean professionalRC$ProRCUserBean0, ProRCConfigBean professionalRC$ProRCConfigBean0) {
    }

    public int getCurUserIndex() {
        for(int v = 0; v < this.users.size(); ++v) {
            ProRCUserBean professionalRC$ProRCUserBean0 = (ProRCUserBean)this.users.get(v);
            if(professionalRC$ProRCUserBean0.getUsername() != null && (professionalRC$ProRCUserBean0.getUsername().equals(this.username_now))) {
                return v;
            }
        }
        return -1;
    }

    public ProRCUserBean getUserNow() {
    }

    public String getUsernameNow() {
        return this.username_now;
    }

    public List getUsers() {
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = this.username_now == null ? 0 : this.username_now.hashCode();
        List list0 = this.users;
        if(list0 != null) {
            v = list0.hashCode();
        }
        return v1 * 0x1F + v;
    }

    public void setCurrentUsername(String s) {
    }

    public void setUsers(List list0) {
    }

    public byte[] toBytes() {
    }

    @Override
    public String toString() {
    }
}


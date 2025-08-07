package com.dji.industry.pilot.flightbase.setting.rc.professional.model;

import dji.midware.data.model.P3.DataRcSetCustomFuction.ProCustomButton;
import dji.midware.util.BytesUtil;
import java.util.LinkedList;
import java.util.List;

public class RcProUsersConfig {
    public static class RcProConfigBean {
        private List funcMaps;

        RcProConfigBean() {
        }

        public RcProConfigBean(byte[] arr_b) {
            ProCustomButton[] arr_dataRcSetCustomFuction$ProCustomButton = ProCustomButton.values();
            this.funcMaps = new LinkedList();
            for(int v = 0; v < arr_dataRcSetCustomFuction$ProCustomButton.length; ++v) {
                this.funcMaps.add(new RcProFuncMapBean(arr_dataRcSetCustomFuction$ProCustomButton[v].ordinal(), ((int)arr_b[v])));
            }
        }

        public RcProConfigBean(int[] arr_v) {
        }

        public List getFuncMaps() {
        }

        public void setFuncMaps(List list0) {
        }

        public byte[] toBytes() {
        }
    }

    public static class RcProFuncMapBean {
        private int btn_id;
        private int func_value;

        public RcProFuncMapBean(int v, int v1) {
        }

        public int aLx() {
            return this.btn_id;
        }

        public int aLy() {
        }

        public void pw(int v) {
        }

        public void py(int v) {
        }
    }

    public static class RcProUserBean {
        private boolean auto_mode;
        private int configIndex_now;
        private List configs;
        private int master;
        private int single;
        private int slave;
        private String username;

        public RcProUserBean(String s) {
        }

        public int aLA() {
        }

        public RcProConfigBean aLz() {
        }

        public List getConfigs() {
        }

        public int getMaster() {
            return this.master;
        }

        public int getSingle() {
            return this.single;
        }

        public int getSlave() {
        }

        public byte[] getUserInfoHeader() {
            byte[] arr_b = new byte[14];
            byte[] arr_b1 = BytesUtil.getBytes(this.username);
            System.arraycopy(arr_b1, 0, arr_b, 0, arr_b1.length);
            for(int v = arr_b1.length; v < 12; ++v) {
                arr_b[v] = 0;
            }
            arr_b[12] = (byte)this.configIndex_now;
            arr_b[13] = (byte)(this.auto_mode << this.single + 6 << this.master + 4 << this.slave + 2);
            return arr_b;
        }

        public String getUsername() {
        }

        public boolean isAuto_mode() {
        }

        public void pz(int v) {
        }

        public void setAuto_mode(boolean z) {
        }

        public void setConfigs(List list0) {
        }

        public void setMaster(int v) {
        }

        public void setSingle(int v) {
        }

        public void setSlave(int v) {
        }

        public void setUsername(String s) {
        }
    }

    private String username_now;
    private List users;

    private byte[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RcProUserBean rcProUsersConfig$RcProUserBean0, RcProConfigBean rcProUsersConfig$RcProConfigBean0) {
        byte[] arr_b = new byte[0x40];
        byte[] arr_b1 = rcProUsersConfig$RcProUserBean0.getUserInfoHeader();
        System.arraycopy(arr_b1, 0, arr_b, 0, arr_b1.length);
        byte[] arr_b2 = rcProUsersConfig$RcProConfigBean0.toBytes();
        System.arraycopy(arr_b2, 0, arr_b, arr_b1.length, arr_b2.length);
        int v = arr_b1.length + arr_b2.length;
        for(int v1 = v; v1 < v + 26; ++v1) {
            arr_b[v1] = -1;
        }
        this.calcCrc(arr_b);
        return arr_b;
    }

    public RcProUserBean aLw() {
    }

    public void calcCrc(byte[] arr_b) {
    }

    public String getUsernameNow() {
    }

    public List getUsers() {
    }

    public void ic(String s) {
    }

    public void setUsers(List list0) {
    }

    public byte[] toBytes() {
    }
}


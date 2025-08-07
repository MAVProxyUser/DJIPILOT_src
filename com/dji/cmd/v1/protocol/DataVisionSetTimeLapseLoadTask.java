package com.dji.cmd.v1.protocol;

import com.dji.cmd.v1.base.Protocol;
import com.dji.cmd.v1.base.ProtocolBytesUtil;

public class DataVisionSetTimeLapseLoadTask extends Protocol {
    public DataVisionSetTimeLapseLoadTask() {
        this.bUW = 14;
        this.bUX = 3;
        this.cmdSet = 10;
        this.cmdId = 0x7C;
    }

    public DataVisionSetTimeLapseLoadTask Kkkkkkkkk(long v) {
    }

    public long MR() {
    }

    public int MS() {
    }

    public int MT() {
        return ProtocolBytesUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.bUU, 10, 2);
    }

    public int MU() {
        return ProtocolBytesUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.bUU, 12, 2);
    }

    public TimeLapseWaypointInfo[] MV() {
    }

    public int MW() {
    }

    public int MX() {
        return ProtocolBytesUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.bUV, 1, 2);
    }

    public DataVisionSetTimeLapseLoadTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TimeLapseWaypointInfo[] arr_timeLapseWaypointInfo) {
    }

    public DataVisionSetTimeLapseLoadTask eP(int v) {
    }

    public DataVisionSetTimeLapseLoadTask eQ(int v) {
    }

    public DataVisionSetTimeLapseLoadTask eR(int v) {
    }

    public DataVisionSetTimeLapseLoadTask eS(int v) {
        ProtocolBytesUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, this.bUV, 0, 1);
        return this;
    }

    public DataVisionSetTimeLapseLoadTask eT(int v) {
    }
}


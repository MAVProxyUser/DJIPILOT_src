package dji.midware.tlv.reader;

import dji.log.DJILog;
import dji.midware.natives.GroudStation;
import dji.midware.tlv.DJIMapBasePack;
import dji.midware.tlv.mapParser.DJIMapBasePackItemParser;
import dji.midware.util.BytesUtil;

public class DJIMapPackReader {
    public DJIMapBasePack Kkkkkkkkkkkkkkkkkkkkk(byte[] arr_b, int v, int v1) {
        DJIMapBasePack dJIMapBasePack0 = new DJIMapBasePack();
        dJIMapBasePack0.ljz = new DJISTLVPackReader().Kkkkkkkkk(arr_b, v);
        if(dJIMapBasePack0.ljz == null) {
            return null;
        }
        dJIMapBasePack0.ljA = BytesUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_b, v + 20, 4);
        dJIMapBasePack0.ljB = BytesUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_b, v + 24, 4);
        DJIMapBasePackItemParser dJIMapBasePackItemParser0 = new DJIMapBasePackItemParser();
        int v2 = v + 28;
        for(int v3 = 0; v3 < (v1 - 30) / 16; ++v3) {
            dJIMapBasePack0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJIMapBasePackItemParser0.Kkkkkkkkkkkkkkkkkkkkkk(arr_b, v2, 16));
            v2 += 16;
        }
        dJIMapBasePack0.ljD = BytesUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_b, v2, 2);
        int v4 = v2 - v;
        byte[] arr_b1 = new byte[v4];
        System.arraycopy(arr_b, v, arr_b1, 0, v4);
        int v5 = GroudStation.native_calcCrc16(arr_b1);
        if(dJIMapBasePack0.ljD != v5) {
            DJILog.e("tlv", "map pack crc incorrect:" + ((int)dJIMapBasePack0.ljD) + " src is:" + v5, new Object[0]);
            return null;
        }
        return dJIMapBasePack0;
    }

    public DJIMapBasePack Uuuuuuuuu(byte[] arr_b) {
    }
}


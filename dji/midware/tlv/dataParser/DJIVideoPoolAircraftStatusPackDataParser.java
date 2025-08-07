package dji.midware.tlv.dataParser;

import dji.midware.tlv.DJISTLVBasePack.DJISTLVBasePackData;
import dji.midware.tlv.DJIVideoPoolAircraftStatusPack.DJIVideoPoolAircraftStatusPackData;
import dji.midware.util.BytesUtil;

public class DJIVideoPoolAircraftStatusPackDataParser implements IDJISTLVPackDataParser {
    @Override  // dji.midware.tlv.dataParser.IDJISTLVPackDataParser
    public DJISTLVBasePackData Kkkkkkkkkkkkkkkkkkkkkkk(byte[] arr_b, int v, int v1) {
    }

    @Override  // dji.midware.tlv.dataParser.IDJISTLVPackDataParser
    public byte[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISTLVBasePackData dJISTLVBasePack$DJISTLVBasePackData0) {
        byte[] arr_b = new byte[this.length()];
        if((dJISTLVBasePack$DJISTLVBasePackData0 instanceof DJIVideoPoolAircraftStatusPackData)) {
            byte[] arr_b1 = BytesUtil.getBytes(((DJIVideoPoolAircraftStatusPackData)dJISTLVBasePack$DJISTLVBasePackData0).ljM);
            byte[] arr_b2 = BytesUtil.Sssssssss(((DJIVideoPoolAircraftStatusPackData)dJISTLVBasePack$DJISTLVBasePackData0).lat);
            byte[] arr_b3 = BytesUtil.Sssssssss(((DJIVideoPoolAircraftStatusPackData)dJISTLVBasePack$DJISTLVBasePackData0).lng);
            byte[] arr_b4 = BytesUtil.O0000(((DJIVideoPoolAircraftStatusPackData)dJISTLVBasePack$DJISTLVBasePackData0).alt);
            byte[] arr_b5 = BytesUtil.O0000(((DJIVideoPoolAircraftStatusPackData)dJISTLVBasePack$DJISTLVBasePackData0).pitch);
            byte[] arr_b6 = BytesUtil.O0000(((DJIVideoPoolAircraftStatusPackData)dJISTLVBasePack$DJISTLVBasePackData0).ljN);
            byte[] arr_b7 = BytesUtil.O0000(((DJIVideoPoolAircraftStatusPackData)dJISTLVBasePack$DJISTLVBasePackData0).yaw);
            byte[] arr_b8 = BytesUtil.O0000(((DJIVideoPoolAircraftStatusPackData)dJISTLVBasePack$DJISTLVBasePackData0).fSN);
            byte[] arr_b9 = BytesUtil.O0000(((DJIVideoPoolAircraftStatusPackData)dJISTLVBasePack$DJISTLVBasePackData0).fSO);
            byte[] arr_b10 = BytesUtil.O0000(((DJIVideoPoolAircraftStatusPackData)dJISTLVBasePack$DJISTLVBasePackData0).ljO);
            byte[] arr_b11 = {((DJIVideoPoolAircraftStatusPackData)dJISTLVBasePack$DJISTLVBasePackData0).ljP};
            BytesUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_b1, arr_b, 0);
            BytesUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_b2, arr_b, 4);
            BytesUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_b3, arr_b, 12);
            BytesUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_b4, arr_b, 20);
            BytesUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_b5, arr_b, 24);
            BytesUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_b6, arr_b, 28);
            BytesUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_b7, arr_b, 0x20);
            BytesUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_b8, arr_b, 36);
            BytesUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_b9, arr_b, 40);
            BytesUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_b10, arr_b, 44);
            BytesUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_b11, arr_b, 0x30);
        }
        return arr_b;
    }

    @Override  // dji.midware.tlv.dataParser.IDJISTLVPackDataParser
    public int length() {
    }
}


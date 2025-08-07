package dji.midware.tlv.dataParser;

import dji.midware.tlv.DJISTLVBasePack.DJISTLVBasePackData;
import dji.midware.tlv.DJIVideoPoolFlightAnalyticsPack.DJIVideoPoolFlightAnalyticsPackData;
import dji.midware.util.BytesUtil;

public class DJIVideoPoolFlightAnalyticsPackDataParser implements IDJISTLVPackDataParser {
    @Override  // dji.midware.tlv.dataParser.IDJISTLVPackDataParser
    public DJISTLVBasePackData Kkkkkkkkkkkkkkkkkkkkkkk(byte[] arr_b, int v, int v1) {
    }

    @Override  // dji.midware.tlv.dataParser.IDJISTLVPackDataParser
    public byte[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISTLVBasePackData dJISTLVBasePack$DJISTLVBasePackData0) {
        byte[] arr_b = new byte[this.length()];
        if((dJISTLVBasePack$DJISTLVBasePackData0 instanceof DJIVideoPoolFlightAnalyticsPackData)) {
            byte[] arr_b1 = BytesUtil.getBytes(((DJIVideoPoolFlightAnalyticsPackData)dJISTLVBasePack$DJISTLVBasePackData0).ljM);
            byte[] arr_b2 = BytesUtil.O0000(((DJIVideoPoolFlightAnalyticsPackData)dJISTLVBasePack$DJISTLVBasePackData0).ljQ);
            byte[] arr_b3 = BytesUtil.O0000(((DJIVideoPoolFlightAnalyticsPackData)dJISTLVBasePack$DJISTLVBasePackData0).ljR);
            byte[] arr_b4 = BytesUtil.O0000(((DJIVideoPoolFlightAnalyticsPackData)dJISTLVBasePack$DJISTLVBasePackData0).ljS);
            byte[] arr_b5 = BytesUtil.O0000(((DJIVideoPoolFlightAnalyticsPackData)dJISTLVBasePack$DJISTLVBasePackData0).ljT);
            byte[] arr_b6 = BytesUtil.O0000(((DJIVideoPoolFlightAnalyticsPackData)dJISTLVBasePack$DJISTLVBasePackData0).ljU);
            byte[] arr_b7 = BytesUtil.O0000(((DJIVideoPoolFlightAnalyticsPackData)dJISTLVBasePack$DJISTLVBasePackData0).ljV);
            BytesUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_b1, arr_b, 0);
            BytesUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_b2, arr_b, 4);
            BytesUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_b3, arr_b, 8);
            BytesUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_b4, arr_b, 12);
            BytesUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_b5, arr_b, 16);
            BytesUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_b6, arr_b, 20);
            BytesUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_b7, arr_b, 24);
        }
        return arr_b;
    }

    @Override  // dji.midware.tlv.dataParser.IDJISTLVPackDataParser
    public int length() {
    }
}


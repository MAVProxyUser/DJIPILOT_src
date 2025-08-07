package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;
import dji.midware.liveview.ChannelOptions;
import dji.midware.liveview.CodecFormat;
import java.util.List;

public class DataDm368SetLiveVideoParams extends DataBase implements DJIDataSyncListener {
    static class ChannelCodecFormat {
        public int kpW;
        public CodecFormat kqx;

        public ChannelCodecFormat(int v, CodecFormat codecFormat0) {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ParamType extends Enum {
        public static final enum ParamType CODEC_FORMAT;
        public static final enum ParamType LTE_BW;
        public static final enum ParamType LTE_ON_DEMAND_I;
        public static final enum ParamType SDR_BW;
        private static final ParamType[] kqy;
        private int mValue;

        static {
        }

        private ParamType(String s, int v, int v1) {
            super(s, v);
            this.mValue = v1;
        }

        public int getValue() {
        }

        public static ParamType valueOf(String s) {
        }

        public static ParamType[] values() {
            return (ParamType[])ParamType.kqy.clone();
        }
    }

    private MODE kpT;
    private ParamType kqt;
    private List kqu;
    private List kqv;

    private void Www(byte[] arr_b, int v) {
    }

    private void Wwww(byte[] arr_b, int v) {
    }

    public DataDm368SetLiveVideoParams Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MODE dataRcSetMaster$MODE0) {
    }

    public DataDm368SetLiveVideoParams Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ParamType dataDm368SetLiveVideoParams$ParamType0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, CodecFormat codecFormat0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ChannelOptions channelOptions0) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public boolean dtb() {
    }

    private int dtc() {
    }

    public void fS(List list0) {
    }

    private int getDataLen() {
        int v = 3;
        if(this.kqt == null) {
            return 3;
        }
        int v1 = dji.midware.data.model.P3.DataDm368SetLiveVideoParams.1.kqw[this.kqt.ordinal()];
        if(v1 != 1) {
            switch(v1) {
                case 2: {
                    break;
                }
                case 3: {
                    return this.kqv == null ? 3 : 3 + this.kqv.size() * 2;
                }
                default: {
                    return 3;
                }
            }
        }
        List list0 = this.kqu;
        if(list0 != null) {
            for(Object object0: list0) {
                v += ((ChannelOptions)object0).getDataLen();
            }
        }
        return v;
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }

    class dji.midware.data.model.P3.DataDm368SetLiveVideoParams.1 {
        static final int[] kqw;

        static {
        }
    }

}


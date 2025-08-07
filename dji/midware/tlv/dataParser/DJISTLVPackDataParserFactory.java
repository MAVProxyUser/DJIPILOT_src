package dji.midware.tlv.dataParser;

import dji.midware.tlv.DJISTLVPackFactory.Type;

public class DJISTLVPackDataParserFactory {
    public static IDJISTLVPackDataParser Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Type dJISTLVPackFactory$Type0) {
    }

    class dji.midware.tlv.dataParser.DJISTLVPackDataParserFactory.1 {
        static final int[] ljK;

        static {
            dji.midware.tlv.dataParser.DJISTLVPackDataParserFactory.1.ljK = new int[Type.values().length];
            try {
                dji.midware.tlv.dataParser.DJISTLVPackDataParserFactory.1.ljK[Type.VIDEO_POOL_AIRCRAFT_STATUS.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.midware.tlv.dataParser.DJISTLVPackDataParserFactory.1.ljK[Type.VIDEO_POOL_FLIGHT_ANALYTICS.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.midware.tlv.dataParser.DJISTLVPackDataParserFactory.1.ljK[Type.VIDEO_POOL_REMOTE_TIME_TAG.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
        }
    }

}


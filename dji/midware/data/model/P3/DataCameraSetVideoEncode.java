package dji.midware.data.model.P3;

import dji.midware.data.config.P3.CmdIdCamera.CmdIdType;
import dji.midware.data.config.P3.CmdSet;
import dji.midware.data.config.P3.DataConfig.CMDTYPE;
import dji.midware.data.config.P3.DataConfig.EncryptType;
import dji.midware.data.config.P3.DataConfig.NEEDACK;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.packages.P3.SendPack;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataCameraSetVideoEncode extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class VideoEncodeType extends Enum {
        public static final enum VideoEncodeType H264;
        public static final enum VideoEncodeType H265;
        public static final enum VideoEncodeType OTHER;
        private final int data;
        private static final VideoEncodeType[] knF;

        static {
            VideoEncodeType.H264 = new VideoEncodeType("H264", 0, 0);
            VideoEncodeType.H265 = new VideoEncodeType("H265", 1, 1);
            VideoEncodeType.OTHER = new VideoEncodeType("OTHER", 2, 100);
            VideoEncodeType.knF = new VideoEncodeType[]{VideoEncodeType.H264, VideoEncodeType.H265, VideoEncodeType.OTHER};
        }

        private VideoEncodeType(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static VideoEncodeType find(int v) {
        }

        public int value() {
            return this.data;
        }

        public static VideoEncodeType valueOf(String s) {
            return (VideoEncodeType)Enum.valueOf(VideoEncodeType.class, s);
        }

        public static VideoEncodeType[] values() {
        }
    }

    private VideoEncodeType knD;
    private VideoEncodeType knE;

    public DataCameraSetVideoEncode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoEncodeType dataCameraSetVideoEncode$VideoEncodeType0) {
    }

    public DataCameraSetVideoEncode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoEncodeType dataCameraSetVideoEncode$VideoEncodeType0) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public DataCameraSetVideoEncode dqQ() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
        SendPack sendPack0 = new SendPack();
        sendPack0.senderType = DeviceType.APP.value();
        sendPack0.receiverType = DeviceType.CAMERA.value();
        sendPack0.cmdType = CMDTYPE.REQUEST.value();
        sendPack0.isNeedAck = NEEDACK.YES.value();
        sendPack0.encryptType = EncryptType.NO.value();
        sendPack0.cmdSet = CmdSet.CAMERA.value();
        sendPack0.cmdId = CmdIdType.SetVideoEncode.value();
        sendPack0.data = this.getSendData();
        sendPack0.iYL = 3000;
        this.start(sendPack0, dJIDataCallBack0);
    }
}


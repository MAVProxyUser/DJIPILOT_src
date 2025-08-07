package dji.midware.data.model.P3;

import dji.midware.data.config.P3.CmdIdCommon.CmdIdType;
import dji.midware.data.config.P3.CmdSet;
import dji.midware.data.config.P3.DataConfig.CMDTYPE;
import dji.midware.data.config.P3.DataConfig.EncryptType;
import dji.midware.data.config.P3.DataConfig.NEEDACK;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.packages.P3.SendPack;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataCommonSetGet1860TipsAudio extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class AudioSubCmd extends Enum {
        private static final AudioSubCmd[] $VALUES;
        public static final enum AudioSubCmd DISABLE_SOUND;
        public static final enum AudioSubCmd ENABLE_SOUND;
        public static final enum AudioSubCmd GET_SOUND;
        public static final enum AudioSubCmd OTHER;
        private int mValue;

        static {
        }

        private AudioSubCmd(String s, int v, int v1) {
            super(s, v);
            this.mValue = v1;
        }

        public boolean _equals(int v) {
        }

        public static AudioSubCmd find(int v) {
            AudioSubCmd dataCommonSetGet1860TipsAudio$AudioSubCmd0 = AudioSubCmd.OTHER;
            for(int v1 = 0; v1 < AudioSubCmd.values().length; ++v1) {
                if(AudioSubCmd.values()[v1]._equals(v)) {
                    return AudioSubCmd.values()[v1];
                }
            }
            return dataCommonSetGet1860TipsAudio$AudioSubCmd0;
        }

        public int value() {
            return this.mValue;
        }

        public static AudioSubCmd valueOf(String s) {
            return (AudioSubCmd)Enum.valueOf(AudioSubCmd.class, s);
        }

        public static AudioSubCmd[] values() {
        }
    }

    private static DataCommonSetGet1860TipsAudio instance;
    private AudioSubCmd mAudioSubCmd;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataCommonSetGet1860TipsAudio getInstance() {
    }

    public boolean isTipsAudioOpened() {
    }

    public DataCommonSetGet1860TipsAudio setAudioSubCmd(AudioSubCmd dataCommonSetGet1860TipsAudio$AudioSubCmd0) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
        SendPack sendPack0 = new SendPack();
        sendPack0.senderType = DeviceType.APP.value();
        sendPack0.receiverType = DeviceType.DM368.value();
        sendPack0.receiverId = 1;
        sendPack0.cmdType = CMDTYPE.REQUEST.value();
        sendPack0.isNeedAck = NEEDACK.YES.value();
        sendPack0.encryptType = EncryptType.NO.value();
        sendPack0.cmdSet = CmdSet.COMMON.value();
        sendPack0.cmdId = CmdIdType.SetGetTipsAudio.value();
        this.start(sendPack0, dJIDataCallBack0);
    }
}


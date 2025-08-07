package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataOnBoardSDKGetPushSpeakerInfo extends DataBase {
    static class SingletonHolder {
        private static final DataOnBoardSDKGetPushSpeakerInfo instance;

        static {
        }

        static DataOnBoardSDKGetPushSpeakerInfo access$000() {
        }
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataOnBoardSDKGetPushSpeakerInfo getInstance() {
    }

    public int getPlayingSoundID() {
    }

    public int getRemainingSpace() {
        return (int)(((Integer)this.get(10, 4, Integer.class)));
    }

    public int getSpeakerDataSource() {
        return ((int)(((Integer)this.get(1, 1, Integer.class)))) & 3;
    }

    public int getSpeakerPlaybackMode() {
        return ((int)(((Integer)this.get(1, 1, Integer.class)))) >> 2 & 7;
    }

    public int getSpeakerVolume() {
    }

    public int getTotalSpace() {
    }

    public boolean isSpeakerPlaying() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void setPushRecData(byte[] arr_b) {
    }
}


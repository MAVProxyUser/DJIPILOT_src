package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataAsync2Listener;
import java.util.Random;

public class DataOnBoardSDKGetPushPingData extends DataBase implements DJIDataAsync2Listener {
    static class Holder {
        private static DataOnBoardSDKGetPushPingData INSTANCE;

        static {
        }

        static DataOnBoardSDKGetPushPingData access$000() {
        }
    }

    private int mDataLen;
    private Random mRandom;
    private long mReceiveTime;
    private int mReceiverType;
    private static long mSeq;

    static {
    }

    private DataOnBoardSDKGetPushPingData() {
    }

    DataOnBoardSDKGetPushPingData(dji.midware.data.model.P3.DataOnBoardSDKGetPushPingData.1 dataOnBoardSDKGetPushPingData$10) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public long getInnerSeq() {
    }

    public static DataOnBoardSDKGetPushPingData getInstance() {
    }

    public long getSendTime() {
    }

    private void increaseSeq() {
    }

    public DataOnBoardSDKGetPushPingData setDataLen(int v) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void setRecData(byte[] arr_b) {
    }

    public DataOnBoardSDKGetPushPingData setReceiverType(int v) {
    }

    @Override  // dji.midware.interfaces.DJIDataAsync2Listener
    public void start() {
    }

    class dji.midware.data.model.P3.DataOnBoardSDKGetPushPingData.1 {
    }

}


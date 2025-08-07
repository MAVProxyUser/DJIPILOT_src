package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataSDKAgentMopSendMainPack extends DataBase {
    private byte[] content;
    private int index;
    private static DataSDKAgentMopSendMainPack kDQ;
    private int length;

    static {
    }

    public DataSDKAgentMopSendMainPack Px(int v) {
        this.index = v;
        return this;
    }

    public DataSDKAgentMopSendMainPack Py(int v) {
        this.length = v;
        return this;
    }

    public DataSDKAgentMopSendMainPack Ssss(byte[] arr_b) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataSDKAgentMopSendMainPack getInstance() {
    }

    public void start() {
    }
}


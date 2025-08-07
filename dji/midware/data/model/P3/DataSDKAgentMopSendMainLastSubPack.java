package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataSDKAgentMopSendMainLastSubPack extends DataBase {
    private byte[] content;
    private int index;
    private static DataSDKAgentMopSendMainLastSubPack kDP;
    private int length;

    static {
    }

    public DataSDKAgentMopSendMainLastSubPack Pv(int v) {
    }

    public DataSDKAgentMopSendMainLastSubPack Pw(int v) {
    }

    public DataSDKAgentMopSendMainLastSubPack Sssss(byte[] arr_b) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
        byte[] arr_b = this.content;
        if(arr_b == null) {
            this._sendData = new byte[4];
        }
        else {
            this._sendData = new byte[arr_b.length + 4];
            System.arraycopy(arr_b, 0, this._sendData, 4, this.content.length);
        }
        this._sendData[0] = (byte)(this.index & 0xFF);
        this._sendData[1] = (byte)(this.index >> 8 & 0xFF);
        this._sendData[2] = (byte)(this.length & 0xFF);
        this._sendData[3] = (byte)(this.length >> 8 & 0xFF);
    }

    public static DataSDKAgentMopSendMainLastSubPack getInstance() {
    }

    public void start() {
    }
}


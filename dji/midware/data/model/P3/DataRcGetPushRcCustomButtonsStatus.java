package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataRcGetPushRcCustomButtonsStatus extends DataBase {
    private static DataRcGetPushRcCustomButtonsStatus instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataRcGetPushRcCustomButtonsStatus getInstance() {
    }

    public int gets() {
    }

    public boolean isC1Pressed() {
        return (((int)(((Integer)this.get(0, 1, Integer.class)))) & 0x20) == 0x20;
    }

    public boolean isC2Pressed() {
    }

    public boolean isDown() {
    }

    public boolean isLeft() {
    }

    public boolean isPressed() {
    }

    public boolean isRight() {
    }

    public boolean isUp() {
        return (((int)(((Integer)this.get(0, 1, Integer.class)))) & 1) == 1;
    }
}


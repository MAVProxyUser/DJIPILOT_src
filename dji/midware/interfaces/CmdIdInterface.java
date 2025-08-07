package dji.midware.interfaces;

import dji.midware.data.manager.P3.DataBase;

public interface CmdIdInterface {
    DataBase getDataBase();

    Class getDataModel();

    boolean isBlock();

    boolean isMix();

    boolean isNeedCcode();

    int value();
}


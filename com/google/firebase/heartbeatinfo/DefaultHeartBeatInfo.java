package com.google.firebase.heartbeatinfo;

import android.content.Context;
import com.google.firebase.components.Component;
import com.google.firebase.components.ComponentContainer;

public class DefaultHeartBeatInfo implements HeartBeatInfo {
    private HeartBeatInfoStorage storage;

    private DefaultHeartBeatInfo(Context context0) {
    }

    DefaultHeartBeatInfo(HeartBeatInfoStorage heartBeatInfoStorage0) {
        this.storage = heartBeatInfoStorage0;
    }

    public static Component component() {
    }

    @Override  // com.google.firebase.heartbeatinfo.HeartBeatInfo
    public HeartBeat getHeartBeatCode(String s) {
    }

    static HeartBeatInfo lambda$component$0(ComponentContainer componentContainer0) {
    }
}


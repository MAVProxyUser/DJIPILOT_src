package com.dji.diagnostic.log;

import android.content.Context;
import com.dji.diagnostic.db.DataBaseProxy;
import com.dji.diagnostic.log.manager.LogManager;
import com.dji.diagnostic.log.processor.LogProcessor;

public class LogSystemImpl implements LogSystem {
    private DataBaseProxy bXi;
    private LogManager bXj;
    private LogProcessor bXk;
    private Context context;

    @Override  // com.dji.diagnostic.log.LogSystem
    public void Oc() {
        this.Oe().destroy();
    }

    @Override  // com.dji.diagnostic.log.LogSystem
    public LogManager Od() {
    }

    @Override  // com.dji.diagnostic.log.LogSystem
    public LogProcessor Oe() {
    }

    @Override  // com.dji.diagnostic.log.LogSystem
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, DataBaseProxy dataBaseProxy0) {
    }
}


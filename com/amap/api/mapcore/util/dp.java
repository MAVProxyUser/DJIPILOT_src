package com.amap.api.mapcore.util;

import java.util.Map;

public abstract class dp extends ii {
    protected boolean isPostFlag;

    public dp() {
        this.isPostFlag = true;
    }

    @Override  // com.amap.api.mapcore.util.ii
    public Map getParams() {
    }

    @Override  // com.amap.api.mapcore.util.ii
    public Map getRequestHead() {
        return null;
    }

    protected byte[] makeHttpRequest() throws gb {
    }
}


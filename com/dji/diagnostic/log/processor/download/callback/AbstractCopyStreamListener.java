package com.dji.diagnostic.log.processor.download.callback;

import org.apache.commons.net.io.CopyStreamEvent;
import org.apache.commons.net.io.CopyStreamListener;

public abstract class AbstractCopyStreamListener implements CopyStreamListener {
    public boolean OI() {
    }

    @Override  // org.apache.commons.net.io.CopyStreamListener
    public void bytesTransferred(CopyStreamEvent copyStreamEvent0) {
    }
}


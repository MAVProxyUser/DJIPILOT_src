package org.apache.commons.net.io;

import org.apache.commons.net.util.ListenerList;

public class CopyStreamAdapter implements CopyStreamListener {
    private final ListenerList internalListeners;

    public void addCopyStreamListener(CopyStreamListener copyStreamListener0) {
        this.internalListeners.addListener(copyStreamListener0);
    }

    @Override  // org.apache.commons.net.io.CopyStreamListener
    public void bytesTransferred(long v, int v1, long v2) {
    }

    @Override  // org.apache.commons.net.io.CopyStreamListener
    public void bytesTransferred(CopyStreamEvent copyStreamEvent0) {
    }

    public void removeCopyStreamListener(CopyStreamListener copyStreamListener0) {
        this.internalListeners.removeListener(copyStreamListener0);
    }
}


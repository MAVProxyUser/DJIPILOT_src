package org.apache.commons.net.io;

import java.util.EventObject;

public class CopyStreamEvent extends EventObject {
    public static final long UNKNOWN_STREAM_SIZE;
    private final int bytesTransferred;
    private static final long serialVersionUID;
    private final long streamSize;
    private final long totalBytesTransferred;

    public CopyStreamEvent(Object object0, long v, int v1, long v2) {
    }

    public int getBytesTransferred() {
        return this.bytesTransferred;
    }

    public long getStreamSize() {
    }

    public long getTotalBytesTransferred() {
    }

    @Override
    public String toString() {
    }
}


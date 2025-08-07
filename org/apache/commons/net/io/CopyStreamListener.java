package org.apache.commons.net.io;

import java.util.EventListener;

public interface CopyStreamListener extends EventListener {
    void bytesTransferred(long arg1, int arg2, long arg3);

    void bytesTransferred(CopyStreamEvent arg1);
}


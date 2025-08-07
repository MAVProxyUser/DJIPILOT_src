package com.amazonaws.internal;

import com.amazonaws.logging.Log;
import java.io.InputStream;

public class ReleasableInputStream extends SdkFilterInputStream implements Releasable {
    private boolean closeDisabled;
    private static final Log log;

    static {
    }

    protected ReleasableInputStream(InputStream inputStream0) {
    }

    @Override  // com.amazonaws.internal.SdkFilterInputStream
    public final void close() {
        if(!this.closeDisabled) {
            this.doRelease();
        }
    }

    public final ReleasableInputStream disableClose() {
    }

    private void doRelease() {
    }

    public final boolean isCloseDisabled() {
    }

    @Override  // com.amazonaws.internal.Releasable
    public final void release() {
        this.doRelease();
    }

    public static ReleasableInputStream wrap(InputStream inputStream0) {
    }
}


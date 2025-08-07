package com.amazonaws.event;

import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class ProgressListenerChain implements ProgressListener {
    public interface ProgressEventFilter {
        ProgressEvent filter(ProgressEvent arg1);
    }

    private final List listeners;
    private static final Log log;
    private final ProgressEventFilter progressEventFilter;

    static {
        ProgressListenerChain.log = LogFactory.getLog(ProgressListenerChain.class);
    }

    public ProgressListenerChain(ProgressEventFilter progressListenerChain$ProgressEventFilter0, ProgressListener[] arr_progressListener) {
        this.listeners = new CopyOnWriteArrayList();
        if(arr_progressListener != null) {
            for(int v = 0; v < arr_progressListener.length; ++v) {
                this.addProgressListener(arr_progressListener[v]);
            }
            this.progressEventFilter = progressListenerChain$ProgressEventFilter0;
            return;
        }
        throw new IllegalArgumentException("Progress Listeners cannot be null.");
    }

    public ProgressListenerChain(ProgressListener[] arr_progressListener) {
    }

    public void addProgressListener(ProgressListener progressListener0) {
    }

    protected List getListeners() {
    }

    @Override  // com.amazonaws.event.ProgressListener
    public void progressChanged(ProgressEvent progressEvent0) {
        ProgressEventFilter progressListenerChain$ProgressEventFilter0 = this.progressEventFilter;
        if(progressListenerChain$ProgressEventFilter0 != null) {
            progressEvent0 = progressListenerChain$ProgressEventFilter0.filter(progressEvent0);
            if(progressEvent0 == null) {
                return;
            }
        }
        for(Object object0: this.listeners) {
            ProgressListener progressListener0 = (ProgressListener)object0;
            try {
                progressListener0.progressChanged(progressEvent0);
            }
            catch(RuntimeException runtimeException0) {
                ProgressListenerChain.log.warn("Couldn\'t update progress listener", runtimeException0);
            }
        }
    }

    public void removeProgressListener(ProgressListener progressListener0) {
    }
}


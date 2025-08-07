package androidx.recyclerview.widget;

import android.os.Handler;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

class MessageThreadUtil implements ThreadUtil {
    static class MessageQueue {
        private SyncQueueItem aFQ;

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SyncQueueItem messageThreadUtil$SyncQueueItem0) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SyncQueueItem messageThreadUtil$SyncQueueItem0) {
        }

        SyncQueueItem ob() {
        }

        void removeMessages(int v) {
        }
    }

    static class SyncQueueItem {
        private static SyncQueueItem aFR;
        private static final Object aFS;
        SyncQueueItem aFT;
        public int aFU;
        public int aFV;
        public int aFW;
        public int arg1;
        public int arg2;
        public Object data;
        public int what;

        static {
        }

        static SyncQueueItem Wwwwwwwwwww(int v, int v1, int v2) {
        }

        static SyncQueueItem Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, Object object0) {
        }

        static SyncQueueItem Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, int v2, int v3, int v4, int v5, Object object0) {
            SyncQueueItem messageThreadUtil$SyncQueueItem0;
            Object object1 = SyncQueueItem.aFS;
            synchronized(object1) {
                if(SyncQueueItem.aFR == null) {
                    messageThreadUtil$SyncQueueItem0 = new SyncQueueItem();
                }
                else {
                    messageThreadUtil$SyncQueueItem0 = SyncQueueItem.aFR;
                    SyncQueueItem.aFR = SyncQueueItem.aFR.aFT;
                    messageThreadUtil$SyncQueueItem0.aFT = null;
                }
                messageThreadUtil$SyncQueueItem0.what = v;
                messageThreadUtil$SyncQueueItem0.arg1 = v1;
                messageThreadUtil$SyncQueueItem0.arg2 = v2;
                messageThreadUtil$SyncQueueItem0.aFU = v3;
                messageThreadUtil$SyncQueueItem0.aFV = v4;
                messageThreadUtil$SyncQueueItem0.aFW = v5;
                messageThreadUtil$SyncQueueItem0.data = object0;
                return messageThreadUtil$SyncQueueItem0;
            }
        }

        void recycle() {
            this.aFT = null;
            this.aFW = 0;
            this.aFV = 0;
            this.aFU = 0;
            this.arg2 = 0;
            this.arg1 = 0;
            this.what = 0;
            this.data = null;
            Object object0 = SyncQueueItem.aFS;
            synchronized(object0) {
                if(SyncQueueItem.aFR != null) {
                    this.aFT = SyncQueueItem.aFR;
                }
                SyncQueueItem.aFR = this;
                return;
            }
        }
    }

    @Override  // androidx.recyclerview.widget.ThreadUtil
    public BackgroundCallback Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BackgroundCallback threadUtil$BackgroundCallback0) {
        return new BackgroundCallback(threadUtil$BackgroundCallback0) {
            final MessageThreadUtil aFG;
            AtomicBoolean aFI;
            static final int aFJ;
            static final int aFK;
            static final int aFL;
            static final int aFM;
            private Runnable aFN;
            final BackgroundCallback aFO;
            final MessageQueue aFz;
            private final Executor aqF;

            @Override  // androidx.recyclerview.widget.ThreadUtil$BackgroundCallback
            public void O0000000(int v, int v1) {
            }

            @Override  // androidx.recyclerview.widget.ThreadUtil$BackgroundCallback
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, int v2, int v3, int v4) {
            }

            private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SyncQueueItem messageThreadUtil$SyncQueueItem0) {
            }

            private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SyncQueueItem messageThreadUtil$SyncQueueItem0) {
            }

            @Override  // androidx.recyclerview.widget.ThreadUtil$BackgroundCallback
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Tile tileList$Tile0) {
            }

            @Override  // androidx.recyclerview.widget.ThreadUtil$BackgroundCallback
            public void aG(int v) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SyncQueueItem.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(1, v, null));
            }

            private void oa() {
                if(this.aFI.compareAndSet(false, true)) {
                    this.aqF.execute(this.aFN);
                }
            }

            class androidx.recyclerview.widget.MessageThreadUtil.2.1 implements Runnable {
                final androidx.recyclerview.widget.MessageThreadUtil.2 aFP;

                androidx.recyclerview.widget.MessageThreadUtil.2.1(androidx.recyclerview.widget.MessageThreadUtil.2 messageThreadUtil$20) {
                }

                @Override
                public void run() {
                }
            }

        };
    }

    @Override  // androidx.recyclerview.widget.ThreadUtil
    public MainThreadCallback Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MainThreadCallback threadUtil$MainThreadCallback0) {

        class androidx.recyclerview.widget.MessageThreadUtil.1 implements MainThreadCallback {
            private final Handler aFA;
            static final int aFB;
            static final int aFC;
            static final int aFD;
            private Runnable aFE;
            final MainThreadCallback aFF;
            final MessageThreadUtil aFG;
            final MessageQueue aFz;

            androidx.recyclerview.widget.MessageThreadUtil.1(MessageThreadUtil messageThreadUtil0, MainThreadCallback threadUtil$MainThreadCallback0) {
            }

            @Override  // androidx.recyclerview.widget.ThreadUtil$MainThreadCallback
            public void O00000000(int v, int v1) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SyncQueueItem.Wwwwwwwwwww(3, v, v1));
            }

            @Override  // androidx.recyclerview.widget.ThreadUtil$MainThreadCallback
            public void O000000000(int v, int v1) {
            }

            private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SyncQueueItem messageThreadUtil$SyncQueueItem0) {
            }

            @Override  // androidx.recyclerview.widget.ThreadUtil$MainThreadCallback
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Tile tileList$Tile0) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SyncQueueItem.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(2, v, tileList$Tile0));
            }

            class androidx.recyclerview.widget.MessageThreadUtil.1.1 implements Runnable {
                final androidx.recyclerview.widget.MessageThreadUtil.1 aFH;

                androidx.recyclerview.widget.MessageThreadUtil.1.1(androidx.recyclerview.widget.MessageThreadUtil.1 messageThreadUtil$10) {
                }

                @Override
                public void run() {
                }
            }

        }

    }
}


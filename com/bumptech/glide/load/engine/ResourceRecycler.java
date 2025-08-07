package com.bumptech.glide.load.engine;

import android.os.Handler.Callback;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;

class ResourceRecycler {
    static class ResourceRecyclerCallback implements Handler.Callback {
        public static final int bvO;

        private ResourceRecyclerCallback() {
        }

        ResourceRecyclerCallback(com.bumptech.glide.load.engine.ResourceRecycler.1 resourceRecycler$10) {
        }

        @Override  // android.os.Handler$Callback
        public boolean handleMessage(Message message0) {
        }
    }

    private boolean bvN;
    private final Handler handler;

    ResourceRecycler() {
        this.handler = new Handler(Looper.getMainLooper(), new ResourceRecyclerCallback(null));
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwww(Resource resource0) {
    }

    class com.bumptech.glide.load.engine.ResourceRecycler.1 {
    }

}


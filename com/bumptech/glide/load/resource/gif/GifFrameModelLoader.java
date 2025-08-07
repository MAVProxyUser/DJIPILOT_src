package com.bumptech.glide.load.resource.gif;

import com.bumptech.glide.Priority;
import com.bumptech.glide.gifdecoder.GifDecoder;
import com.bumptech.glide.load.data.DataFetcher;
import com.bumptech.glide.load.model.ModelLoader;

class GifFrameModelLoader implements ModelLoader {
    static class GifFrameDataFetcher implements DataFetcher {
        private final GifDecoder byW;

        public GifFrameDataFetcher(GifDecoder gifDecoder0) {
        }

        public GifDecoder Wwwwwwwwwwwwwwwwwwwwwwwwwww(Priority priority0) {
        }

        @Override  // com.bumptech.glide.load.data.DataFetcher
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Priority priority0) throws Exception {
        }

        @Override  // com.bumptech.glide.load.data.DataFetcher
        public void cancel() {
        }

        @Override  // com.bumptech.glide.load.data.DataFetcher
        public void cleanup() {
        }

        @Override  // com.bumptech.glide.load.data.DataFetcher
        public String getId() {
            return String.valueOf(this.byW.AS());
        }
    }

    @Override  // com.bumptech.glide.load.model.ModelLoader
    public DataFetcher Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, int v, int v1) {
    }

    public DataFetcher Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GifDecoder gifDecoder0, int v, int v1) {
        return new GifFrameDataFetcher(gifDecoder0);
    }
}


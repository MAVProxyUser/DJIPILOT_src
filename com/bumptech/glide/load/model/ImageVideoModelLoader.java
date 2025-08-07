package com.bumptech.glide.load.model;

import com.bumptech.glide.Priority;
import com.bumptech.glide.load.data.DataFetcher;

public class ImageVideoModelLoader implements ModelLoader {
    static class ImageVideoFetcher implements DataFetcher {
        private final DataFetcher bxB;
        private final DataFetcher bxC;

        public ImageVideoFetcher(DataFetcher dataFetcher0, DataFetcher dataFetcher1) {
        }

        public ImageVideoWrapper Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Priority priority0) throws Exception {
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
        }
    }

    private static final String TAG;
    private final ModelLoader bxA;
    private final ModelLoader bxz;

    public ImageVideoModelLoader(ModelLoader modelLoader0, ModelLoader modelLoader1) {
    }

    @Override  // com.bumptech.glide.load.model.ModelLoader
    public DataFetcher Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, int v, int v1) {
        DataFetcher dataFetcher0 = this.bxz == null ? null : this.bxz.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(object0, v, v1);
        DataFetcher dataFetcher1 = this.bxA == null ? null : this.bxA.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(object0, v, v1);
        return dataFetcher0 == null && dataFetcher1 == null ? null : new ImageVideoFetcher(dataFetcher0, dataFetcher1);
    }
}


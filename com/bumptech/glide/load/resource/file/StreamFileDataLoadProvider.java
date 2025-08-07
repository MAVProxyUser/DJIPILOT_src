package com.bumptech.glide.load.resource.file;

import com.bumptech.glide.load.Encoder;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.ResourceEncoder;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.provider.DataLoadProvider;
import java.io.IOException;
import java.io.InputStream;

public class StreamFileDataLoadProvider implements DataLoadProvider {
    static class ErrorSourceDecoder implements ResourceDecoder {
        private ErrorSourceDecoder() {
        }

        ErrorSourceDecoder(com.bumptech.glide.load.resource.file.StreamFileDataLoadProvider.1 streamFileDataLoadProvider$10) {
        }

        @Override  // com.bumptech.glide.load.ResourceDecoder
        public Resource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, int v, int v1) throws IOException {
        }

        public Resource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InputStream inputStream0, int v, int v1) {
        }

        @Override  // com.bumptech.glide.load.ResourceDecoder
        public String getId() {
            return "";
        }
    }

    private final Encoder buV;
    private final ResourceDecoder bvz;
    private static final ErrorSourceDecoder byU;

    static {
    }

    @Override  // com.bumptech.glide.provider.DataLoadProvider
    public ResourceDecoder CA() {
        return this.bvz;
    }

    @Override  // com.bumptech.glide.provider.DataLoadProvider
    public ResourceDecoder CB() {
    }

    @Override  // com.bumptech.glide.provider.DataLoadProvider
    public Encoder CC() {
    }

    @Override  // com.bumptech.glide.provider.DataLoadProvider
    public ResourceEncoder CD() {
    }

    class com.bumptech.glide.load.resource.file.StreamFileDataLoadProvider.1 {
    }

}


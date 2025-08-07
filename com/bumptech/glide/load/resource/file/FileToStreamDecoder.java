package com.bumptech.glide.load.resource.file;

import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.engine.Resource;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

public class FileToStreamDecoder implements ResourceDecoder {
    static class FileOpener {
        public InputStream Wwwwwwwwwwwwwwww(File file0) throws FileNotFoundException {
        }
    }

    private ResourceDecoder byE;
    private static final FileOpener byS;
    private final FileOpener byT;

    static {
    }

    public FileToStreamDecoder(ResourceDecoder resourceDecoder0) {
    }

    FileToStreamDecoder(ResourceDecoder resourceDecoder0, FileOpener fileToStreamDecoder$FileOpener0) {
        this.byE = resourceDecoder0;
        this.byT = fileToStreamDecoder$FileOpener0;
    }

    @Override  // com.bumptech.glide.load.ResourceDecoder
    public Resource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, int v, int v1) throws IOException {
    }

    public Resource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, int v, int v1) throws IOException {
    }

    @Override  // com.bumptech.glide.load.ResourceDecoder
    public String getId() {
    }
}


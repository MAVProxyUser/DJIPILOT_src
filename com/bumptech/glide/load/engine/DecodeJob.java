package com.bumptech.glide.load.engine;

import android.util.Log;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.Encoder;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.data.DataFetcher;
import com.bumptech.glide.load.engine.cache.DiskCache.Writer;
import com.bumptech.glide.load.engine.cache.DiskCache;
import com.bumptech.glide.load.resource.transcode.ResourceTranscoder;
import com.bumptech.glide.provider.DataLoadProvider;
import com.bumptech.glide.util.LogTime;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

class DecodeJob {
    interface DiskCacheProvider {
        DiskCache BC();
    }

    static class FileOpener {
        public OutputStream Wwwwwwwwwwwwwwwwww(File file0) throws FileNotFoundException {
            return new BufferedOutputStream(new FileOutputStream(file0));
        }
    }

    class SourceWriter implements Writer {
        private final Encoder buV;
        final DecodeJob buW;
        private final Object data;

        public SourceWriter(DecodeJob decodeJob0, Encoder encoder0, Object object0) {
        }

        @Override  // com.bumptech.glide.load.engine.cache.DiskCache$Writer
        public boolean Wwwwwwwwwwwwwwwww(File file0) {
        }
    }

    private static final String TAG;
    private final DiskCacheStrategy bqV;
    private final Transformation bqW;
    private volatile boolean bqc;
    private static final FileOpener buO;
    private final EngineKey buP;
    private final DataFetcher buQ;
    private final DataLoadProvider buR;
    private final ResourceTranscoder buS;
    private final DiskCacheProvider buT;
    private final FileOpener buU;
    private final int height;
    private final Priority priority;
    private final int width;

    static {
        DecodeJob.buO = new FileOpener();
    }

    public DecodeJob(EngineKey engineKey0, int v, int v1, DataFetcher dataFetcher0, DataLoadProvider dataLoadProvider0, Transformation transformation0, ResourceTranscoder resourceTranscoder0, DiskCacheProvider decodeJob$DiskCacheProvider0, DiskCacheStrategy diskCacheStrategy0, Priority priority0) {
    }

    DecodeJob(EngineKey engineKey0, int v, int v1, DataFetcher dataFetcher0, DataLoadProvider dataLoadProvider0, Transformation transformation0, ResourceTranscoder resourceTranscoder0, DiskCacheProvider decodeJob$DiskCacheProvider0, DiskCacheStrategy diskCacheStrategy0, Priority priority0, FileOpener decodeJob$FileOpener0) {
        this.buP = engineKey0;
        this.width = v;
        this.height = v1;
        this.buQ = dataFetcher0;
        this.buR = dataLoadProvider0;
        this.bqW = transformation0;
        this.buS = resourceTranscoder0;
        this.buT = decodeJob$DiskCacheProvider0;
        this.bqV = diskCacheStrategy0;
        this.priority = priority0;
        this.buU = decodeJob$FileOpener0;
    }

    public Resource BA() throws Exception {
    }

    private Resource BB() throws Exception {
    }

    public Resource By() throws Exception {
    }

    public Resource Bz() throws Exception {
    }

    private Resource Illlllllllllllll(Object object0) throws IOException {
        long v = LogTime.DR();
        SourceWriter decodeJob$SourceWriter0 = new SourceWriter(this, this.buR.CC(), object0);
        this.buT.BC().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.buP.BG(), decodeJob$SourceWriter0);
        if(Log.isLoggable("DecodeJob", 2)) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("Wrote source to cache", v);
        }
        long v1 = LogTime.DR();
        Resource resource0 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.buP.BG());
        if((Log.isLoggable("DecodeJob", 2)) && resource0 != null) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("Decoded source from cache", v1);
        }
        return resource0;
    }

    private Resource Illllllllllllllll(Object object0) throws IOException {
    }

    private Resource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Key key0) throws IOException {
    }

    private Resource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Resource resource0) {
    }

    private Resource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Resource resource0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, long v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Resource resource0) {
    }

    static FileOpener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DecodeJob decodeJob0) {
        return decodeJob0.buU;
    }

    private Resource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Resource resource0) {
    }

    public void cancel() {
    }
}


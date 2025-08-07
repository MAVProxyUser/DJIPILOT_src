package com.bumptech.glide.load.engine.cache;

import com.bumptech.glide.load.Key;
import java.io.File;

public interface DiskCache {
    public interface Factory {
        public static final int DEFAULT_DISK_CACHE_SIZE;
        public static final String bwv;

        DiskCache AB();
    }

    public interface Writer {
        boolean Wwwwwwwwwwwwwwwww(File arg1);
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwww(Key arg1);

    File Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Key arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Key arg1, Writer arg2);

    void clear();
}


package io.rx_cache2.internal;

import io.rx_cache2.internal.encrypt.FileEncryptor;
import io.victoralbertos.jolyglot.JolyglotGenerics;
import java.io.File;
import java.util.Collection;
import java.util.List;
import java.util.Map;

public final class Disk implements Persistence {
    private final File nrc;
    private final FileEncryptor nrd;
    private final JolyglotGenerics nre;

    public Disk(File file0, FileEncryptor fileEncryptor0, JolyglotGenerics jolyglotGenerics0) {
    }

    @Override  // io.rx_cache2.internal.Persistence
    public void CE(String s) {
    }

    private String CF(String s) {
        return s.replaceAll("/", "_");
    }

    public Object[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Class class0) {
    }

    @Override  // io.rx_cache2.internal.Persistence
    public Record Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, boolean z, String s1) {
    }

    @Override  // io.rx_cache2.internal.Persistence
    public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Class class0, boolean z, String s1) {
    }

    public Collection Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Class class0, Class class1) {
    }

    public Map Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Class class0, Class class1, Class class2) {
    }

    @Override  // io.rx_cache2.internal.Persistence
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Record record0, boolean z, String s1) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, record0, z, s1);
    }

    @Override  // io.rx_cache2.internal.Persistence
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Object object0, boolean z, String s1) {
    }

    @Override  // io.rx_cache2.internal.Persistence
    public List elD() {
    }

    @Override  // io.rx_cache2.internal.Persistence
    public int elE() {
        File[] arr_file = this.nrc.listFiles();
        if(arr_file == null) {
            return 0;
        }
        long v1 = 0L;
        for(int v = 0; v < arr_file.length; ++v) {
            v1 += arr_file[v].length();
        }
        return (int)Math.ceil(((double)v1) / 1024.0 / 1024.0);
    }

    @Override  // io.rx_cache2.internal.Persistence
    public void evictAll() {
    }
}


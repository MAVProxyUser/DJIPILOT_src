package com.bumptech.glide.disklrucache;

import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public final class DiskLruCache implements Closeable {
    public final class Editor {
        final DiskLruCache brR;
        private final Entry brS;
        private boolean brT;
        private final boolean[] written;

        private Editor(DiskLruCache diskLruCache0, Entry diskLruCache$Entry0) {
        }

        Editor(DiskLruCache diskLruCache0, Entry diskLruCache$Entry0, com.bumptech.glide.disklrucache.DiskLruCache.1 diskLruCache$10) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, String s) throws IOException {
            OutputStreamWriter outputStreamWriter1;
            OutputStreamWriter outputStreamWriter0 = null;
            try {
                outputStreamWriter1 = new OutputStreamWriter(new FileOutputStream(this.getFile(v)), Util.UTF_8);
            }
            catch(Throwable throwable0) {
                Util.closeQuietly(outputStreamWriter0);
                throw throwable0;
            }
            try {
                outputStreamWriter1.write(s);
            }
            catch(Throwable throwable0) {
                outputStreamWriter0 = outputStreamWriter1;
                Util.closeQuietly(outputStreamWriter0);
                throw throwable0;
            }
            Util.closeQuietly(outputStreamWriter1);
        }

        static boolean[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Editor diskLruCache$Editor0) {
        }

        static Entry Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Editor diskLruCache$Editor0) {
        }

        public void abort() throws IOException {
        }

        public void abortUnlessCommitted() {
        }

        public void commit() throws IOException {
        }

        private InputStream dL(int v) throws IOException {
        }

        public File getFile(int v) throws IOException {
        }

        public String getString(int v) throws IOException {
            InputStream inputStream0 = this.dL(v);
            return inputStream0 == null ? null : DiskLruCache.Wwwwwwwwwwwwwwwwwwwwwwwwww(inputStream0);
        }
    }

    final class Entry {
        final DiskLruCache brR;
        private Editor brU;
        File[] cleanFiles;
        File[] dirtyFiles;
        private final String key;
        private final long[] lengths;
        private boolean readable;
        private long sequenceNumber;

        private Entry(DiskLruCache diskLruCache0, String s) {
        }

        Entry(DiskLruCache diskLruCache0, String s, com.bumptech.glide.disklrucache.DiskLruCache.1 diskLruCache$10) {
        }

        public String AN() throws IOException {
        }

        static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Entry diskLruCache$Entry0) {
        }

        static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Entry diskLruCache$Entry0) {
        }

        static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Entry diskLruCache$Entry0) {
            return diskLruCache$Entry0.key;
        }

        static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Entry diskLruCache$Entry0, String[] arr_s) throws IOException {
        }

        static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Entry diskLruCache$Entry0, boolean z) {
        }

        public File dM(int v) {
            return this.cleanFiles[v];
        }

        public File dN(int v) {
        }

        private IOException invalidLengths(String[] arr_s) throws IOException {
        }

        private void setLengths(String[] arr_s) throws IOException {
            if(arr_s.length == DiskLruCache.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.brR)) {
                int v = 0;
                try {
                    while(true) {
                    label_3:
                        if(v >= arr_s.length) {
                            return;
                        }
                        this.lengths[v] = Long.parseLong(arr_s[v]);
                        break;
                    }
                }
                catch(NumberFormatException unused_ex) {
                    throw this.invalidLengths(arr_s);
                }
                ++v;
                goto label_3;
            }
            throw this.invalidLengths(arr_s);
        }
    }

    public final class Value {
        final DiskLruCache brR;
        private final File[] files;
        private final String key;
        private final long[] lengths;
        private final long sequenceNumber;

        private Value(String s, long v, File[] arr_file, long[] arr_v) {
            this.key = s;
            this.sequenceNumber = v;
            this.files = arr_file;
            this.lengths = arr_v;
        }

        Value(DiskLruCache diskLruCache0, String s, long v, File[] arr_file, long[] arr_v, com.bumptech.glide.disklrucache.DiskLruCache.1 diskLruCache$10) {
        }

        public Editor AO() throws IOException {
        }

        public File getFile(int v) {
        }

        public long getLength(int v) {
            return this.lengths[v];
        }

        public String getString(int v) throws IOException {
        }
    }

    static final long ANY_SEQUENCE_NUMBER;
    private static final String CLEAN;
    private static final String DIRTY;
    static final String JOURNAL_FILE;
    static final String JOURNAL_FILE_BACKUP;
    static final String JOURNAL_FILE_TEMP;
    static final String MAGIC;
    private static final String READ;
    private static final String REMOVE;
    static final String VERSION_1;
    private final int appVersion;
    private Writer brO;
    final ThreadPoolExecutor brP;
    private final Callable brQ;
    private final File directory;
    private final File journalFile;
    private final File journalFileBackup;
    private final File journalFileTmp;
    private final LinkedHashMap lruEntries;
    private long maxSize;
    private long nextSequenceNumber;
    private int redundantOpCount;
    private long size;
    private final int valueCount;

    private DiskLruCache(File file0, int v, int v1, long v2) {
        this.size = 0L;
        this.lruEntries = new LinkedHashMap(0, 0.75f, true);
        this.nextSequenceNumber = 0L;
        this.brP = new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue());
        this.brQ = new Callable() {
            final DiskLruCache brR;

            @Override
            public Object call() throws Exception {
            }

            public Void call() throws Exception {
            }
        };
        this.directory = file0;
        this.appVersion = v;
        this.journalFile = new File(file0, "journal");
        this.journalFileTmp = new File(file0, "journal.tmp");
        this.journalFileBackup = new File(file0, "journal.bkp");
        this.valueCount = v1;
        this.maxSize = v2;
    }

    public Editor Ccccccccc(String s) throws IOException {
    }

    public Value Cccccccccc(String s) throws IOException {
    }

    private static void Wwwwwwwwwwwwwwwwwwww(File file0) throws IOException {
        if((file0.exists()) && !file0.delete()) {
            throw new IOException();
        }
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwww(InputStream inputStream0) throws IOException {
    }

    private static String Wwwwwwwwwwwwwwwwwwwwwwwwwww(InputStream inputStream0) throws IOException {
    }

    static File Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(DiskLruCache diskLruCache0) {
        return diskLruCache0.directory;
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DiskLruCache diskLruCache0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DiskLruCache diskLruCache0) throws IOException {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DiskLruCache diskLruCache0) {
    }

    private Editor Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, long v) throws IOException {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DiskLruCache diskLruCache0) throws IOException {
        diskLruCache0.trimToSize();
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DiskLruCache diskLruCache0, int v) {
    }

    static Editor Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DiskLruCache diskLruCache0, String s, long v) throws IOException {
    }

    public static DiskLruCache Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, int v, int v1, long v2) throws IOException {
    }

    static Writer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DiskLruCache diskLruCache0) {
        return diskLruCache0.brO;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Editor diskLruCache$Editor0, boolean z) throws IOException {
        int v1;
        Entry diskLruCache$Entry0;
        synchronized(this) {
            diskLruCache$Entry0 = Editor.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(diskLruCache$Editor0);
            if(diskLruCache$Entry0.brU != diskLruCache$Editor0) {
                throw new IllegalStateException();
            }
            if(!((int)z) || (Entry.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(diskLruCache$Entry0))) {
                goto label_16;
            }
            v1 = 0;
            while(true) {
            label_6:
                if(v1 >= this.valueCount) {
                    goto label_16;
                }
                if(!Editor.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(diskLruCache$Editor0)[v1]) {
                    goto label_14;
                }
                if(diskLruCache$Entry0.dN(v1).exists()) {
                    ++v1;
                    goto label_6;
                }
                diskLruCache$Editor0.abort();
                break;
            }
        }
        return;
        try {
            ++v1;
            goto label_6;
        label_14:
            diskLruCache$Editor0.abort();
            throw new IllegalStateException("Newly created entry didn\'t create value for index " + v1);
        label_16:
            for(int v = 0; v < this.valueCount; ++v) {
                File file0 = diskLruCache$Entry0.dN(v);
                if(!((int)z)) {
                    DiskLruCache.Wwwwwwwwwwwwwwwwwwww(file0);
                }
                else if(file0.exists()) {
                    File file1 = diskLruCache$Entry0.dM(v);
                    file0.renameTo(file1);
                    long v2 = diskLruCache$Entry0.lengths[v];
                    long v3 = file1.length();
                    diskLruCache$Entry0.lengths[v] = v3;
                    this.size = this.size - v2 + v3;
                }
            }
            ++this.redundantOpCount;
            diskLruCache$Entry0.brU = null;
            if((Entry.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(diskLruCache$Entry0) | ((int)z)) == 0) {
                this.lruEntries.remove(Entry.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(diskLruCache$Entry0));
                this.brO.append("REMOVE");
                this.brO.append(' ');
                this.brO.append(Entry.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(diskLruCache$Entry0));
                this.brO.append('\n');
            }
            else {
                Entry.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(diskLruCache$Entry0, true);
                this.brO.append("CLEAN");
                this.brO.append(' ');
                this.brO.append(Entry.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(diskLruCache$Entry0));
                this.brO.append(diskLruCache$Entry0.AN());
                this.brO.append('\n');
                if(((int)z) != 0) {
                    long v4 = this.nextSequenceNumber;
                    this.nextSequenceNumber = 1L + v4;
                    diskLruCache$Entry0.sequenceNumber = v4;
                }
            }
            this.brO.flush();
            if(this.size > this.maxSize || (this.journalRebuildRequired())) {
                this.brP.submit(this.brQ);
            }
        }
        catch(Throwable throwable0) {
            throw throwable0;
        }
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DiskLruCache diskLruCache0, Editor diskLruCache$Editor0, boolean z) throws IOException {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, File file1, boolean z) throws IOException {
    }

    private void checkNotClosed() {
    }

    @Override
    public void close() throws IOException {
    }

    public void delete() throws IOException {
    }

    public void flush() throws IOException {
    }

    public File getDirectory() {
    }

    public long getMaxSize() {
    }

    public boolean isClosed() {
    }

    private boolean journalRebuildRequired() {
    }

    private void processJournal() throws IOException {
        DiskLruCache.Wwwwwwwwwwwwwwwwwwww(this.journalFileTmp);
        Iterator iterator0 = this.lruEntries.values().iterator();
    label_2:
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            Entry diskLruCache$Entry0 = (Entry)object0;
            int v = 0;
            if(diskLruCache$Entry0.brU == null) {
                while(true) {
                    if(v >= this.valueCount) {
                        continue label_2;
                    }
                    this.size += diskLruCache$Entry0.lengths[v];
                    ++v;
                }
            }
            diskLruCache$Entry0.brU = null;
            while(v < this.valueCount) {
                DiskLruCache.Wwwwwwwwwwwwwwwwwwww(diskLruCache$Entry0.dM(v));
                DiskLruCache.Wwwwwwwwwwwwwwwwwwww(diskLruCache$Entry0.dN(v));
                ++v;
            }
            iterator0.remove();
        }
    }

    private void readJournal() throws IOException {
    }

    private void readJournalLine(String s) throws IOException {
        String s1;
        int v = s.indexOf(0x20);
        if(v != -1) {
            int v1 = s.indexOf(0x20, v + 1);
            if(v1 == -1) {
                s1 = s.substring(v + 1);
                if(v != 6 || !s.startsWith("REMOVE")) {
                    goto label_9;
                }
                this.lruEntries.remove(s1);
                return;
            }
            s1 = s.substring(v + 1, v1);
        label_9:
            Entry diskLruCache$Entry0 = (Entry)this.lruEntries.get(s1);
            if(diskLruCache$Entry0 == null) {
                diskLruCache$Entry0 = new Entry(this, s1, null);
                this.lruEntries.put(s1, diskLruCache$Entry0);
            }
            if(v1 != -1 && v == 5 && (s.startsWith("CLEAN"))) {
                Entry.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(diskLruCache$Entry0, true);
                diskLruCache$Entry0.brU = null;
                Entry.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(diskLruCache$Entry0, s.substring(v1 + 1).split(" "));
                return;
            }
            if(v1 == -1 && v == 5 && (s.startsWith("DIRTY"))) {
                diskLruCache$Entry0.brU = new Editor(this, diskLruCache$Entry0, null);
                return;
            }
            if(v1 == -1 && v == 4 && (s.startsWith("READ"))) {
                return;
            }
            throw new IOException("unexpected journal line: " + s);
        }
        throw new IOException("unexpected journal line: " + s);
    }

    private void rebuildJournal() throws IOException {
    }

    public boolean remove(String s) throws IOException {
    }

    public void setMaxSize(long v) {
    }

    public long size() {
        __monitor_enter(this);
        __monitor_exit(this);
        return this.size;
    }

    private void trimToSize() throws IOException {
    }
}


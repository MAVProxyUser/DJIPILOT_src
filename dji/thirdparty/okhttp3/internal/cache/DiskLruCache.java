package dji.thirdparty.okhttp3.internal.cache;

import dji.thirdparty.okhttp3.internal.Util;
import dji.thirdparty.okhttp3.internal.io.FileSystem;
import dji.thirdparty.okhttp3.internal.platform.Platform;
import java.io.Closeable;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.Flushable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.Executor;
import java.util.regex.Pattern;
import okio.BufferedSink;
import okio.Sink;
import okio.Source;

public final class DiskLruCache implements Closeable, Flushable {
    public final class Editor {
        private boolean done;
        final Entry entry;
        final boolean[] written;

        Editor(Entry diskLruCache$Entry0) {
            this.entry = diskLruCache$Entry0;
            this.written = diskLruCache$Entry0.readable ? null : new boolean[diskLruCache0.valueCount];
        }

        public void abort() throws IOException {
        }

        public void abortUnlessCommitted() {
            DiskLruCache diskLruCache0 = DiskLruCache.this;
            synchronized(diskLruCache0) {
                if(!this.done && this.entry.currentEditor == this) {
                    try {
                        DiskLruCache.this.completeEdit(this, false);
                    }
                    catch(IOException unused_ex) {
                    }
                }
                return;
            }
        }

        public void commit() throws IOException {
        }

        void detach() {
        }

        public Sink newSink(int v) {

            class dji.thirdparty.okhttp3.internal.cache.DiskLruCache.Editor.1 extends FaultHidingSink {
                dji.thirdparty.okhttp3.internal.cache.DiskLruCache.Editor.1(Editor diskLruCache$Editor0, Sink sink0) {
                }

                @Override  // dji.thirdparty.okhttp3.internal.cache.FaultHidingSink
                protected void onException(IOException iOException0) {
                }
            }

        }

        public Source newSource(int v) {
        }
    }

    final class Entry {
        final File[] cleanFiles;
        Editor currentEditor;
        final File[] dirtyFiles;
        final String key;
        final long[] lengths;
        boolean readable;
        long sequenceNumber;

        Entry(DiskLruCache diskLruCache0, String s) {
        }

        private IOException invalidLengths(String[] arr_s) throws IOException {
        }

        void setLengths(String[] arr_s) throws IOException {
        }

        Snapshot snapshot() {
            if(Thread.holdsLock(DiskLruCache.this)) {
                Source[] arr_source = new Source[DiskLruCache.this.valueCount];
                long[] arr_v = (long[])this.lengths.clone();
                try {
                    for(int v1 = 0; v1 < DiskLruCache.this.valueCount; ++v1) {
                        arr_source[v1] = DiskLruCache.this.fileSystem.source(this.cleanFiles[v1]);
                    }
                    return new Snapshot(DiskLruCache.this, this.key, this.sequenceNumber, arr_source, arr_v);
                }
                catch(FileNotFoundException unused_ex) {
                    for(int v = 0; v < DiskLruCache.this.valueCount; ++v) {
                        if(arr_source[v] == null) {
                            break;
                        }
                        Util.closeQuietly(arr_source[v]);
                    }
                    try {
                        DiskLruCache.this.removeEntry(this);
                    }
                    catch(IOException unused_ex) {
                    }
                    return null;
                }
            }
            throw new AssertionError();
        }

        void writeLengths(BufferedSink bufferedSink0) throws IOException {
        }
    }

    public final class Snapshot implements Closeable {
        private final String key;
        private final long[] lengths;
        private final long sequenceNumber;
        private final Source[] sources;

        Snapshot(DiskLruCache diskLruCache0, String s, long v, Source[] arr_source, long[] arr_v) {
        }

        static String access$000(Snapshot diskLruCache$Snapshot0) {
        }

        @Override
        public void close() {
            Source[] arr_source = this.sources;
            for(int v = 0; v < arr_source.length; ++v) {
                Util.closeQuietly(arr_source[v]);
            }
        }

        public Editor edit() throws IOException {
        }

        public long getLength(int v) {
        }

        public Source getSource(int v) {
        }

        public String key() {
        }
    }

    static final boolean $assertionsDisabled;
    static final long ANY_SEQUENCE_NUMBER;
    private static final String CLEAN;
    private static final String DIRTY;
    static final String JOURNAL_FILE;
    static final String JOURNAL_FILE_BACKUP;
    static final String JOURNAL_FILE_TEMP;
    static final Pattern LEGAL_KEY_PATTERN;
    static final String MAGIC;
    private static final String READ;
    private static final String REMOVE;
    static final String VERSION_1;
    private final int appVersion;
    private final Runnable cleanupRunnable;
    boolean closed;
    final File directory;
    private final Executor executor;
    final FileSystem fileSystem;
    boolean hasJournalErrors;
    boolean initialized;
    private final File journalFile;
    private final File journalFileBackup;
    private final File journalFileTmp;
    BufferedSink journalWriter;
    final LinkedHashMap lruEntries;
    private long maxSize;
    boolean mostRecentRebuildFailed;
    boolean mostRecentTrimFailed;
    private long nextSequenceNumber;
    int redundantOpCount;
    private long size;
    final int valueCount;

    static {
    }

    DiskLruCache(FileSystem fileSystem0, File file0, int v, int v1, long v2, Executor executor0) {
    }

    private void checkNotClosed() {
    }

    @Override
    public void close() throws IOException {
    }

    void completeEdit(Editor diskLruCache$Editor0, boolean z) throws IOException {
    }

    public static DiskLruCache create(FileSystem fileSystem0, File file0, int v, int v1, long v2) {
    }

    public void delete() throws IOException {
    }

    public Editor edit(String s) throws IOException {
    }

    Editor edit(String s, long v) throws IOException {
    }

    public void evictAll() throws IOException {
        synchronized(this) {
            this.initialize();
            Entry[] arr_diskLruCache$Entry = (Entry[])this.lruEntries.values().toArray(new Entry[this.lruEntries.size()]);
            for(int v = 0; v < arr_diskLruCache$Entry.length; ++v) {
                this.removeEntry(arr_diskLruCache$Entry[v]);
            }
            this.mostRecentTrimFailed = false;
        }
    }

    @Override
    public void flush() throws IOException {
        synchronized(this) {
            if(!this.initialized) {
                return;
            }
            goto label_4;
        }
        return;
        try {
        label_4:
            this.checkNotClosed();
            this.trimToSize();
            this.journalWriter.flush();
        }
        catch(Throwable throwable0) {
            throw throwable0;
        }
    }

    public Snapshot get(String s) throws IOException {
    }

    public File getDirectory() {
    }

    public long getMaxSize() {
    }

    public void initialize() throws IOException {
        __monitor_enter(this);
        if(this.initialized) {
            __monitor_exit(this);
            return;
        }
        try {
            if(this.fileSystem.exists(this.journalFileBackup)) {
                if(this.fileSystem.exists(this.journalFile)) {
                    this.fileSystem.delete(this.journalFileBackup);
                }
                else {
                    this.fileSystem.rename(this.journalFileBackup, this.journalFile);
                }
            }
            boolean z = this.fileSystem.exists(this.journalFile);
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        if(z) {
            try {
                this.readJournal();
                this.processJournal();
                this.initialized = true;
                goto label_24;
            }
            catch(IOException iOException0) {
            }
            catch(Throwable throwable0) {
                __monitor_exit(this);
                throw throwable0;
            }
            try {
                Platform.get().log(5, "DiskLruCache " + this.directory + " is corrupt: " + iOException0.getMessage() + ", removing", iOException0);
            }
            catch(Throwable throwable0) {
                __monitor_exit(this);
                throw throwable0;
            }
            try {
                this.delete();
                this.closed = false;
                goto label_26;
            }
            catch(Throwable throwable1) {
            }
            try {
                this.closed = false;
                throw throwable1;
            }
            catch(Throwable throwable0) {
                __monitor_exit(this);
                throw throwable0;
            }
        label_24:
            __monitor_exit(this);
            return;
        }
        try {
        label_26:
            this.rebuildJournal();
            this.initialized = true;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    public boolean isClosed() {
    }

    boolean journalRebuildRequired() {
    }

    private BufferedSink newJournalWriter() throws FileNotFoundException {

        class dji.thirdparty.okhttp3.internal.cache.DiskLruCache.2 extends FaultHidingSink {
            static final boolean $assertionsDisabled;

            static {
            }

            dji.thirdparty.okhttp3.internal.cache.DiskLruCache.2(Sink sink0) {
                DiskLruCache.this = diskLruCache0;
                super(sink0);
            }

            @Override  // dji.thirdparty.okhttp3.internal.cache.FaultHidingSink
            protected void onException(IOException iOException0) {
            }
        }

    }

    private void processJournal() throws IOException {
    }

    private void readJournal() throws IOException {
    }

    private void readJournalLine(String s) throws IOException {
    }

    void rebuildJournal() throws IOException {
    }

    public boolean remove(String s) throws IOException {
    }

    boolean removeEntry(Entry diskLruCache$Entry0) throws IOException {
    }

    public void setMaxSize(long v) {
    }

    public long size() throws IOException {
    }

    public Iterator snapshots() throws IOException {

        class dji.thirdparty.okhttp3.internal.cache.DiskLruCache.3 implements Iterator {
            final Iterator delegate;
            Snapshot nextSnapshot;
            Snapshot removeSnapshot;

            dji.thirdparty.okhttp3.internal.cache.DiskLruCache.3() {
                DiskLruCache.this = diskLruCache0;
                super();
                this.delegate = new ArrayList(DiskLruCache.this.lruEntries.values()).iterator();
            }

            @Override
            public boolean hasNext() {
            }

            public Snapshot next() {
            }

            @Override
            public Object next() {
            }

            @Override
            public void remove() {
            }
        }

    }

    void trimToSize() throws IOException {
    }

    private void validateKey(String s) {
    }

    class dji.thirdparty.okhttp3.internal.cache.DiskLruCache.1 implements Runnable {
        dji.thirdparty.okhttp3.internal.cache.DiskLruCache.1(DiskLruCache diskLruCache0) {
        }

        @Override
        public void run() {
        }
    }

}


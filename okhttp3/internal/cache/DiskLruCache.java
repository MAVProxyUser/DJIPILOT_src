package okhttp3.internal.cache;

import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.Flushable;
import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.Executor;
import java.util.regex.Pattern;
import okhttp3.internal.Util;
import okhttp3.internal.io.FileSystem;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.Okio;
import okio.Sink;
import okio.Source;

public final class DiskLruCache implements Closeable, Flushable {
    public final class Editor {
        private boolean done;
        final Entry entry;
        final boolean[] written;

        Editor(DiskLruCache diskLruCache0, Entry diskLruCache$Entry0) {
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
            DiskLruCache diskLruCache0 = DiskLruCache.this;
            __monitor_enter(diskLruCache0);
            try {
                if(!this.done) {
                    if(this.entry.currentEditor == this) {
                        DiskLruCache.this.completeEdit(this, true);
                    }
                    this.done = true;
                    __monitor_exit(diskLruCache0);
                    return;
                }
                throw new IllegalStateException();
            label_10:
                __monitor_exit(diskLruCache0);
            }
            catch(Throwable throwable0) {
                goto label_10;
            }
            throw throwable0;
        }

        void detach() {
        }

        public Sink newSink(int v) {

            class okhttp3.internal.cache.DiskLruCache.Editor.1 extends FaultHidingSink {
                okhttp3.internal.cache.DiskLruCache.Editor.1(Editor diskLruCache$Editor0, Sink sink0) {
                }

                @Override  // okhttp3.internal.cache.FaultHidingSink
                protected void onException(IOException iOException0) {
                    DiskLruCache diskLruCache0 = DiskLruCache.this;
                    synchronized(diskLruCache0) {
                        Editor.this.detach();
                        return;
                    }
                }
            }

        }

        public Source newSource(int v) {
            Source source0;
            DiskLruCache diskLruCache0 = DiskLruCache.this;
            __monitor_enter(diskLruCache0);
            try {
                if(!this.done) {
                    if(!this.entry.readable) {
                    }
                    else if(this.entry.currentEditor == this) {
                        try {
                            source0 = DiskLruCache.this.fileSystem.source(this.entry.cleanFiles[v]);
                        }
                        catch(FileNotFoundException unused_ex) {
                            __monitor_exit(diskLruCache0);
                            return null;
                        }
                        __monitor_exit(diskLruCache0);
                        return source0;
                    }
                    __monitor_exit(diskLruCache0);
                    return null;
                }
                throw new IllegalStateException();
            label_15:
                __monitor_exit(diskLruCache0);
            }
            catch(Throwable throwable0) {
                goto label_15;
            }
            throw throwable0;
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
            throw new IOException("unexpected journal line: " + Arrays.toString(arr_s));
        }

        void setLengths(String[] arr_s) throws IOException {
            if(arr_s.length == DiskLruCache.this.valueCount) {
                int v = 0;
                try {
                    while(true) {
                    label_2:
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
                goto label_2;
            }
            throw this.invalidLengths(arr_s);
        }

        Snapshot snapshot() {
        }

        void writeLengths(BufferedSink bufferedSink0) throws IOException {
        }
    }

    public final class Snapshot implements Closeable {
        private final String key;
        private final long[] lengths;
        private final long sequenceNumber;
        private final Source[] sources;

        Snapshot(String s, long v, Source[] arr_source, long[] arr_v) {
            this.key = s;
            this.sequenceNumber = v;
            this.sources = arr_source;
            this.lengths = arr_v;
        }

        static String access$000(Snapshot diskLruCache$Snapshot0) {
        }

        @Override
        public void close() {
        }

        public Editor edit() throws IOException {
        }

        public long getLength(int v) {
        }

        public Source getSource(int v) {
        }

        public String key() {
            return this.key;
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
    }

    @Override
    public void flush() throws IOException {
    }

    public Snapshot get(String s) throws IOException {
    }

    public File getDirectory() {
    }

    public long getMaxSize() {
        __monitor_enter(this);
        __monitor_exit(this);
        return this.maxSize;
    }

    public void initialize() throws IOException {
    }

    public boolean isClosed() {
    }

    boolean journalRebuildRequired() {
    }

    private BufferedSink newJournalWriter() throws FileNotFoundException {

        class okhttp3.internal.cache.DiskLruCache.2 extends FaultHidingSink {
            static final boolean $assertionsDisabled;

            static {
            }

            okhttp3.internal.cache.DiskLruCache.2(DiskLruCache diskLruCache0, Sink sink0) {
            }

            @Override  // okhttp3.internal.cache.FaultHidingSink
            protected void onException(IOException iOException0) {
            }
        }

    }

    private void processJournal() throws IOException {
    }

    private void readJournal() throws IOException {
        BufferedSource bufferedSource0 = Okio.buffer(this.fileSystem.source(this.journalFile));
        try {
            String s = bufferedSource0.readUtf8LineStrict();
            String s1 = bufferedSource0.readUtf8LineStrict();
            String s2 = bufferedSource0.readUtf8LineStrict();
            String s3 = bufferedSource0.readUtf8LineStrict();
            String s4 = bufferedSource0.readUtf8LineStrict();
            if(!"libcore.io.DiskLruCache".equals(s) || !"1".equals(s1) || !Integer.toString(this.appVersion).equals(s2) || !Integer.toString(this.valueCount).equals(s3)) {
                throw new IOException("unexpected journal header: [" + s + ", " + s1 + ", " + s3 + ", " + s4 + "]");
            }
            boolean z = "".equals(s4);
            if(!z) {
                throw new IOException("unexpected journal header: [" + s + ", " + s1 + ", " + s3 + ", " + s4 + "]");
            }
            int v = 0;
            try {
                while(true) {
                    this.readJournalLine(bufferedSource0.readUtf8LineStrict());
                    ++v;
                }
            }
            catch(EOFException unused_ex) {
            }
            this.redundantOpCount = v - this.lruEntries.size();
            if(bufferedSource0.exhausted()) {
                this.journalWriter = this.newJournalWriter();
            }
            else {
                this.rebuildJournal();
            }
        }
        catch(Throwable throwable0) {
            Util.closeQuietly(bufferedSource0);
            throw throwable0;
        }
        Util.closeQuietly(bufferedSource0);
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

        class okhttp3.internal.cache.DiskLruCache.3 implements Iterator {
            final Iterator delegate;
            Snapshot nextSnapshot;
            Snapshot removeSnapshot;

            okhttp3.internal.cache.DiskLruCache.3(DiskLruCache diskLruCache0) {
            }

            @Override
            public boolean hasNext() {
            }

            @Override
            public Object next() {
            }

            public Snapshot next() {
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

    class okhttp3.internal.cache.DiskLruCache.1 implements Runnable {
        okhttp3.internal.cache.DiskLruCache.1() {
            DiskLruCache.this = diskLruCache0;
            super();
        }

        @Override
        public void run() {
        }
    }

}


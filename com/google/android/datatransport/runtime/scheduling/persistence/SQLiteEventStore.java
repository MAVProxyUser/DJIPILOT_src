package com.google.android.datatransport.runtime.scheduling.persistence;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.google.android.datatransport.Encoding;
import com.google.android.datatransport.runtime.EventInternal;
import com.google.android.datatransport.runtime.TransportContext;
import com.google.android.datatransport.runtime.synchronization.SynchronizationException;
import com.google.android.datatransport.runtime.synchronization.SynchronizationGuard.CriticalSection;
import com.google.android.datatransport.runtime.synchronization.SynchronizationGuard;
import com.google.android.datatransport.runtime.time.Clock;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map.Entry;
import java.util.Map;
import javax.inject.Inject;

public class SQLiteEventStore implements EventStore, SynchronizationGuard {
    interface Function {
        Object apply(Object arg1);
    }

    static class Metadata {
        final String key;
        final String value;

        private Metadata(String s, String s1) {
        }

        Metadata(String s, String s1, com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore.1 sQLiteEventStore$10) {
        }
    }

    interface Producer {
        Object produce();
    }

    private static final int LOCK_RETRY_BACK_OFF_MILLIS;
    private static final String LOG_TAG;
    static final int MAX_RETRIES;
    private static final Encoding PROTOBUF_ENCODING;
    private final EventStoreConfig config;
    private final Clock monotonicClock;
    private final SchemaManager schemaManager;
    private final Clock wallClock;

    static {
    }

    @Inject
    SQLiteEventStore(Clock clock0, Clock clock1, EventStoreConfig eventStoreConfig0, SchemaManager schemaManager0) {
        this.schemaManager = schemaManager0;
        this.wallClock = clock0;
        this.monotonicClock = clock1;
        this.config = eventStoreConfig0;
    }

    @Override  // com.google.android.datatransport.runtime.scheduling.persistence.EventStore
    public int cleanUp() {
    }

    public void clearDb() {
        this.inTransaction(SQLiteEventStore..Lambda.14.lambdaFactory$());
    }

    @Override
    public void close() {
    }

    private void ensureBeginTransaction(SQLiteDatabase sQLiteDatabase0) {
        this.retryIfDbLocked(SQLiteEventStore..Lambda.18.lambdaFactory$(sQLiteDatabase0), SQLiteEventStore..Lambda.19.lambdaFactory$());
    }

    private long ensureTransportContext(SQLiteDatabase sQLiteDatabase0, TransportContext transportContext0) {
    }

    long getByteSize() {
    }

    SQLiteDatabase getDb() {
    }

    @Override  // com.google.android.datatransport.runtime.scheduling.persistence.EventStore
    public long getNextCallTime(TransportContext transportContext0) {
    }

    private long getPageCount() {
    }

    private long getPageSize() {
    }

    private Long getTransportContextId(SQLiteDatabase sQLiteDatabase0, TransportContext transportContext0) {
    }

    @Override  // com.google.android.datatransport.runtime.scheduling.persistence.EventStore
    public boolean hasPendingEventsFor(TransportContext transportContext0) {
    }

    private Object inTransaction(Function sQLiteEventStore$Function0) {
    }

    private boolean isStorageAtLimit() {
    }

    private List join(List list0, Map map0) {
    }

    static Integer lambda$cleanUp$10(long v, SQLiteDatabase sQLiteDatabase0) {
    }

    static Object lambda$clearDb$11(SQLiteDatabase sQLiteDatabase0) {
    }

    static Object lambda$ensureBeginTransaction$15(SQLiteDatabase sQLiteDatabase0) {
    }

    static Object lambda$ensureBeginTransaction$16(Throwable throwable0) {
    }

    static SQLiteDatabase lambda$getDb$0(Throwable throwable0) {
        throw new SynchronizationException("Timed out while trying to open db.", throwable0);
    }

    static Long lambda$getNextCallTime$4(Cursor cursor0) {
        return cursor0.moveToNext() ? cursor0.getLong(0) : ((long)0L);
    }

    static Long lambda$getTransportContextId$2(Cursor cursor0) {
    }

    static Boolean lambda$hasPendingEventsFor$5(SQLiteEventStore sQLiteEventStore0, TransportContext transportContext0, SQLiteDatabase sQLiteDatabase0) {
    }

    static List lambda$loadActiveContexts$8(Cursor cursor0) {
    }

    static List lambda$loadActiveContexts$9(SQLiteDatabase sQLiteDatabase0) {
    }

    static List lambda$loadBatch$7(SQLiteEventStore sQLiteEventStore0, TransportContext transportContext0, SQLiteDatabase sQLiteDatabase0) {
        List list0 = sQLiteEventStore0.loadEvents(sQLiteDatabase0, transportContext0);
        return sQLiteEventStore0.join(list0, sQLiteEventStore0.loadMetadata(sQLiteDatabase0, list0));
    }

    static Object lambda$loadEvents$12(SQLiteEventStore sQLiteEventStore0, List list0, TransportContext transportContext0, Cursor cursor0) {
    }

    static Object lambda$loadMetadata$14(Map map0, Cursor cursor0) {
    }

    static Long lambda$persist$1(SQLiteEventStore sQLiteEventStore0, TransportContext transportContext0, EventInternal eventInternal0, SQLiteDatabase sQLiteDatabase0) {
        if(sQLiteEventStore0.isStorageAtLimit()) {
            return (long)-1L;
        }
        long v = sQLiteEventStore0.ensureTransportContext(sQLiteDatabase0, transportContext0);
        int v1 = sQLiteEventStore0.config.getMaxBlobByteSizePerRow();
        byte[] arr_b = eventInternal0.getEncodedPayload().getBytes();
        boolean z = arr_b.length <= v1;
        ContentValues contentValues0 = new ContentValues();
        contentValues0.put("context_id", Long.valueOf(v));
        contentValues0.put("transport_name", eventInternal0.getTransportName());
        contentValues0.put("timestamp_ms", Long.valueOf(eventInternal0.getEventMillis()));
        contentValues0.put("uptime_ms", Long.valueOf(eventInternal0.getUptimeMillis()));
        contentValues0.put("payload_encoding", eventInternal0.getEncodedPayload().getEncoding().getName());
        contentValues0.put("code", eventInternal0.getCode());
        contentValues0.put("num_attempts", Integer.valueOf(0));
        contentValues0.put("inline", Boolean.valueOf(z));
        contentValues0.put("payload", (z ? arr_b : new byte[0]));
        long v3 = sQLiteDatabase0.insert("events", null, contentValues0);
        if(!z) {
            int v4 = (int)Math.ceil(((double)arr_b.length) / ((double)v1));
            for(int v2 = 1; v2 <= v4; ++v2) {
                ContentValues contentValues1 = new ContentValues();
                contentValues1.put("event_id", Long.valueOf(v3));
                contentValues1.put("sequence_num", Integer.valueOf(v2));
                contentValues1.put("bytes", Arrays.copyOfRange(arr_b, (v2 - 1) * v1, Math.min(v2 * v1, arr_b.length)));
                sQLiteDatabase0.insert("event_payloads", null, contentValues1);
            }
        }
        for(Object object0: eventInternal0.getMetadata().entrySet()) {
            ContentValues contentValues2 = new ContentValues();
            contentValues2.put("event_id", Long.valueOf(v3));
            contentValues2.put("name", ((String)((Map.Entry)object0).getKey()));
            contentValues2.put("value", ((String)((Map.Entry)object0).getValue()));
            sQLiteDatabase0.insert("event_metadata", null, contentValues2);
        }
        return v3;
    }

    static byte[] lambda$readPayload$13(Cursor cursor0) {
        ArrayList arrayList0 = new ArrayList();
        int v;
        for(v = 0; cursor0.moveToNext(); v += arr_b.length) {
            byte[] arr_b = cursor0.getBlob(0);
            arrayList0.add(arr_b);
        }
        byte[] arr_b1 = new byte[v];
        int v2 = 0;
        for(int v1 = 0; v1 < arrayList0.size(); ++v1) {
            byte[] arr_b2 = (byte[])arrayList0.get(v1);
            System.arraycopy(arr_b2, 0, arr_b1, v2, arr_b2.length);
            v2 += arr_b2.length;
        }
        return arr_b1;
    }

    static Object lambda$recordFailure$3(String s, SQLiteDatabase sQLiteDatabase0) {
    }

    static Object lambda$recordNextCallTime$6(long v, TransportContext transportContext0, SQLiteDatabase sQLiteDatabase0) {
    }

    @Override  // com.google.android.datatransport.runtime.scheduling.persistence.EventStore
    public Iterable loadActiveContexts() {
        return (Iterable)this.inTransaction(SQLiteEventStore..Lambda.12.lambdaFactory$());
    }

    @Override  // com.google.android.datatransport.runtime.scheduling.persistence.EventStore
    public Iterable loadBatch(TransportContext transportContext0) {
    }

    private List loadEvents(SQLiteDatabase sQLiteDatabase0, TransportContext transportContext0) {
    }

    private Map loadMetadata(SQLiteDatabase sQLiteDatabase0, List list0) {
    }

    private static byte[] maybeBase64Decode(String s) {
    }

    @Override  // com.google.android.datatransport.runtime.scheduling.persistence.EventStore
    public PersistedEvent persist(TransportContext transportContext0, EventInternal eventInternal0) {
    }

    private byte[] readPayload(long v) {
        return (byte[])SQLiteEventStore.tryWithCursor(this.getDb().query("event_payloads", new String[]{"bytes"}, "event_id = ?", new String[]{String.valueOf(v)}, null, null, "sequence_num"), SQLiteEventStore..Lambda.16.lambdaFactory$());
    }

    @Override  // com.google.android.datatransport.runtime.scheduling.persistence.EventStore
    public void recordFailure(Iterable iterable0) {
    }

    @Override  // com.google.android.datatransport.runtime.scheduling.persistence.EventStore
    public void recordNextCallTime(TransportContext transportContext0, long v) {
        this.inTransaction(SQLiteEventStore..Lambda.10.lambdaFactory$(v, transportContext0));
    }

    @Override  // com.google.android.datatransport.runtime.scheduling.persistence.EventStore
    public void recordSuccess(Iterable iterable0) {
        if(!iterable0.iterator().hasNext()) {
            return;
        }
        this.getDb().compileStatement("DELETE FROM events WHERE _id in " + SQLiteEventStore.toIdList(iterable0)).execute();
    }

    private Object retryIfDbLocked(Producer sQLiteEventStore$Producer0, Function sQLiteEventStore$Function0) {
    }

    @Override  // com.google.android.datatransport.runtime.synchronization.SynchronizationGuard
    public Object runCriticalSection(CriticalSection synchronizationGuard$CriticalSection0) {
    }

    private static Encoding toEncoding(String s) {
    }

    private static String toIdList(Iterable iterable0) {
    }

    private static Object tryWithCursor(Cursor cursor0, Function sQLiteEventStore$Function0) {
    }

    class com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore.1 {
    }

}


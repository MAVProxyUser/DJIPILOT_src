package com.google.android.datatransport.runtime.scheduling.persistence;

abstract class EventStoreConfig {
    static abstract class Builder {
        abstract EventStoreConfig build();

        abstract Builder setCriticalSectionEnterTimeoutMs(int arg1);

        abstract Builder setEventCleanUpAge(long arg1);

        abstract Builder setLoadBatchSize(int arg1);

        abstract Builder setMaxBlobByteSizePerRow(int arg1);

        abstract Builder setMaxStorageSizeInBytes(long arg1);
    }

    static final EventStoreConfig DEFAULT;
    private static final long DURATION_ONE_WEEK_MS;
    private static final int LOAD_BATCH_SIZE;
    private static final int LOCK_TIME_OUT_MS;
    private static final int MAX_BLOB_BYTE_SIZE_PER_ROW;
    private static final long MAX_DB_STORAGE_SIZE_IN_BYTES;

    static {
    }

    static Builder builder() {
        return new com.google.android.datatransport.runtime.scheduling.persistence.AutoValue_EventStoreConfig.Builder();
    }

    abstract int getCriticalSectionEnterTimeoutMs();

    abstract long getEventCleanUpAge();

    abstract int getLoadBatchSize();

    abstract int getMaxBlobByteSizePerRow();

    abstract long getMaxStorageSizeInBytes();

    Builder toBuilder() {
    }
}


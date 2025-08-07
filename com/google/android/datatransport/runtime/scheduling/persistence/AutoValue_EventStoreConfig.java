package com.google.android.datatransport.runtime.scheduling.persistence;

final class AutoValue_EventStoreConfig extends EventStoreConfig {
    static final class Builder extends com.google.android.datatransport.runtime.scheduling.persistence.EventStoreConfig.Builder {
        private Integer criticalSectionEnterTimeoutMs;
        private Long eventCleanUpAge;
        private Integer loadBatchSize;
        private Integer maxBlobByteSizePerRow;
        private Long maxStorageSizeInBytes;

        @Override  // com.google.android.datatransport.runtime.scheduling.persistence.EventStoreConfig$Builder
        EventStoreConfig build() {
        }

        @Override  // com.google.android.datatransport.runtime.scheduling.persistence.EventStoreConfig$Builder
        com.google.android.datatransport.runtime.scheduling.persistence.EventStoreConfig.Builder setCriticalSectionEnterTimeoutMs(int v) {
        }

        @Override  // com.google.android.datatransport.runtime.scheduling.persistence.EventStoreConfig$Builder
        com.google.android.datatransport.runtime.scheduling.persistence.EventStoreConfig.Builder setEventCleanUpAge(long v) {
        }

        @Override  // com.google.android.datatransport.runtime.scheduling.persistence.EventStoreConfig$Builder
        com.google.android.datatransport.runtime.scheduling.persistence.EventStoreConfig.Builder setLoadBatchSize(int v) {
        }

        @Override  // com.google.android.datatransport.runtime.scheduling.persistence.EventStoreConfig$Builder
        com.google.android.datatransport.runtime.scheduling.persistence.EventStoreConfig.Builder setMaxBlobByteSizePerRow(int v) {
        }

        @Override  // com.google.android.datatransport.runtime.scheduling.persistence.EventStoreConfig$Builder
        com.google.android.datatransport.runtime.scheduling.persistence.EventStoreConfig.Builder setMaxStorageSizeInBytes(long v) {
        }
    }

    private final int criticalSectionEnterTimeoutMs;
    private final long eventCleanUpAge;
    private final int loadBatchSize;
    private final int maxBlobByteSizePerRow;
    private final long maxStorageSizeInBytes;

    private AutoValue_EventStoreConfig(long v, int v1, int v2, long v3, int v4) {
    }

    AutoValue_EventStoreConfig(long v, int v1, int v2, long v3, int v4, com.google.android.datatransport.runtime.scheduling.persistence.AutoValue_EventStoreConfig.1 autoValue_EventStoreConfig$10) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override  // com.google.android.datatransport.runtime.scheduling.persistence.EventStoreConfig
    int getCriticalSectionEnterTimeoutMs() {
    }

    @Override  // com.google.android.datatransport.runtime.scheduling.persistence.EventStoreConfig
    long getEventCleanUpAge() {
    }

    @Override  // com.google.android.datatransport.runtime.scheduling.persistence.EventStoreConfig
    int getLoadBatchSize() {
    }

    @Override  // com.google.android.datatransport.runtime.scheduling.persistence.EventStoreConfig
    int getMaxBlobByteSizePerRow() {
        return this.maxBlobByteSizePerRow;
    }

    @Override  // com.google.android.datatransport.runtime.scheduling.persistence.EventStoreConfig
    long getMaxStorageSizeInBytes() {
        return this.maxStorageSizeInBytes;
    }

    @Override
    public int hashCode() {
    }

    @Override
    public String toString() {
        return "EventStoreConfig{maxStorageSizeInBytes=" + this.maxStorageSizeInBytes + ", loadBatchSize=" + this.loadBatchSize + ", criticalSectionEnterTimeoutMs=" + this.criticalSectionEnterTimeoutMs + ", eventCleanUpAge=" + this.eventCleanUpAge + ", maxBlobByteSizePerRow=" + this.maxBlobByteSizePerRow + "}";
    }

    class com.google.android.datatransport.runtime.scheduling.persistence.AutoValue_EventStoreConfig.1 {
    }

}


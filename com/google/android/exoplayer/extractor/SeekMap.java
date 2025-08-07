package com.google.android.exoplayer.extractor;

public interface SeekMap {
    public static final SeekMap UNSEEKABLE;

    static {
        SeekMap.UNSEEKABLE = new SeekMap() {
            {
                super();
            }

            @Override  // com.google.android.exoplayer.extractor.SeekMap
            public long getPosition(long v) {
            }

            @Override  // com.google.android.exoplayer.extractor.SeekMap
            public boolean isSeekable() {
            }
        };
    }

    long getPosition(long arg1);

    boolean isSeekable();
}


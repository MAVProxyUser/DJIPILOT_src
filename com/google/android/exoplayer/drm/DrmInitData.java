package com.google.android.exoplayer.drm;

import java.util.Arrays;
import java.util.Map;
import java.util.UUID;

public interface DrmInitData {
    public static final class Mapped implements DrmInitData {
        private final Map schemeData;

        @Override  // com.google.android.exoplayer.drm.DrmInitData
        public SchemeInitData get(UUID uUID0) {
        }

        public void put(UUID uUID0, SchemeInitData drmInitData$SchemeInitData0) {
            this.schemeData.put(uUID0, drmInitData$SchemeInitData0);
        }
    }

    public static final class SchemeInitData {
        public final byte[] data;
        public final String mimeType;

        public SchemeInitData(String s, byte[] arr_b) {
        }

        @Override
        public boolean equals(Object object0) {
        }

        @Override
        public int hashCode() {
            int v = Arrays.hashCode(this.data) * 0x1F;
            return this.mimeType.hashCode() + v;
        }
    }

    public static final class Universal implements DrmInitData {
        private SchemeInitData data;

        public Universal(SchemeInitData drmInitData$SchemeInitData0) {
        }

        @Override  // com.google.android.exoplayer.drm.DrmInitData
        public SchemeInitData get(UUID uUID0) {
        }
    }

    SchemeInitData get(UUID arg1);
}


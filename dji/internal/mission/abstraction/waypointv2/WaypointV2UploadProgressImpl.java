package dji.internal.mission.abstraction.waypointv2;

import dji.common.mission.waypointv2.WaypointV2UploadProgress;

public class WaypointV2UploadProgressImpl implements WaypointV2UploadProgress {
    public static final class Builder {
        private boolean isSummaryUploaded;
        private int totalWaypointCount;
        private int uploadedWaypointIndex;

        public Builder Hi(int v) {
            this.uploadedWaypointIndex = v;
            return this;
        }

        public Builder Hj(int v) {
        }

        static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder waypointV2UploadProgressImpl$Builder0) {
        }

        static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder waypointV2UploadProgressImpl$Builder0) {
        }

        static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder waypointV2UploadProgressImpl$Builder0) {
        }

        public WaypointV2UploadProgressImpl ddM() {
        }

        public Builder qf(boolean z) {
        }
    }

    private final boolean isSummaryUploaded;
    private final int totalWaypointCount;
    private final int uploadedWaypointIndex;

    public WaypointV2UploadProgressImpl(Builder waypointV2UploadProgressImpl$Builder0) {
    }

    @Override  // dji.common.mission.waypointv2.WaypointV2UploadProgress
    public int getLastUploadedWaypointIndex() {
    }

    @Override  // dji.common.mission.waypointv2.WaypointV2UploadProgress
    public int getTotalWaypointCount() {
    }

    @Override  // dji.common.mission.waypointv2.WaypointV2UploadProgress
    public boolean isSummaryUploaded() {
    }
}


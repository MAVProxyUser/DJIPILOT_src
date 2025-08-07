package dji.internal.mission.abstraction.waypointv2;

import dji.common.mission.waypointv2.WaypointV2DownloadProgress;

public class WaypointV2DownloadProgressImpl implements WaypointV2DownloadProgress {
    public static final class Builder {
        private int downloadedWaypointIndex;
        private boolean isSummaryDownloaded;
        private int totalWaypointCount;

        public Builder Hf(int v) {
        }

        public Builder Hg(int v) {
            this.totalWaypointCount = v;
            return this;
        }

        static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder waypointV2DownloadProgressImpl$Builder0) {
        }

        static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder waypointV2DownloadProgressImpl$Builder0) {
        }

        static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder waypointV2DownloadProgressImpl$Builder0) {
        }

        public WaypointV2DownloadProgressImpl ddH() {
        }

        public Builder qd(boolean z) {
        }
    }

    private final int downloadedWaypointIndex;
    private final boolean isSummaryDownloaded;
    private final int totalWaypointCount;

    public WaypointV2DownloadProgressImpl(Builder waypointV2DownloadProgressImpl$Builder0) {
        this.isSummaryDownloaded = Builder.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(waypointV2DownloadProgressImpl$Builder0);
        this.downloadedWaypointIndex = Builder.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(waypointV2DownloadProgressImpl$Builder0);
        this.totalWaypointCount = Builder.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(waypointV2DownloadProgressImpl$Builder0);
    }

    @Override  // dji.common.mission.waypointv2.WaypointV2DownloadProgress
    public int getLastDownloadedWaypointIndex() {
    }

    @Override  // dji.common.mission.waypointv2.WaypointV2DownloadProgress
    public int getTotalWaypointCount() {
    }

    @Override  // dji.common.mission.waypointv2.WaypointV2DownloadProgress
    public boolean isSummaryDownloaded() {
    }
}


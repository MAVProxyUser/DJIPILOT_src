package dji.common.camera;

public class LogExportState {
    public static class Builder {
        private LogExportError error;
        private int progress;
        private LogExportStatus status;

        static int access$000(Builder logExportState$Builder0) {
            return logExportState$Builder0.progress;
        }

        static LogExportStatus access$100(Builder logExportState$Builder0) {
        }

        static LogExportError access$200(Builder logExportState$Builder0) {
        }

        public LogExportState build() {
        }

        public Builder error(LogExportError settingsDefinitions$LogExportError0) {
            this.error = settingsDefinitions$LogExportError0;
            return this;
        }

        public Builder progress(int v) {
        }

        public Builder status(LogExportStatus settingsDefinitions$LogExportStatus0) {
            this.status = settingsDefinitions$LogExportStatus0;
            return this;
        }
    }

    public interface Callback {
        void onUpdate(LogExportState arg1);
    }

    private final LogExportError error;
    private final int progress;
    private final LogExportStatus status;

    public LogExportState(Builder logExportState$Builder0) {
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 != null && ((object0 instanceof LogExportState))) {
            return this == object0 ? true : ((LogExportState)object0).progress == this.progress && ((LogExportState)object0).status == this.status && ((LogExportState)object0).error == this.error;
        }
        return false;
    }

    public LogExportError getError() {
    }

    public int getProgress() {
        return this.progress;
    }

    public LogExportStatus getStatus() {
    }

    @Override
    public int hashCode() {
        int v = this.progress * 0x1F;
        int v1 = 0;
        int v2 = this.status == null ? 0 : this.status.hashCode();
        LogExportError settingsDefinitions$LogExportError0 = this.error;
        if(settingsDefinitions$LogExportError0 != null) {
            v1 = settingsDefinitions$LogExportError0.hashCode();
        }
        return (v + v2) * 0x1F + v1;
    }

    @Override
    public String toString() {
    }
}


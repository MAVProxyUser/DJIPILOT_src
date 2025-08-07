package dji.common.mission;

public class MissionMsgModel {
    public static class DownloadedWPDetailedEvent {
        private byte[] data;

        public byte[] getData() {
        }

        public void setData(byte[] arr_b) {
        }
    }

    public static class DownloadedWPSummaryEvent {
        private byte[] data;

        public byte[] getData() {
        }

        public void setData(byte[] arr_b) {
            this.data = arr_b;
        }
    }

}


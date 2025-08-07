package dji.internal.upgrade;

public class DJIUpDataModel {
    public long file_size;
    public boolean isDownloaded;
    public String savePath;
    public String sign;
    public int status;
    public boolean update;
    public String url;
    public String version;

    public static boolean isForceUpdateNeeded(DJIUpDataModel dJIUpDataModel0) {
    }

    public static boolean isUpdateNeeded(DJIUpDataModel dJIUpDataModel0) {
    }

    public boolean isUpdateNeeded() {
        return (this.status == 0 || (this.update)) && this.url != null;
    }

    public void reset() {
    }
}


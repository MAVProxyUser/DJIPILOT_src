package dji.internal.geo.sync;

public class SyncFileInformationItem {
    public String filename;
    public String url;
    public String uuid;

    public SyncFileInformationItem() {
    }

    public SyncFileInformationItem(String s, String s1) {
        this.url = s;
        this.filename = s1;
    }
}


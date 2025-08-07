package dji.dbox.upgrade.p4.interfaces;

public interface DJIUpDownloadListener {
    void onDownloadComplete();

    void onDownloadFail(String arg1);

    void onDownloadProgress(int arg1);

    void onDownloadStart();
}


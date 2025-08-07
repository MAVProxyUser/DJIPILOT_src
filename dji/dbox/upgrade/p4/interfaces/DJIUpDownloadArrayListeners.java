package dji.dbox.upgrade.p4.interfaces;

import java.util.ArrayList;

public class DJIUpDownloadArrayListeners extends ArrayList implements DJIUpDownloadListener {
    @Override  // dji.dbox.upgrade.p4.interfaces.DJIUpDownloadListener
    public void onDownloadComplete() {
    }

    @Override  // dji.dbox.upgrade.p4.interfaces.DJIUpDownloadListener
    public void onDownloadFail(String s) {
    }

    @Override  // dji.dbox.upgrade.p4.interfaces.DJIUpDownloadListener
    public void onDownloadProgress(int v) {
    }

    @Override  // dji.dbox.upgrade.p4.interfaces.DJIUpDownloadListener
    public void onDownloadStart() {
    }
}


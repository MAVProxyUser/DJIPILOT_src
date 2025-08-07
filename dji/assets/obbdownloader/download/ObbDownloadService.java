package dji.assets.obbdownloader.download;

import com.google.android.vending.expansion.downloader.impl.DownloaderService;

public class ObbDownloadService extends DownloaderService {
    public static byte[] iSD;
    public static String iTh;

    @Override  // com.google.android.vending.expansion.downloader.impl.DownloaderService
    public String getAlarmReceiverClassName() {
    }

    @Override  // com.google.android.vending.expansion.downloader.impl.DownloaderService
    public String getPublicKey() {
    }

    @Override  // com.google.android.vending.expansion.downloader.impl.DownloaderService
    public byte[] getSALT() {
        return ObbDownloadService.iSD;
    }
}


package dji.assets.obbdownloader.download;

public interface ObbDownloadListener {
    void Fo(int arg1);

    void Fp(int arg1);

    void Fq(int arg1);

    void Fr(int arg1);

    void onDownloadComplete();

    void onDownloadStart();
}


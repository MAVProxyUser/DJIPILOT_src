package dji.midware.media.transcode.offline;

public interface TranscoderListener {
    void onFailure(Exception arg1);

    void onProgress(int arg1);

    void onStart();

    void onSuccess();
}


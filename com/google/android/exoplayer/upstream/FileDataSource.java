package com.google.android.exoplayer.upstream;

import java.io.IOException;
import java.io.RandomAccessFile;

public final class FileDataSource implements UriDataSource {
    public static class FileDataSourceException extends IOException {
        public FileDataSourceException(IOException iOException0) {
        }
    }

    private long bytesRemaining;
    private RandomAccessFile file;
    private final TransferListener listener;
    private boolean opened;
    private String uriString;

    public FileDataSource() {
    }

    public FileDataSource(TransferListener transferListener0) {
    }

    @Override  // com.google.android.exoplayer.upstream.DataSource
    public void close() throws FileDataSourceException {
        this.uriString = null;
        RandomAccessFile randomAccessFile0 = this.file;
        if(randomAccessFile0 != null) {
            try {
                randomAccessFile0.close();
            }
            catch(IOException iOException0) {
                try {
                    throw new FileDataSourceException(iOException0);
                }
                catch(Throwable throwable0) {
                label_9:
                    this.file = null;
                    if(this.opened) {
                        this.opened = false;
                        TransferListener transferListener0 = this.listener;
                        if(transferListener0 != null) {
                            transferListener0.onTransferEnd();
                        }
                    }
                    throw throwable0;
                }
            }
            catch(Throwable throwable0) {
                goto label_9;
            }
            this.file = null;
            if(this.opened) {
                this.opened = false;
                TransferListener transferListener1 = this.listener;
                if(transferListener1 != null) {
                    transferListener1.onTransferEnd();
                    return;
                }
            }
        }
    }

    @Override  // com.google.android.exoplayer.upstream.UriDataSource
    public String getUri() {
    }

    @Override  // com.google.android.exoplayer.upstream.DataSource
    public long open(DataSpec dataSpec0) throws FileDataSourceException {
    }

    @Override  // com.google.android.exoplayer.upstream.DataSource
    public int read(byte[] arr_b, int v, int v1) throws FileDataSourceException {
    }
}


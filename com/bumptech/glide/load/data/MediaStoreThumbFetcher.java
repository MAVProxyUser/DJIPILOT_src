package com.bumptech.glide.load.data;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore.Images.Thumbnails;
import android.util.Log;
import com.bumptech.glide.Priority;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.InputStream;

public class MediaStoreThumbFetcher implements DataFetcher {
    static class FileService {
        public File Ccccccc(String s) {
        }

        public long Wwwwwwwwwwwwwwwwwww(File file0) {
        }

        public boolean exists(File file0) {
        }
    }

    static class ImageThumbnailQuery implements ThumbnailQuery {
        private static final String[] buI;
        private static final String buJ;

        static {
        }

        @Override  // com.bumptech.glide.load.data.MediaStoreThumbFetcher$ThumbnailQuery
        public Cursor Wwwwwwwwwwwwwwwwwwww(Context context0, Uri uri0) {
            String s = uri0.getLastPathSegment();
            return context0.getContentResolver().query(MediaStore.Images.Thumbnails.EXTERNAL_CONTENT_URI, ImageThumbnailQuery.buI, "kind = 1 AND image_id = ?", new String[]{s}, null);
        }
    }

    interface ThumbnailQuery {
        Cursor Wwwwwwwwwwwwwwwwwwww(Context arg1, Uri arg2);
    }

    static class ThumbnailStreamOpener {
        private static final FileService buK;
        private final FileService buL;
        private ThumbnailQuery buM;

        static {
        }

        public ThumbnailStreamOpener(FileService mediaStoreThumbFetcher$FileService0, ThumbnailQuery mediaStoreThumbFetcher$ThumbnailQuery0) {
        }

        public ThumbnailStreamOpener(ThumbnailQuery mediaStoreThumbFetcher$ThumbnailQuery0) {
        }

        public InputStream Wwwwwwwwwwwwwwwwww(Context context0, Uri uri0) throws FileNotFoundException {
        }

        public int Wwwwwwwwwwwwwwwwwww(Context context0, Uri uri0) {
        }

        private Uri Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Cursor cursor0) {
        }
    }

    static class ThumbnailStreamOpenerFactory {
        public ThumbnailStreamOpener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Uri uri0, int v, int v1) {
            if((MediaStoreThumbFetcher.Wwwwwwwwwwwwwwwwww(uri0)) && v <= 0x200 && v1 <= 0x180) {
                return MediaStoreThumbFetcher.Wwwwwwwwwwwwwwwww(uri0) ? new ThumbnailStreamOpener(new VideoThumbnailQuery()) : new ThumbnailStreamOpener(new ImageThumbnailQuery());
            }
            return null;
        }
    }

    static class VideoThumbnailQuery implements ThumbnailQuery {
        private static final String[] buI;
        private static final String buJ;

        static {
        }

        @Override  // com.bumptech.glide.load.data.MediaStoreThumbFetcher$ThumbnailQuery
        public Cursor Wwwwwwwwwwwwwwwwwwww(Context context0, Uri uri0) {
        }
    }

    private static final String TAG;
    private static final int buC;
    private static final int buD;
    private static final ThumbnailStreamOpenerFactory buE;
    private final Uri buF;
    private final DataFetcher buG;
    private final ThumbnailStreamOpenerFactory buH;
    private final Context context;
    private final int height;
    private InputStream inputStream;
    private final int width;

    static {
        MediaStoreThumbFetcher.buE = new ThumbnailStreamOpenerFactory();
    }

    public MediaStoreThumbFetcher(Context context0, Uri uri0, DataFetcher dataFetcher0, int v, int v1) {
        this(context0, uri0, dataFetcher0, v, v1, MediaStoreThumbFetcher.buE);
    }

    MediaStoreThumbFetcher(Context context0, Uri uri0, DataFetcher dataFetcher0, int v, int v1, ThumbnailStreamOpenerFactory mediaStoreThumbFetcher$ThumbnailStreamOpenerFactory0) {
    }

    static boolean Wwwwwwwwwwwwwwwww(Uri uri0) {
    }

    static boolean Wwwwwwwwwwwwwwwwww(Uri uri0) {
    }

    private static boolean Wwwwwwwwwwwwwwwwwww(Uri uri0) {
    }

    private static boolean Wwwwwwwwwwwwwwwwwwww(Uri uri0) {
    }

    public InputStream Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Priority priority0) throws Exception {
    }

    @Override  // com.bumptech.glide.load.data.DataFetcher
    public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Priority priority0) throws Exception {
    }

    private InputStream Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThumbnailStreamOpener mediaStoreThumbFetcher$ThumbnailStreamOpener0) {
        InputStream inputStream0;
        try {
            inputStream0 = mediaStoreThumbFetcher$ThumbnailStreamOpener0.Wwwwwwwwwwwwwwwwww(this.context, this.buF);
        }
        catch(FileNotFoundException fileNotFoundException0) {
            if(Log.isLoggable("MediaStoreThumbFetcher", 3)) {
                Log.d("MediaStoreThumbFetcher", "Failed to find thumbnail file", fileNotFoundException0);
            }
            inputStream0 = null;
        }
        int v = inputStream0 == null ? -1 : mediaStoreThumbFetcher$ThumbnailStreamOpener0.Wwwwwwwwwwwwwwwwwww(this.context, this.buF);
        return v != -1 ? new ExifOrientationStream(inputStream0, v) : inputStream0;
    }

    @Override  // com.bumptech.glide.load.data.DataFetcher
    public void cancel() {
    }

    @Override  // com.bumptech.glide.load.data.DataFetcher
    public void cleanup() {
    }

    @Override  // com.bumptech.glide.load.data.DataFetcher
    public String getId() {
        return this.buF.toString();
    }
}


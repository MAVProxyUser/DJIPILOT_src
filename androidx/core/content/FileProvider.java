package androidx.core.content;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.ProviderInfo;
import android.content.res.XmlResourceParser;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build.VERSION;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParserException;

public class FileProvider extends ContentProvider {
    interface PathStrategy {
        File Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Uri arg1);

        Uri Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File arg1);
    }

    static class SimplePathStrategy implements PathStrategy {
        private final String PT;
        private final HashMap PU;

        SimplePathStrategy(String s) {
        }

        @Override  // androidx.core.content.FileProvider$PathStrategy
        public File Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Uri uri0) {
            File file2;
            String s = uri0.getEncodedPath();
            int v = s.indexOf(0x2F, 1);
            String s1 = Uri.decode(s.substring(v + 1));
            File file0 = (File)this.PU.get(Uri.decode(s.substring(1, v)));
            if(file0 != null) {
                File file1 = new File(file0, s1);
                try {
                    file2 = file1.getCanonicalFile();
                }
                catch(IOException unused_ex) {
                    throw new IllegalArgumentException("Failed to resolve canonical path for " + file1);
                }
                if(file2.getPath().startsWith(file0.getPath())) {
                    return file2;
                }
                throw new SecurityException("Resolved path jumped beyond configured root");
            }
            throw new IllegalArgumentException("Unable to find configured root for " + uri0);
        }

        @Override  // androidx.core.content.FileProvider$PathStrategy
        public Uri Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, File file0) {
        }
    }

    private static final String[] PA;
    private static final String PB;
    private static final String PD;
    private static final String PE;
    private static final String PF;
    private static final String PG;
    private static final String PH;
    private static final String PJ;
    private static final String PM;
    private static final String PN;
    private static final String PO;
    private static final File PP;
    private static HashMap PQ;
    private PathStrategy PR;

    static {
        FileProvider.PA = new String[]{"_display_name", "_size"};
        FileProvider.PP = new File("/");
        FileProvider.PQ = new HashMap();
    }

    private static int Wwwww(String s) {
    }

    private static PathStrategy Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, String s) throws IOException, XmlPullParserException {
        PathStrategy fileProvider$PathStrategy0 = new SimplePathStrategy(s);
        ProviderInfo providerInfo0 = context0.getPackageManager().resolveContentProvider(s, 0x80);
        if(providerInfo0 != null) {
            XmlResourceParser xmlResourceParser0 = providerInfo0.loadXmlMetaData(context0.getPackageManager(), "android.support.FILE_PROVIDER_PATHS");
            if(xmlResourceParser0 != null) {
            label_5:
                switch(xmlResourceParser0.next()) {
                    case 1: {
                        return fileProvider$PathStrategy0;
                    }
                    case 2: {
                        String s1 = xmlResourceParser0.getName();
                        File file0 = null;
                        String s2 = xmlResourceParser0.getAttributeValue(null, "name");
                        String s3 = xmlResourceParser0.getAttributeValue(null, "path");
                        if("root-path".equals(s1)) {
                            file0 = FileProvider.PP;
                        }
                        else if("files-path".equals(s1)) {
                            file0 = context0.getFilesDir();
                        }
                        else if("cache-path".equals(s1)) {
                            file0 = context0.getCacheDir();
                        }
                        else if("external-path".equals(s1)) {
                            file0 = Environment.getExternalStorageDirectory();
                        }
                        else if("external-files-path".equals(s1)) {
                            File[] arr_file = ContextCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, null);
                            if(arr_file.length > 0) {
                                file0 = arr_file[0];
                            }
                        }
                        else if("external-cache-path".equals(s1)) {
                            File[] arr_file1 = ContextCompat.Wwwwwwwwwwwwww(context0);
                            if(arr_file1.length > 0) {
                                file0 = arr_file1[0];
                            }
                        }
                        else if(Build.VERSION.SDK_INT >= 21 && ("external-media-path".equals(s1))) {
                            File[] arr_file2 = context0.getExternalMediaDirs();
                            if(arr_file2.length > 0) {
                                file0 = arr_file2[0];
                            }
                        }
                        if(file0 == null) {
                            goto label_5;
                        }
                        ((SimplePathStrategy)fileProvider$PathStrategy0).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s2, FileProvider.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(file0, new String[]{s3}));
                        goto label_5;
                    }
                    default: {
                        goto label_5;
                    }
                }
                return fileProvider$PathStrategy0;
            }
            throw new IllegalArgumentException("Missing android.support.FILE_PROVIDER_PATHS meta-data");
        }
        throw new IllegalArgumentException("Couldn\'t find meta-data for provider with authority " + s);
    }

    private static PathStrategy Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, String s) {
    }

    public static Uri Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, String s, File file0) {
    }

    private static File Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, String[] arr_s) {
    }

    private static String[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String[] arr_s, int v) {
    }

    @Override  // android.content.ContentProvider
    public void attachInfo(Context context0, ProviderInfo providerInfo0) {
    }

    private static Object[] copyOf(Object[] arr_object, int v) {
    }

    @Override  // android.content.ContentProvider
    public int delete(Uri uri0, String s, String[] arr_s) {
    }

    @Override  // android.content.ContentProvider
    public String getType(Uri uri0) {
    }

    @Override  // android.content.ContentProvider
    public Uri insert(Uri uri0, ContentValues contentValues0) {
    }

    @Override  // android.content.ContentProvider
    public boolean onCreate() {
    }

    @Override  // android.content.ContentProvider
    public ParcelFileDescriptor openFile(Uri uri0, String s) throws FileNotFoundException {
    }

    @Override  // android.content.ContentProvider
    public Cursor query(Uri uri0, String[] arr_s, String s, String[] arr_s1, String s1) {
    }

    @Override  // android.content.ContentProvider
    public int update(Uri uri0, ContentValues contentValues0, String s, String[] arr_s) {
    }
}


package androidx.documentfile.provider;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.DocumentsContract;
import android.util.Log;
import java.util.ArrayList;

class TreeDocumentFile extends DocumentFile {
    private Context mContext;
    private Uri mUri;

    TreeDocumentFile(DocumentFile documentFile0, Context context0, Uri uri0) {
    }

    @Override  // androidx.documentfile.provider.DocumentFile
    public boolean Kkkkkkkkk(String s) {
        try {
            Uri uri0 = DocumentsContract.renameDocument(this.mContext.getContentResolver(), this.mUri, s);
            if(uri0 != null) {
                this.mUri = uri0;
                return true;
            }
        }
        catch(Exception unused_ex) {
        }
        return false;
    }

    @Override  // androidx.documentfile.provider.DocumentFile
    public DocumentFile Kkkkkkkkkkk(String s) {
    }

    @Override  // androidx.documentfile.provider.DocumentFile
    public DocumentFile Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1) {
    }

    private static Uri Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, Uri uri0, String s, String s1) {
    }

    @Override  // androidx.documentfile.provider.DocumentFile
    public boolean canRead() {
    }

    @Override  // androidx.documentfile.provider.DocumentFile
    public boolean canWrite() {
    }

    private static void closeQuietly(AutoCloseable autoCloseable0) {
    }

    @Override  // androidx.documentfile.provider.DocumentFile
    public boolean delete() {
    }

    @Override  // androidx.documentfile.provider.DocumentFile
    public boolean exists() {
        return DocumentsContractApi19.Wwwwwwwwwwwwwwwwwwwww(this.mContext, this.mUri);
    }

    @Override  // androidx.documentfile.provider.DocumentFile
    public String getName() {
    }

    @Override  // androidx.documentfile.provider.DocumentFile
    public String getType() {
    }

    @Override  // androidx.documentfile.provider.DocumentFile
    public Uri getUri() {
    }

    @Override  // androidx.documentfile.provider.DocumentFile
    public DocumentFile[] iV() {
        ContentResolver contentResolver0 = this.mContext.getContentResolver();
        Uri uri0 = DocumentsContract.buildChildDocumentsUriUsingTree(this.mUri, DocumentsContract.getDocumentId(this.mUri));
        ArrayList arrayList0 = new ArrayList();
        Cursor cursor0 = null;
        try {
            cursor0 = contentResolver0.query(uri0, new String[]{"document_id"}, null, null, null);
            while(cursor0.moveToNext()) {
                String s = cursor0.getString(0);
                arrayList0.add(DocumentsContract.buildDocumentUriUsingTree(this.mUri, s));
            }
        }
        catch(Exception exception0) {
            try {
                Log.w("DocumentFile", "Failed query: " + exception0);
            }
            catch(Throwable throwable0) {
                TreeDocumentFile.closeQuietly(cursor0);
                throw throwable0;
            }
        }
        catch(Throwable throwable0) {
            TreeDocumentFile.closeQuietly(cursor0);
            throw throwable0;
        }
        TreeDocumentFile.closeQuietly(cursor0);
        Uri[] arr_uri = (Uri[])arrayList0.toArray(new Uri[arrayList0.size()]);
        DocumentFile[] arr_documentFile = new DocumentFile[arr_uri.length];
        for(int v = 0; v < arr_uri.length; ++v) {
            arr_documentFile[v] = new TreeDocumentFile(this, this.mContext, arr_uri[v]);
        }
        return arr_documentFile;
    }

    @Override  // androidx.documentfile.provider.DocumentFile
    public boolean isDirectory() {
    }

    @Override  // androidx.documentfile.provider.DocumentFile
    public boolean isFile() {
    }

    @Override  // androidx.documentfile.provider.DocumentFile
    public boolean isVirtual() {
    }

    @Override  // androidx.documentfile.provider.DocumentFile
    public long lastModified() {
    }

    @Override  // androidx.documentfile.provider.DocumentFile
    public long length() {
    }
}


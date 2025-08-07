package androidx.documentfile.provider;

import android.content.Context;
import android.net.Uri;

class SingleDocumentFile extends DocumentFile {
    private Context mContext;
    private Uri mUri;

    SingleDocumentFile(DocumentFile documentFile0, Context context0, Uri uri0) {
    }

    @Override  // androidx.documentfile.provider.DocumentFile
    public boolean Kkkkkkkkk(String s) {
    }

    @Override  // androidx.documentfile.provider.DocumentFile
    public DocumentFile Kkkkkkkkkkk(String s) {
    }

    @Override  // androidx.documentfile.provider.DocumentFile
    public DocumentFile Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1) {
    }

    @Override  // androidx.documentfile.provider.DocumentFile
    public boolean canRead() {
    }

    @Override  // androidx.documentfile.provider.DocumentFile
    public boolean canWrite() {
        return DocumentsContractApi19.Wwwwwwwwwwwwwwwwwwwwww(this.mContext, this.mUri);
    }

    @Override  // androidx.documentfile.provider.DocumentFile
    public boolean delete() {
    }

    @Override  // androidx.documentfile.provider.DocumentFile
    public boolean exists() {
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
        return DocumentsContractApi19.Wwwwwwwwwwwwwwwwwwwwwwwww(this.mContext, this.mUri);
    }

    @Override  // androidx.documentfile.provider.DocumentFile
    public long length() {
    }
}


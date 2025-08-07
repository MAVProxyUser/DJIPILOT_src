package androidx.documentfile.provider;

import android.net.Uri;
import java.io.File;

class RawDocumentFile extends DocumentFile {
    private File mFile;

    RawDocumentFile(DocumentFile documentFile0, File file0) {
    }

    private static String Kkkkkkkk(String s) {
    }

    @Override  // androidx.documentfile.provider.DocumentFile
    public boolean Kkkkkkkkk(String s) {
    }

    @Override  // androidx.documentfile.provider.DocumentFile
    public DocumentFile Kkkkkkkkkkk(String s) {
    }

    private static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0) {
    }

    @Override  // androidx.documentfile.provider.DocumentFile
    public DocumentFile Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1) {
    }

    @Override  // androidx.documentfile.provider.DocumentFile
    public boolean canRead() {
    }

    @Override  // androidx.documentfile.provider.DocumentFile
    public boolean canWrite() {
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
        return this.mFile.isDirectory() ? null : RawDocumentFile.Kkkkkkkk(this.mFile.getName());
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
    }

    @Override  // androidx.documentfile.provider.DocumentFile
    public long length() {
    }
}


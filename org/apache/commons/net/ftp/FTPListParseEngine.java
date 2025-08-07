package org.apache.commons.net.ftp;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

public class FTPListParseEngine {
    private ListIterator _internalIterator;
    private List entries;
    private final FTPFileEntryParser parser;
    private final boolean saveUnparseableEntries;

    public FTPListParseEngine(FTPFileEntryParser fTPFileEntryParser0) {
        this(fTPFileEntryParser0, null);
    }

    FTPListParseEngine(FTPFileEntryParser fTPFileEntryParser0, FTPClientConfig fTPClientConfig0) {
    }

    public FTPFile[] getFiles() throws IOException {
    }

    public FTPFile[] getFiles(FTPFileFilter fTPFileFilter0) throws IOException {
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: this.entries) {
            String s = (String)object0;
            FTPFile fTPFile0 = this.parser.parseFTPEntry(s);
            if(fTPFile0 == null && (this.saveUnparseableEntries)) {
                fTPFile0 = new FTPFile(s);
            }
            if(!fTPFileFilter0.accept(fTPFile0)) {
                continue;
            }
            arrayList0.add(fTPFile0);
        }
        return (FTPFile[])arrayList0.toArray(new FTPFile[arrayList0.size()]);
    }

    public FTPFile[] getNext(int v) {
    }

    public FTPFile[] getPrevious(int v) {
    }

    public boolean hasNext() {
        return this._internalIterator.hasNext();
    }

    public boolean hasPrevious() {
    }

    public void readServerList(InputStream inputStream0) throws IOException {
    }

    public void readServerList(InputStream inputStream0, String s) throws IOException {
    }

    private void readStream(InputStream inputStream0, String s) throws IOException {
    }

    public void resetIterator() {
    }
}


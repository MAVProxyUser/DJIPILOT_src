package org.apache.commons.net.ftp.parser;

import org.apache.commons.net.ftp.FTPFile;
import org.apache.commons.net.ftp.FTPFileEntryParser;
import org.apache.commons.net.ftp.FTPFileEntryParserImpl;

public class CompositeFileEntryParser extends FTPFileEntryParserImpl {
    private FTPFileEntryParser cachedFtpFileEntryParser;
    private final FTPFileEntryParser[] ftpFileEntryParsers;

    public CompositeFileEntryParser(FTPFileEntryParser[] arr_fTPFileEntryParser) {
    }

    @Override  // org.apache.commons.net.ftp.FTPFileEntryParser
    public FTPFile parseFTPEntry(String s) {
        FTPFileEntryParser fTPFileEntryParser0 = this.cachedFtpFileEntryParser;
        if(fTPFileEntryParser0 != null) {
            FTPFile fTPFile0 = fTPFileEntryParser0.parseFTPEntry(s);
            return fTPFile0 == null ? null : fTPFile0;
        }
        FTPFileEntryParser[] arr_fTPFileEntryParser = this.ftpFileEntryParsers;
        for(int v = 0; v < arr_fTPFileEntryParser.length; ++v) {
            FTPFileEntryParser fTPFileEntryParser1 = arr_fTPFileEntryParser[v];
            FTPFile fTPFile1 = fTPFileEntryParser1.parseFTPEntry(s);
            if(fTPFile1 != null) {
                this.cachedFtpFileEntryParser = fTPFileEntryParser1;
                return fTPFile1;
            }
        }
        return null;
    }
}


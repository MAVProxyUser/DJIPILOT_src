package org.apache.commons.net.ftp;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.List;

public abstract class FTPFileEntryParserImpl implements FTPFileEntryParser {
    @Override  // org.apache.commons.net.ftp.FTPFileEntryParser
    public List preParse(List list0) {
    }

    @Override  // org.apache.commons.net.ftp.FTPFileEntryParser
    public String readNextEntry(BufferedReader bufferedReader0) throws IOException {
    }
}


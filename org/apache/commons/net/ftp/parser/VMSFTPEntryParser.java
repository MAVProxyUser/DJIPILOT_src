package org.apache.commons.net.ftp.parser;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import org.apache.commons.net.ftp.FTPClientConfig;
import org.apache.commons.net.ftp.FTPFile;
import org.apache.commons.net.ftp.FTPListParseEngine;

public class VMSFTPEntryParser extends ConfigurableFTPFileEntryParserImpl {
    private static final String DEFAULT_DATE_FORMAT;
    private static final String REGEX;

    public VMSFTPEntryParser() {
    }

    public VMSFTPEntryParser(FTPClientConfig fTPClientConfig0) {
    }

    @Override  // org.apache.commons.net.ftp.parser.ConfigurableFTPFileEntryParserImpl
    protected FTPClientConfig getDefaultConfiguration() {
    }

    protected boolean isVersioning() {
        return false;
    }

    @Override  // org.apache.commons.net.ftp.FTPFileEntryParser
    public FTPFile parseFTPEntry(String s) {
    }

    @Deprecated
    public FTPFile[] parseFileList(InputStream inputStream0) throws IOException {
        FTPListParseEngine fTPListParseEngine0 = new FTPListParseEngine(this);
        fTPListParseEngine0.readServerList(inputStream0, null);
        return fTPListParseEngine0.getFiles();
    }

    @Override  // org.apache.commons.net.ftp.FTPFileEntryParserImpl
    public String readNextEntry(BufferedReader bufferedReader0) throws IOException {
        String s = bufferedReader0.readLine();
        StringBuilder stringBuilder0 = new StringBuilder();
        while(s != null) {
            if(!s.startsWith("Directory") && !s.startsWith("Total")) {
                stringBuilder0.append(s);
                if(s.trim().endsWith(")")) {
                    break;
                }
                s = bufferedReader0.readLine();
                continue;
            }
            s = bufferedReader0.readLine();
        }
        return stringBuilder0.length() == 0 ? null : stringBuilder0.toString();
    }
}


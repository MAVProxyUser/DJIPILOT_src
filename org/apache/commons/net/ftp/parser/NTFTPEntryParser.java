package org.apache.commons.net.ftp.parser;

import org.apache.commons.net.ftp.FTPClientConfig;
import org.apache.commons.net.ftp.FTPFile;

public class NTFTPEntryParser extends ConfigurableFTPFileEntryParserImpl {
    private static final String DEFAULT_DATE_FORMAT;
    private static final String DEFAULT_DATE_FORMAT2;
    private static final String REGEX;
    private final FTPTimestampParser timestampParser;

    public NTFTPEntryParser() {
    }

    public NTFTPEntryParser(FTPClientConfig fTPClientConfig0) {
    }

    @Override  // org.apache.commons.net.ftp.parser.ConfigurableFTPFileEntryParserImpl
    public FTPClientConfig getDefaultConfiguration() {
    }

    @Override  // org.apache.commons.net.ftp.FTPFileEntryParser
    public FTPFile parseFTPEntry(String s) {
    }
}


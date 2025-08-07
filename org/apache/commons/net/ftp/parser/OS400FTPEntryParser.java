package org.apache.commons.net.ftp.parser;

import org.apache.commons.net.ftp.FTPClientConfig;
import org.apache.commons.net.ftp.FTPFile;

public class OS400FTPEntryParser extends ConfigurableFTPFileEntryParserImpl {
    private static final String DEFAULT_DATE_FORMAT;
    private static final String REGEX;

    public OS400FTPEntryParser() {
    }

    public OS400FTPEntryParser(FTPClientConfig fTPClientConfig0) {
    }

    @Override  // org.apache.commons.net.ftp.parser.ConfigurableFTPFileEntryParserImpl
    protected FTPClientConfig getDefaultConfiguration() {
    }

    private boolean isNullOrEmpty(String s) {
    }

    @Override  // org.apache.commons.net.ftp.FTPFileEntryParser
    public FTPFile parseFTPEntry(String s) {
    }
}


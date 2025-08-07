package org.apache.commons.net.ftp.parser;

import org.apache.commons.net.ftp.FTPClientConfig;
import org.apache.commons.net.ftp.FTPFile;

public class NetwareFTPEntryParser extends ConfigurableFTPFileEntryParserImpl {
    private static final String DEFAULT_DATE_FORMAT;
    private static final String DEFAULT_RECENT_DATE_FORMAT;
    private static final String REGEX;

    public NetwareFTPEntryParser() {
    }

    public NetwareFTPEntryParser(FTPClientConfig fTPClientConfig0) {
    }

    @Override  // org.apache.commons.net.ftp.parser.ConfigurableFTPFileEntryParserImpl
    protected FTPClientConfig getDefaultConfiguration() {
    }

    @Override  // org.apache.commons.net.ftp.FTPFileEntryParser
    public FTPFile parseFTPEntry(String s) {
    }
}


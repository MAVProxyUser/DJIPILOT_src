package org.apache.commons.net.ftp.parser;

import java.util.List;
import java.util.ListIterator;
import org.apache.commons.net.ftp.FTPClientConfig;
import org.apache.commons.net.ftp.FTPFile;

public class UnixFTPEntryParser extends ConfigurableFTPFileEntryParserImpl {
    static final String DEFAULT_DATE_FORMAT;
    private static final String DEFAULT_DATE_FORMAT_JA;
    static final String DEFAULT_RECENT_DATE_FORMAT;
    private static final String DEFAULT_RECENT_DATE_FORMAT_JA;
    private static final String JA_DAY;
    private static final String JA_MONTH;
    private static final String JA_YEAR;
    public static final FTPClientConfig NUMERIC_DATE_CONFIG;
    static final String NUMERIC_DATE_FORMAT;
    private static final String REGEX;
    final boolean trimLeadingSpaces;

    static {
    }

    public UnixFTPEntryParser() {
    }

    public UnixFTPEntryParser(FTPClientConfig fTPClientConfig0) {
    }

    public UnixFTPEntryParser(FTPClientConfig fTPClientConfig0, boolean z) {
    }

    @Override  // org.apache.commons.net.ftp.parser.ConfigurableFTPFileEntryParserImpl
    protected FTPClientConfig getDefaultConfiguration() {
    }

    @Override  // org.apache.commons.net.ftp.FTPFileEntryParser
    public FTPFile parseFTPEntry(String s) {
    }

    @Override  // org.apache.commons.net.ftp.FTPFileEntryParserImpl
    public List preParse(List list0) {
        ListIterator listIterator0 = list0.listIterator();
        while(listIterator0.hasNext()) {
            if(!((String)listIterator0.next()).matches("^total \\d+$")) {
                continue;
            }
            listIterator0.remove();
        }
        return list0;
    }
}


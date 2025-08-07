package org.apache.commons.net.ftp.parser;

import java.util.List;
import java.util.regex.Pattern;
import org.apache.commons.net.ftp.FTPClientConfig;

public class VMSVersioningFTPEntryParser extends VMSFTPEntryParser {
    private static final String PRE_PARSE_REGEX;
    private final Pattern _preparse_pattern_;

    public VMSVersioningFTPEntryParser() {
    }

    public VMSVersioningFTPEntryParser(FTPClientConfig fTPClientConfig0) {
    }

    @Override  // org.apache.commons.net.ftp.parser.VMSFTPEntryParser
    protected boolean isVersioning() {
        return true;
    }

    @Override  // org.apache.commons.net.ftp.FTPFileEntryParserImpl
    public List preParse(List list0) {
    }
}


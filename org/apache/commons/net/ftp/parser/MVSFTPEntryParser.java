package org.apache.commons.net.ftp.parser;

import java.text.ParseException;
import java.util.List;
import org.apache.commons.net.ftp.FTPClientConfig;
import org.apache.commons.net.ftp.FTPFile;

public class MVSFTPEntryParser extends ConfigurableFTPFileEntryParserImpl {
    static final String DEFAULT_DATE_FORMAT;
    static final String FILE_LIST_REGEX;
    static final int FILE_LIST_TYPE;
    static final String JES_LEVEL_1_LIST_REGEX;
    static final int JES_LEVEL_1_LIST_TYPE;
    static final String JES_LEVEL_2_LIST_REGEX;
    static final int JES_LEVEL_2_LIST_TYPE;
    static final String MEMBER_LIST_REGEX;
    static final int MEMBER_LIST_TYPE;
    static final int UNIX_LIST_TYPE;
    static final int UNKNOWN_LIST_TYPE;
    private int isType;
    private UnixFTPEntryParser unixFTPEntryParser;

    @Override  // org.apache.commons.net.ftp.parser.ConfigurableFTPFileEntryParserImpl
    protected FTPClientConfig getDefaultConfiguration() {
    }

    @Override  // org.apache.commons.net.ftp.FTPFileEntryParser
    public FTPFile parseFTPEntry(String s) {
    }

    private boolean parseFileList(FTPFile fTPFile0, String s) {
    }

    private boolean parseJeslevel1List(FTPFile fTPFile0, String s) {
    }

    private boolean parseJeslevel2List(FTPFile fTPFile0, String s) {
    }

    private boolean parseMemberList(FTPFile fTPFile0, String s) {
        if(this.matches(s)) {
            fTPFile0.setRawListing(s);
            String s1 = this.group(1);
            StringBuilder stringBuilder0 = new StringBuilder();
            stringBuilder0.append(this.group(2));
            stringBuilder0.append(" ");
            stringBuilder0.append(this.group(3));
            fTPFile0.setName(s1);
            fTPFile0.setType(0);
            try {
                fTPFile0.setTimestamp(super.parseTimestamp(stringBuilder0.toString()));
                return true;
            }
            catch(ParseException parseException0) {
                parseException0.printStackTrace();
                return false;
            }
        }
        return false;
    }

    private boolean parseSimpleEntry(FTPFile fTPFile0, String s) {
        if(s != null && s.trim().length() > 0) {
            fTPFile0.setRawListing(s);
            fTPFile0.setName(s.split(" ")[0]);
            fTPFile0.setType(0);
            return true;
        }
        return false;
    }

    private boolean parseUnixList(FTPFile fTPFile0, String s) {
    }

    @Override  // org.apache.commons.net.ftp.FTPFileEntryParserImpl
    public List preParse(List list0) {
    }

    void setType(int v) {
    }
}


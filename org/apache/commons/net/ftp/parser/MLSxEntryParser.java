package org.apache.commons.net.ftp.parser;

import java.util.Calendar;
import java.util.HashMap;
import org.apache.commons.net.ftp.FTPFile;
import org.apache.commons.net.ftp.FTPFileEntryParserImpl;

public class MLSxEntryParser extends FTPFileEntryParserImpl {
    private static final MLSxEntryParser PARSER;
    private static final HashMap TYPE_TO_INT;
    private static int[] UNIX_GROUPS;
    private static int[][] UNIX_PERMS;

    static {
        MLSxEntryParser.PARSER = new MLSxEntryParser();
        MLSxEntryParser.TYPE_TO_INT = new HashMap();
        MLSxEntryParser.TYPE_TO_INT.put("file", Integer.valueOf(0));
        Integer integer0 = (int)1;
        MLSxEntryParser.TYPE_TO_INT.put("cdir", integer0);
        MLSxEntryParser.TYPE_TO_INT.put("pdir", integer0);
        MLSxEntryParser.TYPE_TO_INT.put("dir", integer0);
        MLSxEntryParser.UNIX_GROUPS = new int[]{0, 1, 2};
        MLSxEntryParser.UNIX_PERMS = new int[][]{new int[0], new int[]{2}, new int[]{1}, new int[]{2, 1}, new int[]{0}, new int[]{0, 2}, new int[]{0, 1}, new int[]{0, 1, 2}};
    }

    private void doUnixPerms(FTPFile fTPFile0, String s) {
    }

    public static MLSxEntryParser getInstance() {
    }

    public static FTPFile parseEntry(String s) {
        return MLSxEntryParser.PARSER.parseFTPEntry(s);
    }

    @Override  // org.apache.commons.net.ftp.FTPFileEntryParser
    public FTPFile parseFTPEntry(String s) {
    }

    public static Calendar parseGMTdateTime(String s) {
    }
}


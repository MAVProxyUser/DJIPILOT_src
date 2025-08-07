package org.apache.commons.net.ftp.parser;

import java.text.ParseException;
import java.util.Calendar;

public interface FTPTimestampParser {
    public static final String DEFAULT_RECENT_SDF;
    public static final String DEFAULT_SDF;

    Calendar parseTimestamp(String arg1) throws ParseException;
}


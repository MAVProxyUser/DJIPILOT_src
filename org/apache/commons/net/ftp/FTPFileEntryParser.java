package org.apache.commons.net.ftp;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.List;

public interface FTPFileEntryParser {
    FTPFile parseFTPEntry(String arg1);

    List preParse(List arg1);

    String readNextEntry(BufferedReader arg1) throws IOException;
}


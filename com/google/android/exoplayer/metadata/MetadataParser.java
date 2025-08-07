package com.google.android.exoplayer.metadata;

import java.io.IOException;

public interface MetadataParser {
    boolean canParse(String arg1);

    Object parse(byte[] arg1, int arg2) throws IOException;
}


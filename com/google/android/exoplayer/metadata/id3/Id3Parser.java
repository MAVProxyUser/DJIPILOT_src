package com.google.android.exoplayer.metadata.id3;

import com.google.android.exoplayer.ParserException;
import com.google.android.exoplayer.metadata.MetadataParser;
import com.google.android.exoplayer.util.ParsableByteArray;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.List;

public final class Id3Parser implements MetadataParser {
    private static final int ID3_TEXT_ENCODING_ISO_8859_1;
    private static final int ID3_TEXT_ENCODING_UTF_16;
    private static final int ID3_TEXT_ENCODING_UTF_16BE;
    private static final int ID3_TEXT_ENCODING_UTF_8;

    @Override  // com.google.android.exoplayer.metadata.MetadataParser
    public boolean canParse(String s) {
    }

    private static int delimiterLength(int v) {
    }

    private static String getCharsetName(int v) {
    }

    private static int indexOf(byte[] arr_b, int v, byte b) {
        while(v < arr_b.length) {
            if(arr_b[v] == b) {
                return v;
            }
            ++v;
        }
        return arr_b.length;
    }

    private static int indexOfEOS(byte[] arr_b, int v, int v1) {
    }

    @Override  // com.google.android.exoplayer.metadata.MetadataParser
    public Object parse(byte[] arr_b, int v) throws IOException {
    }

    public List parse(byte[] arr_b, int v) throws UnsupportedEncodingException, ParserException {
    }

    private static int parseId3Header(ParsableByteArray parsableByteArray0) throws ParserException {
    }
}


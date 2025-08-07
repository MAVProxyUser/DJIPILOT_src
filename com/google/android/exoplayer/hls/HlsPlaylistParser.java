package com.google.android.exoplayer.hls;

import com.google.android.exoplayer.ParserException;
import com.google.android.exoplayer.upstream.UriLoadable.Parser;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.util.Queue;
import java.util.regex.Pattern;

public final class HlsPlaylistParser implements Parser {
    static class LineIterator {
        private final Queue extraLines;
        private String next;
        private final BufferedReader reader;

        public LineIterator(Queue queue0, BufferedReader bufferedReader0) {
        }

        public boolean hasNext() throws IOException {
            if(this.next != null) {
                return true;
            }
            if(!this.extraLines.isEmpty()) {
                this.next = (String)this.extraLines.poll();
                return true;
            }
            do {
                String s = this.reader.readLine();
                this.next = s;
                if(s == null) {
                    return false;
                }
                this.next = this.next.trim();
            }
            while(this.next.isEmpty());
            return true;
        }

        public String next() throws IOException {
        }
    }

    private static final String AUDIO_TYPE;
    private static final String BANDWIDTH_ATTR;
    private static final Pattern BANDWIDTH_ATTR_REGEX;
    private static final Pattern BYTERANGE_REGEX;
    private static final String BYTERANGE_TAG;
    private static final String CLOSED_CAPTIONS_TYPE;
    private static final String CODECS_ATTR;
    private static final Pattern CODECS_ATTR_REGEX;
    private static final String DISCONTINUITY_SEQUENCE_TAG;
    private static final String DISCONTINUITY_TAG;
    private static final String ENDLIST_TAG;
    private static final String INSTREAM_ID_ATTR;
    private static final Pattern INSTREAM_ID_ATTR_REGEX;
    private static final String IV_ATTR;
    private static final Pattern IV_ATTR_REGEX;
    private static final String KEY_TAG;
    private static final String LANGUAGE_ATTR;
    private static final Pattern LANGUAGE_ATTR_REGEX;
    private static final Pattern MEDIA_DURATION_REGEX;
    private static final String MEDIA_DURATION_TAG;
    private static final Pattern MEDIA_SEQUENCE_REGEX;
    private static final String MEDIA_SEQUENCE_TAG;
    private static final String MEDIA_TAG;
    private static final String METHOD_AES128;
    private static final String METHOD_ATTR;
    private static final Pattern METHOD_ATTR_REGEX;
    private static final String METHOD_NONE;
    private static final String NAME_ATTR;
    private static final Pattern NAME_ATTR_REGEX;
    private static final String RESOLUTION_ATTR;
    private static final Pattern RESOLUTION_ATTR_REGEX;
    private static final String STREAM_INF_TAG;
    private static final String SUBTITLES_TYPE;
    private static final Pattern TARGET_DURATION_REGEX;
    private static final String TARGET_DURATION_TAG;
    private static final String TYPE_ATTR;
    private static final Pattern TYPE_ATTR_REGEX;
    private static final String URI_ATTR;
    private static final Pattern URI_ATTR_REGEX;
    private static final Pattern VERSION_REGEX;
    private static final String VERSION_TAG;
    private static final String VIDEO_TYPE;

    static {
    }

    public HlsPlaylist parse(String s, InputStream inputStream0) throws IOException, ParserException {
    }

    @Override  // com.google.android.exoplayer.upstream.UriLoadable$Parser
    public Object parse(String s, InputStream inputStream0) throws ParserException, IOException {
    }

    private static HlsMasterPlaylist parseMasterPlaylist(LineIterator hlsPlaylistParser$LineIterator0, String s) throws IOException {
    }

    private static HlsMediaPlaylist parseMediaPlaylist(LineIterator hlsPlaylistParser$LineIterator0, String s) throws IOException {
    }
}


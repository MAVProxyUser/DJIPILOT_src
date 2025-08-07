package com.google.android.exoplayer.extractor.ts;

import com.google.android.exoplayer.extractor.TrackOutput;
import com.google.android.exoplayer.text.eia608.Eia608Parser;
import com.google.android.exoplayer.util.ParsableByteArray;

final class SeiReader {
    private final TrackOutput output;

    public SeiReader(TrackOutput trackOutput0) {
    }

    public void consume(long v, ParsableByteArray parsableByteArray0) {
        int v5;
        while(parsableByteArray0.bytesLeft() > 1) {
            int v2 = 0;
            do {
                int v3 = parsableByteArray0.readUnsignedByte();
                v2 += v3;
            }
            while(v3 == 0xFF);
            for(int v1 = 0; true; v1 = v5) {
                int v4 = parsableByteArray0.readUnsignedByte();
                v5 = v1 + v4;
                if(v4 != 0xFF) {
                    break;
                }
            }
            if(Eia608Parser.isSeiMessageEia608(v2, v5, parsableByteArray0)) {
                this.output.sampleData(parsableByteArray0, v5);
                this.output.sampleMetadata(v, 1, v5, 0, null);
                continue;
            }
            parsableByteArray0.skipBytes(v5);
        }
    }
}


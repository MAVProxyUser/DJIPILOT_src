package com.drew.metadata.photoshop;

import com.drew.imaging.jpeg.JpegSegmentMetadataReader;
import com.drew.imaging.jpeg.JpegSegmentType;
import com.drew.lang.Charsets;
import com.drew.lang.SequentialReader;
import com.drew.metadata.Metadata;
import java.io.IOException;

public class DuckyReader implements JpegSegmentMetadataReader {
    private static final String huD;

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SequentialReader sequentialReader0, Metadata metadata0) {
        DuckyDirectory duckyDirectory0 = new DuckyDirectory();
        metadata0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(duckyDirectory0);
        try {
            while(true) {
            label_2:
                int v = sequentialReader0.CH();
                if(v == 0) {
                    return;
                }
                int v1 = sequentialReader0.CH();
                switch(v) {
                    case 1: {
                        goto label_8;
                    }
                    case 2: 
                    case 3: {
                        goto label_13;
                    }
                }
                duckyDirectory0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, sequentialReader0.getBytes(v1));
                goto label_2;
            label_8:
                if(v1 != 4) {
                    duckyDirectory0.pr("Unexpected length for the quality tag");
                    return;
                }
                duckyDirectory0.setInt(1, sequentialReader0.ccX());
                goto label_2;
            label_13:
                sequentialReader0.skip(4L);
                duckyDirectory0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, sequentialReader0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v1 - 4, Charsets.UTF_16BE));
            }
        }
        catch(IOException iOException0) {
            duckyDirectory0.pr(iOException0.getMessage());
        }
    }

    @Override  // com.drew.imaging.jpeg.JpegSegmentMetadataReader
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, Metadata metadata0, JpegSegmentType jpegSegmentType0) {
    }

    @Override  // com.drew.imaging.jpeg.JpegSegmentMetadataReader
    public Iterable ccu() {
    }
}


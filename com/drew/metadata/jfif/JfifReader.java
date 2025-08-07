package com.drew.metadata.jfif;

import com.drew.imaging.jpeg.JpegSegmentMetadataReader;
import com.drew.imaging.jpeg.JpegSegmentType;
import com.drew.lang.RandomAccessReader;
import com.drew.metadata.Metadata;
import com.drew.metadata.MetadataReader;
import java.io.IOException;

public class JfifReader implements JpegSegmentMetadataReader, MetadataReader {
    public static final String hrq;

    @Override  // com.drew.metadata.MetadataReader
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RandomAccessReader randomAccessReader0, Metadata metadata0) {
        JfifDirectory jfifDirectory0 = new JfifDirectory();
        metadata0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(jfifDirectory0);
        try {
            jfifDirectory0.setInt(5, randomAccessReader0.zr(5));
            jfifDirectory0.setInt(7, randomAccessReader0.zp(7));
            jfifDirectory0.setInt(8, randomAccessReader0.zr(8));
            jfifDirectory0.setInt(10, randomAccessReader0.zr(10));
            jfifDirectory0.setInt(12, randomAccessReader0.zp(12));
            jfifDirectory0.setInt(13, randomAccessReader0.zp(13));
        }
        catch(IOException iOException0) {
            jfifDirectory0.pr(iOException0.getMessage());
        }
    }

    @Override  // com.drew.imaging.jpeg.JpegSegmentMetadataReader
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, Metadata metadata0, JpegSegmentType jpegSegmentType0) {
    }

    @Override  // com.drew.imaging.jpeg.JpegSegmentMetadataReader
    public Iterable ccu() {
    }
}


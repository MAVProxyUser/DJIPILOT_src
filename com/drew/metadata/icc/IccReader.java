package com.drew.metadata.icc;

import com.drew.imaging.jpeg.JpegSegmentMetadataReader;
import com.drew.imaging.jpeg.JpegSegmentType;
import com.drew.lang.RandomAccessReader;
import com.drew.metadata.Directory;
import com.drew.metadata.Metadata;
import com.drew.metadata.MetadataReader;
import java.io.IOException;

public class IccReader implements JpegSegmentMetadataReader, MetadataReader {
    public static final String huD;

    public static String Ai(int v) {
        return new String(new byte[]{((byte)((0xFF000000 & v) >> 24)), ((byte)((0xFF0000 & v) >> 16)), ((byte)((0xFF00 & v) >> 8)), ((byte)(v & 0xFF))});
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Directory directory0, int v, RandomAccessReader randomAccessReader0) throws IOException {
        long v1 = randomAccessReader0.zu(v);
        if(v1 != 0L) {
            directory0.setLong(v, v1);
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Directory directory0, int v, RandomAccessReader randomAccessReader0) throws IOException {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Directory directory0, int v, RandomAccessReader randomAccessReader0) throws IOException {
        int v1 = randomAccessReader0.ee(v);
        if(v1 != 0) {
            directory0.setString(v, IccReader.Ai(v1));
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IccDirectory iccDirectory0, int v, RandomAccessReader randomAccessReader0) throws IOException {
    }

    @Override  // com.drew.metadata.MetadataReader
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RandomAccessReader randomAccessReader0, Metadata metadata0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RandomAccessReader randomAccessReader0, Metadata metadata0, Directory directory0) {
    }

    @Override  // com.drew.imaging.jpeg.JpegSegmentMetadataReader
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, Metadata metadata0, JpegSegmentType jpegSegmentType0) {
    }

    @Override  // com.drew.imaging.jpeg.JpegSegmentMetadataReader
    public Iterable ccu() {
    }
}


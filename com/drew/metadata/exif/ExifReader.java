package com.drew.metadata.exif;

import com.drew.imaging.jpeg.JpegSegmentMetadataReader;
import com.drew.imaging.jpeg.JpegSegmentType;
import com.drew.imaging.tiff.TiffProcessingException;
import com.drew.imaging.tiff.TiffReader;
import com.drew.lang.RandomAccessReader;
import com.drew.metadata.Directory;
import com.drew.metadata.Metadata;
import java.io.IOException;

public class ExifReader implements JpegSegmentMetadataReader {
    static final boolean $assertionsDisabled;
    public static final String huD;

    static {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RandomAccessReader randomAccessReader0, Metadata metadata0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RandomAccessReader randomAccessReader0, Metadata metadata0, int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RandomAccessReader randomAccessReader0, Metadata metadata0, int v, Directory directory0) {
        ExifTiffHandler exifTiffHandler0 = new ExifTiffHandler(metadata0, directory0);
        try {
            new TiffReader().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(randomAccessReader0, exifTiffHandler0, v);
        }
        catch(TiffProcessingException tiffProcessingException0) {
            exifTiffHandler0.po("Exception processing TIFF data: " + tiffProcessingException0.getMessage());
            tiffProcessingException0.printStackTrace(System.err);
        }
        catch(IOException iOException0) {
            exifTiffHandler0.po("Exception processing TIFF data: " + iOException0.getMessage());
            iOException0.printStackTrace(System.err);
        }
    }

    @Override  // com.drew.imaging.jpeg.JpegSegmentMetadataReader
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, Metadata metadata0, JpegSegmentType jpegSegmentType0) {
    }

    @Override  // com.drew.imaging.jpeg.JpegSegmentMetadataReader
    public Iterable ccu() {
    }
}


package com.drew.imaging.png;

import com.drew.metadata.Metadata;
import com.drew.metadata.file.FileMetadataReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.Set;

public class PngMetadataReader {
    private static Set hpP;
    private static Charset hpQ;

    static {
    }

    public static Metadata Kk(File file0) throws PngProcessingException, IOException {
        Metadata metadata0;
        FileInputStream fileInputStream0 = new FileInputStream(file0);
        try {
            metadata0 = PngMetadataReader.Wwwwwwwwwwwwwwwww(fileInputStream0);
        }
        catch(Throwable throwable0) {
            fileInputStream0.close();
            throw throwable0;
        }
        fileInputStream0.close();
        new FileMetadataReader().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(file0, metadata0);
        return metadata0;
    }

    public static Metadata Wwwwwwwwwwwwwwwww(InputStream inputStream0) throws PngProcessingException, IOException {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Metadata metadata0, PngChunk pngChunk0) throws PngProcessingException, IOException {
    }
}


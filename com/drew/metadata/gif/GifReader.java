package com.drew.metadata.gif;

import com.drew.lang.ByteArrayReader;
import com.drew.lang.Charsets;
import com.drew.lang.SequentialReader;
import com.drew.metadata.Directory;
import com.drew.metadata.ErrorDirectory;
import com.drew.metadata.Metadata;
import com.drew.metadata.icc.IccReader;
import com.drew.metadata.xmp.XmpReader;
import java.io.IOException;

public class GifReader {
    private static final String hNA;
    private static final String hNB;

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SequentialReader sequentialReader0) throws IOException {
    }

    private static byte[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SequentialReader sequentialReader0, int v) throws IOException {
    }

    private static GifControlDirectory Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SequentialReader sequentialReader0, int v) throws IOException {
        GifControlDirectory gifControlDirectory0 = new GifControlDirectory();
        int v1 = sequentialReader0.CI();
        gifControlDirectory0.setObject(2, DisposalMethod.typeOf(v1 >> 2 & 7));
        boolean z = false;
        gifControlDirectory0.setBoolean(3, (v1 & 2) >> 1 == 1);
        if((v1 & 1) == 1) {
            z = true;
        }
        gifControlDirectory0.setBoolean(4, z);
        gifControlDirectory0.setInt(1, sequentialReader0.CH());
        gifControlDirectory0.setInt(5, sequentialReader0.CI());
        sequentialReader0.skip(1L);
        return gifControlDirectory0;
    }

    private static byte[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SequentialReader sequentialReader0) throws IOException {
    }

    private static GifCommentDirectory Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SequentialReader sequentialReader0, int v) throws IOException {
    }

    private static GifImageDirectory Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SequentialReader sequentialReader0) throws IOException {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SequentialReader sequentialReader0, Metadata metadata0) throws IOException {
    }

    private static Directory Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SequentialReader sequentialReader0, int v) throws IOException {
        if(v != 12) {
            return new ErrorDirectory(String.format("Invalid GIF plain text block size. Expected 12, got %d.", v));
        }
        sequentialReader0.skip(12L);
        GifReader.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(sequentialReader0);
        return null;
    }

    private static GifHeaderDirectory Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SequentialReader sequentialReader0) throws IOException {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SequentialReader sequentialReader0, int v, Metadata metadata0) throws IOException {
        if(v != 11) {
            metadata0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new ErrorDirectory(String.format("Invalid GIF application extension block size. Expected 11, got %d.", v)));
            return;
        }
        String s = sequentialReader0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(11, Charsets.UTF_8);
        if(s.equals("XMP DataXMP")) {
            byte[] arr_b = GifReader.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(sequentialReader0);
            new XmpReader().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_b, 0, arr_b.length - 0x101, metadata0, null);
            return;
        }
        if(s.equals("ICCRGBG1012")) {
            byte[] arr_b1 = GifReader.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(sequentialReader0, sequentialReader0.getByte());
            if(arr_b1.length != 0) {
                new IccReader().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new ByteArrayReader(arr_b1), metadata0);
                return;
            }
        }
        else {
            if(s.equals("NETSCAPE2.0")) {
                sequentialReader0.skip(2L);
                int v1 = sequentialReader0.CH();
                sequentialReader0.skip(1L);
                GifAnimationDirectory gifAnimationDirectory0 = new GifAnimationDirectory();
                gifAnimationDirectory0.setInt(1, v1);
                metadata0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(gifAnimationDirectory0);
                return;
            }
            GifReader.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(sequentialReader0);
        }
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SequentialReader sequentialReader0, Metadata metadata0) {
    }
}


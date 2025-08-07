package com.drew.metadata.bmp;

import com.drew.lang.SequentialReader;
import com.drew.metadata.Metadata;
import java.io.IOException;

public class BmpReader {
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SequentialReader sequentialReader0, Metadata metadata0) {
        BmpHeaderDirectory bmpHeaderDirectory0 = new BmpHeaderDirectory();
        metadata0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(bmpHeaderDirectory0);
        sequentialReader0.na(false);
        try {
            if(sequentialReader0.CH() != 0x4D42) {
                bmpHeaderDirectory0.pr("Invalid BMP magic number");
                return;
            }
            sequentialReader0.skip(12L);
            int v = sequentialReader0.ccX();
            bmpHeaderDirectory0.setInt(-1, v);
            if(v == 40) {
                bmpHeaderDirectory0.setInt(2, sequentialReader0.ccX());
                bmpHeaderDirectory0.setInt(1, sequentialReader0.ccX());
                bmpHeaderDirectory0.setInt(3, sequentialReader0.ccV());
                bmpHeaderDirectory0.setInt(4, sequentialReader0.ccV());
                bmpHeaderDirectory0.setInt(5, sequentialReader0.ccX());
                sequentialReader0.skip(4L);
                bmpHeaderDirectory0.setInt(6, sequentialReader0.ccX());
                bmpHeaderDirectory0.setInt(7, sequentialReader0.ccX());
                bmpHeaderDirectory0.setInt(8, sequentialReader0.ccX());
                bmpHeaderDirectory0.setInt(9, sequentialReader0.ccX());
                return;
            }
            if(v == 12) {
                bmpHeaderDirectory0.setInt(2, sequentialReader0.ccV());
                bmpHeaderDirectory0.setInt(1, sequentialReader0.ccV());
                bmpHeaderDirectory0.setInt(3, sequentialReader0.ccV());
                bmpHeaderDirectory0.setInt(4, sequentialReader0.ccV());
                return;
            }
            bmpHeaderDirectory0.pr("Unexpected DIB header size: " + v);
        }
        catch(IOException unused_ex) {
            bmpHeaderDirectory0.pr("Unable to read BMP header");
        }
    }
}


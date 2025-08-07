package com.drew.metadata.exif;

import com.drew.imaging.jpeg.JpegMetadataReader;
import com.drew.imaging.jpeg.JpegProcessingException;
import com.drew.imaging.tiff.TiffProcessingException;
import com.drew.imaging.tiff.TiffReader;
import com.drew.lang.Charsets;
import com.drew.lang.RandomAccessReader;
import com.drew.lang.SequentialByteArrayReader;
import com.drew.metadata.Directory;
import com.drew.metadata.Metadata;
import com.drew.metadata.exif.makernotes.KodakMakernoteDirectory;
import com.drew.metadata.exif.makernotes.OlympusCameraSettingsMakernoteDirectory;
import com.drew.metadata.exif.makernotes.OlympusEquipmentMakernoteDirectory;
import com.drew.metadata.exif.makernotes.OlympusFocusInfoMakernoteDirectory;
import com.drew.metadata.exif.makernotes.OlympusImageProcessingMakernoteDirectory;
import com.drew.metadata.exif.makernotes.OlympusMakernoteDirectory;
import com.drew.metadata.exif.makernotes.OlympusRawDevelopment2MakernoteDirectory;
import com.drew.metadata.exif.makernotes.OlympusRawDevelopmentMakernoteDirectory;
import com.drew.metadata.exif.makernotes.OlympusRawInfoMakernoteDirectory;
import com.drew.metadata.exif.makernotes.ReconyxHyperFireMakernoteDirectory;
import com.drew.metadata.exif.makernotes.ReconyxUltraFireMakernoteDirectory;
import com.drew.metadata.iptc.IptcReader;
import com.drew.metadata.tiff.DirectoryTiffHandler;
import com.drew.metadata.xmp.XmpReader;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Set;

public class ExifTiffHandler extends DirectoryTiffHandler {
    public ExifTiffHandler(Metadata metadata0, Directory directory0) {
    }

    private static Boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Directory directory0, int v) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Directory directory0, int v, RandomAccessReader randomAccessReader0, int v1, Boolean boolean0, int v2) throws IOException {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PrintIMDirectory printIMDirectory0, int v, RandomAccessReader randomAccessReader0, int v1) throws IOException {
        Boolean boolean1;
        int v3;
        if(v1 == 0) {
            printIMDirectory0.pr("Empty PrintIM data");
            return;
        }
        if(v1 <= 15) {
            printIMDirectory0.pr("Bad PrintIM data");
            return;
        }
        String s = randomAccessReader0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, 12, Charsets.UTF_8);
        if(!s.startsWith("PrintIM")) {
            printIMDirectory0.pr("Invalid PrintIM header");
            return;
        }
        int v2 = randomAccessReader0.zr(v + 14);
        if(v1 < v2 * 6 + 16) {
            Boolean boolean0 = Boolean.valueOf(randomAccessReader0.ccT());
            randomAccessReader0.na(((boolean)(randomAccessReader0.ccT() ^ 1)));
            v3 = randomAccessReader0.zr(v + 14);
            if(v1 < v3 * 6 + 16) {
                printIMDirectory0.pr("Bad PrintIM size");
                return;
            }
            boolean1 = boolean0;
        }
        else {
            boolean1 = null;
            v3 = v2;
        }
        printIMDirectory0.setObject(0, s.substring(8, 12));
        for(int v4 = 0; v4 < v3; ++v4) {
            int v5 = v + 16 + v4 * 6;
            printIMDirectory0.setObject(randomAccessReader0.zr(v5), Long.valueOf(randomAccessReader0.zt(v5 + 2)));
        }
        if(boolean1 != null) {
            randomAccessReader0.na(boolean1.booleanValue());
        }
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(KodakMakernoteDirectory kodakMakernoteDirectory0, int v, RandomAccessReader randomAccessReader0) {
        try {
            kodakMakernoteDirectory0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(0, randomAccessReader0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v + 8, 8, Charsets.UTF_8));
            kodakMakernoteDirectory0.setInt(9, randomAccessReader0.zp(v + 17));
            kodakMakernoteDirectory0.setInt(10, randomAccessReader0.zp(v + 18));
            kodakMakernoteDirectory0.setInt(12, randomAccessReader0.zr(v + 20));
            kodakMakernoteDirectory0.setInt(14, randomAccessReader0.zr(v + 22));
            kodakMakernoteDirectory0.setInt(16, randomAccessReader0.zr(v + 24));
            kodakMakernoteDirectory0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(18, randomAccessReader0.aJ(v + 26, 2));
            kodakMakernoteDirectory0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(20, randomAccessReader0.aJ(v + 28, 4));
            kodakMakernoteDirectory0.setInt(24, randomAccessReader0.zr(v + 0x20));
            kodakMakernoteDirectory0.setInt(27, randomAccessReader0.zp(v + 35));
            kodakMakernoteDirectory0.setInt(28, randomAccessReader0.zp(v + 36));
            kodakMakernoteDirectory0.setInt(29, randomAccessReader0.zp(v + 37));
            kodakMakernoteDirectory0.setInt(30, randomAccessReader0.zr(v + 38));
            kodakMakernoteDirectory0.setLong(0x20, randomAccessReader0.zt(v + 40));
            kodakMakernoteDirectory0.setInt(36, randomAccessReader0.ef(v + 44));
            kodakMakernoteDirectory0.setInt(56, randomAccessReader0.zp(v + 0x40));
            kodakMakernoteDirectory0.setInt(0x40, randomAccessReader0.zp(v + 72));
            kodakMakernoteDirectory0.setInt(92, randomAccessReader0.zp(v + 100));
            kodakMakernoteDirectory0.setInt(93, randomAccessReader0.zp(v + 101));
            kodakMakernoteDirectory0.setInt(94, randomAccessReader0.zr(v + 102));
            kodakMakernoteDirectory0.setInt(0x60, randomAccessReader0.zr(v + 104));
            kodakMakernoteDirectory0.setInt(98, randomAccessReader0.zr(v + 106));
            kodakMakernoteDirectory0.setInt(100, randomAccessReader0.zr(v + 108));
            kodakMakernoteDirectory0.setInt(102, randomAccessReader0.zr(v + 110));
            kodakMakernoteDirectory0.setInt(104, randomAccessReader0.zr(v + 0x70));
            kodakMakernoteDirectory0.setInt(107, randomAccessReader0.zq(v + 0x73));
        }
        catch(IOException iOException0) {
            kodakMakernoteDirectory0.pr("Error processing Kodak makernote data: " + iOException0.getMessage());
        }
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ReconyxHyperFireMakernoteDirectory reconyxHyperFireMakernoteDirectory0, int v, RandomAccessReader randomAccessReader0) throws IOException {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ReconyxUltraFireMakernoteDirectory reconyxUltraFireMakernoteDirectory0, int v, RandomAccessReader randomAccessReader0) throws IOException {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Set set0, int v1, RandomAccessReader randomAccessReader0) throws IOException {
    }

    @Override  // com.drew.imaging.tiff.TiffHandler
    public Long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, long v2) {
    }

    @Override  // com.drew.imaging.tiff.TiffHandler
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Set set0, int v1, RandomAccessReader randomAccessReader0, int v2, int v3) throws IOException {
        Boolean boolean0 = Boolean.valueOf(false);
        if(v2 == 0) {
            if(this.hTn.zz(0)) {
                return false;
            }
            if(v3 == 0) {
                return true;
            }
        }
        if(v2 == 37500 && ((this.hTn instanceof ExifSubIFDDirectory))) {
            return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, set0, v1, randomAccessReader0);
        }
        if(v2 == 0x83BB && ((this.hTn instanceof ExifIFD0Directory))) {
            if(randomAccessReader0.zq(v) == 28) {
                byte[] arr_b = randomAccessReader0.aJ(v, v3);
                new IptcReader().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new SequentialByteArrayReader(arr_b), this.hTo, ((long)arr_b.length), this.hTn);
                return true;
            }
            return false;
        }
        if(v2 == 700 && ((this.hTn instanceof ExifIFD0Directory))) {
            new XmpReader().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(randomAccessReader0.aK(v, v3), this.hTo, this.hTn);
            return true;
        }
        if(ExifTiffHandler.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.hTn, v2).booleanValue()) {
            PrintIMDirectory printIMDirectory0 = new PrintIMDirectory();
            printIMDirectory0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.hTn);
            this.hTo.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(printIMDirectory0);
            ExifTiffHandler.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(printIMDirectory0, v, randomAccessReader0, v3);
            return true;
        }
        if((this.hTn instanceof OlympusMakernoteDirectory)) {
            switch(v2) {
                case 0x2010: {
                    this.Kkkkkkkkkkkkkkkkkk(OlympusEquipmentMakernoteDirectory.class);
                    TiffReader.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, randomAccessReader0, set0, v, v1);
                    return true;
                }
                case 0x2020: {
                    this.Kkkkkkkkkkkkkkkkkk(OlympusCameraSettingsMakernoteDirectory.class);
                    TiffReader.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, randomAccessReader0, set0, v, v1);
                    return true;
                }
                case 0x2030: {
                    this.Kkkkkkkkkkkkkkkkkk(OlympusRawDevelopmentMakernoteDirectory.class);
                    TiffReader.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, randomAccessReader0, set0, v, v1);
                    return true;
                }
                case 0x2031: {
                    this.Kkkkkkkkkkkkkkkkkk(OlympusRawDevelopment2MakernoteDirectory.class);
                    TiffReader.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, randomAccessReader0, set0, v, v1);
                    return true;
                }
                case 0x2040: {
                    this.Kkkkkkkkkkkkkkkkkk(OlympusImageProcessingMakernoteDirectory.class);
                    TiffReader.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, randomAccessReader0, set0, v, v1);
                    return true;
                }
                case 0x2050: {
                    this.Kkkkkkkkkkkkkkkkkk(OlympusFocusInfoMakernoteDirectory.class);
                    TiffReader.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, randomAccessReader0, set0, v, v1);
                    return true;
                }
                case 0x3000: {
                    this.Kkkkkkkkkkkkkkkkkk(OlympusRawInfoMakernoteDirectory.class);
                    TiffReader.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, randomAccessReader0, set0, v, v1);
                    return true;
                }
                case 0x4000: {
                    break;
                }
                default: {
                    goto label_50;
                }
            }
            this.Kkkkkkkkkkkkkkkkkk(OlympusMakernoteDirectory.class);
            TiffReader.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, randomAccessReader0, set0, v, v1);
            return true;
        }
    label_50:
        if((this.hTn instanceof PanasonicRawIFD0Directory)) {
            switch(v2) {
                case 19: {
                    PanasonicRawWbInfoDirectory panasonicRawWbInfoDirectory0 = new PanasonicRawWbInfoDirectory();
                    panasonicRawWbInfoDirectory0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.hTn);
                    this.hTo.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(panasonicRawWbInfoDirectory0);
                    ExifTiffHandler.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(panasonicRawWbInfoDirectory0, v, randomAccessReader0, v3, boolean0, 2);
                    return true;
                }
                case 39: {
                    PanasonicRawWbInfo2Directory panasonicRawWbInfo2Directory0 = new PanasonicRawWbInfo2Directory();
                    panasonicRawWbInfo2Directory0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.hTn);
                    this.hTo.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(panasonicRawWbInfo2Directory0);
                    ExifTiffHandler.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(panasonicRawWbInfo2Directory0, v, randomAccessReader0, v3, boolean0, 3);
                    return true;
                }
                case 281: {
                    break;
                }
                default: {
                    goto label_68;
                }
            }
            PanasonicRawDistortionDirectory panasonicRawDistortionDirectory0 = new PanasonicRawDistortionDirectory();
            panasonicRawDistortionDirectory0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.hTn);
            this.hTo.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(panasonicRawDistortionDirectory0);
            ExifTiffHandler.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(panasonicRawDistortionDirectory0, v, randomAccessReader0, v3, Boolean.valueOf(true), 1);
            return true;
        }
    label_68:
        if(v2 == 46 && ((this.hTn instanceof PanasonicRawIFD0Directory))) {
            ByteArrayInputStream byteArrayInputStream0 = new ByteArrayInputStream(randomAccessReader0.aJ(v, v3));
            try {
                for(Object object0: JpegMetadataReader.Wwwwwwwwwwwwwwwww(byteArrayInputStream0).cdk()) {
                    ((Directory)object0).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.hTn);
                    this.hTo.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((Directory)object0));
                }
            }
            catch(JpegProcessingException jpegProcessingException0) {
                this.hTn.pr("Error processing JpgFromRaw: " + jpegProcessingException0.getMessage());
                return false;
            }
            catch(IOException iOException0) {
                this.hTn.pr("Error reading JpgFromRaw: " + iOException0.getMessage());
                return false;
            }
            return true;
        }
        return false;
    }

    @Override  // com.drew.imaging.tiff.TiffHandler
    public boolean ccO() {
        if(!(this.hTn instanceof ExifIFD0Directory) && !(this.hTn instanceof ExifImageDirectory)) {
            return (this.hTn instanceof ExifThumbnailDirectory);
        }
        if(this.hTn.zz(297)) {
            this.Kkkkkkkkkkkkkkkkkk(ExifImageDirectory.class);
            return true;
        }
        this.Kkkkkkkkkkkkkkkkkk(ExifThumbnailDirectory.class);
        return true;
    }

    @Override  // com.drew.imaging.tiff.TiffHandler
    public void zk(int v) throws TiffProcessingException {
        switch(v) {
            case 85: {
                this.Kkkkkkkkkkkkkkkkkk(PanasonicRawIFD0Directory.class);
                return;
            }
            case 42: 
            case 20306: 
            case 21330: {
                this.Kkkkkkkkkkkkkkkkkk(ExifIFD0Directory.class);
                return;
            }
            default: {
                throw new TiffProcessingException(String.format("Unexpected TIFF marker: 0x%X", v));
            }
        }
    }

    @Override  // com.drew.imaging.tiff.TiffHandler
    public boolean zl(int v) {
    }
}


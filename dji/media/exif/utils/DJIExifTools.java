package dji.media.exif.utils;

import android.graphics.BitmapFactory.Options;
import android.graphics.BitmapFactory;
import android.media.ExifInterface;
import dji.thirdparty.sanselan.ImageReadException;
import dji.thirdparty.sanselan.ImageWriteException;
import dji.thirdparty.sanselan.formats.jpeg.exifRewrite.ExifRewriter;
import dji.thirdparty.sanselan.formats.tiff.constants.ExifTagConstants;
import dji.thirdparty.sanselan.formats.tiff.write.TiffOutputDirectory;
import dji.thirdparty.sanselan.formats.tiff.write.TiffOutputField;
import dji.thirdparty.sanselan.formats.tiff.write.TiffOutputSet;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class DJIExifTools {
    private static TiffOutputSet Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, int v) throws IOException, ImageReadException, ImageWriteException {
    }

    private static TiffOutputDirectory Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TiffOutputSet tiffOutputSet0, TiffOutputDirectory tiffOutputDirectory0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, Float float0, String s, Integer integer0, Integer integer1, Integer integer2, String s1, String s2) {
        try {
            ExifInterface exifInterface0 = new ExifInterface(file0.getAbsolutePath());
            exifInterface0.setAttribute("ExposureTime", s);
            exifInterface0.saveAttributes();
        }
        catch(IOException iOException0) {
            iOException0.printStackTrace();
        }
        BitmapFactory.Options bitmapFactory$Options0 = new BitmapFactory.Options();
        bitmapFactory$Options0.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(file0.getAbsolutePath(), bitmapFactory$Options0);
        HashMap hashMap0 = new HashMap();
        hashMap0.put(ExifTagConstants.EXIF_TAG_EXIF_IMAGE_WIDTH, Integer.valueOf(bitmapFactory$Options0.outWidth));
        hashMap0.put(ExifTagConstants.EXIF_TAG_EXIF_IMAGE_LENGTH, Integer.valueOf(bitmapFactory$Options0.outHeight));
        hashMap0.put(ExifTagConstants.EXIF_TAG_EXPOSURE_MODE, integer0);
        hashMap0.put(ExifTagConstants.EXIF_TAG_WHITE_BALANCE_1, integer1);
        hashMap0.put(ExifTagConstants.EXIF_TAG_ISO, integer2);
        hashMap0.put(ExifTagConstants.EXIF_TAG_FNUMBER, float0);
        hashMap0.put(ExifTagConstants.EXIF_TAG_MODEL, s1);
        hashMap0.put(ExifTagConstants.EXIF_TAG_DATE_TIME_ORIGINAL, s2);
        hashMap0.put(ExifTagConstants.EXIF_TAG_CREATE_DATE, s2);
        DJIExifTools.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(file0, hashMap0);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, HashMap hashMap0) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, File file1, List list0) {
        BufferedOutputStream bufferedOutputStream0;
        TiffOutputSet tiffOutputSet1;
        TiffOutputSet tiffOutputSet0;
        File file2;
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append(file1.getAbsolutePath());
        stringBuilder0.append(".tmp");
        BitmapFactory.Options bitmapFactory$Options0 = new BitmapFactory.Options();
        bitmapFactory$Options0.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(file1.getAbsolutePath(), bitmapFactory$Options0);
        OutputStream outputStream0 = null;
        try {
            file2 = new File(stringBuilder0.toString());
        }
        catch(ImageReadException imageReadException0) {
            file2 = null;
            goto label_66;
        }
        catch(ImageWriteException imageWriteException0) {
            file2 = null;
            goto label_79;
        }
        catch(IOException iOException0) {
            file2 = null;
            goto label_92;
        }
        catch(Throwable throwable0) {
            file2 = null;
            goto label_108;
        }
        try {
            tiffOutputSet0 = DJIExifTools.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(file0, 73);
            tiffOutputSet1 = DJIExifTools.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(file1, tiffOutputSet0.byteOrder);
        }
        catch(ImageReadException imageReadException0) {
            goto label_66;
        }
        catch(ImageWriteException imageWriteException0) {
            goto label_79;
        }
        catch(IOException iOException0) {
            goto label_92;
        }
        catch(Throwable throwable0) {
            goto label_108;
        }
        if(tiffOutputSet0.byteOrder != tiffOutputSet1.byteOrder) {
            if(file2.exists()) {
                file2.delete();
            }
            return false;
        }
        try {
            tiffOutputSet1.getOrCreateExifDirectory();
            List list1 = tiffOutputSet0.getDirectories();
            for(int v = 0; v < list1.size(); ++v) {
                TiffOutputDirectory tiffOutputDirectory0 = (TiffOutputDirectory)list1.get(v);
                TiffOutputDirectory tiffOutputDirectory1 = DJIExifTools.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(tiffOutputSet1, tiffOutputDirectory0);
                if(tiffOutputDirectory1 != null) {
                    tiffOutputDirectory1.add(TiffOutputField.create(ExifTagConstants.EXIF_TAG_EXIF_IMAGE_WIDTH, tiffOutputSet0.byteOrder, Integer.valueOf(bitmapFactory$Options0.outWidth)));
                    tiffOutputDirectory1.add(TiffOutputField.create(ExifTagConstants.EXIF_TAG_EXIF_IMAGE_LENGTH, tiffOutputSet0.byteOrder, Integer.valueOf(bitmapFactory$Options0.outHeight)));
                    ArrayList arrayList0 = tiffOutputDirectory0.getFields();
                    for(int v1 = 0; v1 < arrayList0.size(); ++v1) {
                        TiffOutputField tiffOutputField0 = (TiffOutputField)arrayList0.get(v1);
                        if(list0 != null && (list0.contains(tiffOutputField0.tagInfo))) {
                            tiffOutputDirectory1.removeField(tiffOutputField0.tagInfo);
                        }
                        else {
                            tiffOutputDirectory1.removeField(tiffOutputField0.tagInfo);
                            tiffOutputDirectory1.add(tiffOutputField0);
                        }
                    }
                }
            }
            bufferedOutputStream0 = new BufferedOutputStream(new FileOutputStream(file2));
            goto label_57;
        }
        catch(ImageReadException imageReadException0) {
        }
        catch(ImageWriteException imageWriteException0) {
            goto label_79;
        }
        catch(IOException iOException0) {
            goto label_92;
        }
        catch(Throwable throwable0) {
            goto label_108;
        }
        goto label_66;
        try {
        label_57:
            new ExifRewriter().updateExifMetadataLossless(file1, bufferedOutputStream0, tiffOutputSet1);
            bufferedOutputStream0.close();
            if(file1.delete()) {
                file2.renameTo(file1);
            }
            goto label_115;
        }
        catch(ImageReadException imageReadException1) {
        }
        catch(ImageWriteException imageWriteException1) {
            goto label_76;
        }
        catch(IOException iOException1) {
            goto label_89;
        }
        catch(Throwable throwable1) {
            goto label_105;
        }
        outputStream0 = bufferedOutputStream0;
        imageReadException0 = imageReadException1;
        try {
        label_66:
            imageReadException0.printStackTrace();
        }
        catch(Throwable throwable0) {
            goto label_108;
        }
        if(outputStream0 != null) {
            try {
                outputStream0.close();
            }
            catch(IOException unused_ex) {
            }
        }
        if(file2 == null) {
        }
        else if(file2.exists()) {
            file2.delete();
            return false;
        label_76:
            outputStream0 = bufferedOutputStream0;
            imageWriteException0 = imageWriteException1;
            try {
            label_79:
                imageWriteException0.printStackTrace();
            }
            catch(Throwable throwable0) {
                goto label_108;
            }
            if(outputStream0 != null) {
                try {
                    outputStream0.close();
                }
                catch(IOException unused_ex) {
                }
            }
            if(file2 == null) {
                return false;
            }
            if(!file2.exists()) {
                return false;
            }
            file2.delete();
            return false;
        label_89:
            outputStream0 = bufferedOutputStream0;
            iOException0 = iOException1;
            try {
            label_92:
                iOException0.printStackTrace();
            }
            catch(Throwable throwable0) {
                goto label_108;
            }
            if(outputStream0 != null) {
                try {
                    outputStream0.close();
                }
                catch(IOException unused_ex) {
                }
            }
            if(file2 != null && (file2.exists())) {
                file2.delete();
            }
        }
        return false;
    label_105:
        outputStream0 = bufferedOutputStream0;
        throwable0 = throwable1;
    label_108:
        if(outputStream0 != null) {
            try {
                outputStream0.close();
            }
            catch(IOException unused_ex) {
            }
        }
        if(file2 != null && (file2.exists())) {
            file2.delete();
        }
        throw throwable0;
        try {
        label_115:
            bufferedOutputStream0.close();
        }
        catch(IOException unused_ex) {
        }
        if(file2.exists()) {
            file2.delete();
        }
        return true;
    }
}


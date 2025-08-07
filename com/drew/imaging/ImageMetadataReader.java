package com.drew.imaging;

import com.drew.lang.StringUtil;
import com.drew.metadata.Directory;
import com.drew.metadata.Metadata;
import com.drew.metadata.MetadataException;
import com.drew.metadata.Tag;
import com.drew.metadata.exif.ExifIFD0Directory;
import com.drew.metadata.file.FileMetadataReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

public class ImageMetadataReader {
    public static Metadata Kk(File file0) throws ImageProcessingException, IOException {
        Metadata metadata0;
        FileInputStream fileInputStream0 = new FileInputStream(file0);
        try {
            metadata0 = ImageMetadataReader.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(fileInputStream0, file0.length());
        }
        catch(Throwable throwable0) {
            fileInputStream0.close();
            throw throwable0;
        }
        fileInputStream0.close();
        new FileMetadataReader().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(file0, metadata0);
        return metadata0;
    }

    public static Metadata Wwwwwwwwwwwwwwwww(InputStream inputStream0) throws ImageProcessingException, IOException {
        return ImageMetadataReader.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(inputStream0, -1L);
    }

    public static Metadata Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InputStream inputStream0, long v) throws ImageProcessingException, IOException {
    }

    public static void main(String[] arr_s) throws MetadataException, IOException {
        Iterator iterator3;
        ArrayList arrayList0 = new ArrayList(Arrays.asList(arr_s));
        boolean z = arrayList0.remove("-markdown");
        boolean z1 = arrayList0.remove("-hex");
        if(arrayList0.size() < 1) {
            String s = ImageMetadataReader.class.getPackage().getImplementationVersion();
            System.out.println("metadata-extractor version " + s);
            System.out.println();
            PrintStream printStream0 = System.out;
            Object[] arr_object = new Object[1];
            if(s == null) {
                s = "a.b.c";
            }
            arr_object[0] = s;
            printStream0.println(String.format("Usage: java -jar metadata-extractor-%s.jar <filename> [<filename>] [-thumb] [-markdown] [-hex]", arr_object));
            System.exit(1);
        }
        Iterator iterator0 = arrayList0.iterator();
    label_15:
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            String s1 = (String)object0;
            long v = System.nanoTime();
            File file0 = new File(s1);
            if(!z && arrayList0.size() > 1) {
                System.out.printf("\n***** PROCESSING: %s%n%n", new Object[]{s1});
            }
            Metadata metadata0 = null;
            try {
                metadata0 = ImageMetadataReader.Kk(file0);
            }
            catch(Exception exception0) {
                exception0.printStackTrace(System.err);
                System.exit(1);
            }
            long v1 = System.nanoTime() - v;
            if(!z) {
                System.out.printf("Processed %.3f MB file in %.2f ms%n%n", new Object[]{((double)(((double)file0.length()) / 1048576.0)), ((double)(((double)v1) / 1000000.0))});
            }
            if(z) {
                String s2 = file0.getName();
                String s3 = StringUtil.pp(s1);
                ExifIFD0Directory exifIFD0Directory0 = (ExifIFD0Directory)metadata0.Kkkkkkkkkkkkkkkkkkkk(ExifIFD0Directory.class);
                String s4 = "";
                String s5 = exifIFD0Directory0 == null ? "" : exifIFD0Directory0.getString(0x10F);
                if(exifIFD0Directory0 != null) {
                    s4 = exifIFD0Directory0.getString(0x110);
                }
                System.out.println();
                System.out.println("---");
                System.out.println();
                System.out.printf("# %s - %s%n", new Object[]{s5, s4});
                System.out.println();
                System.out.printf("<a href=\"https://raw.githubusercontent.com/drewnoakes/metadata-extractor-images/master/%s\">%n", new Object[]{s3});
                System.out.printf("<img src=\"https://raw.githubusercontent.com/drewnoakes/metadata-extractor-images/master/%s\" width=\"300\"/><br/>%n", new Object[]{s3});
                System.out.println(s2);
                System.out.println("</a>");
                System.out.println();
                System.out.println("Directory | Tag Id | Tag Name | Extracted Value");
                System.out.println(":--------:|-------:|----------|----------------");
            }
            Iterator iterator1 = metadata0.cdk().iterator();
        alab1:
            while(true) {
                if(!iterator1.hasNext()) {
                    continue label_15;
                }
                Object object1 = iterator1.next();
                String s6 = ((Directory)object1).getName();
                for(Object object2: ((Directory)object1).cde()) {
                    Tag tag0 = (Tag)object2;
                    String s7 = tag0.getTagName();
                    String s8 = tag0.getDescription();
                    if(s8 != null && s8.length() > 0x400) {
                        s8 = s8.substring(0, 0x400) + "...";
                    }
                    if(z) {
                        System.out.printf("%s|0x%s|%s|%s%n", new Object[]{s6, Integer.toHexString(tag0.cdm()), s7, s8});
                        continue;
                    }
                    if(z1) {
                        System.out.printf("[%s - %s] %s = %s%n", new Object[]{s6, tag0.cdn(), s7, s8});
                        continue;
                    }
                    System.out.printf("[%s] %s = %s%n", new Object[]{s6, s7, s8});
                }
                iterator3 = ((Directory)object1).cdg().iterator();
            label_74:
                while(iterator3.hasNext()) {
                    break alab1;
                }
            }
            Object object3 = iterator3.next();
            System.err.println("ERROR: " + ((String)object3));
            goto label_74;
        }
    }
}


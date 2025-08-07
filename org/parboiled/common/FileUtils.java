package org.parboiled.common;

import java.io.BufferedOutputStream;
import java.io.BufferedWriter;
import java.io.ByteArrayInputStream;
import java.io.CharArrayReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.io.Writer;
import java.nio.charset.Charset;

public final class FileUtils {
    public static void copyAll(InputStream inputStream0, OutputStream outputStream0) {
    }

    public static void copyAll(Reader reader0, Writer writer0) {
        Preconditions.checkArgNotNull(reader0, "reader");
        Preconditions.checkArgNotNull(writer0, "writer");
        try {
            char[] arr_c = new char[0x1000];
            while(true) {
                int v = reader0.read(arr_c);
                if(v < 0) {
                    break;
                }
                writer0.write(arr_c, 0, v);
            }
            reader0.close();
            writer0.close();
            return;
        }
        catch(IOException iOException0) {
            throw new RuntimeException(iOException0);
        }
    }

    public static void ensureParentDir(File file0) {
    }

    public static void ensureParentDir(String s) {
    }

    public static void forceMkdir(File file0) throws IOException {
    }

    public static byte[] readAllBytes(File file0) {
    }

    public static byte[] readAllBytes(InputStream inputStream0) {
    }

    public static byte[] readAllBytes(String s) {
    }

    public static byte[] readAllBytesFromResource(String s) {
    }

    public static char[] readAllChars(File file0) {
    }

    public static char[] readAllChars(File file0, Charset charset0) {
    }

    public static char[] readAllChars(InputStream inputStream0) {
    }

    public static char[] readAllChars(InputStream inputStream0, Charset charset0) {
    }

    public static char[] readAllChars(String s) {
    }

    public static char[] readAllChars(String s, Charset charset0) {
    }

    public static char[] readAllCharsFromResource(String s) {
        Preconditions.checkArgNotNull(s, "resource");
        return FileUtils.readAllChars(FileUtils.class.getClassLoader().getResourceAsStream(s));
    }

    public static char[] readAllCharsFromResource(String s, Charset charset0) {
    }

    public static String readAllText(File file0) {
    }

    public static String readAllText(File file0, Charset charset0) {
        Preconditions.checkArgNotNull(file0, "file");
        Preconditions.checkArgNotNull(charset0, "charset");
        try {
            return FileUtils.readAllText(new FileInputStream(file0), charset0);
        }
        catch(FileNotFoundException unused_ex) {
            return null;
        }
    }

    public static String readAllText(InputStream inputStream0) {
    }

    public static String readAllText(InputStream inputStream0, Charset charset0) {
    }

    public static String readAllText(String s) {
        Preconditions.checkArgNotNull(s, "filename");
        return FileUtils.readAllText(new File(s));
    }

    public static String readAllText(String s, Charset charset0) {
    }

    public static String readAllTextFromResource(String s) {
    }

    public static String readAllTextFromResource(String s, Charset charset0) {
    }

    public static void writeAllBytes(byte[] arr_b, File file0) {
    }

    public static void writeAllBytes(byte[] arr_b, OutputStream outputStream0) {
        Preconditions.checkArgNotNull(arr_b, "data");
        Preconditions.checkArgNotNull(outputStream0, "stream");
        FileUtils.copyAll(new ByteArrayInputStream(arr_b), new BufferedOutputStream(outputStream0));
    }

    public static void writeAllBytes(byte[] arr_b, String s) {
    }

    public static void writeAllChars(char[] arr_c, File file0) {
        Preconditions.checkArgNotNull(file0, "file");
        FileUtils.writeAllChars(arr_c, file0, Charset.forName("UTF8"));
    }

    public static void writeAllChars(char[] arr_c, File file0, Charset charset0) {
    }

    public static void writeAllChars(char[] arr_c, OutputStream outputStream0) {
    }

    public static void writeAllChars(char[] arr_c, OutputStream outputStream0, Charset charset0) {
        Preconditions.checkArgNotNull(outputStream0, "stream");
        Preconditions.checkArgNotNull(charset0, "charset");
        if(arr_c == null) {
            arr_c = new char[0];
        }
        FileUtils.copyAll(new CharArrayReader(arr_c), new BufferedWriter(new OutputStreamWriter(outputStream0, charset0)));
    }

    public static void writeAllChars(char[] arr_c, String s) {
    }

    public static void writeAllChars(char[] arr_c, String s, Charset charset0) {
    }

    public static void writeAllText(String s, File file0) {
    }

    public static void writeAllText(String s, File file0, Charset charset0) {
    }

    public static void writeAllText(String s, OutputStream outputStream0) {
    }

    public static void writeAllText(String s, OutputStream outputStream0, Charset charset0) {
    }

    public static void writeAllText(String s, String s1) {
    }

    public static void writeAllText(String s, String s1, Charset charset0) {
        Preconditions.checkArgNotNull(s1, "filename");
        Preconditions.checkArgNotNull(charset0, "charset");
        FileUtils.writeAllText(s, new File(s1), charset0);
    }
}


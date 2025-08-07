package dji.midware.media.metadata;

import dji.midware.data.config.P3.ProductType;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Date;
import java.util.HashMap;

public class OriginalVideoMetadataRetriever {
    private int atomType;
    private String bXc;
    private byte[] buffer;
    private File file;
    private HashMap hashMap;
    private static final int kUl;
    private static final int kUm;
    private static final int kUn;
    private static final int kUo;
    RandomAccessFile kUp;
    private int kUq;
    private byte[] kUr;
    private int kUs;
    private long offset;

    private String Kkkkkkkkkkkkkkkkkkk(byte[] arr_b) {
        arr_b[0] = 0;
        return new String(ByteBuffer.wrap(arr_b, 0, 4).order(ByteOrder.BIG_ENDIAN).array(), Charset.forName("UTF-8")).trim();
    }

    public static String Oooo(byte[] arr_b) {
    }

    private int Ooooo(byte[] arr_b) {
    }

    private String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ByteBuffer byteBuffer0) {
    }

    public double[] dBK() {
        double[] arr_f = new double[3];
        String s = (String)this.hashMap.get("xyz");
        if(s != null && !s.isEmpty()) {
            String[] arr_s = s.split("\\+");
            if(arr_s.length >= 4) {
                arr_f[0] = Double.parseDouble(arr_s[1]);
                arr_f[1] = Double.parseDouble(arr_s[2]);
                arr_f[2] = Double.parseDouble(arr_s[3]);
                return arr_f;
            }
            arr_f[0] = 0.0;
            arr_f[1] = 0.0;
            arr_f[2] = 0.0;
        }
        return arr_f;
    }

    public HashMap dBL() {
        return this.hashMap;
    }

    public void dBM() throws IOException {
    }

    private void dBN() throws IOException {
    }

    public Date dBO() {
    }

    public ProductType getProductType() {
    }

    public void setDataSource(String s) throws FileNotFoundException {
        this.file = new File(s);
        this.kUp = new RandomAccessFile(this.file, "rw");
    }

    private void uM(boolean z) throws IOException {
    }
}


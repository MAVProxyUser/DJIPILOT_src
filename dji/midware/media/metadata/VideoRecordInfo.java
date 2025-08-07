package dji.midware.media.metadata;

import dji.midware.data.config.P3.ProductType;
import dji.midware.data.model.P3.DataCameraGetPushStateInfo.CameraType;
import dji.midware.data.model.P3.DataCameraSetExposureMode.ExposureMode;
import dji.midware.media.MediaLogger;
import dji.midware.media.record.DroneVideoSegment;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Field;
import java.text.SimpleDateFormat;
import java.util.Collections;
import java.util.Date;
import java.util.Properties;
import java.util.Vector;

public class VideoRecordInfo {
    public @interface Mapper {
        String key();
    }

    public @interface Type {
        Class elementType();
    }

    private static final boolean DEBUG;
    private static final String TAG;
    private static final SimpleDateFormat dateFormat;
    public CameraType jqr;
    public Integer kUA;
    public ExposureMode kUB;
    public Integer kUC;
    public String kUD;
    public String kUE;
    public Integer kUF;
    public Integer kUG;
    public Date kUH;
    public Integer kUI;
    public Double kUJ;
    public Double kUK;
    public Double kUL;
    public Double kUM;
    public String kUN;
    public String kUO;
    public Integer kUP;
    public Integer kUQ;
    public Integer kUR;
    public Integer kUS;
    public Long kUT;
    public Integer kUU;
    public Integer kUV;
    public Integer kUW;
    public Integer kUX;
    public Integer kUY;
    public Vector kUZ;
    public static final int kUt;
    private static final double kUu;
    private static final long kUv;
    private static final String kUw;
    private static final String kUx;
    public Integer kUy;
    public String kUz;
    public Vector kVa;
    public Boolean kVb;
    public String kVc;
    public Integer kVd;
    public Integer kVe;
    public ProductType productType;
    public final String version;

    static {
    }

    public void Illllllllllllllllllllllllll(ProductType productType0) {
    }

    public void QQO(double f) {
    }

    public void QQOO(double f) {
        this.kUJ = f;
    }

    public void QZ(int v) {
    }

    public void Ra(int v) {
        this.kUA = v;
    }

    public void Rb(int v) {
    }

    public void Rc(int v) {
        this.kUP = v;
    }

    public void Rd(int v) {
    }

    public void Re(int v) {
        this.kUF = v;
    }

    public void Rf(int v) {
        this.kUG = v;
    }

    public void Rg(int v) {
    }

    public void Rh(int v) {
    }

    public void Ri(int v) {
        this.kUU = v;
    }

    public void Rj(int v) {
    }

    public void Rk(int v) {
    }

    public void Rl(int v) {
    }

    public void Rm(int v) {
    }

    public void Rn(int v) {
    }

    public void Ro(int v) {
        this.kUY = v;
    }

    public int Rp(int v) {
    }

    public void Ssssssssss(double f) {
    }

    public void Sssssssssss(double f) {
        this.kUM = f;
    }

    public void Wwwwww(CameraType dataCameraGetPushStateInfo$CameraType0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwww(Date date0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Vector vector0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ExposureMode dataCameraSetExposureMode$ExposureMode0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Vector vector0) {
    }

    public void al(long v) {
    }

    public DroneVideoSegment cO(int v, int v1) {
        return new DroneVideoSegment(this.Rp(v), this.Rp(v1));
    }

    public Vector cP(int v, int v1) {
    }

    public Date dBO() {
        return this.kUH;
    }

    public String dBS() {
    }

    public int dBT() {
    }

    public String dBU() {
    }

    public int dBV() {
    }

    public int dBW() {
        return (int)this.kUQ;
    }

    public int dBX() {
    }

    public int dBY() {
    }

    public int dBZ() {
    }

    public String dCa() {
    }

    public double dCb() {
    }

    public double dCc() {
        return (double)this.kUK;
    }

    public double dCd() {
    }

    public double dCe() {
        return (double)this.kUL;
    }

    public String dCf() {
    }

    public String dCg() {
    }

    public int dCh() {
    }

    public long dCi() {
    }

    public int dCj() {
        return (int)this.kUU;
    }

    public int dCk() {
        return (int)this.kUV;
    }

    public int dCl() {
    }

    public int dCm() {
        return (int)this.kUX;
    }

    public int dCn() {
    }

    public int dCo() {
    }

    public int dCp() {
    }

    public Vector dCq() {
    }

    public Vector dCr() {
    }

    public Boolean dCs() {
    }

    public String dCt() {
    }

    public Integer dCu() {
    }

    public void ek(Boolean boolean0) {
    }

    public int getApertureSize() {
    }

    public CameraType getCameraType() {
    }

    public ExposureMode getExposureMode() {
    }

    public ProductType getProductType() {
    }

    public String getVersion() {
    }

    public int getWhiteBalance() {
        return (int)this.kUA;
    }

    public void j(Integer integer0) {
    }

    public void k(Integer integer0) {
    }

    public void l(Integer integer0) {
        this.kVd = integer0;
    }

    public void load(String s) throws Exception {
        String s3;
        synchronized(this) {
            Properties properties0 = new Properties();
            FileReader fileReader0 = new FileReader(s);
            properties0.load(fileReader0);
            fileReader0.close();
            Vector vector0 = new Vector();
            Field[] arr_field = VideoRecordInfo.class.getFields();
            int v = 0;
            while(v < arr_field.length) {
                Field field0 = arr_field[v];
                Mapper videoRecordInfo$Mapper0 = (Mapper)field0.getAnnotation(Mapper.class);
                if(videoRecordInfo$Mapper0 != null) {
                    String s1 = videoRecordInfo$Mapper0.key().trim();
                    try {
                        String s2 = properties0.getProperty(s1);
                        if(!s1.equals("Version")) {
                            Class class0 = field0.getType();
                            vector0.add(class0.toString());
                            if(s2 != null) {
                                s3 = s2.trim();
                                if(!s3.equals("")) {
                                    goto label_22;
                                }
                            }
                        }
                        else if(s2 == null || !s2.trim().equals("1.0")) {
                            throw new Exception("This method only support for loading Version 1.0");
                        }
                        goto label_93;
                    }
                    catch(Exception unused_ex) {
                        goto label_90;
                    }
                label_22:
                    if(!s3.equals("__UNDEFINED__")) {
                        try {
                            if(class0.equals(Integer.class)) {
                                field0.set(this, Integer.valueOf(Integer.parseInt(s3)));
                            }
                            else if(class0.equals(Long.class)) {
                                field0.set(this, Long.valueOf(Long.parseLong(s3)));
                            }
                            else if(class0.equals(Boolean.class)) {
                                field0.set(this, Boolean.valueOf(Boolean.parseBoolean(s3)));
                            }
                            else if(class0.equals(String.class)) {
                                field0.set(this, s3);
                            }
                            else if(class0.equals(Date.class)) {
                                field0.set(this, new Date(s3));
                            }
                            else if(class0.equals(Double.class)) {
                                field0.set(this, Double.valueOf(Double.parseDouble(s3)));
                            }
                            else if(class0.equals(CameraType.class)) {
                                field0.set(this, CameraType.find(Integer.parseInt(s3)));
                            }
                            else if(class0.equals(ExposureMode.class)) {
                                field0.set(this, ExposureMode.find(Integer.parseInt(s3)));
                            }
                            else if(class0.equals(ProductType.class)) {
                                field0.set(this, ProductType.find(Integer.parseInt(s3)));
                            }
                            else if(class0.getName().equals("[Ljava.lang.Integer;")) {
                                String[] arr_s = s3.split(",");
                                Integer[] arr_integer = new Integer[arr_s.length];
                                for(int v1 = 0; v1 < arr_integer.length; ++v1) {
                                    arr_integer[v1] = Integer.parseInt(arr_s[v1].trim());
                                }
                                field0.set(this, arr_integer);
                            }
                            else if(class0.getName().equals("[Ljava.lang.Long;")) {
                                String[] arr_s1 = s3.split(",");
                                Long[] arr_long = new Long[arr_s1.length];
                                for(int v2 = 0; v2 < arr_long.length; ++v2) {
                                    arr_long[v2] = Long.parseLong(arr_s1[v2].trim());
                                }
                                field0.set(this, arr_long);
                            }
                            else {
                                if(class0.equals(Vector.class)) {
                                    if(((Type)field0.getAnnotation(Type.class)).elementType().equals(Integer.class)) {
                                        Vector vector1 = new Vector();
                                        String[] arr_s2 = s3.split(",");
                                        for(int v3 = 0; v3 < arr_s2.length; ++v3) {
                                            vector1.add(Integer.valueOf(Integer.parseInt(arr_s2[v3].trim())));
                                        }
                                        field0.set(this, vector1);
                                        goto label_93;
                                    }
                                    MediaLogger.e("VideoRecordInfo", "unsupported type when loading");
                                    throw new Exception("Unsupported type");
                                }
                                MediaLogger.e("VideoRecordInfo", "unsupported type when loading");
                                throw new Exception("Unsupported type");
                            }
                            goto label_93;
                        }
                        catch(Exception exception0) {
                        }
                        try {
                            MediaLogger.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("VideoRecordInfo", exception0);
                            MediaLogger.i("VideoRecordInfo", field0.toString());
                            MediaLogger.i("VideoRecordInfo", "key=" + s1 + " ; value=" + s3);
                        }
                        catch(Exception unused_ex) {
                        label_90:
                            MediaLogger.yQ(("loading key " + s1 + " fails"));
                        }
                    }
                }
            label_93:
                ++v;
            }
            Collections.sort(vector0);
            for(int v4 = 0; v4 < vector0.size(); ++v4) {
                MediaLogger.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(false, "xx", ((String)vector0.get(v4)));
            }
        }
    }

    @Override
    public String toString() {
    }

    public void zd(String s) {
    }

    public void ze(String s) {
        this.kUD = s;
    }

    public void zf(String s) {
    }

    public void zg(String s) {
    }

    public void zh(String s) {
        this.kUO = s;
    }

    public void zi(String s) {
        FileWriter fileWriter1;
        int v;
        Properties properties0;
        __monitor_enter(this);
        try {
            properties0 = new Properties();
            Field[] arr_field = VideoRecordInfo.class.getFields();
            v = 0;
            while(true) {
            label_4:
                if(v >= arr_field.length) {
                    goto label_77;
                }
                Field field0 = arr_field[v];
                Mapper videoRecordInfo$Mapper0 = (Mapper)field0.getAnnotation(Mapper.class);
                if(videoRecordInfo$Mapper0 != null) {
                    try {
                        String s1 = "";
                        Object object0 = field0.get(this);
                        Class class0 = field0.getType();
                        MediaLogger.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(false, "VideoRecordInfo", "storing: " + class0.getName());
                        if(!class0.equals(CameraType.class)) {
                            if(!class0.equals(ExposureMode.class)) {
                                if(!class0.equals(ProductType.class)) {
                                    if(!class0.equals(Date.class)) {
                                        if(!class0.getName().equals("[Ljava.lang.Integer;")) {
                                            if(!class0.getName().equals("[Ljava.lang.Long;")) {
                                                if(!class0.equals(Vector.class)) {
                                                    s1 = object0 == null ? "__UNDEFINED__" : String.valueOf(object0);
                                                }
                                                else if(((Vector)object0) != null) {
                                                    StringBuilder stringBuilder2 = new StringBuilder();
                                                    for(int v3 = 0; v3 < ((Vector)object0).size(); ++v3) {
                                                        if(v3 != 0) {
                                                            stringBuilder2.append(",");
                                                        }
                                                        stringBuilder2.append(((Vector)object0).get(v3).toString());
                                                    }
                                                    s1 = stringBuilder2.toString();
                                                }
                                            }
                                            else if(((Long[])object0) != null) {
                                                StringBuilder stringBuilder1 = new StringBuilder();
                                                for(int v2 = 0; v2 < ((Long[])object0).length; ++v2) {
                                                    if(v2 != 0) {
                                                        stringBuilder1.append(",");
                                                    }
                                                    stringBuilder1.append(((Long[])object0)[v2]);
                                                }
                                                s1 = stringBuilder1.toString();
                                            }
                                        }
                                        else if(((Integer[])object0) != null) {
                                            StringBuilder stringBuilder0 = new StringBuilder();
                                            for(int v1 = 0; v1 < ((Integer[])object0).length; ++v1) {
                                                if(v1 != 0) {
                                                    stringBuilder0.append(",");
                                                }
                                                stringBuilder0.append(((Integer[])object0)[v1]);
                                            }
                                            s1 = stringBuilder0.toString();
                                        }
                                    }
                                    else if(((Date)object0) != null) {
                                        s1 = VideoRecordInfo.dateFormat.format(((Date)object0));
                                    }
                                }
                                else if(((ProductType)object0) != null) {
                                    s1 = String.valueOf(((ProductType)object0).value());
                                }
                            }
                            else if(((ExposureMode)object0) != null) {
                                s1 = String.valueOf(((ExposureMode)object0).value());
                            }
                        }
                        else if(((CameraType)object0) != null) {
                            s1 = String.valueOf(((CameraType)object0).value());
                        }
                        MediaLogger.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(false, "VideoRecordInfo", videoRecordInfo$Mapper0.key() + "=" + s1);
                        properties0.setProperty(videoRecordInfo$Mapper0.key(), s1);
                        break;
                    }
                    catch(IllegalAccessException illegalAccessException0) {
                    }
                    catch(IllegalArgumentException illegalArgumentException0) {
                        MediaLogger.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("VideoRecordInfo", illegalArgumentException0);
                        break;
                    }
                    MediaLogger.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("VideoRecordInfo", illegalAccessException0);
                    break;
                }
                break;
            }
        }
        catch(Throwable throwable0) {
            goto label_114;
        }
        ++v;
        goto label_4;
    label_77:
        FileWriter fileWriter0 = null;
        try {
            fileWriter1 = new FileWriter(s);
            goto label_82;
        }
        catch(IOException iOException0) {
            goto label_87;
            try {
            label_82:
                properties0.store(fileWriter1, null);
                goto label_108;
            }
            catch(IOException iOException0) {
            }
            catch(Throwable throwable1) {
                goto label_98;
            }
            fileWriter0 = fileWriter1;
            try {
            label_87:
                MediaLogger.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("VideoRecordInfo", iOException0);
                goto label_91;
            }
            catch(Throwable throwable1) {
            }
            goto label_100;
        }
        catch(Throwable throwable1) {
            goto label_100;
        }
    label_91:
        if(fileWriter0 != null) {
            try {
                fileWriter0.close();
                goto label_117;
            }
            catch(IOException iOException1) {
            }
            catch(Throwable throwable0) {
                goto label_114;
            }
            goto label_111;
        label_98:
            fileWriter0 = fileWriter1;
        label_100:
            if(fileWriter0 != null) {
                try {
                    fileWriter0.close();
                    throw throwable1;
                }
                catch(IOException iOException2) {
                }
                catch(Throwable throwable0) {
                    goto label_114;
                }
                try {
                    iOException2.printStackTrace();
                    throw throwable1;
                    try {
                    label_108:
                        fileWriter1.close();
                        goto label_117;
                    }
                    catch(IOException iOException1) {
                    label_111:
                        iOException1.printStackTrace();
                        goto label_117;
                    label_114:
                        __monitor_exit(this);
                        throw throwable0;
                    }
                }
                catch(Throwable throwable0) {
                    goto label_114;
                }
            }
            throw throwable1;
        }
    label_117:
        __monitor_exit(this);
    }

    public void zj(String s) {
    }
}


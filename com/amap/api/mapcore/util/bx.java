package com.amap.api.mapcore.util;

import android.content.Context;
import android.os.Environment;
import android.os.StatFs;
import com.amap.api.maps.offlinemap.OfflineMapCity;
import com.amap.api.maps.offlinemap.OfflineMapProvince;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class bx {
    public static long a() {
        if(Environment.getExternalStorageState().equals("mounted")) {
            StatFs statFs0 = new StatFs(Environment.getExternalStorageDirectory().getPath());
            long v = (long)statFs0.getBlockSize();
            return ((long)statFs0.getFreeBlocks()) * v;
        }
        return 0L;
    }

    public static long a(File file0) {
    }

    public static OfflineMapProvince a(JSONObject jSONObject0) throws JSONException {
    }

    public static String a(Context context0, String s) {
    }

    public static String a(JSONObject jSONObject0, String s) throws JSONException {
    }

    public static List a(String s, Context context0) throws JSONException {
    }

    public static List a(JSONObject jSONObject0, Context context0) throws JSONException {
    }

    public static void a(String s) {
    }

    public static ArrayList b(JSONObject jSONObject0) throws JSONException {
        JSONArray jSONArray0 = jSONObject0.optJSONArray("cities");
        ArrayList arrayList0 = new ArrayList();
        if(jSONArray0 == null) {
            return arrayList0;
        }
        if(jSONArray0.length() == 0) {
            arrayList0.add(bx.c(jSONObject0));
        }
        for(int v = 0; v < jSONArray0.length(); ++v) {
            JSONObject jSONObject1 = jSONArray0.optJSONObject(v);
            if(jSONObject1 != null) {
                arrayList0.add(bx.c(jSONObject1));
            }
        }
        return arrayList0;
    }

    public static void b(String s) {
    }

    public static void b(String s, Context context0) throws IOException, Exception {
    }

    public static boolean b(File file0) throws IOException, Exception {
    }

    public static OfflineMapCity c(JSONObject jSONObject0) throws JSONException {
    }

    public static String c(File file0) {
    }

    public static String c(String s) {
    }

    public static void c(String s, Context context0) {
        FileOutputStream fileOutputStream1;
        if("".equals(eq.c(context0))) {
            return;
        }
        File file0 = new File(eq.c(context0) + "offlinemapv4.png");
        if(!file0.exists()) {
            try {
                file0.createNewFile();
            }
            catch(IOException iOException0) {
                hd.c(iOException0, "OfflineUpdateCityHandlerAbstract", "writeSD dirCreate");
                iOException0.printStackTrace();
            }
        }
        if(bx.a() > 0x100000L) {
            FileOutputStream fileOutputStream0 = null;
            try {
                fileOutputStream1 = new FileOutputStream(file0);
                goto label_19;
            }
            catch(FileNotFoundException fileNotFoundException0) {
            }
            catch(IOException iOException1) {
                goto label_32;
            }
            catch(Throwable throwable0) {
                goto label_43;
            }
            goto label_24;
            try {
            label_19:
                fileOutputStream1.write(s.getBytes("utf-8"));
                goto label_51;
            }
            catch(FileNotFoundException fileNotFoundException0) {
            }
            catch(IOException iOException1) {
                goto label_30;
            }
            catch(Throwable throwable0) {
                goto label_41;
            }
            fileOutputStream0 = fileOutputStream1;
            try {
            label_24:
                hd.c(fileNotFoundException0, "OfflineUpdateCityHandlerAbstract", "writeSD filenotfound");
                fileNotFoundException0.printStackTrace();
            }
            catch(Throwable throwable0) {
                goto label_43;
            }
            if(fileOutputStream0 != null) {
                try {
                    fileOutputStream0.close();
                }
                catch(IOException iOException2) {
                    iOException2.printStackTrace();
                    return;
                }
                return;
            label_30:
                fileOutputStream0 = fileOutputStream1;
                try {
                label_32:
                    hd.c(iOException1, "OfflineUpdateCityHandlerAbstract", "writeSD io");
                    iOException1.printStackTrace();
                }
                catch(Throwable throwable0) {
                    goto label_43;
                }
                if(fileOutputStream0 != null) {
                    try {
                        fileOutputStream0.close();
                    }
                    catch(IOException iOException2) {
                        iOException2.printStackTrace();
                        return;
                    }
                    return;
                label_41:
                    fileOutputStream0 = fileOutputStream1;
                label_43:
                    if(fileOutputStream0 != null) {
                        try {
                            fileOutputStream0.close();
                            throw throwable0;
                        }
                        catch(IOException iOException3) {
                        }
                        iOException3.printStackTrace();
                    }
                    throw throwable0;
                    try {
                    label_51:
                        fileOutputStream1.close();
                        return;
                    }
                    catch(IOException iOException2) {
                    }
                    iOException2.printStackTrace();
                    return;
                }
            }
        }
    }

    private static String d(String s) {
    }
}


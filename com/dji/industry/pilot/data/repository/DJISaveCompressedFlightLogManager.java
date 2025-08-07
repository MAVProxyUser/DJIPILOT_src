package com.dji.industry.pilot.data.repository;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.manager.P3.DataEvent;
import dji.midware.data.model.P3.DataFlycGetPushFlightRecord;
import dji.midware.interfaces.DJIDataCallBack;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.text.SimpleDateFormat;
import java.util.Comparator;
import java.util.Locale;

public class DJISaveCompressedFlightLogManager {
    class WriteThread extends Thread {
        final DJISaveCompressedFlightLogManager cOi;

        private WriteThread(DJISaveCompressedFlightLogManager dJISaveCompressedFlightLogManager0) {
        }

        WriteThread(DJISaveCompressedFlightLogManager dJISaveCompressedFlightLogManager0, com.dji.industry.pilot.data.repository.DJISaveCompressedFlightLogManager.1 dJISaveCompressedFlightLogManager$10) {
        }

        @Override
        public void run() {

            class com.dji.industry.pilot.data.repository.DJISaveCompressedFlightLogManager.WriteThread.1 extends Handler {
                final WriteThread cOj;

                com.dji.industry.pilot.data.repository.DJISaveCompressedFlightLogManager.WriteThread.1(WriteThread dJISaveCompressedFlightLogManager$WriteThread0) {
                }

                @Override  // android.os.Handler
                public void handleMessage(Message message0) {
                }
            }

        }
    }

    private static final String TAG;
    private static final String cOb;
    private Handler cOc;
    private SimpleDateFormat cOd;
    private long cOe;
    private final int cOf;
    private final int cOg;
    private final int cOh;
    private String fileName;
    private int mSessionIndex;
    private FileOutputStream outputStream;
    private String path;

    static {
    }

    public DJISaveCompressedFlightLogManager(Context context0) {
    }

    private long Kkkkkkkkkkkkkkkk(File file0) {
    }

    private void Kkkkkkkkkkkkkkkkkk(byte[] arr_b) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISaveCompressedFlightLogManager dJISaveCompressedFlightLogManager0, String s) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISaveCompressedFlightLogManager dJISaveCompressedFlightLogManager0, String s) {
        dJISaveCompressedFlightLogManager0.fileName = s;
        return s;
    }

    static SimpleDateFormat Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISaveCompressedFlightLogManager dJISaveCompressedFlightLogManager0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, String s) {

        class com.dji.industry.pilot.data.repository.DJISaveCompressedFlightLogManager.1 implements Comparator {
            final DJISaveCompressedFlightLogManager cOi;

            com.dji.industry.pilot.data.repository.DJISaveCompressedFlightLogManager.1(DJISaveCompressedFlightLogManager dJISaveCompressedFlightLogManager0) {
            }

            public int compare(File file0, File file1) {
            }

            @Override
            public int compare(Object object0, Object object1) {
            }
        }

    }

    static FileOutputStream Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISaveCompressedFlightLogManager dJISaveCompressedFlightLogManager0, String s) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISaveCompressedFlightLogManager dJISaveCompressedFlightLogManager0) {
        return dJISaveCompressedFlightLogManager0.fileName;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Closeable closeable0) {
    }

    static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISaveCompressedFlightLogManager dJISaveCompressedFlightLogManager0, File file0) {
    }

    static Handler Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISaveCompressedFlightLogManager dJISaveCompressedFlightLogManager0, Handler handler0) {
    }

    static FileOutputStream Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISaveCompressedFlightLogManager dJISaveCompressedFlightLogManager0) {
    }

    static FileOutputStream Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISaveCompressedFlightLogManager dJISaveCompressedFlightLogManager0, FileOutputStream fileOutputStream0) {
        dJISaveCompressedFlightLogManager0.outputStream = fileOutputStream0;
        return fileOutputStream0;
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISaveCompressedFlightLogManager dJISaveCompressedFlightLogManager0, int v) {
    }

    private boolean acN() {
    }

    private boolean acO() {
        if(this.fileName != null && this.outputStream != null) {
            return true;
        }
        Handler handler0 = this.cOc;
        if(handler0 != null) {
            handler0.removeMessages(2);
            this.cOc.sendEmptyMessage(2);
        }
        return false;
    }

    public void acP() {

        class com.dji.industry.pilot.data.repository.DJISaveCompressedFlightLogManager.4 implements DJIDataCallBack {
            final DJISaveCompressedFlightLogManager cOi;

            com.dji.industry.pilot.data.repository.DJISaveCompressedFlightLogManager.4(DJISaveCompressedFlightLogManager dJISaveCompressedFlightLogManager0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void acQ() {

        class com.dji.industry.pilot.data.repository.DJISaveCompressedFlightLogManager.5 implements DJIDataCallBack {
            final DJISaveCompressedFlightLogManager cOi;

            com.dji.industry.pilot.data.repository.DJISaveCompressedFlightLogManager.5(DJISaveCompressedFlightLogManager dJISaveCompressedFlightLogManager0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                this.cOi.log("start failure " + ccode0);
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                this.cOi.log("onSuccess");
            }
        }

    }

    public void destroy() {
    }

    private void eJ(String s) {
        Handler handler0 = this.cOc;
        if(handler0 != null) {
            handler0.removeMessages(0);
            Message message0 = this.cOc.obtainMessage(0);
            message0.obj = s;
            this.cOc.sendMessage(message0);
        }
    }

    private FileOutputStream eK(String s) {
    }

    private String kF(int v) {
        File file0 = new File(this.path);
        String s = null;
        if(file0.exists()) {
            String[] arr_s = file0.list();
            Object[] arr_object = new Object[1];
            arr_object[0] = v;
            String s1 = String.format(Locale.US, "%03d", arr_object);
            long v2 = 0L;
            if(arr_s != null && arr_s.length > 0) {
                for(int v1 = 0; v1 < arr_s.length; ++v1) {
                    String s2 = arr_s[v1];
                    if(s2.indexOf(s1) > 0 && System.currentTimeMillis() - this.Kkkkkkkkkkkkkkkk(new File(s2)) < 86400000L) {
                        long v3 = this.Kkkkkkkkkkkkkkkk(new File(s2));
                        if(System.currentTimeMillis() - v3 < 86400000L && v3 > v2) {
                            s = s2;
                            v2 = v3;
                        }
                    }
                }
            }
        }
        return s;
    }

    private void log(String s) {
    }

    private void onCreate() {
    }

    public void onEvent3BackgroundThread(DataEvent dataEvent0) {
    }

    public void onEvent3BackgroundThread(DataFlycGetPushFlightRecord dataFlycGetPushFlightRecord0) {

        class com.dji.industry.pilot.data.repository.DJISaveCompressedFlightLogManager.2 implements DJIDataCallBack {
            final DJISaveCompressedFlightLogManager cOi;

            com.dji.industry.pilot.data.repository.DJISaveCompressedFlightLogManager.2() {
                DJISaveCompressedFlightLogManager.this = dJISaveCompressedFlightLogManager0;
                super();
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }


        class com.dji.industry.pilot.data.repository.DJISaveCompressedFlightLogManager.3 implements DJIDataCallBack {
            final DJISaveCompressedFlightLogManager cOi;

            com.dji.industry.pilot.data.repository.DJISaveCompressedFlightLogManager.3(DJISaveCompressedFlightLogManager dJISaveCompressedFlightLogManager0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }
}


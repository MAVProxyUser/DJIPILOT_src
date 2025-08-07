package dji.fr.parse.logic;

import android.content.Context;
import dji.fr.parse.model.FlightRecordDetailModel;
import dji.fr.parse.model.FlightRecordModel;
import dji.log.DJILogHelper;
import dji.midware.data.model.P3.DataOsdGetPushCommon.DroneType;
import dji.midware.data.model.P3.DataOsdGetPushCommon;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class FlightRecordModelParser {
    private static final String TAG;
    public static final String format;
    private static final int jfF;
    private static final int jfG;
    public static final String jfH;
    public static final String jfI;
    private static long jfJ;

    static {
        FlightRecordModelParser.TAG = FlightRecordModelParser.class.getSimpleName();
        FlightRecordModelParser.jfJ = 0L;
    }

    public static byte[] Il(byte[] arr_b) {
    }

    static int Illl(float f, float f1) {
        return FlightRecordModelParser.Illll(f, f1);
    }

    private static int Illll(float f, float f1) {
    }

    private static int Wwwwwwwwwwwwwwwwwwwwww(long v, long v1) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwww(long v, long v1) {
    }

    public static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, FlightRecordInfoModel flightRecordInfoModel0) {
    }

    public static FlightRecordInfoModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, FlightRecordInfoModel flightRecordInfoModel0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, FlightRecordInfoModel flightRecordInfoModel0) {
    }

    private static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, int v, long v1) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, FlightRecordInfoModel flightRecordInfoModel0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, SortByKey flightRecordInfoModel$SortByKey0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, SortByKey flightRecordInfoModel$SortByKey0, boolean z, boolean z1) {

        final class dji.fr.parse.logic.FlightRecordModelParser.1 implements Comparator {
            final SortByKey jfK;
            final boolean jfL;
            final boolean jfM;

            dji.fr.parse.logic.FlightRecordModelParser.1(SortByKey flightRecordInfoModel$SortByKey0, boolean z, boolean z1) {
            }

            public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightRecordInfoModel flightRecordInfoModel0, FlightRecordInfoModel flightRecordInfoModel1) {
            }

            @Override
            public int compare(Object object0, Object object1) {
            }
        }

    }

    public static byte[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, int v, FlightRecordInfoModel flightRecordInfoModel0) {
    }

    private static FlightRecordInfoModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, File file0, byte[] arr_b, byte[] arr_b1, boolean z) {
    }

    public static FlightRecordDetailModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightRecordModel flightRecordModel0) {
    }

    public static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, ArrayList arrayList0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, FlightRecordInfoModel flightRecordInfoModel0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, String s, List list0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, FlightRecordInfoModel flightRecordInfoModel0) {
        RandomAccessFile randomAccessFile1;
        RandomAccessFile randomAccessFile0 = null;
        try {
            randomAccessFile1 = new RandomAccessFile(file0, "rw");
            goto label_7;
        }
        catch(FileNotFoundException fileNotFoundException0) {
        }
        catch(IOException iOException0) {
            goto label_29;
        }
        catch(Throwable throwable0) {
            randomAccessFile1 = randomAccessFile0;
            goto label_39;
        }
        goto label_22;
        try {
        label_7:
            long v = randomAccessFile1.length();
            if(flightRecordInfoModel0.jeO > 8 && flightRecordInfoModel0.jeO < 11) {
                DJILogHelper.getInstance().LOGD("FlightRecordModelParser", "update InfoModel with verify part");
                randomAccessFile1.seek(v - 0x80L - ((long)flightRecordInfoModel0.jeN));
                randomAccessFile1.write(flightRecordInfoModel0.toBytes());
                randomAccessFile1.seek(v - 0x40L);
                randomAccessFile1.write(FlightRecordModelParser.Il(flightRecordInfoModel0.toBytes()));
            }
            else {
                DJILogHelper.getInstance().LOGD("FlightRecordModelParser", "update InfoModel without verify part");
                randomAccessFile1.seek(flightRecordInfoModel0.jeM);
                randomAccessFile1.write(flightRecordInfoModel0.toBytes());
            }
            goto label_47;
        }
        catch(FileNotFoundException fileNotFoundException0) {
        }
        catch(IOException iOException0) {
            goto label_27;
        }
        catch(Throwable throwable0) {
            goto label_39;
        }
        randomAccessFile0 = randomAccessFile1;
        try {
        label_22:
            fileNotFoundException0.printStackTrace();
        }
        catch(Throwable throwable0) {
            randomAccessFile1 = randomAccessFile0;
            goto label_39;
        }
        if(randomAccessFile0 != null) {
            try {
                randomAccessFile0.close();
            }
            catch(IOException iOException1) {
                goto label_50;
            }
            return;
        label_27:
            randomAccessFile0 = randomAccessFile1;
            try {
            label_29:
                iOException0.printStackTrace();
            }
            catch(Throwable throwable0) {
                randomAccessFile1 = randomAccessFile0;
                goto label_39;
            }
            if(randomAccessFile0 != null) {
                try {
                    randomAccessFile0.close();
                }
                catch(IOException iOException1) {
                    goto label_50;
                }
                return;
            label_39:
                if(randomAccessFile1 != null) {
                    try {
                        randomAccessFile1.close();
                        throw throwable0;
                    }
                    catch(IOException iOException2) {
                    }
                    iOException2.printStackTrace();
                }
                throw throwable0;
                try {
                label_47:
                    randomAccessFile1.close();
                    return;
                }
                catch(IOException iOException1) {
                }
            label_50:
                iOException1.printStackTrace();
            }
        }
    }

    private static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataOsdGetPushCommon dataOsdGetPushCommon0) {
    }

    public static byte[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, int v, FlightRecordInfoModel flightRecordInfoModel0) {
    }

    public static boolean cE(Context context0) {
    }

    public static List cF(Context context0) {
    }

    public static void fh(List list0) {
    }

    private static boolean isOldMC(DroneType dataOsdGetPushCommon$DroneType0) {
    }

    private static int xn(int v) {
        if(v != 0 && v < 50) {
            if(v <= 7) {
                return 1;
            }
            return v <= 10 ? v - 6 : 5;
        }
        return 0;
    }

    class dji.fr.parse.logic.FlightRecordModelParser.2 {
        static final int[] jfN;
        static final int[] jfO;
        static final int[] jfP;

        static {
        }
    }

}


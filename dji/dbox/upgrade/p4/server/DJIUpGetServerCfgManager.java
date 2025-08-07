package dji.dbox.upgrade.p4.server;

import android.content.Context;
import com.google.gson.reflect.TypeToken;
import dji.dbox.upgrade.p4.model.DJIUpCfgModel;
import dji.dbox.upgrade.p4.model.DJIUpListElement;
import dji.thirdparty.afinal.http.AjaxCallBack;
import java.io.File;
import java.util.Comparator;
import java.util.List;

public class DJIUpGetServerCfgManager {
    public interface DJIUpGetServerCfgListener {
        void eH(List arg1);

        void td(String arg1);
    }

    private static final String TAG;
    private DJIUpServerManager iVE;
    private boolean iVi;
    private int iVm;
    private DJIUpGetServerCfgListener iXb;
    public static final String iXc;
    public static final String iXd;
    private boolean isOffline;
    private List list;
    private String productId;

    public DJIUpGetServerCfgManager(Context context0, String s) {
    }

    private static DJIUpCfgModel Cccccccc(String s, String s1) {
    }

    public static List Wwwwwwwwwwwwww(Context context0, String s, String s1) {

        final class dji.dbox.upgrade.p4.server.DJIUpGetServerCfgManager.4 extends TypeToken {
        }

    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpListElement dJIUpListElement0) {

        class dji.dbox.upgrade.p4.server.DJIUpGetServerCfgManager.6 extends AjaxCallBack {
            final DJIUpListElement iVw;
            final DJIUpGetServerCfgManager iXe;

            dji.dbox.upgrade.p4.server.DJIUpGetServerCfgManager.6(DJIUpGetServerCfgManager dJIUpGetServerCfgManager0, DJIUpListElement dJIUpListElement0) {
            }

            @Override  // dji.thirdparty.afinal.http.AjaxCallBack
            public void onFailure(Throwable throwable0, int v, String s) {
            }

            @Override  // dji.thirdparty.afinal.http.AjaxCallBack
            public void onLoading(long v, long v1) {
            }

            @Override  // dji.thirdparty.afinal.http.AjaxCallBack
            public void onStart(boolean z) {
            }

            public void onSuccess(File file0) {
            }

            @Override  // dji.thirdparty.afinal.http.AjaxCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpGetServerCfgManager dJIUpGetServerCfgManager0) {
        return dJIUpGetServerCfgManager0.productId;
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpGetServerCfgManager dJIUpGetServerCfgManager0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpGetServerCfgManager dJIUpGetServerCfgManager0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, File file0) {
    }

    static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpGetServerCfgManager dJIUpGetServerCfgManager0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpGetServerCfgManager dJIUpGetServerCfgManager0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpGetServerCfgManager dJIUpGetServerCfgManager0, String s) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpGetServerCfgManager dJIUpGetServerCfgManager0, int v) {
    }

    static DJIUpServerManager Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpGetServerCfgManager dJIUpGetServerCfgManager0) {
        return dJIUpGetServerCfgManager0.iVE;
    }

    static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpGetServerCfgManager dJIUpGetServerCfgManager0, List list0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpListElement dJIUpListElement0, File file0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpGetServerCfgManager dJIUpGetServerCfgManager0, DJIUpListElement dJIUpListElement0, File file0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpGetServerCfgManager dJIUpGetServerCfgManager0, String s) {
        dJIUpGetServerCfgManager0.tm(s);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpGetServerCfgListener dJIUpGetServerCfgManager$DJIUpGetServerCfgListener0) {
    }

    private void cOU() {

        class dji.dbox.upgrade.p4.server.DJIUpGetServerCfgManager.1 extends AjaxCallBack {
            final DJIUpGetServerCfgManager iXe;

            dji.dbox.upgrade.p4.server.DJIUpGetServerCfgManager.1(DJIUpGetServerCfgManager dJIUpGetServerCfgManager0) {
            }

            @Override  // dji.thirdparty.afinal.http.AjaxCallBack
            public void onFailure(Throwable throwable0, int v, String s) {
            }

            @Override  // dji.thirdparty.afinal.http.AjaxCallBack
            public void onLoading(long v, long v1) {
            }

            @Override  // dji.thirdparty.afinal.http.AjaxCallBack
            public void onStart(boolean z) {
            }

            @Override  // dji.thirdparty.afinal.http.AjaxCallBack
            public void onSuccess(Object object0) {
            }

            public void onSuccess(String s) {
            }
        }

    }

    private void cOV() {

        class dji.dbox.upgrade.p4.server.DJIUpGetServerCfgManager.5 extends AjaxCallBack {
            final DJIUpGetServerCfgManager iXe;

            dji.dbox.upgrade.p4.server.DJIUpGetServerCfgManager.5(DJIUpGetServerCfgManager dJIUpGetServerCfgManager0) {
            }

            @Override  // dji.thirdparty.afinal.http.AjaxCallBack
            public void onFailure(Throwable throwable0, int v, String s) {
            }

            @Override  // dji.thirdparty.afinal.http.AjaxCallBack
            public void onLoading(long v, long v1) {
            }

            @Override  // dji.thirdparty.afinal.http.AjaxCallBack
            public void onStart(boolean z) {
            }

            @Override  // dji.thirdparty.afinal.http.AjaxCallBack
            public void onSuccess(Object object0) {
            }

            public void onSuccess(String s) {
            }
        }

    }

    private void cOX() {
    }

    private void cPw() {
    }

    private static void eK(List list0) {
    }

    private String getDir() {
    }

    public void po(boolean z) {
    }

    public void start() {
    }

    public void stop() {
    }

    private void tm(String s) {
    }

    private static String tn(String s) {
    }

    private File to(String s) {
    }

    private void tp(String s) {
    }

    private static List tq(String s) {

        final class dji.dbox.upgrade.p4.server.DJIUpGetServerCfgManager.2 extends TypeToken {
        }


        final class dji.dbox.upgrade.p4.server.DJIUpGetServerCfgManager.3 implements Comparator {
            dji.dbox.upgrade.p4.server.DJIUpGetServerCfgManager.3() {
                super();
            }

            public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpListElement dJIUpListElement0, DJIUpListElement dJIUpListElement1) {
            }

            @Override
            public int compare(Object object0, Object object1) {
            }
        }

    }

    static List tr(String s) {
    }
}


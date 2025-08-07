package dji.dbox.upgrade.p4.server;

import android.content.Context;
import android.util.Log;
import com.dji.frame.util.MD5;
import dji.dbox.upgrade.p4.constants.DJIUpConstants;
import dji.dbox.upgrade.p4.model.DJIUpCfgModel;
import dji.dbox.upgrade.p4.model.DJIUpUrlModel;
import dji.dbox.upgrade.p4.utils.DJITarUtils.Callback;
import dji.dbox.upgrade.p4.utils.DJITarUtils;
import dji.midware.natives.UpgradeVerify;
import dji.thirdparty.afinal.FinalHttp;
import dji.thirdparty.afinal.http.AjaxCallBack;
import dji.thirdparty.afinal.http.HttpHandler;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.List;
import org.apache.http.HttpEntity;
import org.apache.http.entity.StringEntity;

public class DJIUpServerManager {
    public interface TarCallBack {
        void GU();

        void onSuccess();

        void onZipProgress(int arg1);
    }

    static class TogetherTarManager {
        String iXu;
        String iXv;
        List iXw;
        DJIUpServerManager iXx;

        public TogetherTarManager(DJIUpServerManager dJIUpServerManager0, List list0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, ArrayList arrayList0, TarCallBack dJIUpServerManager$TarCallBack0) {
            File file0 = this.eM(list0);
            if(file0 != null && (file0.exists())) {
                DJIUpConstants.LOGE("", "tar package have exist in local");
                this.iXv = file0.getPath();
                dJIUpServerManager$TarCallBack0.onSuccess();
                return;
            }
            DJIUpConstants.LOGE("", "tar package thread start");
            new Thread(new Runnable(file0, arrayList0, dJIUpServerManager$TarCallBack0) {
                final TogetherTarManager iXA;
                final TarCallBack iXr;
                final File iXy;
                final ArrayList iXz;

                @Override
                public void run() {
                    String s = this.iXy.getPath();
                    String s1 = this.iXy.getParent();
                    dji.dbox.upgrade.p4.server.DJIUpServerManager.TogetherTarManager.1.1 dJIUpServerManager$TogetherTarManager$1$10 = new Callback() {
                        final dji.dbox.upgrade.p4.server.DJIUpServerManager.TogetherTarManager.1 iXB;

                        {
                            dji.dbox.upgrade.p4.server.DJIUpServerManager.TogetherTarManager.1.this = dJIUpServerManager$TogetherTarManager$10;
                            super();
                        }

                        @Override  // dji.dbox.upgrade.p4.utils.DJITarUtils$Callback
                        public void Wwwwwwwwwwwwwwwwwww(Exception exception0) {
                        }

                        @Override  // dji.dbox.upgrade.p4.utils.DJITarUtils$Callback
                        public void cPB() {
                            DJIUpConstants.LOGE("", "tar package onSuccess");
                            dji.dbox.upgrade.p4.server.DJIUpServerManager.TogetherTarManager.1.this.iXA.iXv = dji.dbox.upgrade.p4.server.DJIUpServerManager.TogetherTarManager.1.this.iXy.getPath();
                            dji.dbox.upgrade.p4.server.DJIUpServerManager.TogetherTarManager.1.this.iXr.onSuccess();
                        }
                    };
                    DJITarUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, s1, this.iXz, this.iXr, dJIUpServerManager$TogetherTarManager$1$10);
                }
            }, "upServer").start();
        }

        public String cPy() {
        }

        private File eM(List list0) {
        }

        private String eN(List list0) {
        }

        private String eO(List list0) {
        }
    }

    private static final String TAG;
    private static final boolean bVd;
    private final String charset;
    private final String contentType;
    private final Context context;
    private String fileAppend;
    private FinalHttp finalHttp;
    public static final String iXf;
    public static final String iXg;
    public static final String iXh;
    private String iXi;
    public static final String iXj;
    private String iXk;
    private String iXl;
    private String iXm;
    private DJIUpUrlModel iXn;
    private TogetherTarManager iXo;
    private String product_id;

    public DJIUpServerManager(Context context0, String s) {
    }

    public String Ccccc(String s, String s1) {
    }

    public String Cccccc(String s, String s1) {
    }

    static String Ccccccc(String s, String s1) {
    }

    private String Fv(int v) {
    }

    public static String Kkkkk(Context context0, String s) {
        return DJIUpServerManager.cx(context0) + "/upCfgFiles/" + s + "/";
    }

    public List Wwwwwwwwwwwwwwwwwwwwwwww(String s, List list0) {
        String s1 = this.tw(s);
        String s2 = this.tv(s);
        if(new File(s2).exists()) {
            list0.add(s2.replace(s1, ""));
        }
        else {
            list0.add(this.iXl + "latest/" + s + this.getCfgSuffix());
        }
        List list1 = new ArrayList();
        for(Object object0: list0) {
            String s3 = (String)object0;
            list1.add((s3.contains("/") ? new File(s3) : new File(s1, s3)).getAbsolutePath());
        }
        return list1;
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, String s, String s1, String s2) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpServerManager dJIUpServerManager0) {
        return dJIUpServerManager0.fileAppend;
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpServerManager dJIUpServerManager0) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpServerManager dJIUpServerManager0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpCfgModel dJIUpCfgModel0) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpServerManager dJIUpServerManager0) {
        return dJIUpServerManager0.iXl;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AjaxCallBack ajaxCallBack0) throws UnsupportedEncodingException {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, AjaxCallBack ajaxCallBack0) throws UnsupportedEncodingException {
    }

    public HttpHandler Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AjaxCallBack ajaxCallBack0, String s) throws UnsupportedEncodingException {
        if(this.iXn != null && this.iXn.apis != null) {
            StringBuilder stringBuilder0 = new StringBuilder();
            stringBuilder0.append("product_id=" + this.product_id);
            stringBuilder0.append("&product_version=" + s);
            stringBuilder0.append("&signature=" + MD5.cs(UpgradeVerify.native_getMD5Input((this.product_id + s + DJIUpConstants.userToken))));
            if(DJIUpConstants.isLogin()) {
                stringBuilder0.append("&token=" + DJIUpConstants.userToken);
                stringBuilder0.append("&account=" + DJIUpConstants.iWv);
            }
            return this.finalHttp.postDownload(this.iXn.apis.config, this.tv(s), ((HttpEntity)new StringEntity(stringBuilder0.toString(), "UTF-8")), "application/x-www-form-urlencoded", false, false, ajaxCallBack0);
        }
        ajaxCallBack0.onFailure(null, 0, "urlModel null");
        return null;
    }

    public HttpHandler Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AjaxCallBack ajaxCallBack0, String s, String s1) throws UnsupportedEncodingException {
    }

    public HttpHandler Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, AjaxCallBack ajaxCallBack0, String s1, String s2, String s3, String s4, long v, String s5) throws UnsupportedEncodingException {
    }

    public HttpHandler Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, String s2, long v, AjaxCallBack ajaxCallBack0) throws UnsupportedEncodingException {
        File file0 = new File(this.Ccccc(s2, s1));
        if(file0.exists()) {
            Log.d("download", "t.length()=" + file0.length() + " size=" + v + " result=" + (file0.length() >= v));
            if(file0.length() < v) {
                Log.d("download", "downPath=" + s);
            }
        }
        if((file0.exists()) && file0.length() >= v) {
            ajaxCallBack0.onLoading(v, v);
            ajaxCallBack0.onSuccess(file0);
            return null;
        }
        return this.finalHttp.download(s, this.Ccccc(s2, s1), true, ajaxCallBack0);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpUrlModel dJIUpUrlModel0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AjaxCallBack ajaxCallBack0) throws UnsupportedEncodingException {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AjaxCallBack ajaxCallBack0, String s, String s1, String s2) throws UnsupportedEncodingException {
        if(this.iXn != null && this.iXn.apis != null) {
            StringBuilder stringBuilder0 = new StringBuilder();
            stringBuilder0.append("signature=" + MD5.cs(UpgradeVerify.native_getMD5Input((this.product_id + s + s2 + s1 + DJIUpConstants.userToken))));
            stringBuilder0.append("&product_id=" + this.product_id);
            stringBuilder0.append("&product_version=" + s);
            stringBuilder0.append("&module_id=" + s2);
            stringBuilder0.append("&module_version=" + s1);
            if(DJIUpConstants.isLogin()) {
                stringBuilder0.append("&token=" + DJIUpConstants.userToken);
            }
            this.finalHttp.post(this.iXn.apis.down, ((HttpEntity)new StringEntity(stringBuilder0.toString(), "UTF-8")), "application/x-www-form-urlencoded", ajaxCallBack0);
            return;
        }
        ajaxCallBack0.onFailure(null, 0, "urlModel null");
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, ArrayList arrayList0, TarCallBack dJIUpServerManager$TarCallBack0) {

        class dji.dbox.upgrade.p4.server.DJIUpServerManager.1 implements Runnable {
            final String iXp;
            final ArrayList iXq;
            final TarCallBack iXr;
            final DJIUpServerManager iXs;

            dji.dbox.upgrade.p4.server.DJIUpServerManager.1(DJIUpServerManager dJIUpServerManager0, String s, ArrayList arrayList0, TarCallBack dJIUpServerManager$TarCallBack0) {
            }

            @Override
            public void run() {

                class dji.dbox.upgrade.p4.server.DJIUpServerManager.1.1 implements Callback {
                    final dji.dbox.upgrade.p4.server.DJIUpServerManager.1 iXt;

                    dji.dbox.upgrade.p4.server.DJIUpServerManager.1.1(dji.dbox.upgrade.p4.server.DJIUpServerManager.1 dJIUpServerManager$10) {
                    }

                    @Override  // dji.dbox.upgrade.p4.utils.DJITarUtils$Callback
                    public void Wwwwwwwwwwwwwwwwwww(Exception exception0) {
                    }

                    @Override  // dji.dbox.upgrade.p4.utils.DJITarUtils$Callback
                    public void cPB() {
                    }
                }

            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, ArrayList arrayList0, TarCallBack dJIUpServerManager$TarCallBack0) {
    }

    public boolean cPA() {
    }

    public String cPx() {
        return this.iXl;
    }

    public String cPy() {
        return this.cPz() ? this.iXo.cPy() : this.iXk + this.iXm + ".tar";
    }

    public boolean cPz() {
    }

    private static String cx(Context context0) {
    }

    public void eL(List list0) {
    }

    private String getCfgSuffix() {
    }

    public String getProductId() {
    }

    public boolean ts(String s) {
    }

    private String tt(String s) {
    }

    private boolean tu(String s) {
    }

    public String tv(String s) {
    }

    public String tw(String s) {
    }

    public void tx(String s) {
    }
}


package dji.dbox.upgrade.logics;

import android.content.Context;
import com.google.gson.reflect.TypeToken;
import dji.dbox.upgrade.p4.constants.DJIUpConstants;
import dji.dbox.upgrade.p4.model.DJIUpListElement;
import dji.dbox.upgrade.p4.server.DJIUpServerManager;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataCommonSetNewestVersions;
import dji.midware.interfaces.DJIDataCallBack;
import dji.thirdparty.afinal.http.AjaxCallBack;
import java.io.UnsupportedEncodingException;
import java.util.Comparator;

public class DJIGetNewestGlassVersionLogic {
    private DJIUpServerManager iVE;
    private DataCommonSetNewestVersions iWj;
    private String product_id;

    public DJIGetNewestGlassVersionLogic(Context context0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIGetNewestGlassVersionLogic dJIGetNewestGlassVersionLogic0) {
    }

    static DJIUpServerManager Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIGetNewestGlassVersionLogic dJIGetNewestGlassVersionLogic0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIGetNewestGlassVersionLogic dJIGetNewestGlassVersionLogic0, String s) {
    }

    private void cOV() {
        try {
            this.iVE.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new AjaxCallBack() {
                final DJIGetNewestGlassVersionLogic iWk;

                {
                    DJIGetNewestGlassVersionLogic.this = dJIGetNewestGlassVersionLogic0;
                    super();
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

                    class dji.dbox.upgrade.logics.DJIGetNewestGlassVersionLogic.2.1 extends TypeToken {
                        final dji.dbox.upgrade.logics.DJIGetNewestGlassVersionLogic.2 iWl;

                        dji.dbox.upgrade.logics.DJIGetNewestGlassVersionLogic.2.1(dji.dbox.upgrade.logics.DJIGetNewestGlassVersionLogic.2 dJIGetNewestGlassVersionLogic$20) {
                        }
                    }


                    class dji.dbox.upgrade.logics.DJIGetNewestGlassVersionLogic.2.2 implements Comparator {
                        final dji.dbox.upgrade.logics.DJIGetNewestGlassVersionLogic.2 iWl;

                        dji.dbox.upgrade.logics.DJIGetNewestGlassVersionLogic.2.2(dji.dbox.upgrade.logics.DJIGetNewestGlassVersionLogic.2 dJIGetNewestGlassVersionLogic$20) {
                        }

                        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpListElement dJIUpListElement0, DJIUpListElement dJIUpListElement1) {
                        }

                        @Override
                        public int compare(Object object0, Object object1) {
                        }
                    }

                }
            });
        }
        catch(UnsupportedEncodingException unsupportedEncodingException0) {
            unsupportedEncodingException0.printStackTrace();
            DJIUpConstants.LOGD("getGlassNewestVersion", "glass getServerList -- onFailure " + unsupportedEncodingException0.getMessage());
        }
    }

    public void cPg() {

        class dji.dbox.upgrade.logics.DJIGetNewestGlassVersionLogic.1 extends AjaxCallBack {
            final DJIGetNewestGlassVersionLogic iWk;

            dji.dbox.upgrade.logics.DJIGetNewestGlassVersionLogic.1(DJIGetNewestGlassVersionLogic dJIGetNewestGlassVersionLogic0) {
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

    private void tg(String s) {

        class dji.dbox.upgrade.logics.DJIGetNewestGlassVersionLogic.3 implements DJIDataCallBack {
            final DJIGetNewestGlassVersionLogic iWk;

            dji.dbox.upgrade.logics.DJIGetNewestGlassVersionLogic.3() {
                DJIGetNewestGlassVersionLogic.this = dJIGetNewestGlassVersionLogic0;
                super();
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


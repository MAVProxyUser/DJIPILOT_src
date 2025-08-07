package com.dji.active.controller;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.dji.active.IActiveInject;
import com.dji.active.model.DJICareModel;
import com.dji.api.DJIServiceHttpApi;
import com.dji.frame.util.V_AppUtils;
import dji.log.DJILog;
import dji.midware.broadcastReceivers.DJINetWorkReceiver.DJINetWorkStatusEvent;
import dji.midware.data.config.P3.ProductType;
import dji.publics.DJIObject.DJIPublicObject.FlycSnGetted;
import dji.thirdparty.afinal.http.AjaxCallBack;
import java.net.URLEncoder;
import org.apache.http.Header;
import org.apache.http.HeaderElement;
import org.apache.http.ParseException;
import org.json.JSONObject;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class DJICareManager extends Enum {
    class CheckService {
        final DJICareManager bHW;
        private final int bHY;
        private final int bHZ;
        private final int bIa;
        private final int bIb;
        private final int bIc;
        int bId;
        ResultCallBack bIe;
        private Handler mHandler;
        ProductType productType;
        String sn;

        CheckService(ResultCallBack dJICareManager$ResultCallBack0, String s, ProductType productType0) {
            this.bHY = 0;
            this.bHZ = 1;
            this.bIa = 2000;
            this.bIb = 60000;
            this.bIc = 5;
            this.bId = 0;
            this.mHandler = new Handler() {
                final CheckService bIf;

                @Override  // android.os.Handler
                public void handleMessage(Message message0) {
                    int v = message0.what;
                    if(v == 0) {
                        if(this.bIf.bIe != null) {
                            this.bIf.bIe.onFailure(null, -1, "network time out");
                            this.bIf.bIe = null;
                            return;
                        }
                    }
                    else if(v == 1) {
                        if(this.bIf.bId >= 5) {
                            this.bIf.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(false, null);
                            return;
                        }
                        ++this.bIf.bId;
                        this.bIf.an(((String)message0.obj));
                    }
                }
            };
            this.bIe = dJICareManager$ResultCallBack0;
            this.sn = s;
            this.productType = productType0;
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, String s) {
            this.mHandler.removeMessages(0);
            ResultCallBack dJICareManager$ResultCallBack0 = this.bIe;
            if(dJICareManager$ResultCallBack0 == null) {
                return;
            }
            if(z) {
                dJICareManager$ResultCallBack0.onSuccess(s);
                return;
            }
            dJICareManager$ResultCallBack0.HC();
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Throwable throwable0, int v, String s) {
        }

        public void an(String s) {

            class com.dji.active.controller.DJICareManager.CheckService.3 extends AjaxCallBack {
                final CheckService bIf;
                final String bIg;

                com.dji.active.controller.DJICareManager.CheckService.3(CheckService dJICareManager$CheckService0, String s) {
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

        public void start() {

            class com.dji.active.controller.DJICareManager.CheckService.2 extends AjaxCallBack {
                final CheckService bIf;

                com.dji.active.controller.DJICareManager.CheckService.2(CheckService dJICareManager$CheckService0) {
                }

                @Override  // dji.thirdparty.afinal.http.AjaxCallBack
                public void onFailure(Throwable throwable0, int v, String s) {
                    StringBuilder stringBuilder0 = new StringBuilder();
                    stringBuilder0.append("start failure i=");
                    stringBuilder0.append(v);
                    stringBuilder0.append(" s=");
                    stringBuilder0.append(s);
                    this.bIf.mHandler.removeMessages(0);
                    if(v >= 400) {
                        this.bIf.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(false, null);
                        return;
                    }
                    this.bIf.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(throwable0, v, s);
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
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    static final class ResCode extends Enum {
        public static final enum ResCode bIh;
        public static final enum ResCode bIi;
        public static final enum ResCode bIj;
        public static final enum ResCode bIk;
        public static final enum ResCode bIl;
        public static final enum ResCode bIm;
        public static final enum ResCode bIn;
        private static final ResCode[] bIo;
        int code;

        static {
        }

        private ResCode(String s, int v, int v1) {
            super(s, v);
            this.code = v1;
        }

        public static ResCode find(int v) {
        }

        public static ResCode valueOf(String s) {
        }

        public static ResCode[] values() {
        }
    }

    public interface ResultCallBack {
        void HC();

        void onFailure(Throwable arg1, int arg2, String arg3);

        void onSuccess(String arg1);
    }

    private final int MSG_NET_CHANGE;
    private static final DJICareManager[] bHV;
    IActiveInject inject;
    public static final enum DJICareManager instance;
    private Context mContext;
    private Handler mHandler;

    static {
    }

    private DJICareManager(String s, int v) {
    }

    private void HA() {
    }

    private void HB() {
    }

    private String Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, String s2) throws Exception {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICareManager dJICareManager0) {
        dJICareManager0.HA();
    }

    static Context Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICareManager dJICareManager0) {
        return dJICareManager0.mContext;
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICareManager dJICareManager0, DJICareModel dJICareModel0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICareManager dJICareManager0, String s, ProductType productType0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICareModel dJICareModel0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, ProductType productType0) {
    }

    public String getBuyUrl() {
    }

    public void getCanShowDJICare(String s, ProductType productType0, ResultCallBack dJICareManager$ResultCallBack0) {
    }

    public static String getDJIServiceLang() {
    }

    public static Header[] getFinalHttpHeader() {
        return new Header[]{new Header() {
            public HeaderElement[] getElements() throws ParseException {
                return new HeaderElement[0];
            }

            public String getName() {
            }

            public String getValue() {
            }
        }, new Header() {
            public HeaderElement[] getElements() throws ParseException {
            }

            public String getName() {
                return "Host";
            }

            public String getValue() {
            }
        }};
    }

    public String getIndustryWorryFreeUrl() {
        DJICareModel dJICareModel0 = this.getModel(this.inject.FY());
        if(!this.isShowIndustryWorryFreeView()) {
            return null;
        }
        StringBuilder stringBuilder0 = new StringBuilder(DJIServiceHttpApi.KS());
        JSONObject jSONObject0 = new JSONObject();
        try {
            jSONObject0.put("userid", "" + this.inject.Ga());
            jSONObject0.put("craftsn", dJICareModel0.CraftSN);
            jSONObject0.put("camerasn", dJICareModel0.GimbalSN);
            jSONObject0.put("origin", "pilot");
            jSONObject0.put("email", "");
            jSONObject0.put("phone", "");
            stringBuilder0.append("?lang=");
            stringBuilder0.append(DJICareManager.getDJIServiceLang());
            stringBuilder0.append("&request=");
            stringBuilder0.append(URLEncoder.encode(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(jSONObject0.toString(), "7EFC1C0ECC15490E", "22E6BAC2CFAF8E19")));
            return stringBuilder0.toString();
        }
        catch(Exception exception0) {
            exception0.printStackTrace();
            return stringBuilder0.toString();
        }
    }

    public DJICareModel getModel(String s) {
        return TextUtils.isEmpty(s) ? null : ((DJICareModel)V_AppUtils.IIlll(this.mContext).findById(s, DJICareModel.class));
    }

    public void init(Context context0) {

        class com.dji.active.controller.DJICareManager.1 extends Handler {
            final DJICareManager bHW;

            com.dji.active.controller.DJICareManager.1(DJICareManager dJICareManager0, Looper looper0) {
            }

            @Override  // android.os.Handler
            public void handleMessage(Message message0) {
            }
        }

    }

    public boolean isShowIndustryWorryFreeView() {
    }

    public static void log(String s, Object[] arr_object) {
    }

    public static void logRelease(String s, Object[] arr_object) {
        DJILog.logWriteE("djicare", s, "djicare", arr_object);
    }

    public void onEvent3BackgroundThread(DJINetWorkStatusEvent dJINetWorkReceiver$DJINetWorkStatusEvent0) {
    }

    public void onEvent3MainThread(FlycSnGetted dJIPublicObject$FlycSnGetted0) {

        class com.dji.active.controller.DJICareManager.2 implements ResultCallBack {
            final String bGQ;
            final DJICareManager bHW;
            final ProductType bHX;

            com.dji.active.controller.DJICareManager.2(DJICareManager dJICareManager0, String s, ProductType productType0) {
            }

            @Override  // com.dji.active.controller.DJICareManager$ResultCallBack
            public void HC() {
            }

            @Override  // com.dji.active.controller.DJICareManager$ResultCallBack
            public void onFailure(Throwable throwable0, int v, String s) {
                DJICareManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.bHW, this.bGQ, this.bHX);
                StringBuilder stringBuilder0 = new StringBuilder();
                stringBuilder0.append("onEvent3BackgroundThread onFailure, sn ");
                stringBuilder0.append(this.bGQ);
                stringBuilder0.append(", throwable :");
                stringBuilder0.append(throwable0.getMessage());
            }

            @Override  // com.dji.active.controller.DJICareManager$ResultCallBack
            public void onSuccess(String s) {
            }
        }

    }

    public static DJICareManager valueOf(String s) {
        return (DJICareManager)Enum.valueOf(DJICareManager.class, s);
    }

    public static DJICareManager[] values() {
    }
}


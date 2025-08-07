package dji.nfz;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.dji.api.FlyForbidHttpApi;
import com.dji.frame.util.V_AppUtils;
import com.dji.frame.util.V_StringUtils;
import com.google.gson.reflect.TypeToken;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataFlycGetPushUnlimitState;
import dji.midware.data.model.P3.DataFlycUploadUnlimitAreas;
import dji.midware.interfaces.DJIDataCallBack;
import dji.nfz.interfaces.DJIGetUnlimitAreaCallback;
import dji.nfz.jsonbean.DJIFlyUnlimitArea;
import dji.publics.event.ExploreEvent;
import dji.thirdparty.afinal.http.AjaxCallBack;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Semaphore;

public class NfzWhiteListProtocolManager {
    private Handler handler;
    private static NfzWhiteListProtocolManager lur;
    private static final int lus;
    private static final int luu;
    private List luv;
    private DJIGetUnlimitAreaCallback luw;
    private boolean lux;
    private Context mContext;
    private int mErrorCode;

    static {
    }

    private NfzWhiteListProtocolManager(Context context0) {

        class dji.nfz.NfzWhiteListProtocolManager.1 extends Handler {
            final NfzWhiteListProtocolManager luy;

            dji.nfz.NfzWhiteListProtocolManager.1(NfzWhiteListProtocolManager nfzWhiteListProtocolManager0, Looper looper0) {
            }

            @Override  // android.os.Handler
            public void handleMessage(Message message0) {
            }
        }

    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIGetUnlimitAreaCallback dJIGetUnlimitAreaCallback0) {
        String s = AccManager.getUserToken();
        if(V_StringUtils.isEmpty(s)) {
            if(dJIGetUnlimitAreaCallback0 != null) {
                dJIGetUnlimitAreaCallback0.onSuccess(false);
            }
            return;
        }
        V_AppUtils.IIlllllll(this.mContext).get(String.format(Locale.US, "%s?token=%s", FlyForbidHttpApi.LG(), s), new AjaxCallBack(dJIGetUnlimitAreaCallback0) {
            final NfzWhiteListProtocolManager luy;
            final DJIGetUnlimitAreaCallback luz;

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
                this.onSuccess(((String)object0));
            }

            public void onSuccess(String s) {

                class dji.nfz.NfzWhiteListProtocolManager.2.1 extends TypeToken {
                    final dji.nfz.NfzWhiteListProtocolManager.2 luA;

                    dji.nfz.NfzWhiteListProtocolManager.2.1() {
                        dji.nfz.NfzWhiteListProtocolManager.2.this = nfzWhiteListProtocolManager$20;
                        super();
                    }
                }

            }
        });
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NfzWhiteListProtocolManager nfzWhiteListProtocolManager0) {
        return nfzWhiteListProtocolManager0.lux;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIGetUnlimitAreaCallback dJIGetUnlimitAreaCallback0) {
        if(this.handler.hasMessages(1)) {
            if(dJIGetUnlimitAreaCallback0 != null) {
                dJIGetUnlimitAreaCallback0.onSuccess(false);
            }
            return;
        }
        Message message0 = Message.obtain();
        message0.what = 1;
        message0.obj = dJIGetUnlimitAreaCallback0;
        this.handler.sendMessageDelayed(message0, 500L);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, DJIDataCallBack dJIDataCallBack0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NfzWhiteListProtocolManager nfzWhiteListProtocolManager0, int v) {
    }

    static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NfzWhiteListProtocolManager nfzWhiteListProtocolManager0, List list0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NfzWhiteListProtocolManager nfzWhiteListProtocolManager0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NfzWhiteListProtocolManager nfzWhiteListProtocolManager0, DJIGetUnlimitAreaCallback dJIGetUnlimitAreaCallback0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NfzWhiteListProtocolManager nfzWhiteListProtocolManager0, boolean z) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIGetUnlimitAreaCallback dJIGetUnlimitAreaCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIFlyUnlimitArea dJIFlyUnlimitArea0, DJIGetUnlimitAreaCallback dJIGetUnlimitAreaCallback0) {
        String s = AccManager.getUserToken();
        String s1 = dJIFlyUnlimitArea0.key;
        if("".equals(s1)) {
            if(dJIGetUnlimitAreaCallback0 != null) {
                dJIGetUnlimitAreaCallback0.onSuccess(false);
            }
            return;
        }
        V_AppUtils.IIlllllll(this.mContext).get(String.format(Locale.US, "%s?token=%s&license_key=%s", "https://flysafe-api.dji.com/api/unlimit_license", s, s1), new AjaxCallBack(s1, dJIFlyUnlimitArea0, dJIGetUnlimitAreaCallback0) {
            final DJIFlyUnlimitArea luB;
            final NfzWhiteListProtocolManager luy;
            final DJIGetUnlimitAreaCallback luz;
            final String val$key;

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
        });
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, DJIDataCallBack dJIDataCallBack0) {

        class dji.nfz.NfzWhiteListProtocolManager.6 extends Thread {
            final DJIDataCallBack kgo;
            final String luC;
            final NfzWhiteListProtocolManager luy;

            dji.nfz.NfzWhiteListProtocolManager.6(NfzWhiteListProtocolManager nfzWhiteListProtocolManager0, String s, String s1, DJIDataCallBack dJIDataCallBack0) {
            }

            @Override
            public void run() {

                class dji.nfz.NfzWhiteListProtocolManager.6.1 implements DJIDataCallBack {
                    final DataFlycUploadUnlimitAreas luD;
                    final Semaphore luE;
                    final dji.nfz.NfzWhiteListProtocolManager.6 luF;

                    dji.nfz.NfzWhiteListProtocolManager.6.1(dji.nfz.NfzWhiteListProtocolManager.6 nfzWhiteListProtocolManager$60, DataFlycUploadUnlimitAreas dataFlycUploadUnlimitAreas0, Semaphore semaphore0) {
                    }

                    @Override  // dji.midware.interfaces.DJIDataCallBack
                    public void onFailure(Ccode ccode0) {
                        this.luE.release();
                        NfzWhiteListProtocolManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.luF.luy, true);
                    }

                    @Override  // dji.midware.interfaces.DJIDataCallBack
                    public void onSuccess(Object object0) {
                    }
                }

            }
        }

    }

    public List dKq() {
    }

    private void dKr() {
    }

    private void dKs() {

        class dji.nfz.NfzWhiteListProtocolManager.3 extends TypeToken {
            final NfzWhiteListProtocolManager luy;

            dji.nfz.NfzWhiteListProtocolManager.3(NfzWhiteListProtocolManager nfzWhiteListProtocolManager0) {
            }
        }


        class dji.nfz.NfzWhiteListProtocolManager.4 extends TypeToken {
            final NfzWhiteListProtocolManager luy;

            dji.nfz.NfzWhiteListProtocolManager.4(NfzWhiteListProtocolManager nfzWhiteListProtocolManager0) {
            }
        }

    }

    public static NfzWhiteListProtocolManager getInstance() {
    }

    public static NfzWhiteListProtocolManager getInstance(Context context0) {
    }

    public void onEvent3BackgroundThread(ExploreEvent exploreEvent0) {
    }

    public void onEvent3MainThread(DataFlycGetPushUnlimitState dataFlycGetPushUnlimitState0) {
    }
}


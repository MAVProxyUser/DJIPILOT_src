package dji.sdk.realname.uid;

import com.dji.service.areacode.DJIAreaCodeManger.DJIAreaCodeEvent;
import dji.common.useraccount.UserAccountState;
import dji.internal.logics.LDMPlusLogic.LDMPlusListener;
import dji.internal.useraccount.LoginVerifyController.UserAccountStateUpdatedListener;
import dji.midware.broadcastReceivers.DJINetWorkReceiver.DJINetWorkStatusEvent;
import dji.midware.util.NetworkUtils;

public class UIDProvider {
    public interface OnKeyUIDChangeListener {
        void onUpdate(String arg1);
    }

    public interface OnUIDStateChangeListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UIDState arg1);
    }

    static class SingletonHolder {
        private static final UIDProvider lKJ;

        static {
        }

        static UIDProvider dQv() {
            return SingletonHolder.lKJ;
        }
    }

    private static final String TAG;
    private String countryCode;
    private UIDState lKB;
    private boolean lKC;
    private UserAccountState lKD;
    private OnUIDStateChangeListener lKE;
    private OnKeyUIDChangeListener lKF;
    private String lKG;
    private UserAccountStateUpdatedListener lKH;
    private LDMPlusListener lKm;
    private boolean lKv;
    private String uid;

    private UIDProvider() {
    }

    UIDProvider(dji.sdk.realname.uid.UIDProvider.1 uIDProvider$10) {
    }

    private void Kkkkkkkkkkkkkkkkkkkkkk(String s, boolean z) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UserAccountState userAccountState0) {
        if(this.dQn()) {
            this.dQp();
        }
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnKeyUIDChangeListener uIDProvider$OnKeyUIDChangeListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnUIDStateChangeListener uIDProvider$OnUIDStateChangeListener0) {
    }

    private void dPY() {
    }

    private boolean dQk() {
        boolean z = NetworkUtils.isOnline();
        if(this.lKv != z) {
            this.lKv = z;
            return true;
        }
        return false;
    }

    private boolean dQn() {
    }

    private void dQo() {
    }

    private boolean dQp() {
    }

    private boolean dQq() {
    }

    public UIDState dQr() {
    }

    public String dQs() {
        return this.uid;
    }

    private void dQt() {
    }

    private void dQu() {
        OnUIDStateChangeListener uIDProvider$OnUIDStateChangeListener0 = this.lKE;
        if(uIDProvider$OnUIDStateChangeListener0 != null) {
            uIDProvider$OnUIDStateChangeListener0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lKB);
        }
    }

    public void destroy() {
    }

    public static UIDProvider getInstance() {
        return SingletonHolder.dQv();
    }

    public void init() {
    }

    public static void lambda$4vZBIoL8gB_YWqIxc5_7eO8dAnQ(UIDProvider uIDProvider0) {
        uIDProvider0.dQu();
    }

    public static void lambda$50C00wGAPhn7aBm3mhaNYoX-E84(UIDProvider uIDProvider0) {
    }

    public static void lambda$qUBRY96cpconswHSCIgl2QXpAC0(UIDProvider uIDProvider0, UserAccountState userAccountState0) {
    }

    public static void lambda$wKTyXJtESyL0NBswOMOBuf6fpkU(UIDProvider uIDProvider0, String s, boolean z) {
    }

    public void onEvent3BackgroundThread(DJIAreaCodeEvent dJIAreaCodeManger$DJIAreaCodeEvent0) {
    }

    public void onEvent3BackgroundThread(DJINetWorkStatusEvent dJINetWorkReceiver$DJINetWorkStatusEvent0) {
    }

    private boolean shouldUpdateCountryCode(DJIAreaCodeEvent dJIAreaCodeManger$DJIAreaCodeEvent0) {
    }

    public void vJ(boolean z) {
    }

    class dji.sdk.realname.uid.UIDProvider.1 {
        static final int[] $SwitchMap$dji$common$useraccount$UserAccountState;
        static final int[] lKI;

        static {
        }
    }

}


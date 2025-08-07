package dji.internal.logics;

import dji.thirdparty.rx.Observable;
import dji.thirdparty.rx.Subscription;
import dji.thirdparty.rx.schedulers.Schedulers;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;

public class LDMPlusLogic {
    public interface LDMPlusListener {
        void onUpdate(String arg1, boolean arg2);
    }

    static class LazyHolder {
        private static final LDMPlusLogic INSTANCE;

        static {
        }

        static LDMPlusLogic access$100() {
        }
    }

    private static final String TAG;
    private boolean isLDMPlus;
    private boolean isLicenseValid;
    private String licenseOwner;
    private final List listeners;
    private String phoneNum;
    private Observable timer;
    private Subscription timmerSubcription;

    private LDMPlusLogic() {
        this.licenseOwner = "";
        this.phoneNum = "";
        this.listeners = new CopyOnWriteArrayList();
        this.timer = Observable.timer(1L, TimeUnit.SECONDS).observeOn(Schedulers.computation()).repeat();
    }

    LDMPlusLogic(dji.internal.logics.LDMPlusLogic.1 lDMPlusLogic$10) {
    }

    public void addListener(LDMPlusListener lDMPlusLogic$LDMPlusListener0) {
    }

    public void destroy() {
    }

    public static LDMPlusLogic getInstance() {
    }

    public String getLicenseOwner() {
        return this.licenseOwner;
    }

    public String getPhoneNum() {
        return this.phoneNum;
    }

    public void init() {
    }

    public boolean isLDMPlus() {
    }

    public void lambda$null$0$LDMPlusLogic(LDMPlusListener lDMPlusLogic$LDMPlusListener0) {
        if(lDMPlusLogic$LDMPlusListener0 != null) {
            lDMPlusLogic$LDMPlusListener0.onUpdate(this.licenseOwner, this.isLDMPlus);
        }
    }

    public void lambda$startTimer$1$LDMPlusLogic(Long long0) {
    }

    private void removeAllListeners() {
    }

    public boolean removeListener(LDMPlusListener lDMPlusLogic$LDMPlusListener0) {
    }

    private void startTimer() {
    }

    private void stopTimer() {
    }

    private boolean updateLicense() {
    }

    class dji.internal.logics.LDMPlusLogic.1 {
    }

}


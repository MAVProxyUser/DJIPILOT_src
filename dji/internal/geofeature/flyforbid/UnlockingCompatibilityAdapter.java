package dji.internal.geofeature.flyforbid;

import android.text.TextUtils;
import dji.common.DJIFlyForbidError;
import dji.common.error.DJIFlySafeError;
import dji.common.util.CallbackUtils;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.internal.logics.whitelist.listeners.SendEncryptedListToAircraftEventListener;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.forbid.model.FlyfrbLicenseV3GroupData;
import dji.midware.interfaces.DJIDataCallBack;
import dji.nfz.interfaces.DJIGetUnlimitAreaCallback;
import dji.pilot.flyunlimit.UnlockCompatManager;
import dji.pilot.flyunlimit.interfaces.CommonHttpCallback;
import dji.pilot.flyunlimit.util.FUUtils;
import dji.pilot.flyunlimit.util.HttpJsonParseHelper;
import java.util.ArrayList;
import java.util.List;

public class UnlockingCompatibilityAdapter {
    static class LazyHolder {
        private static final UnlockingCompatibilityAdapter INSTANCE;

        static {
        }

        static UnlockingCompatibilityAdapter access$100() {
        }
    }

    private final String TAG;
    private List licenseFromServerCache;
    private List licenseGroupFromServerCache;
    private UnlockCompatManager mUnlockCompatManager;
    private List whiteListLicensesCache;

    private UnlockingCompatibilityAdapter() {
    }

    UnlockingCompatibilityAdapter(dji.internal.geofeature.flyforbid.UnlockingCompatibilityAdapter.1 unlockingCompatibilityAdapter$10) {
    }

    static List access$202(UnlockingCompatibilityAdapter unlockingCompatibilityAdapter0, List list0) {
    }

    static void access$300(UnlockingCompatibilityAdapter unlockingCompatibilityAdapter0, FlyfrbLicenseV3GroupData flyfrbLicenseV3GroupData0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void checkLicenseValidationAndUploadToAircraft(CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.internal.geofeature.flyforbid.UnlockingCompatibilityAdapter.4 implements DJIDataCallBack {
            final CompletionCallback val$callback;
            final FlyfrbLicenseV3GroupData val$item;

            dji.internal.geofeature.flyforbid.UnlockingCompatibilityAdapter.4(UnlockingCompatibilityAdapter unlockingCompatibilityAdapter0, CompletionCallback commonCallbacks$CompletionCallback0, FlyfrbLicenseV3GroupData flyfrbLicenseV3GroupData0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public FlyfrbLicenseV3GroupData getGroupDataFromDb() {
    }

    public static UnlockingCompatibilityAdapter getInstance() {
        return LazyHolder.access$100();
    }

    public List getLicenseFromDb() {
    }

    public void getUnlockedFlyZoneFromAircraft(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.internal.geofeature.flyforbid.UnlockingCompatibilityAdapter.1 implements dji.pilot.flyunlimit.interfaces.FlyfrbCommonCallbacks.CompletionCallbackWith {
            final CompletionCallbackWith val$callback;

            dji.internal.geofeature.flyforbid.UnlockingCompatibilityAdapter.1(UnlockingCompatibilityAdapter unlockingCompatibilityAdapter0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
            }

            @Override  // dji.pilot.flyunlimit.interfaces.FlyfrbCommonCallbacks$CompletionCallbackWith
            public void onFailure(DJIFlyForbidError dJIFlyForbidError0) {
            }

            @Override  // dji.pilot.flyunlimit.interfaces.FlyfrbCommonCallbacks$CompletionCallbackWith
            public void onSuccess(Object object0) {
                this.onSuccess(((List)object0));
            }

            public void onSuccess(List list0) {
            }
        }

    }

    private void init() {
        this.mUnlockCompatManager = UnlockCompatManager.getInstance();
        this.whiteListLicensesCache = new ArrayList();
    }

    public static void reloadSelfUnlockedZonesFromServer() {

        final class dji.internal.geofeature.flyforbid.UnlockingCompatibilityAdapter.5 implements DJIGetUnlimitAreaCallback {
            @Override  // dji.nfz.interfaces.DJIGetUnlimitAreaCallback
            public void onSuccess(boolean z) {
            }
        }

    }

    private void sendLicenseDataToAircraft(FlyfrbLicenseV3GroupData flyfrbLicenseV3GroupData0, CompletionCallback commonCallbacks$CompletionCallback0) {
        String s = HttpJsonParseHelper.X(flyfrbLicenseV3GroupData0.onboard_license_v3, FUUtils.dLL());
        if(TextUtils.isEmpty(s)) {
            CallbackUtils.onResult(commonCallbacks$CompletionCallback0, DJIFlySafeError.COMMON_EXECUTION_FAILED);
            return;
        }
        UnlockCompatManager.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, new SendEncryptedListToAircraftEventListener(commonCallbacks$CompletionCallback0) {
            final CompletionCallback val$callback;

            {
                UnlockingCompatibilityAdapter.this = unlockingCompatibilityAdapter0;
                this.val$callback = commonCallbacks$CompletionCallback0;
                super();
            }

            @Override  // dji.internal.logics.whitelist.listeners.SendEncryptedListToAircraftEventListener
            public void onFail(DJIFlyForbidError dJIFlyForbidError0) {
            }

            @Override  // dji.internal.logics.whitelist.listeners.SendEncryptedListToAircraftEventListener
            public void onProgressChange(int v) {
            }

            @Override  // dji.internal.logics.whitelist.listeners.SendEncryptedListToAircraftEventListener
            public void onSucceed() {
            }
        });
    }

    public void updateLocalWhiteListFromServer(CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.internal.geofeature.flyforbid.UnlockingCompatibilityAdapter.2 implements CommonHttpCallback {
            final CompletionCallback val$callback;

            dji.internal.geofeature.flyforbid.UnlockingCompatibilityAdapter.2(UnlockingCompatibilityAdapter unlockingCompatibilityAdapter0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.pilot.flyunlimit.interfaces.CommonHttpCallback
            public void onFailure(int v, String s) {
            }

            @Override  // dji.pilot.flyunlimit.interfaces.CommonHttpCallback
            public void onSuccess() {
            }
        }

    }
}


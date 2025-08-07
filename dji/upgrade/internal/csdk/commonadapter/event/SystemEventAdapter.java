package dji.upgrade.internal.csdk.commonadapter.event;

import android.content.Context;
import android.location.Location;
import com.dji.service.areacode.DJIAreaCodeManger.DJIAreaCodeEvent;
import dji.common.useraccount.UserAccountState;
import dji.internal.useraccount.AccountCenterInfo;
import dji.internal.useraccount.AccountCenterService.UserAccountStateChangeListener;
import dji.internal.util.location.PhoneLocationProvider.CustomLocationListener;
import dji.internal.util.location.PhoneLocationProvider;
import dji.midware.broadcastReceivers.DJINetWorkReceiver.DJINetWorkStatusEvent;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.store.DJISDKCacheParamValue;
import dji.upgrade.internal.csdk.commonadapter.BaseAdapter;

public class SystemEventAdapter extends BaseAdapter {
    private static final int CONNECTION_UPDATE_DELAY_TIME;
    private static final String TAG;
    private String countryAreaCodeCache;
    private PhoneLocationProvider phoneLocationProvider;
    private DJIParamAccessListener productConnectionListener;
    private Runnable updateDeviceConnectionRunnable;
    private UserAccountStateChangeListener userAccountStateChangeListener;

    public SystemEventAdapter(Context context0) {
    }

    static void access$000(SystemEventAdapter systemEventAdapter0) {
    }

    static void access$100(SystemEventAdapter systemEventAdapter0) {
    }

    static void access$200(SystemEventAdapter systemEventAdapter0) {
        systemEventAdapter0.notifyDeviceConnectionChanged();
    }

    public void lambda$new$0$SystemEventAdapter() {
    }

    private void notifyDeviceConnectionChanged() {
    }

    private void onAccountChanged() {
    }

    private void onCountryCodeUpdated() {
    }

    private void onDeviceConnectedStateChange() {
    }

    public void onEvent3BackgroundThread(DJIAreaCodeEvent dJIAreaCodeManger$DJIAreaCodeEvent0) {
    }

    public void onEvent3BackgroundThread(DJINetWorkStatusEvent dJINetWorkReceiver$DJINetWorkStatusEvent0) {
    }

    private void onNetworkReachableChanged() {
    }

    private void onPhoneLocationChanged() {
    }

    @Override  // dji.upgrade.internal.csdk.commonadapter.BaseAdapter
    public void register() {

        class dji.upgrade.internal.csdk.commonadapter.event.SystemEventAdapter.1 implements CustomLocationListener {
            final SystemEventAdapter neG;

            dji.upgrade.internal.csdk.commonadapter.event.SystemEventAdapter.1(SystemEventAdapter systemEventAdapter0) {
            }

            @Override  // dji.internal.util.location.PhoneLocationProvider$CustomLocationListener
            public void onLocationChanged(Location location0) {
            }
        }

    }

    private boolean shouldUpdateCountryCode(DJIAreaCodeEvent dJIAreaCodeManger$DJIAreaCodeEvent0) {
    }

    @Override  // dji.upgrade.internal.csdk.commonadapter.BaseAdapter
    public void unRegister() {
    }

    class dji.upgrade.internal.csdk.commonadapter.event.SystemEventAdapter.2 implements UserAccountStateChangeListener {
        final SystemEventAdapter neG;

        dji.upgrade.internal.csdk.commonadapter.event.SystemEventAdapter.2() {
            SystemEventAdapter.this = systemEventAdapter0;
            super();
        }

        @Override  // dji.internal.useraccount.AccountCenterService$UserAccountStateChangeListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UserAccountState userAccountState0, AccountCenterInfo accountCenterInfo0) {
        }
    }


    class dji.upgrade.internal.csdk.commonadapter.event.SystemEventAdapter.3 implements DJIParamAccessListener {
        final SystemEventAdapter neG;

        dji.upgrade.internal.csdk.commonadapter.event.SystemEventAdapter.3() {
            SystemEventAdapter.this = systemEventAdapter0;
            super();
        }

        @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
        public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
        }
    }

}


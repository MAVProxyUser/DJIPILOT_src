package dji.fr.adapter;

import android.content.Context;
import android.os.Handler.Callback;
import android.os.Message;
import dji.fr.logic.FRBaseAdapter;
import dji.fr.model.FRObject.FRFirmwareVersionData;
import dji.fr.natives.FRCore;
import dji.fr.utils.StaticHandler.StaticHoler;
import dji.fr.utils.StaticHandler;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.config.P3.ProductType;
import dji.midware.data.model.P3.DataADSBGetPushOriginal;
import dji.midware.data.model.P3.DataADSBGetPushWarning;
import dji.midware.data.model.P3.DataCommonGetVersion;
import dji.midware.interfaces.DJIDataCallBack;
import dji.pilot.flyforbid.DbUuidForFlyRecord;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.store.DJISDKCacheParamValue;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class FRCommonAdapter extends FRBaseAdapter implements Handler.Callback, StaticHoler, DJIParamAccessListener {
    private static final int jcY;
    private StaticHandler mHandler;

    public FRCommonAdapter(Context context0) {
    }

    private void Kkkkkkkkkkkkkkkkkk(ProductType productType0) {
    }

    static int[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FRCommonAdapter fRCommonAdapter0, String s) {
    }

    @Override  // dji.fr.logic.FRBaseAdapter
    public void cSR() {
    }

    @Override  // dji.fr.logic.FRBaseAdapter
    public void cSS() {
    }

    private void cTa() {

        class dji.fr.adapter.FRCommonAdapter.1 implements DJIDataCallBack {
            final FRFirmwareVersionData jcZ;
            final DataCommonGetVersion jda;
            final FRCommonAdapter jdb;

            dji.fr.adapter.FRCommonAdapter.1(FRCommonAdapter fRCommonAdapter0, FRFirmwareVersionData fRObject$FRFirmwareVersionData0, DataCommonGetVersion dataCommonGetVersion0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    private void cTb() {
    }

    @Override  // android.os.Handler$Callback
    public boolean handleMessage(Message message0) {
    }

    @Override  // dji.fr.utils.StaticHandler$StaticHoler
    public boolean isFinished() {
    }

    public void onEvent3BackgroundThread(ProductType productType0) {
    }

    public void onEvent3BackgroundThread(DataADSBGetPushOriginal dataADSBGetPushOriginal0) {
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataADSBGetPushWarning dataADSBGetPushWarning0) {
        if(dataADSBGetPushWarning0.getRecData() != null) {
            FRCore.updateADSBWarning(dataADSBGetPushWarning0.getRecData());
        }
    }

    public void onEvent3BackgroundThread(DbUuidForFlyRecord dbUuidForFlyRecord0) {
    }

    @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
    public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
    }

    private int[] uZ(String s) {
    }
}


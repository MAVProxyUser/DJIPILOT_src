package dji.fr.adapter;

import android.content.Context;
import android.os.Handler.Callback;
import android.os.Message;
import dji.flysafe.FlySafeLimitInfoRecordContext;
import dji.fr.logic.FRBaseAdapter;
import dji.fr.utils.StaticHandler.StaticHoler;
import dji.fr.utils.StaticHandler;
import dji.midware.component.DJIComponentManager.RcComponentType;
import dji.midware.data.manager.P3.DataEvent;
import dji.midware.data.model.P3.DataOsdGetPushDebugInfo;
import dji.midware.data.model.P3.DataRcGetPushGpsInfo;
import dji.midware.data.model.P3.DataRcGetPushParams;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.store.DJISDKCacheParamValue;

public class FRRCAdapter extends FRBaseAdapter implements Handler.Callback, StaticHoler, DJIParamAccessListener {
    private boolean hasListenerStarted;
    private static final String jdm;
    private static final int jdn;
    private RcComponentType jdo;
    private DataEvent jdp;
    private final Object jdq;
    private StaticHandler mHandler;

    public FRRCAdapter(Context context0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIParamAccessListener dJIParamAccessListener0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIParamAccessListener dJIParamAccessListener0, String[] arr_s) {
    }

    @Override  // dji.fr.logic.FRBaseAdapter
    public void cSR() {
    }

    @Override  // dji.fr.logic.FRBaseAdapter
    public void cSS() {
    }

    private void cTi() {
    }

    private void cTj() {
    }

    private void cTk() {
    }

    private boolean cTl() {
    }

    private void cTm() {
    }

    private void cTn() {
    }

    @Override  // android.os.Handler$Callback
    public boolean handleMessage(Message message0) {
    }

    @Override  // dji.fr.utils.StaticHandler$StaticHoler
    public boolean isFinished() {
    }

    public void onEvent3BackgroundThread(FlySafeLimitInfoRecordContext flySafeLimitInfoRecordContext0) {
    }

    public void onEvent3BackgroundThread(RcComponentType dJIComponentManager$RcComponentType0) {
    }

    public void onEvent3BackgroundThread(DataEvent dataEvent0) {
    }

    public void onEvent3BackgroundThread(DataOsdGetPushDebugInfo dataOsdGetPushDebugInfo0) {
    }

    public void onEvent3BackgroundThread(DataRcGetPushGpsInfo dataRcGetPushGpsInfo0) {
    }

    public void onEvent3BackgroundThread(DataRcGetPushParams dataRcGetPushParams0) {
    }

    @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
    public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
    }

    class dji.fr.adapter.FRRCAdapter.1 {
        static final int[] bHJ;

        static {
        }
    }

}


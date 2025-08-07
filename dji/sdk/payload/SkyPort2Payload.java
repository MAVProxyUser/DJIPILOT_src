package dji.sdk.payload;

import dji.common.payload.PayloadFileInfo;
import dji.common.payload.PayloadWidgetDownloadListener;
import dji.common.payload.PayloadWidgetListener;
import dji.logic.album.manager.DJIAlbumInterface.DJIAlbumPullListener;
import dji.logic.album.manager.litchis.DJIPSDKFileLoader;
import dji.logic.album.model.DJIAlbumFile;
import dji.logic.album.model.DJIAlbumFileInfo;
import dji.logic.album.model.DJIAlbumPullErrorType;
import dji.midware.data.model.common.DataPushPayLoadStatusUtils.Sender;
import dji.sdksharedlib.extension.CacheHelper;
import dji.sdksharedlib.extension.KeyHelper;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.store.DJISDKCacheParamValue;

public class SkyPort2Payload extends Payload {
    private DJIPSDKFileLoader jPt;
    private PayloadWidgetDownloadListener lJO;
    private PayloadWidgetListener lJP;
    private DJIParamAccessListener lJQ;

    private void Wwwwwwwwwwwwwwww(DJIAlbumFileInfo dJIAlbumFileInfo0, DJIAlbumPullListener dJIAlbumInterface$DJIAlbumPullListener0) {
    }

    static PayloadWidgetListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SkyPort2Payload skyPort2Payload0) {
    }

    @Override  // dji.sdk.payload.Payload
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PayloadWidgetListener payloadWidgetListener0) {
    }

    static PayloadWidgetDownloadListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SkyPort2Payload skyPort2Payload0) {
        return skyPort2Payload0.lJO;
    }

    @Override  // dji.sdk.payload.Payload
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PayloadFileInfo payloadFileInfo0, PayloadWidgetDownloadListener payloadWidgetDownloadListener0) {

        class dji.sdk.payload.SkyPort2Payload.2 implements DJIAlbumPullListener {
            final SkyPort2Payload lJR;
            final PayloadWidgetDownloadListener lJS;

            dji.sdk.payload.SkyPort2Payload.2(SkyPort2Payload skyPort2Payload0, PayloadWidgetDownloadListener payloadWidgetDownloadListener0) {
            }

            @Override  // dji.logic.album.manager.DJIAlbumInterface$DJIAlbumPullListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, long v1) {
            }

            @Override  // dji.logic.album.manager.DJIAlbumInterface$DJIAlbumPullListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, long v1, long v2) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumFile dJIAlbumFile0) {
            }

            @Override  // dji.logic.album.manager.DJIAlbumInterface$DJIAlbumPullListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumPullErrorType dJIAlbumPullErrorType0) {
            }

            @Override  // dji.logic.album.manager.DJIAlbumInterface$DJIAlbumPullListener
            public void onStart() {
            }

            @Override  // dji.logic.album.manager.DJIAlbumInterface$DJIAlbumPullListener
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.sdk.payload.Payload
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PayloadWidgetDownloadListener payloadWidgetDownloadListener0) {
        this.lJO = payloadWidgetDownloadListener0;
        CacheHelper.performAction(KeyHelper.getPayloadKey(this.index, "PayloadWidgetsFetchFile"), null, new Object[0]);
    }

    private Sender dPQ() {
    }

    @Override  // dji.sdk.payload.Payload
    public void destroy() {
    }

    @Override  // dji.sdk.payload.Payload
    public void init(int v) {
    }

    class dji.sdk.payload.SkyPort2Payload.1 implements DJIParamAccessListener {
        final SkyPort2Payload lJR;

        dji.sdk.payload.SkyPort2Payload.1() {
            SkyPort2Payload.this = skyPort2Payload0;
            super();
        }

        @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
        public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
        }
    }

}


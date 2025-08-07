package com.dji.industry.pilot.data.repository;

import com.dji.industry.pilot.data.exception.NotSupportException;
import com.dji.industry.pilot.data.exception.UnavailableException;
import com.dji.industry.pilot.data.service.AircraftService;
import com.dji.industry.pilot.domain.model.CameraIndex;
import com.dji.industry.pilot.domain.model.FrequencyBand;
import com.dji.industry.pilot.domain.repository.AirLinkRepository;
import com.dji.industry.pilot.domain.repository.CameraRepository;
import com.dji.industry.pilot.domain.repository.RemoteControllerRepository;
import dji.common.airlink.ChannelInterference;
import dji.common.airlink.FrequencyInterference;
import dji.common.airlink.LightbridgeDataRate;
import dji.common.airlink.LightbridgeFrequencyBand;
import dji.common.airlink.PhysicalSource;
import dji.common.camera.SettingsDefinitions.CameraType;
import dji.common.mobilenetwork.MobileNetworkConnectionState;
import dji.common.mobilenetwork.MobileNetworkState;
import dji.internal.airlink.CameraVideoStream;
import dji.internal.geofeature.flyforbid.Utils;
import dji.internal.mobilenetwork.MobileNetworkLinkType;
import dji.keysdk.AirLinkKey;
import dji.keysdk.MobileNetworkKey;
import dji.sdk.airlink.AirLink;
import io.reactivex.Emitter;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.schedulers.Schedulers;
import java.util.List;

public class AirLinkDataRepository extends ComponentDataRepository implements AirLinkRepository {
    private static final String TAG;
    private final String cNb;
    private final String cNc;
    private RemoteControllerRepository cNd;
    private CameraRepository cNe;
    private CameraStreamRepository cNf;

    public AirLinkDataRepository(RemoteControllerRepository remoteControllerRepository0, CameraRepository cameraRepository0, CameraStreamRepository cameraStreamRepository0) {
    }

    private static Boolean O0(Object object0) throws Exception {
    }

    private static MobileNetworkState O00(Object object0) throws Exception {
    }

    private static MobileNetworkState O000(Object object0) throws Exception {
        return (MobileNetworkState)object0;
    }

    private static MobileNetworkConnectionState O0000(Object object0) throws Exception {
    }

    private static Boolean OO00(Object object0) throws Exception {
    }

    private static Integer[] OO000(Object object0) throws Exception {
    }

    private static FrequencyBand OO0000(Object object0) throws Exception {
    }

    private CameraIndex[] OO00000(Object object0) throws Exception {
    }

    private CameraIndex OO000000(Object object0) throws Exception {
    }

    private static Boolean OO0000000(Object object0) throws Exception {
    }

    private Boolean OO00000000(Object object0) throws Exception {
    }

    private static Boolean OO000000000(Object object0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.domain.repository.AirLinkRepository
    public Observable Ooo(float f) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.AirLinkRepository
    public Observable Oooo(float f) {
    }

    private void Wwwwwwwwwwwwwwwwwww(ObservableEmitter observableEmitter0) throws Exception {
        AirLink airLink0 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(observableEmitter0);
        if(airLink0 == null) {
            return;
        }
        if(airLink0.isLightbridgeLinkSupported()) {
            if(airLink0.getLightbridgeLink() != null) {
                airLink0.getLightbridgeLink().getChannelNumber(new CompletionCallbackWith(this, observableEmitter0));
                return;
            }
            observableEmitter0.onError(new UnavailableException("air link is null"));
            return;
        }
        if(airLink0.isOcuSyncLinkSupported()) {
            if(airLink0.getOcuSyncLink() != null) {
                airLink0.getOcuSyncLink().getChannelNumber(new CompletionCallbackWith(this, observableEmitter0));
                return;
            }
            observableEmitter0.onError(new UnavailableException("air link is null"));
            return;
        }
        observableEmitter0.onError(new NotSupportException("not support"));
    }

    private void Wwwwwwwwwwwwwwwwwwww(ObservableEmitter observableEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwww(Throwable throwable0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwww(ObservableEmitter observableEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwww(ObservableEmitter observableEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwww(ObservableEmitter observableEmitter0) throws Exception {
        AirLink airLink0 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(observableEmitter0);
        if(airLink0 == null) {
            return;
        }
        if(airLink0.isLightbridgeLinkSupported()) {
            if(airLink0.getLightbridgeLink() != null) {
                airLink0.getLightbridgeLink().getSupportedFrequencyBands(new CompletionCallbackWith(this, observableEmitter0));
                return;
            }
            observableEmitter0.onError(new UnavailableException("air link is null"));
            return;
        }
        observableEmitter0.onError(new NotSupportException("not support"));
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwww(ObservableEmitter observableEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwww(ObservableEmitter observableEmitter0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.domain.repository.AirLinkRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0) {
        CameraType settingsDefinitions$CameraType0 = CameraDataRepository.Illlllllllllllll(cameraIndex0);
        if(settingsDefinitions$CameraType0 == CameraType.OTHER) {
            return Observable.just(Boolean.valueOf(false));
        }
        PhysicalSource physicalSource0 = this.cNf.Oooooooo(cameraIndex0);
        CameraVideoStream cameraVideoStream0 = new CameraVideoStream(settingsDefinitions$CameraType0);
        cameraVideoStream0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(physicalSource0);
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AirLinkKey.createOcuSyncLinkKey("MasterLiveVideoCamera"), cameraVideoStream0);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwww(ObservableEmitter observableEmitter0) throws Exception {
        AirLink airLink0 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(observableEmitter0);
        if(airLink0 != null) {
            if(airLink0.isLightbridgeLinkSupported()) {
                if(airLink0.getLightbridgeLink() != null) {
                    airLink0.getLightbridgeLink().getEXTVideoInputPortEnabled(new CompletionCallbackWith(this, observableEmitter0));
                    return;
                }
                observableEmitter0.onError(new UnavailableException("air link is null"));
                return;
            }
            observableEmitter0.onError(new NotSupportException("not support"));
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwww(ObservableEmitter observableEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, ObservableEmitter observableEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, ObservableEmitter observableEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, ObservableEmitter observableEmitter0) throws Exception {
    }

    private static FrequencyBand Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LightbridgeFrequencyBand lightbridgeFrequencyBand0) throws Exception {
    }

    private AirLink Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Emitter emitter0) {
    }

    private static Boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MobileNetworkState mobileNetworkState0, MobileNetworkState mobileNetworkState1, MobileNetworkConnectionState mobileNetworkConnectionState0) throws Exception {
    }

    private static Integer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LightbridgeDataRate lightbridgeDataRate0) throws Exception {
    }

    private static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LightbridgeFrequencyBand[] arr_lightbridgeFrequencyBand) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, ObservableEmitter observableEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, ObservableEmitter observableEmitter0) throws Exception {
        LightbridgeDataRate lightbridgeDataRate0 = LightbridgeDataRate.find(v + 1);
        if(lightbridgeDataRate0 == LightbridgeDataRate.UNKNOWN) {
            observableEmitter0.onNext(Boolean.valueOf(false));
            observableEmitter0.onComplete();
            return;
        }
        AirLink airLink0 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(observableEmitter0);
        if(airLink0 == null) {
            return;
        }
        if(airLink0.isLightbridgeLinkSupported()) {
            if(airLink0.getLightbridgeLink() != null) {
                airLink0.getLightbridgeLink().setDataRate(lightbridgeDataRate0, new CompletionCallback(this, observableEmitter0));
                return;
            }
            observableEmitter0.onError(new UnavailableException("air link is null"));
            return;
        }
        observableEmitter0.onError(new NotSupportException("not support"));
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FrequencyBand frequencyBand0, ObservableEmitter observableEmitter0) throws Exception {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObservableEmitter observableEmitter0, ChannelInterference[] arr_channelInterference) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObservableEmitter observableEmitter0, FrequencyInterference[] arr_frequencyInterference) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, ObservableEmitter observableEmitter0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.domain.repository.AirLinkRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, boolean z) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.AirLinkRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FrequencyBand frequencyBand0) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.AirLinkRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex[] arr_cameraIndex) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.AirLinkRepository
    public Observable aX(boolean z) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.AirLinkRepository
    public Observable aY(boolean z) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.AirLinkRepository
    public Observable abH() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.AirLinkRepository
    public Observable abI() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.AirLinkRepository
    public Observable abJ() {
        return Observable.create(new -..Lambda.AirLinkDataRepository.8XKgXmjPFwunBxSHaSAEEqIZP_8(this)).subscribeOn(Schedulers.ekL());
    }

    @Override  // com.dji.industry.pilot.domain.repository.AirLinkRepository
    public Observable abK() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.AirLinkRepository
    public Observable abL() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.AirLinkRepository
    public Observable abM() {
        return Observable.create(new -..Lambda.AirLinkDataRepository.krKymkpMQhRoMguvwtcz89N_jy4(this)).map(-..Lambda.AirLinkDataRepository.g41I0sR_WDQChJn1nTNC806wr7E.INSTANCE).subscribeOn(Schedulers.ekL());
    }

    @Override  // com.dji.industry.pilot.domain.repository.AirLinkRepository
    public Observable abN() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.AirLinkRepository
    public Observable abO() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.AirLinkRepository
    public Observable abP() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.AirLinkRepository
    public Observable abQ() {
        return Observable.create(new -..Lambda.AirLinkDataRepository.M2JbujU04LFYA2xkw4ga1Y2iJf0(this)).onErrorReturnItem(Float.valueOf(0.8f)).subscribeOn(Schedulers.ekL());
    }

    @Override  // com.dji.industry.pilot.domain.repository.AirLinkRepository
    public Observable abR() {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AirLinkKey.createOcuSyncLinkKey("SdrVideoStreamCameras")).map(new -..Lambda.AirLinkDataRepository.5vGznnJsBgVSeKqrNRqJyH8hsDs(this));
    }

    @Override  // com.dji.industry.pilot.domain.repository.AirLinkRepository
    public Observable abS() {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MobileNetworkKey.create("ImageTransmissionSource"), true).map(new -..Lambda.AirLinkDataRepository.xR7VpE0ThUHhahbcHyQRL-qlwQI(this));
    }

    @Override  // com.dji.industry.pilot.domain.repository.AirLinkRepository
    public CameraIndex abT() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.AirLinkRepository
    public Boolean abU() {
        return !Utils.isInChina() || !AircraftService.isPM430Platform() ? Boolean.valueOf(false) : Boolean.valueOf(true);
    }

    @Override  // com.dji.industry.pilot.domain.repository.AirLinkRepository
    public Observable abV() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.AirLinkRepository
    public Observable abW() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.AirLinkRepository
    public Observable abX() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.AirLinkRepository
    public Observable abY() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.AirLinkRepository
    public Observable abZ() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.AirLinkRepository
    public Observable aca() {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MobileNetworkKey.createLinkKey("SwitchLinkType"), true).onErrorReturnItem(MobileNetworkLinkType.LINK_SDR).map(-..Lambda.AirLinkDataRepository.F14xybjalVJoQdSIegzLz8Vafbk.INSTANCE);
    }

    @Override  // com.dji.industry.pilot.domain.repository.AirLinkRepository
    public Observable acb() {
        MobileNetworkKey mobileNetworkKey0 = MobileNetworkKey.create("RemoteControllerNetworkState");
        MobileNetworkKey mobileNetworkKey1 = MobileNetworkKey.create("AircraftNetworkState");
        MobileNetworkKey mobileNetworkKey2 = MobileNetworkKey.createLinkKey("LteLinkState");
        MobileNetworkState mobileNetworkState0 = new MobileNetworkState();
        return Observable.combineLatest(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(mobileNetworkKey0, false).startWith(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(mobileNetworkKey0, mobileNetworkState0)).map(-..Lambda.AirLinkDataRepository.Xms5y2VXBX5-Gn8bUcuj7e6IQZI.INSTANCE), this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(mobileNetworkKey1, false).startWith(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(mobileNetworkKey1, mobileNetworkState0)).map(-..Lambda.AirLinkDataRepository.sUP-o5CYEX_gy09_i4uqvN5eZqI.INSTANCE), this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(mobileNetworkKey2, false).startWith(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(mobileNetworkKey2, MobileNetworkConnectionState.UNKNOWN)).map(-..Lambda.AirLinkDataRepository.8SFzdbx2Hl2vwqWQR4dE5EF9t3s.INSTANCE), -..Lambda.AirLinkDataRepository.izPoW5qPUW1KbQtc_xYz_SB6o0g.INSTANCE);
    }

    @Override  // com.dji.industry.pilot.domain.repository.AirLinkRepository
    public Observable acc() {
    }

    private void acd() {
    }

    private void ace() throws Exception {
    }

    private void acf() throws Exception {
    }

    private AirLink getAirLink() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.AirLinkRepository
    public boolean isLteUsing() {
        return (((Boolean)this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(MobileNetworkKey.createLinkKey("IsMobileNetworkUsing"), Boolean.valueOf(false))).booleanValue()) && (this.abU().booleanValue());
    }

    @Override  // com.dji.industry.pilot.domain.repository.AirLinkRepository
    public Observable kq(int v) {
        return Observable.create(new -..Lambda.AirLinkDataRepository.ssm-swy58z6phP36rJ1H1Fbpq8E(this, v)).subscribeOn(Schedulers.ekL());
    }

    @Override  // com.dji.industry.pilot.domain.repository.AirLinkRepository
    public Observable kr(int v) {
    }

    public static void lambda$28W-YFTb2FtCgaTUiVJUU0d0lDs(ObservableEmitter observableEmitter0, ChannelInterference[] arr_channelInterference) {
    }

    public static void lambda$3Q1xaEokcEP-KJLFErDvMDiJ0Rk(ObservableEmitter observableEmitter0, FrequencyInterference[] arr_frequencyInterference) {
    }

    public static Boolean lambda$3ye6ZUinO1Egtko49m59O0XQEfE(Object object0) {
    }

    public static Boolean lambda$40yg9nIoHDygNR5GlVmqkTomM-k(Object object0) {
    }

    public static Integer lambda$4KgNlWrWbdVxKKRZv_0exop-yV0(LightbridgeDataRate lightbridgeDataRate0) {
    }

    public static CameraIndex[] lambda$5vGznnJsBgVSeKqrNRqJyH8hsDs(AirLinkDataRepository airLinkDataRepository0, Object object0) {
    }

    public static MobileNetworkConnectionState lambda$8SFzdbx2Hl2vwqWQR4dE5EF9t3s(Object object0) {
    }

    public static void lambda$8XKgXmjPFwunBxSHaSAEEqIZP_8(AirLinkDataRepository airLinkDataRepository0, ObservableEmitter observableEmitter0) {
        airLinkDataRepository0.Wwwwwwwwwwwwwwwwwwww(observableEmitter0);
    }

    public static void lambda$AsXnwpemfA7Pl1trghLuTt37Tmo(AirLinkDataRepository airLinkDataRepository0, boolean z, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$BBvox8WTieQ_jKbzhpKYCyVYZr0(AirLinkDataRepository airLinkDataRepository0, ObservableEmitter observableEmitter0) {
        airLinkDataRepository0.Wwwwwwwwwwwwwwwwwwwwwwwwwww(observableEmitter0);
    }

    public static void lambda$CgclHoU2N2Gc9YGFrTAr4t98Eto(AirLinkDataRepository airLinkDataRepository0, boolean z, ObservableEmitter observableEmitter0) {
        airLinkDataRepository0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(z, observableEmitter0);
    }

    public static void lambda$DAIo6EiXZ6PEg_pcQ2q8sTae4Rc(AirLinkDataRepository airLinkDataRepository0, Throwable throwable0) {
    }

    public static Boolean lambda$F14xybjalVJoQdSIegzLz8Vafbk(Object object0) {
    }

    public static Boolean lambda$HuPXBSSmmnIcRWkx4rdhTHON6xo(Object object0) {
    }

    public static void lambda$M2JbujU04LFYA2xkw4ga1Y2iJf0(AirLinkDataRepository airLinkDataRepository0, ObservableEmitter observableEmitter0) {
        airLinkDataRepository0.Wwwwwwwwwwwwwwwwwwwwwwwww(observableEmitter0);
    }

    public static void lambda$MDgroD4qr2_vkYzQVGBOS8VDYlk(AirLinkDataRepository airLinkDataRepository0, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$O2c2ukgPraOEZaspp94K8R-CLrQ(AirLinkDataRepository airLinkDataRepository0, ObservableEmitter observableEmitter0) {
        airLinkDataRepository0.Wwwwwwwwwwwwwwwwwwwwwwww(observableEmitter0);
    }

    public static void lambda$QVxzGEaosxqVRrai9PKVTJLnmUI(AirLinkDataRepository airLinkDataRepository0, int v, ObservableEmitter observableEmitter0) {
    }

    public static FrequencyBand lambda$Qlh7nl9CIBgH6DrqybP8ZmBuGT0(Object object0) {
        return AirLinkDataRepository.OO0000(object0);
    }

    public static MobileNetworkState lambda$Xms5y2VXBX5-Gn8bUcuj7e6IQZI(Object object0) {
    }

    public static void lambda$aruDuGVbLK_UlEqKYiWnoivQBuE(AirLinkDataRepository airLinkDataRepository0, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$dIbG_UTDyrJeUFGeovUSf9WQA6I(AirLinkDataRepository airLinkDataRepository0, ObservableEmitter observableEmitter0) {
    }

    public static FrequencyBand lambda$g41I0sR_WDQChJn1nTNC806wr7E(LightbridgeFrequencyBand lightbridgeFrequencyBand0) {
    }

    public static void lambda$gmJ8pRlXSD1uRWD2d3WRFqwSyrk(AirLinkDataRepository airLinkDataRepository0, float f, ObservableEmitter observableEmitter0) {
    }

    public static Boolean lambda$izPoW5qPUW1KbQtc_xYz_SB6o0g(MobileNetworkState mobileNetworkState0, MobileNetworkState mobileNetworkState1, MobileNetworkConnectionState mobileNetworkConnectionState0) {
    }

    public static void lambda$krKymkpMQhRoMguvwtcz89N_jy4(AirLinkDataRepository airLinkDataRepository0, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$ln24u7KENzfLV0AcBGlaW43DnFA(AirLinkDataRepository airLinkDataRepository0, float f, ObservableEmitter observableEmitter0) {
    }

    public static Boolean lambda$pKsQJV6od79lN-OQzIfanWBI67U(AirLinkDataRepository airLinkDataRepository0, Object object0) {
        return airLinkDataRepository0.OO00000000(object0);
    }

    public static void lambda$rO16ZQf0io8umfk7j-LHcmdIC40(AirLinkDataRepository airLinkDataRepository0) {
    }

    public static MobileNetworkState lambda$sUP-o5CYEX_gy09_i4uqvN5eZqI(Object object0) {
    }

    public static void lambda$ssm-swy58z6phP36rJ1H1Fbpq8E(AirLinkDataRepository airLinkDataRepository0, int v, ObservableEmitter observableEmitter0) {
        airLinkDataRepository0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, observableEmitter0);
    }

    public static void lambda$t1SvXfpBIkgJoRol568xqQnrSnA(AirLinkDataRepository airLinkDataRepository0) {
    }

    public static Integer[] lambda$trY1D-e8VfH5Htn9r65PxhrSSTM(Object object0) {
    }

    public static CameraIndex lambda$xR7VpE0ThUHhahbcHyQRL-qlwQI(AirLinkDataRepository airLinkDataRepository0, Object object0) {
    }

    public static List lambda$z_d-j_Jfq1D2Xd8EHmnCPYJnhWo(LightbridgeFrequencyBand[] arr_lightbridgeFrequencyBand) {
    }
}


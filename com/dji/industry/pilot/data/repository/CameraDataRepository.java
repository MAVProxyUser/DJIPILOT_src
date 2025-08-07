package com.dji.industry.pilot.data.repository;

import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.RectF;
import com.dji.industry.pandora.logger.LogUtil;
import com.dji.industry.pandora.utils.ConvertUtil;
import com.dji.industry.pilot.data.repository.mapper.AircraftDataMapper;
import com.dji.industry.pilot.data.service.AircraftService;
import com.dji.industry.pilot.domain.model.CameraIndex;
import com.dji.industry.pilot.domain.model.CameraSetting.CameraAperture;
import com.dji.industry.pilot.domain.model.CameraSetting.CameraExposureCompensation;
import com.dji.industry.pilot.domain.model.CameraSetting.CameraExposureMode;
import com.dji.industry.pilot.domain.model.CameraSetting.CameraMeteringMode;
import com.dji.industry.pilot.domain.model.CameraSetting.Orientation;
import com.dji.industry.pilot.domain.model.CameraSetting.ThermalMeasurementMode;
import com.dji.industry.pilot.domain.model.PayloadDeviceType;
import com.dji.industry.pilot.domain.model.PhotoRatio;
import com.dji.industry.pilot.domain.model.SDCardState;
import com.dji.industry.pilot.domain.model.StabilizationState;
import com.dji.industry.pilot.domain.model.TemperatureAggregation;
import com.dji.industry.pilot.domain.model.VideoResolution;
import com.dji.industry.pilot.domain.repository.CameraRepository;
import dji.common.camera.CameraUtils;
import dji.common.camera.ResolutionAndFrameRate;
import dji.common.camera.SettingsDefinitions.CameraMode;
import dji.common.camera.SettingsDefinitions.CameraType;
import dji.common.camera.SettingsDefinitions.DisplayMode;
import dji.common.camera.SettingsDefinitions.ExposureCompensation;
import dji.common.camera.SettingsDefinitions.OpticalZoomSpec;
import dji.common.camera.SettingsDefinitions.PIPPosition;
import dji.common.camera.SettingsDefinitions.PhotoAspectRatio;
import dji.common.camera.SettingsDefinitions.ShootPhotoMode;
import dji.common.camera.SettingsDefinitions.ThermalProfile;
import dji.common.camera.StorageState.Callback;
import dji.common.camera.StorageState;
import dji.common.camera.ThermalAreaTemperatureAggregations;
import dji.common.error.DJIError;
import dji.common.product.Model;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.internal.camera.XT2Camera;
import dji.internal.logics.CommonUtil;
import dji.keysdk.CameraKey;
import dji.keysdk.KeyManager;
import dji.keysdk.PayloadKey;
import dji.keysdk.callback.KeyListener;
import dji.sdk.base.BaseProduct;
import dji.sdk.camera.Camera;
import dji.sdk.camera.Lens.TemperatureDataCallback;
import dji.sdk.camera.Lens;
import io.reactivex.Completable;
import io.reactivex.CompletableEmitter;
import io.reactivex.CompletableSource;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.util.List;

public class CameraDataRepository extends ComponentDataRepository implements CameraRepository {
    private static final String TAG;
    private CameraStreamRepository cNf;
    private static final String cNs;
    private static final String cNt;
    private static final String cNu;
    private static final String cNv;
    private static final String cNw;

    public CameraDataRepository(CameraStreamRepository cameraStreamRepository0) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable IIl(CameraIndex cameraIndex0) {

        class com.dji.industry.pilot.data.repository.CameraDataRepository.48 implements Function {
            final CameraDataRepository cNy;

            com.dji.industry.pilot.data.repository.CameraDataRepository.48(CameraDataRepository cameraDataRepository0) {
            }

            public Integer Uuuuuu(Object object0) throws Exception {
                return ((PIPPosition)object0).value();
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        }

    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable IIll(CameraIndex cameraIndex0) {

        class com.dji.industry.pilot.data.repository.CameraDataRepository.47 implements Function {
            final CameraDataRepository cNy;

            com.dji.industry.pilot.data.repository.CameraDataRepository.47(CameraDataRepository cameraDataRepository0) {
            }

            public Integer Uuuuuu(Object object0) throws Exception {
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
                return (Integer)object0;
            }
        }

    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable IIlll(CameraIndex cameraIndex0) {

        class com.dji.industry.pilot.data.repository.CameraDataRepository.46 implements Function {
            final CameraDataRepository cNy;

            com.dji.industry.pilot.data.repository.CameraDataRepository.46(CameraDataRepository cameraDataRepository0) {
            }

            public Integer Uuuuuu(Object object0) throws Exception {
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        }

    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable IIllll(CameraIndex cameraIndex0) {
        if(this.IIlllllll(cameraIndex0) == null) {
            LogUtil.e(("no camera " + cameraIndex0), new Object[0]);
            return Observable.just(Integer.valueOf(0));
        }
        com.dji.industry.pilot.data.repository.CameraDataRepository.45 cameraDataRepository$450 = new Function() {
            final CameraDataRepository cNy;

            public Integer Uuuuuu(Object object0) throws Exception {
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        };
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraKey.createLensKey("BlendingLevel", cameraIndex0.value(), CommonUtil.getIrLensIndex(cameraIndex0.value()))).map(cameraDataRepository$450);
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable IIlllll(CameraIndex cameraIndex0) {

        class com.dji.industry.pilot.data.repository.CameraDataRepository.44 implements Function {
            final CameraDataRepository cNy;

            com.dji.industry.pilot.data.repository.CameraDataRepository.44(CameraDataRepository cameraDataRepository0) {
            }

            public Integer Uuuuuu(Object object0) throws Exception {
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        }

    }

    private Camera IIllllll(CameraIndex cameraIndex0) {
        CameraType settingsDefinitions$CameraType0 = CameraDataRepository.Illlllllllllllll(cameraIndex0);
        if(settingsDefinitions$CameraType0 != CameraType.DJICameraTypeFC1705 && settingsDefinitions$CameraType0 != CameraType.DJICameraTypeFC2403) {
            return CameraDataRepository.kz(cameraIndex0.value());
        }
        List list0 = CameraDataRepository.getCameras();
        if(list0 != null && !list0.isEmpty()) {
            for(Object object0: list0) {
                Camera camera0 = (Camera)object0;
                if(!(camera0 instanceof XT2Camera)) {
                    continue;
                }
                return camera0;
            }
        }
        return null;
    }

    private Camera IIlllllll(CameraIndex cameraIndex0) {
    }

    private Observable IIllllllll(CameraIndex cameraIndex0) {

        class com.dji.industry.pilot.data.repository.CameraDataRepository.42 implements ObservableOnSubscribe {
            final CameraIndex cNx;
            final CameraDataRepository cNy;

            com.dji.industry.pilot.data.repository.CameraDataRepository.42(CameraDataRepository cameraDataRepository0, CameraIndex cameraIndex0) {
            }

            @Override  // io.reactivex.ObservableOnSubscribe
            public void subscribe(ObservableEmitter observableEmitter0) throws Exception {
            }
        }

    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public boolean IIlllllllll(CameraIndex cameraIndex0) {
        CameraType settingsDefinitions$CameraType0 = CameraDataRepository.Illlllllllllllll(cameraIndex0);
        return settingsDefinitions$CameraType0 == CameraType.DJICameraTypeGD600 || settingsDefinitions$CameraType0 == CameraType.DJICameraTypeFC1705 || (this.Illllllllllllllll(cameraIndex0)) || settingsDefinitions$CameraType0 == CameraType.DJICameraTypeFC240 || settingsDefinitions$CameraType0 == CameraType.DJICameraTypeFC240_1 || settingsDefinitions$CameraType0 == CameraType.DJICameraTypeFC245_IMX477 || settingsDefinitions$CameraType0 == CameraType.DJICameraTypeWM247;
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable Il(CameraIndex cameraIndex0) {
        com.dji.industry.pilot.data.repository.CameraDataRepository.41 cameraDataRepository$410 = new Function() {
            final CameraDataRepository cNy;

            public String Uuuuuuuuu(Object object0) throws Exception {
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        };
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraKey.create("CameraType", cameraIndex0.ordinal())).map(cameraDataRepository$410);
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable Ill(CameraIndex cameraIndex0) {
        com.dji.industry.pilot.data.repository.CameraDataRepository.40 cameraDataRepository$400 = new Function() {
            final CameraDataRepository cNy;

            public CameraMeteringMode Uuuuuuu(Object object0) throws Exception {
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        };
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraKey.createLensKey("MeteringMode", cameraIndex0.value(), CommonUtil.getCurrentLensIndex(cameraIndex0.value()))).map(cameraDataRepository$400);
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable Illl(CameraIndex cameraIndex0) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable Illll(CameraIndex cameraIndex0) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public boolean Illlll(CameraIndex cameraIndex0) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable Illllll(CameraIndex cameraIndex0) {

        class com.dji.industry.pilot.data.repository.CameraDataRepository.39 implements Function {
            final CameraDataRepository cNy;

            com.dji.industry.pilot.data.repository.CameraDataRepository.39(CameraDataRepository cameraDataRepository0) {
            }

            public StabilizationState Uuuuuuuu(Object object0) throws Exception {
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        }

    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public boolean Illlllll(CameraIndex cameraIndex0) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable Illllllll(CameraIndex cameraIndex0) {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraKey.create("CameraOrientationRange", this.OO0(cameraIndex0).value())).map(-..Lambda.CameraDataRepository.-enGdK3ONnuKYsbGhVjQHOqTzvs.INSTANCE);
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable Illlllllll(CameraIndex cameraIndex0) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable Illllllllll(CameraIndex cameraIndex0) {

        class com.dji.industry.pilot.data.repository.CameraDataRepository.38 implements Function {
            final CameraDataRepository cNy;

            com.dji.industry.pilot.data.repository.CameraDataRepository.38() {
                CameraDataRepository.this = cameraDataRepository0;
                super();
            }

            public Boolean Uuuuuuuuuu(Object object0) throws Exception {
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        }

    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable Illlllllllll(CameraIndex cameraIndex0) {

        class com.dji.industry.pilot.data.repository.CameraDataRepository.37 implements ObservableOnSubscribe {
            final CameraIndex cNx;
            final CameraDataRepository cNy;

            com.dji.industry.pilot.data.repository.CameraDataRepository.37(CameraDataRepository cameraDataRepository0, CameraIndex cameraIndex0) {
            }

            @Override  // io.reactivex.ObservableOnSubscribe
            public void subscribe(ObservableEmitter observableEmitter0) throws Exception {
            }
        }

    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable Illllllllllll(CameraIndex cameraIndex0) {

        class com.dji.industry.pilot.data.repository.CameraDataRepository.34 implements Function {
            final CameraDataRepository cNy;

            com.dji.industry.pilot.data.repository.CameraDataRepository.34(CameraDataRepository cameraDataRepository0) {
            }

            public Integer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraMode settingsDefinitions$CameraMode0) throws Exception {
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        }


        class com.dji.industry.pilot.data.repository.CameraDataRepository.35 implements ObservableOnSubscribe {
            final CameraIndex cNx;
            final CameraDataRepository cNy;

            com.dji.industry.pilot.data.repository.CameraDataRepository.35(CameraDataRepository cameraDataRepository0, CameraIndex cameraIndex0) {
            }

            private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(KeyManager keyManager0, KeyListener keyListener0) throws Exception {
            }

            public static void lambda$5U5qBRqaPm9usVZ9MG0HnqccGjc(KeyManager keyManager0, KeyListener keyListener0) {
                com.dji.industry.pilot.data.repository.CameraDataRepository.35.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(keyManager0, keyListener0);
            }

            @Override  // io.reactivex.ObservableOnSubscribe
            public void subscribe(ObservableEmitter observableEmitter0) throws Exception {

                class com.dji.industry.pilot.data.repository.CameraDataRepository.35.1 implements KeyListener {
                    final ObservableEmitter cBN;
                    final com.dji.industry.pilot.data.repository.CameraDataRepository.35 cNM;

                    com.dji.industry.pilot.data.repository.CameraDataRepository.35.1(com.dji.industry.pilot.data.repository.CameraDataRepository.35 cameraDataRepository$350, ObservableEmitter observableEmitter0) {
                    }

                    @Override  // dji.keysdk.callback.KeyListener
                    public void onValueChange(Object object0, Object object1) {
                    }
                }

            }
        }

    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable Illlllllllllll(CameraIndex cameraIndex0) {
        return Observable.create(new ObservableOnSubscribe(cameraIndex0) {
            final CameraIndex cNx;
            final CameraDataRepository cNy;

            private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(KeyManager keyManager0, KeyListener keyListener0) throws Exception {
            }

            public static void lambda$6OPdtfBs7E06wGjYgue8uI1DZGk(KeyManager keyManager0, KeyListener keyListener0) {
            }

            @Override  // io.reactivex.ObservableOnSubscribe
            public void subscribe(ObservableEmitter observableEmitter0) throws Exception {

                class com.dji.industry.pilot.data.repository.CameraDataRepository.33.1 implements KeyListener {
                    final ObservableEmitter cBN;
                    final com.dji.industry.pilot.data.repository.CameraDataRepository.33 cNL;

                    com.dji.industry.pilot.data.repository.CameraDataRepository.33.1(com.dji.industry.pilot.data.repository.CameraDataRepository.33 cameraDataRepository$330, ObservableEmitter observableEmitter0) {
                    }

                    @Override  // dji.keysdk.callback.KeyListener
                    public void onValueChange(Object object0, Object object1) {
                        if(!this.cBN.isDisposed()) {
                            if(object1 != null) {
                                this.cBN.onNext(((ResolutionAndFrameRate)object1).getResolution());
                                return;
                            }
                        }
                        else if(KeyManager.getInstance() != null) {
                            KeyManager.getInstance().removeListener(this);
                        }
                    }
                }

            }
        }).map(new Function() {
            final CameraDataRepository cNy;

            public VideoResolution Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dji.common.camera.SettingsDefinitions.VideoResolution settingsDefinitions$VideoResolution0) throws Exception {
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        }).subscribeOn(Schedulers.ekL());
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable Illllllllllllll(CameraIndex cameraIndex0) {

        class com.dji.industry.pilot.data.repository.CameraDataRepository.30 implements Function {
            final CameraDataRepository cNy;

            com.dji.industry.pilot.data.repository.CameraDataRepository.30(CameraDataRepository cameraDataRepository0) {
            }

            public PhotoRatio Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PhotoAspectRatio settingsDefinitions$PhotoAspectRatio0) throws Exception {
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        }


        class com.dji.industry.pilot.data.repository.CameraDataRepository.31 implements ObservableOnSubscribe {
            final CameraIndex cNx;
            final CameraDataRepository cNy;

            com.dji.industry.pilot.data.repository.CameraDataRepository.31(CameraDataRepository cameraDataRepository0, CameraIndex cameraIndex0) {
            }

            private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(KeyManager keyManager0, KeyListener keyListener0) throws Exception {
            }

            public static void lambda$sciIkI6DStfClDzqUpiV6K-QJtE(KeyManager keyManager0, KeyListener keyListener0) {
            }

            @Override  // io.reactivex.ObservableOnSubscribe
            public void subscribe(ObservableEmitter observableEmitter0) throws Exception {

                class com.dji.industry.pilot.data.repository.CameraDataRepository.31.1 implements KeyListener {
                    final ObservableEmitter cBN;
                    final com.dji.industry.pilot.data.repository.CameraDataRepository.31 cNK;

                    com.dji.industry.pilot.data.repository.CameraDataRepository.31.1(com.dji.industry.pilot.data.repository.CameraDataRepository.31 cameraDataRepository$310, ObservableEmitter observableEmitter0) {
                    }

                    @Override  // dji.keysdk.callback.KeyListener
                    public void onValueChange(Object object0, Object object1) {
                    }
                }

            }
        }

    }

    public static CameraType Illlllllllllllll(CameraIndex cameraIndex0) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public boolean Illllllllllllllll(CameraIndex cameraIndex0) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable Illlllllllllllllll(CameraIndex cameraIndex0) {
        if(this.IIlllllll(cameraIndex0) == null) {
            return Observable.just("");
        }
        com.dji.industry.pilot.data.repository.CameraDataRepository.29 cameraDataRepository$290 = new Function() {
            final CameraDataRepository cNy;

            public String Uuuuuuuuu(Object object0) throws Exception {
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        };
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraKey.create("FirmwareVersion", 2)).map(cameraDataRepository$290);
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable Illllllllllllllllll(CameraIndex cameraIndex0) {
        return this.IIlllllll(cameraIndex0) == null ? Observable.just(PayloadDeviceType.Unknown) : this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PayloadKey.create("PayloadDeviceType", cameraIndex0.value())).map(-..Lambda.CameraDataRepository.XYiG8hsJYg9JVyPqOBy__3_uu5I.INSTANCE).map(-..Lambda.CameraDataRepository.MtRoO18o7sEEvC4ixqeZ7bOLsqs.INSTANCE);
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable Illlllllllllllllllll(CameraIndex cameraIndex0) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable Illllllllllllllllllll(CameraIndex cameraIndex0) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable Illlllllllllllllllllll(CameraIndex cameraIndex0) {

        class com.dji.industry.pilot.data.repository.CameraDataRepository.28 implements ObservableOnSubscribe {
            final CameraIndex cNx;
            final CameraDataRepository cNy;

            com.dji.industry.pilot.data.repository.CameraDataRepository.28(CameraIndex cameraIndex0) {
                CameraDataRepository.this = cameraDataRepository0;
                this.cNx = cameraIndex0;
                super();
            }

            @Override  // io.reactivex.ObservableOnSubscribe
            public void subscribe(ObservableEmitter observableEmitter0) throws Exception {
            }
        }

    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable Illllllllllllllllllllll(CameraIndex cameraIndex0) {

        class com.dji.industry.pilot.data.repository.CameraDataRepository.27 implements ObservableOnSubscribe {
            final CameraIndex cNx;
            final CameraDataRepository cNy;

            com.dji.industry.pilot.data.repository.CameraDataRepository.27(CameraDataRepository cameraDataRepository0, CameraIndex cameraIndex0) {
            }

            @Override  // io.reactivex.ObservableOnSubscribe
            public void subscribe(ObservableEmitter observableEmitter0) throws Exception {
            }
        }

    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable Illlllllllllllllllllllll(CameraIndex cameraIndex0) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable Illllllllllllllllllllllll(CameraIndex cameraIndex0) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable Illlllllllllllllllllllllll(CameraIndex cameraIndex0) {

        class com.dji.industry.pilot.data.repository.CameraDataRepository.22 implements Function {
            final CameraDataRepository cNy;

            com.dji.industry.pilot.data.repository.CameraDataRepository.22(CameraDataRepository cameraDataRepository0) {
            }

            public SDCardState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StorageState storageState0) throws Exception {
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
                return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((StorageState)object0));
            }
        }


        class com.dji.industry.pilot.data.repository.CameraDataRepository.23 implements ObservableOnSubscribe {
            final CameraIndex cNx;
            final CameraDataRepository cNy;

            com.dji.industry.pilot.data.repository.CameraDataRepository.23(CameraDataRepository cameraDataRepository0, CameraIndex cameraIndex0) {
            }

            @Override  // io.reactivex.ObservableOnSubscribe
            public void subscribe(ObservableEmitter observableEmitter0) throws Exception {

                class com.dji.industry.pilot.data.repository.CameraDataRepository.23.1 implements Callback {
                    final ObservableEmitter cBN;
                    final com.dji.industry.pilot.data.repository.CameraDataRepository.23 cNI;
                    final Camera val$camera;

                    com.dji.industry.pilot.data.repository.CameraDataRepository.23.1(com.dji.industry.pilot.data.repository.CameraDataRepository.23 cameraDataRepository$230, ObservableEmitter observableEmitter0, Camera camera0) {
                    }

                    @Override  // dji.common.camera.StorageState$Callback
                    public void onUpdate(StorageState storageState0) {
                    }
                }

            }
        }

    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable Illllllllllllllllllllllllll(CameraIndex cameraIndex0) {

        class com.dji.industry.pilot.data.repository.CameraDataRepository.20 implements Function {
            final CameraDataRepository cNy;

            com.dji.industry.pilot.data.repository.CameraDataRepository.20(CameraDataRepository cameraDataRepository0) {
            }

            public SDCardState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StorageState storageState0) throws Exception {
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
                return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((StorageState)object0));
            }
        }


        class com.dji.industry.pilot.data.repository.CameraDataRepository.21 implements ObservableOnSubscribe {
            final CameraIndex cNx;
            final CameraDataRepository cNy;

            com.dji.industry.pilot.data.repository.CameraDataRepository.21(CameraDataRepository cameraDataRepository0, CameraIndex cameraIndex0) {
            }

            @Override  // io.reactivex.ObservableOnSubscribe
            public void subscribe(ObservableEmitter observableEmitter0) throws Exception {
                Camera camera0 = CameraDataRepository.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.cNy, this.cNx);
                if(camera0 == null) {
                    this.cNy.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(observableEmitter0, Camera.class);
                    return;
                }
                camera0.setStorageStateCallBack(new Callback(observableEmitter0, camera0) {
                    final ObservableEmitter cBN;
                    final com.dji.industry.pilot.data.repository.CameraDataRepository.21 cNH;
                    final Camera val$camera;

                    @Override  // dji.common.camera.StorageState$Callback
                    public void onUpdate(StorageState storageState0) {
                    }
                });
            }
        }

    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable Illlllllllllllllllllllllllll(CameraIndex cameraIndex0) {

        class com.dji.industry.pilot.data.repository.CameraDataRepository.18 implements Function {
            final CameraDataRepository cNy;

            com.dji.industry.pilot.data.repository.CameraDataRepository.18(CameraDataRepository cameraDataRepository0) {
            }

            public TemperatureAggregation Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalAreaTemperatureAggregations thermalAreaTemperatureAggregations0) throws Exception {
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        }


        class com.dji.industry.pilot.data.repository.CameraDataRepository.19 implements ObservableOnSubscribe {
            final CameraIndex cNx;
            final CameraDataRepository cNy;

            com.dji.industry.pilot.data.repository.CameraDataRepository.19(CameraIndex cameraIndex0) {
                CameraDataRepository.this = cameraDataRepository0;
                this.cNx = cameraIndex0;
                super();
            }

            @Override  // io.reactivex.ObservableOnSubscribe
            public void subscribe(ObservableEmitter observableEmitter0) throws Exception {

                class com.dji.industry.pilot.data.repository.CameraDataRepository.19.1 implements dji.common.camera.ThermalAreaTemperatureAggregations.Callback {
                    final ObservableEmitter cBN;
                    final Lens cNE;
                    final com.dji.industry.pilot.data.repository.CameraDataRepository.19 cNG;

                    com.dji.industry.pilot.data.repository.CameraDataRepository.19.1(com.dji.industry.pilot.data.repository.CameraDataRepository.19 cameraDataRepository$190, ObservableEmitter observableEmitter0, Lens lens0) {
                    }

                    @Override  // dji.common.camera.ThermalAreaTemperatureAggregations$Callback
                    public void onUpdate(ThermalAreaTemperatureAggregations thermalAreaTemperatureAggregations0) {
                    }
                }


                class com.dji.industry.pilot.data.repository.CameraDataRepository.19.2 implements dji.common.camera.ThermalAreaTemperatureAggregations.Callback {
                    final ObservableEmitter cBN;
                    final com.dji.industry.pilot.data.repository.CameraDataRepository.19 cNG;
                    final Camera val$camera;

                    com.dji.industry.pilot.data.repository.CameraDataRepository.19.2(com.dji.industry.pilot.data.repository.CameraDataRepository.19 cameraDataRepository$190, ObservableEmitter observableEmitter0, Camera camera0) {
                    }

                    @Override  // dji.common.camera.ThermalAreaTemperatureAggregations$Callback
                    public void onUpdate(ThermalAreaTemperatureAggregations thermalAreaTemperatureAggregations0) {
                        if(!this.cBN.isDisposed()) {
                            this.cBN.onNext(thermalAreaTemperatureAggregations0);
                            return;
                        }
                        this.val$camera.setThermalAreaTemperatureAggregationsCallback(null);
                        LogUtil.e("setThermalAreaTemperatureAggregationsCallback null", new Object[0]);
                    }
                }

            }
        }

    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable Illllllllllllllllllllllllllll(CameraIndex cameraIndex0) {

        class com.dji.industry.pilot.data.repository.CameraDataRepository.17 implements ObservableOnSubscribe {
            final CameraIndex cNx;
            final CameraDataRepository cNy;

            com.dji.industry.pilot.data.repository.CameraDataRepository.17(CameraDataRepository cameraDataRepository0, CameraIndex cameraIndex0) {
            }

            @Override  // io.reactivex.ObservableOnSubscribe
            public void subscribe(ObservableEmitter observableEmitter0) throws Exception {

                class com.dji.industry.pilot.data.repository.CameraDataRepository.17.1 implements TemperatureDataCallback {
                    final ObservableEmitter cBN;
                    final WeakReference cND;
                    final Lens cNE;
                    final com.dji.industry.pilot.data.repository.CameraDataRepository.17 cNF;

                    com.dji.industry.pilot.data.repository.CameraDataRepository.17.1(com.dji.industry.pilot.data.repository.CameraDataRepository.17 cameraDataRepository$170, WeakReference weakReference0, ObservableEmitter observableEmitter0, Lens lens0) {
                    }

                    @Override  // dji.sdk.camera.Lens$TemperatureDataCallback
                    public void onUpdate(float f) {
                    }
                }


                class com.dji.industry.pilot.data.repository.CameraDataRepository.17.2 implements dji.sdk.camera.Camera.TemperatureDataCallback {
                    final ObservableEmitter cBN;
                    final WeakReference cND;
                    final com.dji.industry.pilot.data.repository.CameraDataRepository.17 cNF;
                    final Camera val$camera;

                    com.dji.industry.pilot.data.repository.CameraDataRepository.17.2(com.dji.industry.pilot.data.repository.CameraDataRepository.17 cameraDataRepository$170, WeakReference weakReference0, ObservableEmitter observableEmitter0, Camera camera0) {
                    }

                    @Override  // dji.sdk.camera.Camera$TemperatureDataCallback
                    public void onUpdate(float f) {
                    }
                }

            }
        }

    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable Kk(CameraIndex cameraIndex0) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable Kkk(CameraIndex cameraIndex0) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable Kkkk(CameraIndex cameraIndex0) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable Kkkkk(CameraIndex cameraIndex0) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public boolean Kkkkkk(CameraIndex cameraIndex0) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public boolean Kkkkkkk(CameraIndex cameraIndex0) {
        return CameraDataRepository.Illlllllllllllll(cameraIndex0) == CameraType.DJICameraTypeGD600;
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public boolean Kkkkkkkk(CameraIndex cameraIndex0) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public boolean Kkkkkkkkk(CameraIndex cameraIndex0) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public boolean Kkkkkkkkkk(CameraIndex cameraIndex0) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public boolean Kkkkkkkkkkk(CameraIndex cameraIndex0) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public boolean Kkkkkkkkkkkk(CameraIndex cameraIndex0) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public boolean Kkkkkkkkkkkkk(CameraIndex cameraIndex0) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public boolean Kkkkkkkkkkkkkk(CameraIndex cameraIndex0) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public boolean Kkkkkkkkkkkkkkk(CameraIndex cameraIndex0) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public boolean Kkkkkkkkkkkkkkkk(CameraIndex cameraIndex0) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public boolean Kkkkkkkkkkkkkkkkk(CameraIndex cameraIndex0) {
        return CameraDataRepository.Illlllllllllllll(cameraIndex0) == CameraType.DJICameraTypeFC2403;
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable Kkkkkkkkkkkkkkkkkk(CameraIndex cameraIndex0) {

        class com.dji.industry.pilot.data.repository.CameraDataRepository.13 implements Function {
            final CameraDataRepository cNy;

            com.dji.industry.pilot.data.repository.CameraDataRepository.13(CameraDataRepository cameraDataRepository0) {
            }

            public Integer Wwwww(Boolean boolean0) throws Exception {
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
                return this.Wwwww(((Boolean)object0));
            }
        }


        class com.dji.industry.pilot.data.repository.CameraDataRepository.14 implements ObservableOnSubscribe {
            final CameraIndex cNx;
            final CameraDataRepository cNy;

            com.dji.industry.pilot.data.repository.CameraDataRepository.14(CameraDataRepository cameraDataRepository0, CameraIndex cameraIndex0) {
            }

            @Override  // io.reactivex.ObservableOnSubscribe
            public void subscribe(ObservableEmitter observableEmitter0) throws Exception {
                Camera camera0 = CameraDataRepository.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.cNy, this.cNx);
                if(!this.cNy.acE()) {
                    this.cNy.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(observableEmitter0, DJIError.COMMON_UNSUPPORTED, Camera.class);
                    return;
                }
                if(camera0 != null) {
                    camera0.getHDLiveViewEnabled(new CompletionCallbackWith(observableEmitter0) {
                        final ObservableEmitter cBN;
                        final com.dji.industry.pilot.data.repository.CameraDataRepository.14 cNA;

                        @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWith
                        public void onFailure(DJIError dJIError0) {
                        }

                        public void onSuccess(Boolean boolean0) {
                        }

                        @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWith
                        public void onSuccess(Object object0) {
                        }
                    });
                    return;
                }
                this.cNy.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(observableEmitter0, Camera.class);
            }
        }

    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable Kkkkkkkkkkkkkkkkkkk(CameraIndex cameraIndex0) {

        class com.dji.industry.pilot.data.repository.CameraDataRepository.12 implements ObservableOnSubscribe {
            final CameraIndex cNx;
            final CameraDataRepository cNy;

            com.dji.industry.pilot.data.repository.CameraDataRepository.12(CameraDataRepository cameraDataRepository0, CameraIndex cameraIndex0) {
            }

            @Override  // io.reactivex.ObservableOnSubscribe
            public void subscribe(ObservableEmitter observableEmitter0) throws Exception {
            }
        }

    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable Kkkkkkkkkkkkkkkkkkkk(CameraIndex cameraIndex0) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable Kkkkkkkkkkkkkkkkkkkkk(CameraIndex cameraIndex0) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable Kkkkkkkkkkkkkkkkkkkkkk(CameraIndex cameraIndex0) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable Kkkkkkkkkkkkkkkkkkkkkkk(CameraIndex cameraIndex0) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable Kkkkkkkkkkkkkkkkkkkkkkkk(CameraIndex cameraIndex0) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable Kkkkkkkkkkkkkkkkkkkkkkkkk(CameraIndex cameraIndex0) {
        if(this.IIlllllll(cameraIndex0) == null) {
            LogUtil.e(("no camera " + cameraIndex0), new Object[0]);
            return Observable.just(Integer.valueOf(0));
        }
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraKey.createLensKey("FocusRingValueUpperBound", cameraIndex0.value(), CommonUtil.getCurrentLensIndex(cameraIndex0.value()))).map(-..Lambda.CameraDataRepository.a8H7sxTI55EsNYHSH-FUWr342U4.INSTANCE);
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable Kkkkkkkkkkkkkkkkkkkkkkkkkk(CameraIndex cameraIndex0) {

        class com.dji.industry.pilot.data.repository.CameraDataRepository.9 implements Function {
            final CameraDataRepository cNy;

            com.dji.industry.pilot.data.repository.CameraDataRepository.9(CameraDataRepository cameraDataRepository0) {
            }

            public Integer Uuuuuu(Object object0) throws Exception {
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        }

    }

    private static Integer Ll(Object object0) throws Exception {
    }

    private static OpticalZoomSpec Lll(Object object0) throws Exception {
    }

    private static Float Llll(Object object0) throws Exception {
    }

    private static Boolean Lllll(Object object0) throws Exception {
    }

    private static Integer Llllll(Object object0) throws Exception {
    }

    private static Integer Lllllll(Object object0) throws Exception {
    }

    private static Integer Llllllll(Object object0) throws Exception {
    }

    private static Integer Lllllllll(Object object0) throws Exception {
    }

    private static ThermalMeasurementMode Llllllllll(Object object0) throws Exception {
    }

    private static ThermalMeasurementMode Lllllllllll(Object object0) throws Exception {
    }

    private static Integer Llllllllllll(Object object0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable O0(CameraIndex cameraIndex0) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable O00(CameraIndex cameraIndex0) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable O000(CameraIndex cameraIndex0) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public boolean O0000(CameraIndex cameraIndex0) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public boolean O00000(CameraIndex cameraIndex0) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public boolean O000000(CameraIndex cameraIndex0) {
        return KeyManager.getInstance() == null ? false : ConvertUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(((Boolean)KeyManager.getInstance().getValue(CameraKey.create("HistogramEnabled", cameraIndex0.value()))));
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable O0000000(CameraIndex cameraIndex0) {
        return Observable.combineLatest(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraKey.create("IsStoringPhoto", cameraIndex0.value())).map(-..Lambda.HDc_ZsZCzN0KoWYmUaRSqzYJOkM.INSTANCE), this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraKey.create("IsShootingPhoto", cameraIndex0.value())).map(-..Lambda.HDc_ZsZCzN0KoWYmUaRSqzYJOkM.INSTANCE), this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraKey.create("IsRecording", cameraIndex0.value())).map(-..Lambda.HDc_ZsZCzN0KoWYmUaRSqzYJOkM.INSTANCE), this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraKey.create("IsShootingIntervalPhoto", cameraIndex0.value())).map(-..Lambda.HDc_ZsZCzN0KoWYmUaRSqzYJOkM.INSTANCE), -..Lambda.CameraDataRepository.uQHyB7fcML-nswlVzDUco08KZ-Y.INSTANCE);
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable O00000000(CameraIndex cameraIndex0) {
        com.dji.industry.pilot.data.repository.CameraDataRepository.51 cameraDataRepository$510 = new Function() {
            final CameraDataRepository cNy;

            public Boolean Uuuuuuuuuu(Object object0) throws Exception {
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        };
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraKey.create("IsRecording", cameraIndex0.value())).map(cameraDataRepository$510);
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable O000000000(CameraIndex cameraIndex0) {

        class com.dji.industry.pilot.data.repository.CameraDataRepository.50 implements Function {
            final CameraDataRepository cNy;

            com.dji.industry.pilot.data.repository.CameraDataRepository.50(CameraDataRepository cameraDataRepository0) {
            }

            public Boolean Uuuuuuuuuu(Object object0) throws Exception {
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        }

    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable O0000000000(CameraIndex cameraIndex0) {
        com.dji.industry.pilot.data.repository.CameraDataRepository.49 cameraDataRepository$490 = new Function() {
            final CameraDataRepository cNy;

            public Boolean Uuuuuuuuuu(Object object0) throws Exception {
                return (Boolean)object0;
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        };
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraKey.create("IsShootingPhoto", cameraIndex0.value())).map(cameraDataRepository$490);
    }

    private CameraIndex OO0(CameraIndex cameraIndex0) {
        return cameraIndex0 == null ? CameraIndex.CAMERA_1 : cameraIndex0;
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable OO00(CameraIndex cameraIndex0) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable OO000(CameraIndex cameraIndex0) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable OO0000(CameraIndex cameraIndex0) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public CameraExposureCompensation[] OO00000(CameraIndex cameraIndex0) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable OO000000(CameraIndex cameraIndex0) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable OO0000000(CameraIndex cameraIndex0) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable OO00000000(CameraIndex cameraIndex0) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable OO000000000(CameraIndex cameraIndex0) {
    }

    private static Integer Ooo(Object object0) throws Exception {
    }

    private static PointF Oooo(Object object0) throws Exception {
    }

    private static RectF Ooooo(Object object0) throws Exception {
    }

    private static Boolean Oooooo(Object object0) throws Exception {
    }

    private static PointF Ooooooo(Object object0) throws Exception {
        return (PointF)object0;
    }

    private static String Oooooooo(Object object0) throws Exception {
    }

    private static String Ooooooooo(Object object0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable Ooooooooo(CameraIndex cameraIndex0) {
    }

    private static dji.common.payload.PayloadDeviceType Oooooooooo(Object object0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable Oooooooooo(CameraIndex cameraIndex0) {
    }

    private static ThermalProfile Ooooooooooo(Object object0) throws Exception {
        return (ThermalProfile)object0;
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public boolean Ooooooooooo(CameraIndex cameraIndex0) {
    }

    private static CameraAperture[] QQO(Object object0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public boolean QQO(CameraIndex cameraIndex0) {
    }

    private static Boolean QQOO(Object object0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Completable QQOO(CameraIndex cameraIndex0) {
    }

    private static Boolean QQOOO(Object object0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable QQOOO(CameraIndex cameraIndex0) {
    }

    private static Boolean QQOOOO(Object object0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable QQOOOO(CameraIndex cameraIndex0) {
    }

    private static Boolean QQOOOOO(Object object0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public int QQOOOOO(CameraIndex cameraIndex0) {
    }

    private static Boolean QQOOOOOO(Object object0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public boolean QQOOOOOO(CameraIndex cameraIndex0) {
        Camera camera0 = this.IIlllllll(cameraIndex0);
        return camera0 != null && (camera0.isMediaDownloadModeSupported());
    }

    private static Boolean QQOOOOOOO(Object object0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public boolean QQOOOOOOO(CameraIndex cameraIndex0) {
    }

    private static Boolean QQOOOOOOOO(Object object0) throws Exception {
        return ConvertUtil.O0000000000(object0);
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public boolean QQOOOOOOOO(CameraIndex cameraIndex0) {
    }

    private static Integer QQOOOOOOOOO(Object object0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public int QQOOOOOOOOO(CameraIndex cameraIndex0) {
    }

    private static Orientation Ss(Object object0) throws Exception {
        return AircraftDataMapper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((dji.common.camera.SettingsDefinitions.Orientation)object0));
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public int Ss(CameraIndex cameraIndex0) {
        return ((ShootPhotoMode)this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraKey.create("ShootPhotoMode", cameraIndex0.value()), ShootPhotoMode.UNKNOWN)).value();
    }

    private static Orientation[] Sss(Object object0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public int Sss(CameraIndex cameraIndex0) {
    }

    private static Integer Ssss(Object object0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Single Ssss(CameraIndex cameraIndex0) {
    }

    private static com.dji.industry.pilot.domain.model.PointF Sssss(Object object0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable Sssss(CameraIndex cameraIndex0) {
    }

    private static Integer Ssssss(Object object0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable Ssssss(CameraIndex cameraIndex0) {
    }

    private static Boolean Sssssss(Object object0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable Sssssss(CameraIndex cameraIndex0) {
    }

    private static CameraExposureMode Ssssssss(Object object0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable Ssssssss(CameraIndex cameraIndex0) {
    }

    private static CameraExposureCompensation Sssssssss(Object object0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable Sssssssss(CameraIndex cameraIndex0) {
    }

    private static CameraExposureCompensation Ssssssssss(Object object0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public boolean Ssssssssss(CameraIndex cameraIndex0) {
    }

    private static CameraAperture Sssssssssss(Object object0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Completable Sssssssssss(CameraIndex cameraIndex0) {
        com.dji.industry.pilot.data.repository.CameraDataRepository.52 cameraDataRepository$520 = new Function() {
            final CameraDataRepository cNy;

            public CompletableSource Wwww(Boolean boolean0) throws Exception {
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        };
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(CameraKey.create("exitPlayback", cameraIndex0.value())).flatMapCompletable(cameraDataRepository$520);
    }

    private static Boolean Uuuuuuuuuuu(Object object0) throws Exception {
    }

    private static Integer Uuuuuuuuuuuu(Object object0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public boolean Www(CameraIndex cameraIndex0) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public boolean Wwww(CameraIndex cameraIndex0) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public boolean Wwwww(CameraIndex cameraIndex0) {
    }

    private static Boolean Wwwwww(Boolean boolean0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public boolean Wwwwww(CameraIndex cameraIndex0) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable Wwwwwww(CameraIndex cameraIndex0) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable Wwwwwwww(CameraIndex cameraIndex0) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable Wwwwwwwww(CameraIndex cameraIndex0) {
        CameraType settingsDefinitions$CameraType0 = CameraDataRepository.Illlllllllllllll(cameraIndex0);
        return (CameraUtils.isWM240Camera(settingsDefinitions$CameraType0)) || (CameraUtils.isWM245ZoomCamera(settingsDefinitions$CameraType0)) ? Observable.just(Float.valueOf(1.0f)) : Observable.create(new ObservableOnSubscribe(cameraIndex0) {
            final CameraIndex cNx;
            final CameraDataRepository cNy;

            private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(KeyListener keyListener0) throws Exception {
            }

            public static void lambda$vmnr_hfRf4fQiWXlo6-ZFCj3LWs(KeyListener keyListener0) {
            }

            @Override  // io.reactivex.ObservableOnSubscribe
            public void subscribe(ObservableEmitter observableEmitter0) throws Exception {

                class com.dji.industry.pilot.data.repository.CameraDataRepository.8.1 implements KeyListener {
                    final ObservableEmitter cBN;
                    final com.dji.industry.pilot.data.repository.CameraDataRepository.8 cNO;

                    com.dji.industry.pilot.data.repository.CameraDataRepository.8.1(com.dji.industry.pilot.data.repository.CameraDataRepository.8 cameraDataRepository$80, ObservableEmitter observableEmitter0) {
                    }

                    @Override  // dji.keysdk.callback.KeyListener
                    public void onValueChange(Object object0, Object object1) {
                    }
                }

            }
        }).map(new Function() {
            final CameraDataRepository cNy;

            public Float Wwwwwwwwwwww(Float float0) throws Exception {
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        }).subscribeOn(Schedulers.ekL());
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable Wwwwwwwwww(CameraIndex cameraIndex0) {

        class com.dji.industry.pilot.data.repository.CameraDataRepository.5 implements Function {
            final CameraDataRepository cNy;

            com.dji.industry.pilot.data.repository.CameraDataRepository.5(CameraDataRepository cameraDataRepository0) {
            }

            public Float Wwwwwwwwwwww(Float float0) throws Exception {
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        }


        class com.dji.industry.pilot.data.repository.CameraDataRepository.6 implements ObservableOnSubscribe {
            final CameraIndex cNx;
            final CameraDataRepository cNy;

            com.dji.industry.pilot.data.repository.CameraDataRepository.6(CameraIndex cameraIndex0) {
                CameraDataRepository.this = cameraDataRepository0;
                this.cNx = cameraIndex0;
                super();
            }

            private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(KeyListener keyListener0) throws Exception {
            }

            public static void lambda$yMIBgO8Rl8GjDdPQ0SLZHoVidtE(KeyListener keyListener0) {
            }

            @Override  // io.reactivex.ObservableOnSubscribe
            public void subscribe(ObservableEmitter observableEmitter0) throws Exception {

                class com.dji.industry.pilot.data.repository.CameraDataRepository.6.1 implements KeyListener {
                    final ObservableEmitter cBN;
                    final com.dji.industry.pilot.data.repository.CameraDataRepository.6 cNN;

                    com.dji.industry.pilot.data.repository.CameraDataRepository.6.1(ObservableEmitter observableEmitter0) {
                        com.dji.industry.pilot.data.repository.CameraDataRepository.6.this = cameraDataRepository$60;
                        this.cBN = observableEmitter0;
                        super();
                    }

                    @Override  // dji.keysdk.callback.KeyListener
                    public void onValueChange(Object object0, Object object1) {
                    }
                }

            }
        }

    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable Wwwwwwwwwww(CameraIndex cameraIndex0) {

        class com.dji.industry.pilot.data.repository.CameraDataRepository.4 implements ObservableOnSubscribe {
            final CameraIndex cNx;
            final CameraDataRepository cNy;

            com.dji.industry.pilot.data.repository.CameraDataRepository.4(CameraDataRepository cameraDataRepository0, CameraIndex cameraIndex0) {
            }

            @Override  // io.reactivex.ObservableOnSubscribe
            public void subscribe(ObservableEmitter observableEmitter0) throws Exception {
                Camera camera0 = CameraDataRepository.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.cNy, this.cNx);
                if(camera0 != null) {
                    camera0.getOpticalZoomFactor(new com.dji.industry.pilot.data.repository.ComponentDataRepository.CompletionCallbackWith(this.cNy, observableEmitter0, "getOpticalZoomFactor"));
                    return;
                }
                this.cNy.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(observableEmitter0, Camera.class);
            }
        }

    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable Wwwwwwwwwwww(CameraIndex cameraIndex0) {

        class com.dji.industry.pilot.data.repository.CameraDataRepository.2 implements Function {
            final CameraDataRepository cNy;

            com.dji.industry.pilot.data.repository.CameraDataRepository.2(CameraDataRepository cameraDataRepository0) {
            }

            public com.dji.industry.pilot.domain.model.OpticalZoomSpec Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OpticalZoomSpec settingsDefinitions$OpticalZoomSpec0) throws Exception {
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        }


        class com.dji.industry.pilot.data.repository.CameraDataRepository.3 implements ObservableOnSubscribe {
            final CameraIndex cNx;
            final CameraDataRepository cNy;

            com.dji.industry.pilot.data.repository.CameraDataRepository.3(CameraDataRepository cameraDataRepository0, CameraIndex cameraIndex0) {
            }

            @Override  // io.reactivex.ObservableOnSubscribe
            public void subscribe(ObservableEmitter observableEmitter0) throws Exception {
            }
        }

    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public boolean Wwwwwwwwwwwww(CameraIndex cameraIndex0) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public boolean Wwwwwwwwwwwwww(CameraIndex cameraIndex0) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable Wwwwwwwwwwwwwww(CameraIndex cameraIndex0) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable Wwwwwwwwwwwwwwww(CameraIndex cameraIndex0) {
        if(this.IIlllllll(cameraIndex0) == null) {
            LogUtil.e(("no camera " + cameraIndex0), new Object[0]);
            return Observable.just(Boolean.valueOf(false));
        }
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraKey.createLensKey("TapZoomEnabled", cameraIndex0.value(), CommonUtil.getCurrentLensIndex(cameraIndex0.value()))).map(-..Lambda.CameraDataRepository.LERFqTyTMYsO5U1q5ligi9hl9rY.INSTANCE);
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public boolean Wwwwwwwwwwwwwwwww(CameraIndex cameraIndex0) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public boolean Wwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0) {
        return KeyManager.getInstance() == null ? false : ConvertUtil.O0000000000(KeyManager.getInstance().getValue(CameraKey.createLensKey("isTapZoomSupported", cameraIndex0.value(), CommonUtil.getCurrentLensIndex(cameraIndex0.value())))).booleanValue();
    }

    public boolean Wwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0) {
        return ConvertUtil.O0000000000(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(PayloadKey.create("IsAccessoryConnect", cameraIndex0.gimbalIndex()), Boolean.valueOf(false))).booleanValue();
    }

    private String Wwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public String Wwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public int Wwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, int v) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, int v) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public boolean Wwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, int v) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public boolean Wwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0) {
        Camera camera0 = this.IIlllllll(cameraIndex0);
        return camera0 != null && (camera0.isConnected());
    }

    private static com.dji.industry.pilot.domain.model.PointF Wwwwwwwwwwwwwwwwwwwwwwwww(PointF pointF0) throws Exception {
        return new com.dji.industry.pilot.domain.model.PointF(pointF0.x, pointF0.y);
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, int v) {
    }

    private static com.dji.industry.pilot.domain.model.PointF Wwwwwwwwwwwwwwwwwwwwwwwwww(PointF pointF0) throws Exception {
    }

    private static com.dji.industry.pilot.domain.model.RectF Wwwwwwwwwwwwwwwwwwwwwwwwww(RectF rectF0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0) {

        class com.dji.industry.pilot.data.repository.CameraDataRepository.25 implements Function {
            final CameraDataRepository cNy;

            com.dji.industry.pilot.data.repository.CameraDataRepository.25(CameraDataRepository cameraDataRepository0) {
            }

            public Integer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraMode settingsDefinitions$CameraMode0) throws Exception {
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        }


        class com.dji.industry.pilot.data.repository.CameraDataRepository.26 implements ObservableOnSubscribe {
            final CameraIndex cNx;
            final CameraDataRepository cNy;

            com.dji.industry.pilot.data.repository.CameraDataRepository.26(CameraIndex cameraIndex0) {
                CameraDataRepository.this = cameraDataRepository0;
                this.cNx = cameraIndex0;
                super();
            }

            @Override  // io.reactivex.ObservableOnSubscribe
            public void subscribe(ObservableEmitter observableEmitter0) throws Exception {
            }
        }

    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, int v) {

        class com.dji.industry.pilot.data.repository.CameraDataRepository.24 implements ObservableOnSubscribe {
            final int cNJ;
            final CameraIndex cNx;
            final CameraDataRepository cNy;

            com.dji.industry.pilot.data.repository.CameraDataRepository.24(CameraDataRepository cameraDataRepository0, int v, CameraIndex cameraIndex0) {
            }

            @Override  // io.reactivex.ObservableOnSubscribe
            public void subscribe(ObservableEmitter observableEmitter0) throws Exception {
            }
        }

    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, int v) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0) {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraKey.createLensKey("ThermalDigitalZoomFactor", cameraIndex0.value(), CommonUtil.getIrLensIndex(cameraIndex0.value()))).map(-..Lambda.CameraDataRepository.2koB5RTiietLn3p4fceAeqPGAoI.INSTANCE);
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, int v) {

        class com.dji.industry.pilot.data.repository.CameraDataRepository.11 implements ObservableOnSubscribe {
            final CameraIndex cNx;
            final CameraDataRepository cNy;
            final int cNz;

            com.dji.industry.pilot.data.repository.CameraDataRepository.11(CameraIndex cameraIndex0, int v) {
                CameraDataRepository.this = cameraDataRepository0;
                this.cNx = cameraIndex0;
                this.cNz = v;
                super();
            }

            @Override  // io.reactivex.ObservableOnSubscribe
            public void subscribe(ObservableEmitter observableEmitter0) throws Exception {
            }
        }

    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, boolean z) {
        Scheduler scheduler0 = AndroidSchedulers.eiu();
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraKey.create("LaserEnabled", cameraIndex0.value()), Boolean.valueOf(z)).map(-..Lambda._KJDjqErKHWobU7vxElDQng0CsM.INSTANCE).observeOn(scheduler0);
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, int v) {

        class com.dji.industry.pilot.data.repository.CameraDataRepository.10 implements Function {
            final CameraDataRepository cNy;

            com.dji.industry.pilot.data.repository.CameraDataRepository.10(CameraDataRepository cameraDataRepository0) {
            }

            public Boolean Uuuuuuuuuu(Object object0) throws Exception {
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        }

    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, boolean z) {

        class com.dji.industry.pilot.data.repository.CameraDataRepository.36 implements ObservableOnSubscribe {
            final CameraIndex cNx;
            final CameraDataRepository cNy;
            final boolean val$enabled;

            com.dji.industry.pilot.data.repository.CameraDataRepository.36(CameraIndex cameraIndex0, boolean z) {
                CameraDataRepository.this = cameraDataRepository0;
                this.cNx = cameraIndex0;
                this.val$enabled = z;
                super();
            }

            @Override  // io.reactivex.ObservableOnSubscribe
            public void subscribe(ObservableEmitter observableEmitter0) throws Exception {
            }
        }

    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, int v) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, boolean z) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0) {
        Scheduler scheduler0 = Schedulers.ekL();
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraKey.createLensKey("ThermalProfile", cameraIndex0.value(), CommonUtil.getIrLensIndex(cameraIndex0.value()))).map(-..Lambda.CameraDataRepository.uztmRipJ973PtMMEVW5eCjqOLdg.INSTANCE).map(-..Lambda.CameraDataRepository._vKU7EkZ9LeXlAo4UmAF_JU2NlM.INSTANCE).subscribeOn(scheduler0);
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, int v) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, boolean z) {
    }

    static Camera Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraDataRepository cameraDataRepository0, CameraIndex cameraIndex0) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, int v) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, boolean z) {

        class com.dji.industry.pilot.data.repository.CameraDataRepository.1 implements ObservableOnSubscribe {
            final CameraIndex cNx;
            final CameraDataRepository cNy;

            com.dji.industry.pilot.data.repository.CameraDataRepository.1(CameraDataRepository cameraDataRepository0, CameraIndex cameraIndex0) {
            }

            @Override  // io.reactivex.ObservableOnSubscribe
            public void subscribe(ObservableEmitter observableEmitter0) throws Exception {
            }
        }

    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0) {
    }

    static CameraIndex Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraDataRepository cameraDataRepository0, CameraIndex cameraIndex0) {
    }

    private static Boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0, Boolean boolean1, Boolean boolean2) throws Exception {
        return (boolean0.booleanValue()) || (boolean1.booleanValue()) || (boolean2.booleanValue()) ? Boolean.valueOf(true) : Boolean.valueOf(false);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, CompletableEmitter completableEmitter0) throws Exception {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(CameraKey.create("enterPlayback", cameraIndex0.value())).subscribe();
        completableEmitter0.onComplete();
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, int v) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, com.dji.industry.pilot.domain.model.PointF pointF0) {

        class com.dji.industry.pilot.data.repository.CameraDataRepository.15 implements ObservableOnSubscribe {
            final com.dji.industry.pilot.domain.model.PointF cNB;
            final CameraIndex cNx;
            final CameraDataRepository cNy;

            com.dji.industry.pilot.data.repository.CameraDataRepository.15(CameraIndex cameraIndex0, com.dji.industry.pilot.domain.model.PointF pointF0) {
                CameraDataRepository.this = cameraDataRepository0;
                this.cNx = cameraIndex0;
                this.cNB = pointF0;
                super();
            }

            @Override  // io.reactivex.ObservableOnSubscribe
            public void subscribe(ObservableEmitter observableEmitter0) throws Exception {
            }
        }

    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, com.dji.industry.pilot.domain.model.RectF rectF0) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, boolean z) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0) {
    }

    private static com.dji.industry.pilot.domain.model.CameraSetting.ThermalProfile Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalProfile settingsDefinitions$ThermalProfile0) throws Exception {
    }

    private static PayloadDeviceType Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dji.common.payload.PayloadDeviceType payloadDeviceType0) throws Exception {
    }

    protected static CameraType Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Camera camera0) {
    }

    static Camera Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraDataRepository cameraDataRepository0, CameraIndex cameraIndex0) {
    }

    private static Boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0, Boolean boolean1, Boolean boolean2) throws Exception {
    }

    private static Boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0, Boolean boolean1, Boolean boolean2, Boolean boolean3) throws Exception {
    }

    private static Float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Integer integer0, OpticalZoomSpec settingsDefinitions$OpticalZoomSpec0) throws Exception {
        return settingsDefinitions$OpticalZoomSpec0.getMinFocalLength() == 0 ? ((float)0.0f) : ((float)(((float)(((int)integer0))) * 1.0f / ((float)settingsDefinitions$OpticalZoomSpec0.getMinFocalLength())));
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, int v, ObservableEmitter observableEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, com.dji.industry.pilot.domain.model.RectF rectF0, ObservableEmitter observableEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, CompletableEmitter completableEmitter0) throws Exception {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObservableEmitter observableEmitter0, DJIError dJIError0) {
        boolean z = false;
        LogUtil.e((dJIError0 == null ? "OK" : dJIError0.getDescription()), new Object[0]);
        if(dJIError0 == null) {
            z = true;
        }
        observableEmitter0.onNext(Boolean.valueOf(z));
        observableEmitter0.onComplete();
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0) {

        class com.dji.industry.pilot.data.repository.CameraDataRepository.43 implements Function {
            final CameraDataRepository cNy;

            com.dji.industry.pilot.data.repository.CameraDataRepository.43() {
                CameraDataRepository.this = cameraDataRepository0;
                super();
            }

            public Integer Uuuuuu(Object object0) throws Exception {
                return ((DisplayMode)object0).value();
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        }

    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, float f) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, float f, float f1) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, int v) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, int v, int v1) {
        if(this.IIlllllll(cameraIndex0) == null) {
            LogUtil.e(("no camera " + cameraIndex0), new Object[0]);
            return Observable.just(Boolean.valueOf(false));
        }
        Point point0 = new Point(v, v1);
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraKey.createLensKey("SpotMeteringTarget", cameraIndex0.value(), CommonUtil.getCurrentLensIndex(cameraIndex0.value())), point0);
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, CameraAperture cameraSetting$CameraAperture0) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, CameraExposureCompensation cameraSetting$CameraExposureCompensation0) {
        CameraIndex cameraIndex1 = this.OO0(cameraIndex0);
        ExposureCompensation settingsDefinitions$ExposureCompensation0 = AircraftDataMapper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(cameraSetting$CameraExposureCompensation0);
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraKey.createLensKey("ExposureCompensation", cameraIndex1.value(), CommonUtil.getCurrentLensIndex(cameraIndex1.value())), settingsDefinitions$ExposureCompensation0);
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, CameraExposureMode cameraSetting$CameraExposureMode0) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, CameraMeteringMode cameraSetting$CameraMeteringMode0) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, Orientation cameraSetting$Orientation0) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, ThermalMeasurementMode cameraSetting$ThermalMeasurementMode0) {
        if(this.IIlllllll(cameraIndex0) == null) {
            LogUtil.e(("no camera " + cameraIndex0), new Object[0]);
            return Observable.just(Boolean.valueOf(false));
        }
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraKey.createLensKey("ThermalMeasurementMode", cameraIndex0.value(), CommonUtil.getIrLensIndex(cameraIndex0.value())), dji.common.camera.ThermalMeasurementMode.find(cameraSetting$ThermalMeasurementMode0.value()));
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, com.dji.industry.pilot.domain.model.PointF pointF0) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, com.dji.industry.pilot.domain.model.RectF rectF0) {

        class com.dji.industry.pilot.data.repository.CameraDataRepository.16 implements ObservableOnSubscribe {
            final com.dji.industry.pilot.domain.model.RectF cNC;
            final CameraIndex cNx;
            final CameraDataRepository cNy;

            com.dji.industry.pilot.data.repository.CameraDataRepository.16(CameraDataRepository cameraDataRepository0, CameraIndex cameraIndex0, com.dji.industry.pilot.domain.model.RectF rectF0) {
            }

            @Override  // io.reactivex.ObservableOnSubscribe
            public void subscribe(ObservableEmitter observableEmitter0) throws Exception {
            }
        }

    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, boolean z, boolean z1) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public boolean Zi() {
        BaseProduct baseProduct0 = AircraftService.getProduct();
        if(baseProduct0 != null && (baseProduct0.isConnected())) {
            Model model0 = baseProduct0.getModel();
            if(Model.MATRICE_210 != model0) {
                Model model1 = baseProduct0.getModel();
                if(Model.MATRICE_210_RTK == model1) {
                    return true;
                }
                Model model2 = baseProduct0.getModel();
                if(Model.MATRICE_210_V2 == model2) {
                    return true;
                }
                Model model3 = baseProduct0.getModel();
                if(Model.MATRICE_210_RTK_V2 == model3) {
                    return true;
                }
                Model model4 = baseProduct0.getModel();
                return Model.MATRICE_300_RTK == model4;
            }
            return true;
        }
        return false;
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public List acA() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public int acB() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public boolean acC() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public boolean acD() {
    }

    private boolean acE() {
    }

    public boolean acF() {
    }

    private int acG() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable acH() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable acI() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public Observable acJ() {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraKey.create("InnerStorageIsFull")).map(-..Lambda.CameraDataRepository.KQ0LB_meyZ5rvrBrk3meUPAIReY.INSTANCE);
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public boolean acK() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public List acL() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public List acM() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public int acz() {
        BaseProduct baseProduct0 = AircraftService.getProduct();
        if(baseProduct0 != null && (baseProduct0.isConnected())) {
            Camera camera0 = baseProduct0.getCamera();
            return camera0 == null ? 0 : camera0.getIndex();
        }
        return 0;
    }

    public static List getCameras() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public CameraIndex kA(int v) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public boolean kB(int v) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public boolean kC(int v) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public boolean kD(int v) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.CameraRepository
    public boolean kE(int v) {
    }

    public static Camera kz(int v) {
    }

    public static Orientation[] lambda$-enGdK3ONnuKYsbGhVjQHOqTzvs(Object object0) {
    }

    public static Integer lambda$1rzpEYgmKPf18LmPLUKqNZ66Vdc(Object object0) {
    }

    public static PointF lambda$1wkCntKdRVIWflA0wNBieRNalBs(Object object0) {
    }

    public static Integer lambda$2koB5RTiietLn3p4fceAeqPGAoI(Object object0) {
    }

    public static Integer lambda$8s74uY2QPJO53SUCFb4r8nBTio4(Object object0) {
    }

    public static com.dji.industry.pilot.domain.model.PointF lambda$9DGjOKvrbF85kOHpb2zNLbq2c_A(Object object0) {
        return CameraDataRepository.Sssss(object0);
    }

    public static Boolean lambda$9FHMxkk_UKh1f9QZlJURyFhJdmI(Boolean boolean0) {
    }

    public static String lambda$Autyk3RlLnWUfPtV4mas-dxo2_c(Object object0) {
    }

    public static Integer lambda$BHmIVgcp6oOJJvIEGSMGYjolEvY(Object object0) {
    }

    public static Integer lambda$CSLQMmzBQNU7lT3nWepajwI9jNU(Object object0) {
        return CameraDataRepository.Lllllllll(object0);
    }

    public static Boolean lambda$C_M-wxKB0Qv9rI9muzWgklEg6aQ(Object object0) {
    }

    public static void lambda$CnR_JOtRTbHd4HKEwSrARsM8Hjc(CameraDataRepository cameraDataRepository0, CameraIndex cameraIndex0, CompletableEmitter completableEmitter0) {
        cameraDataRepository0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(cameraIndex0, completableEmitter0);
    }

    public static PointF lambda$ET00iCxepuU-hOTAeRDIA4JVMno(Object object0) {
    }

    public static Float lambda$IAl7966h_CyGCNrcD4VruVnot9A(Object object0) {
    }

    public static Float lambda$IpCF6aWyDogqgfELwGVlYUWpU68(Integer integer0, OpticalZoomSpec settingsDefinitions$OpticalZoomSpec0) {
    }

    public static Boolean lambda$JL6NKKbu5jxrNZuUrI8ZAgyBfio(Object object0) {
    }

    public static void lambda$JQE4_lzJJD56jI_TXr7Q5-o93QI(CameraDataRepository cameraDataRepository0, CameraIndex cameraIndex0, int v, ObservableEmitter observableEmitter0) {
    }

    public static Boolean lambda$KQ0LB_meyZ5rvrBrk3meUPAIReY(Object object0) {
    }

    public static Boolean lambda$LERFqTyTMYsO5U1q5ligi9hl9rY(Object object0) {
    }

    public static void lambda$MCKh8e3rV6brNxKIRMKEJ-S0hC0(CameraDataRepository cameraDataRepository0, CameraIndex cameraIndex0, com.dji.industry.pilot.domain.model.RectF rectF0, ObservableEmitter observableEmitter0) {
    }

    public static CameraExposureMode lambda$MfO2oeJlXmnP-VhK_LBxZfNiyWs(Object object0) {
    }

    public static PayloadDeviceType lambda$MtRoO18o7sEEvC4ixqeZ7bOLsqs(dji.common.payload.PayloadDeviceType payloadDeviceType0) {
    }

    public static void lambda$NYJhIWfiXc-XV5W1mXwnQgNx4M8(CameraDataRepository cameraDataRepository0, CameraIndex cameraIndex0, CompletableEmitter completableEmitter0) {
    }

    public static Integer lambda$RwFocXbEKJl-PCH5ZpD_koduBuU(Object object0) {
    }

    public static Boolean lambda$SO7WPOXxkpVtEDbSo96bsBKMXc0(Object object0) {
    }

    public static Boolean lambda$T7Dg44JzXemFwu7jNiSsFjFbtZw(Object object0) {
    }

    public static RectF lambda$Tnoq4qnBAVOn8ZPPUPXJANvS9Xc(Object object0) {
    }

    public static dji.common.payload.PayloadDeviceType lambda$XYiG8hsJYg9JVyPqOBy__3_uu5I(Object object0) {
    }

    public static com.dji.industry.pilot.domain.model.PointF lambda$YM7Zh8-FGM_ZL2YU-qH8eluGOxs(PointF pointF0) {
        return CameraDataRepository.Wwwwwwwwwwwwwwwwwwwwwwwwww(pointF0);
    }

    public static CameraExposureCompensation lambda$Yp5ynMaGW_0U-91G4vjv13XMSnA(Object object0) {
    }

    public static com.dji.industry.pilot.domain.model.CameraSetting.ThermalProfile lambda$_vKU7EkZ9LeXlAo4UmAF_JU2NlM(ThermalProfile settingsDefinitions$ThermalProfile0) {
    }

    public static Integer lambda$a8H7sxTI55EsNYHSH-FUWr342U4(Object object0) {
    }

    public static com.dji.industry.pilot.domain.model.RectF lambda$b2yTWzYDat_lZx05-eSnw9s6jcI(RectF rectF0) {
    }

    public static Boolean lambda$bB2wAMocpkNfOfuEVV7yiUGT9k0(Object object0) {
    }

    public static CameraAperture lambda$ceXzJSDOydMhXx6lzdn8LPlzt0U(Object object0) {
    }

    public static OpticalZoomSpec lambda$cikU3abZhN_Jn8yJB-F-Y7_2S9Y(Object object0) {
        return (OpticalZoomSpec)object0;
    }

    public static com.dji.industry.pilot.domain.model.PointF lambda$gzBK3eTShSt9oixJ3ooYFbfDjtk(PointF pointF0) {
    }

    public static String lambda$hWvHrSMeoaIgz7AfykXr9gsf2bY(Object object0) {
        return (String)object0;
    }

    public static Boolean lambda$hueTUEWXCP7W9_YVocbkOktuMDY(Boolean boolean0, Boolean boolean1, Boolean boolean2) {
    }

    public static CameraAperture[] lambda$k0MSpMltftSwZ27DTvvVTrQWHpw(Object object0) {
    }

    public static ThermalMeasurementMode lambda$k9cfX8Dg9PUPLPRrLB3VSkZyIY4(Object object0) {
    }

    public static Integer lambda$laXQjLxgsPiKwJX6RE6_fpfT5k4(Object object0) {
    }

    public static Boolean lambda$mjFLSYC1L9QP9NaFPEslUXDdojM(Object object0) {
    }

    public static ThermalMeasurementMode lambda$nAg2yD-dzkxsu_Lua9amgB9mgbs(Object object0) {
    }

    public static Boolean lambda$rpI3vm2rI762vm2Cm83bZ9J6if4(Object object0) {
    }

    public static Integer lambda$sHWgSUzXoJaJ9uPUkEvBjSabfE8(Object object0) {
    }

    public static Orientation lambda$se7BjgKaNIVyjM12FiUsBZST_Uc(Object object0) {
    }

    public static Boolean lambda$uQHyB7fcML-nswlVzDUco08KZ-Y(Boolean boolean0, Boolean boolean1, Boolean boolean2, Boolean boolean3) {
    }

    public static ThermalProfile lambda$uztmRipJ973PtMMEVW5eCjqOLdg(Object object0) {
    }

    public static void lambda$w9ERxOyZuUkEOxyvZt-TgVLMY-s(ObservableEmitter observableEmitter0, DJIError dJIError0) {
    }

    public static Integer lambda$xqHItiVfjL4x-EyEzTU411Er-vI(Object object0) {
        return CameraDataRepository.Ssss(object0);
    }

    public static CameraExposureCompensation lambda$yV0SOPVz6DjNK3FK0X_022CqFQM(Object object0) {
    }

    public static Boolean lambda$zKIyHW7BVSwZ1B8rsYLPgoC9AqU(Object object0) {
    }

    public static Integer lambda$zYkGrWliQ6j4H4NYf-SX7dB0VzA(Object object0) {
    }
}


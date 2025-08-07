package com.dji.industry.pilot.data.repository;

import com.dji.industry.pilot.data.repository.mapper.AircraftDataMapper;
import com.dji.industry.pilot.domain.model.AircraftBindingStatus;
import com.dji.industry.pilot.domain.repository.ActivationRepository;
import com.dji.service.areacode.AreaCodeStrategy;
import com.dji.service.areacode.DJIAreaCodeManger.DJIAreaCodeCallback;
import dji.common.error.DJIError;
import dji.common.realname.AircraftBindingState.AircraftBindingStateListener;
import dji.common.realname.AircraftBindingState;
import dji.common.realname.AppActivationState.AppActivationStateListener;
import dji.common.realname.AppActivationState;
import dji.common.useraccount.UserAccountState;
import dji.sdk.useraccount.UserAccountInformation;
import dji.sdk.useraccount.UserAccountManager.UserAccountStateChangeListener;
import dji.sdk.useraccount.UserAccountManager;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;

public class ActivationDataRepository implements ActivationRepository {
    static class AircraftActivationStateCallback implements AppActivationStateListener {
        private ObservableEmitter ayV;

        private AircraftActivationStateCallback() {
        }

        AircraftActivationStateCallback(com.dji.industry.pilot.data.repository.ActivationDataRepository.1 activationDataRepository$10) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObservableEmitter observableEmitter0) {
        }

        @Override  // dji.common.realname.AppActivationState$AppActivationStateListener
        public void onUpdate(AppActivationState appActivationState0) {
        }
    }

    static class AircraftBindingStateCallback implements AircraftBindingStateListener {
        private ObservableEmitter ayV;

        private AircraftBindingStateCallback() {
        }

        AircraftBindingStateCallback(com.dji.industry.pilot.data.repository.ActivationDataRepository.1 activationDataRepository$10) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObservableEmitter observableEmitter0) {
        }

        @Override  // dji.common.realname.AircraftBindingState$AircraftBindingStateListener
        public void onUpdate(AircraftBindingState aircraftBindingState0) {
        }
    }

    static class LazyHolder {
        private static ActivationDataRepository cMZ;

        static {
        }

        static ActivationDataRepository abG() {
        }
    }

    class ProxyUserAccountStateCallback implements UserAccountStateChangeListener {
        final ActivationDataRepository cMY;
        private ObservableEmitter cNa;

        private ProxyUserAccountStateCallback(ActivationDataRepository activationDataRepository0) {
        }

        ProxyUserAccountStateCallback(com.dji.industry.pilot.data.repository.ActivationDataRepository.1 activationDataRepository$10) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(ObservableEmitter observableEmitter0) {
        }

        @Override  // dji.sdk.useraccount.UserAccountManager$UserAccountStateChangeListener
        public void onUserAccountStateChanged(UserAccountState userAccountState0, UserAccountInformation userAccountInformation0) {
            if(this.cNa.isDisposed()) {
                UserAccountManager.getInstance().removeUserAccountStateChangeListener(this);
                return;
            }
            this.cNa.onNext(AircraftDataMapper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(userAccountState0));
        }
    }

    private ActivationDataRepository() {
    }

    ActivationDataRepository(com.dji.industry.pilot.data.repository.ActivationDataRepository.1 activationDataRepository$10) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.ActivationRepository
    public void Wwwwwwwwwwwwwwwwwwwwwww(String s, String s1, String s2) {
        UserAccountManager.getInstance().loginSuccess(s, s1, s2);
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwww(DJIError dJIError0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObservableEmitter observableEmitter0) throws Exception {

        class com.dji.industry.pilot.data.repository.ActivationDataRepository.1 implements DJIAreaCodeCallback {
            final ObservableEmitter cBN;
            final ActivationDataRepository cMY;

            com.dji.industry.pilot.data.repository.ActivationDataRepository.1(ActivationDataRepository activationDataRepository0, ObservableEmitter observableEmitter0) {
            }

            @Override  // com.dji.service.areacode.DJIAreaCodeManger$DJIAreaCodeCallback
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, AreaCodeStrategy areaCodeStrategy0) {
                if(!this.cBN.isDisposed()) {
                    this.cBN.onNext(s);
                }
            }

            @Override  // com.dji.service.areacode.DJIAreaCodeManger$DJIAreaCodeCallback
            public void onFailure(int v) {
            }
        }

    }

    private static AircraftBindingStatus Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AircraftBindingState aircraftBindingState0) throws Exception {
        return AircraftDataMapper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(aircraftBindingState0);
    }

    private static com.dji.industry.pilot.domain.model.AppActivationState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppActivationState appActivationState0) throws Exception {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProxyUserAccountStateCallback activationDataRepository$ProxyUserAccountStateCallback0) throws Exception {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProxyUserAccountStateCallback activationDataRepository$ProxyUserAccountStateCallback0, ObservableEmitter observableEmitter0) throws Exception {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleEmitter singleEmitter0) throws Exception {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleEmitter singleEmitter0, DJIError dJIError0) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.ActivationRepository
    public Single abA() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.ActivationRepository
    public Observable abB() {

        class com.dji.industry.pilot.data.repository.ActivationDataRepository.2 implements ObservableOnSubscribe {
            final ActivationDataRepository cMY;

            com.dji.industry.pilot.data.repository.ActivationDataRepository.2(ActivationDataRepository activationDataRepository0) {
            }

            private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AircraftActivationStateCallback activationDataRepository$AircraftActivationStateCallback0) throws Exception {
            }

            public static void lambda$VRJsRHeXj1Aw_QdHjsZH_faX5FA(AircraftActivationStateCallback activationDataRepository$AircraftActivationStateCallback0) {
            }

            @Override  // io.reactivex.ObservableOnSubscribe
            public void subscribe(ObservableEmitter observableEmitter0) throws Exception {
            }
        }

    }

    @Override  // com.dji.industry.pilot.domain.repository.ActivationRepository
    public Observable abC() {

        class com.dji.industry.pilot.data.repository.ActivationDataRepository.3 implements ObservableOnSubscribe {
            final ActivationDataRepository cMY;

            com.dji.industry.pilot.data.repository.ActivationDataRepository.3(ActivationDataRepository activationDataRepository0) {
            }

            private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AircraftBindingStateCallback activationDataRepository$AircraftBindingStateCallback0) throws Exception {
            }

            public static void lambda$90c2-MetJfnWatq_FXGFKI-UwRs(AircraftBindingStateCallback activationDataRepository$AircraftBindingStateCallback0) {
            }

            @Override  // io.reactivex.ObservableOnSubscribe
            public void subscribe(ObservableEmitter observableEmitter0) throws Exception {
            }
        }

    }

    @Override  // com.dji.industry.pilot.domain.repository.ActivationRepository
    public void abD() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.ActivationRepository
    public AircraftBindingStatus abE() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.ActivationRepository
    public Observable abF() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.ActivationRepository
    public Observable abz() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.ActivationRepository
    public String getCountryCode() {
    }

    public static ActivationDataRepository getInstance() {
    }

    public static void lambda$7GTPCie8_zqOoygrpEXvyRU-Peg(ProxyUserAccountStateCallback activationDataRepository$ProxyUserAccountStateCallback0, ObservableEmitter observableEmitter0) {
        ActivationDataRepository.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(activationDataRepository$ProxyUserAccountStateCallback0, observableEmitter0);
    }

    public static com.dji.industry.pilot.domain.model.AppActivationState lambda$CdFP7n0Vp7h7sOPlFuYcJLWKYHw(AppActivationState appActivationState0) {
    }

    public static void lambda$DQKr7QCmZfG9vCPyPPK7VJ0UaiU(SingleEmitter singleEmitter0) {
    }

    public static void lambda$E1Nw1AyYOEeSaeJgO__PPUyF-dY(SingleEmitter singleEmitter0, DJIError dJIError0) {
        ActivationDataRepository.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(singleEmitter0, dJIError0);
    }

    public static void lambda$GKH6R4-4Uz3UZTcq1j3e48IxjDw(ProxyUserAccountStateCallback activationDataRepository$ProxyUserAccountStateCallback0) {
    }

    public static AircraftBindingStatus lambda$UHcqFA_yGWVweG3dYFJIPivHk7g(AircraftBindingState aircraftBindingState0) {
    }

    public static void lambda$W_ptbYG1nwHFf3S3YZn_JIcpRAw(DJIError dJIError0) {
    }

    public static void lambda$dfP8OVcUgiCLUud4IweRUZGyRrs(ActivationDataRepository activationDataRepository0, ObservableEmitter observableEmitter0) {
    }
}


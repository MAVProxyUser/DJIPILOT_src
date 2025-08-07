package com.dji.industry.pilot.data.repository;

import com.dji.industry.pandora.logger.LogUtil;
import com.dji.industry.pilot.domain.model.RectF;
import com.dji.industry.pilot.domain.repository.MissionRepository;
import dji.common.error.DJIError;
import dji.common.mission.activetrack.ActiveTrackMission;
import dji.common.mission.activetrack.ActiveTrackMissionEvent;
import dji.common.mission.activetrack.ActiveTrackMode;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.sdk.mission.MissionControl;
import dji.sdk.mission.activetrack.ActiveTrackMissionOperatorListener;
import dji.sdk.mission.activetrack.ActiveTrackOperator;
import io.reactivex.Flowable;
import io.reactivex.FlowableEmitter;
import io.reactivex.FlowableOnSubscribe;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.ObservableSource;
import io.reactivex.functions.Function;
import io.reactivex.functions.Predicate;
import io.reactivex.schedulers.Schedulers;
import java.util.List;

public class MissionDataRepository extends ComponentDataRepository implements MissionRepository {
    interface HotSpotTrackingChangedListener {
        void bv(boolean arg1);
    }

    protected boolean cPB;
    protected boolean cPC;
    protected List cPD;

    private void Wwwwww(ObservableEmitter observableEmitter0) throws Exception {

        class com.dji.industry.pilot.data.repository.MissionDataRepository.6 implements HotSpotTrackingChangedListener {
            final ObservableEmitter cBN;
            final MissionDataRepository cPE;

            com.dji.industry.pilot.data.repository.MissionDataRepository.6(ObservableEmitter observableEmitter0) {
                MissionDataRepository.this = missionDataRepository0;
                this.cBN = observableEmitter0;
                super();
            }

            @Override  // com.dji.industry.pilot.data.repository.MissionDataRepository$HotSpotTrackingChangedListener
            public void bv(boolean z) {
            }
        }

    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObservableEmitter observableEmitter0, DJIError dJIError0) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.MissionRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RectF rectF0) {
        LogUtil.d("startHotSpotTrackMission", new Object[0]);
        return Observable.create(new -..Lambda.MissionDataRepository.Um6j_VrbC4YFnkTSZeK7EZwCO2s(this, rectF0)).subscribeOn(Schedulers.ekL()).map(-..Lambda.HDc_ZsZCzN0KoWYmUaRSqzYJOkM.INSTANCE);
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HotSpotTrackingChangedListener missionDataRepository$HotSpotTrackingChangedListener0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RectF rectF0, ObservableEmitter observableEmitter0) throws Exception {
        ActiveTrackMission activeTrackMission0 = new ActiveTrackMission(new android.graphics.RectF(rectF0.left, rectF0.top, rectF0.right, rectF0.bottom), ActiveTrackMode.SPOTLIGHT_HEAT_POINT);
        -..Lambda.MissionDataRepository.umzKMoGsTiB5g-MT6At3knM6LH8 -$$Lambda$MissionDataRepository$umzKMoGsTiB5g-MT6At3knM6LH80 = new -..Lambda.MissionDataRepository.umzKMoGsTiB5g-MT6At3knM6LH8(this, observableEmitter0);
        MissionControl.getInstance().getActiveTrackOperator().startTracking(activeTrackMission0, -$$Lambda$MissionDataRepository$umzKMoGsTiB5g-MT6At3knM6LH80);
    }

    @Override  // com.dji.industry.pilot.domain.repository.MissionRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RectF rectF0) {

        class com.dji.industry.pilot.data.repository.MissionDataRepository.1 implements Function {
            final MissionDataRepository cPE;

            com.dji.industry.pilot.data.repository.MissionDataRepository.1(MissionDataRepository missionDataRepository0) {
            }

            public ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActiveTrackMission activeTrackMission0) throws Exception {

                class com.dji.industry.pilot.data.repository.MissionDataRepository.1.1 implements ObservableOnSubscribe {
                    final ActiveTrackMission cPF;
                    final com.dji.industry.pilot.data.repository.MissionDataRepository.1 cPG;

                    com.dji.industry.pilot.data.repository.MissionDataRepository.1.1(ActiveTrackMission activeTrackMission0) {
                        com.dji.industry.pilot.data.repository.MissionDataRepository.1.this = missionDataRepository$10;
                        this.cPF = activeTrackMission0;
                        super();
                    }

                    @Override  // io.reactivex.ObservableOnSubscribe
                    public void subscribe(ObservableEmitter observableEmitter0) throws Exception {

                        class com.dji.industry.pilot.data.repository.MissionDataRepository.1.1.1 implements CompletionCallback {
                            final ObservableEmitter cBN;
                            final com.dji.industry.pilot.data.repository.MissionDataRepository.1.1 cPH;

                            com.dji.industry.pilot.data.repository.MissionDataRepository.1.1.1(com.dji.industry.pilot.data.repository.MissionDataRepository.1.1 missionDataRepository$1$10, ObservableEmitter observableEmitter0) {
                            }

                            @Override  // dji.common.util.CommonCallbacks$CompletionCallback
                            public void onResult(DJIError dJIError0) {
                            }
                        }

                    }
                }

            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        }


        class com.dji.industry.pilot.data.repository.MissionDataRepository.2 implements Function {
            final MissionDataRepository cPE;

            com.dji.industry.pilot.data.repository.MissionDataRepository.2(MissionDataRepository missionDataRepository0) {
            }

            public ActiveTrackMission Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RectF rectF0) throws Exception {
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
                return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((RectF)object0));
            }
        }


        class com.dji.industry.pilot.data.repository.MissionDataRepository.3 implements Predicate {
            final MissionDataRepository cPE;

            com.dji.industry.pilot.data.repository.MissionDataRepository.3(MissionDataRepository missionDataRepository0) {
            }

            public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RectF rectF0) throws Exception {
                return rectF0 != null;
            }

            @Override  // io.reactivex.functions.Predicate
            public boolean test(Object object0) throws Exception {
            }
        }

    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HotSpotTrackingChangedListener missionDataRepository$HotSpotTrackingChangedListener0) {
        if(!this.cPD.contains(missionDataRepository$HotSpotTrackingChangedListener0)) {
            this.cPD.add(missionDataRepository$HotSpotTrackingChangedListener0);
        }
    }

    @Override  // com.dji.industry.pilot.domain.repository.MissionRepository
    public Observable Zn() {

        class com.dji.industry.pilot.data.repository.MissionDataRepository.4 implements ObservableOnSubscribe {
            final MissionDataRepository cPE;

            com.dji.industry.pilot.data.repository.MissionDataRepository.4(MissionDataRepository missionDataRepository0) {
            }

            @Override  // io.reactivex.ObservableOnSubscribe
            public void subscribe(ObservableEmitter observableEmitter0) throws Exception {

                class com.dji.industry.pilot.data.repository.MissionDataRepository.4.1 implements CompletionCallback {
                    final ObservableEmitter cBN;
                    final com.dji.industry.pilot.data.repository.MissionDataRepository.4 cPI;

                    com.dji.industry.pilot.data.repository.MissionDataRepository.4.1(com.dji.industry.pilot.data.repository.MissionDataRepository.4 missionDataRepository$40, ObservableEmitter observableEmitter0) {
                    }

                    @Override  // dji.common.util.CommonCallbacks$CompletionCallback
                    public void onResult(DJIError dJIError0) {
                        if(!this.cBN.isDisposed()) {
                            if(dJIError0 == null) {
                                if(this.cPI.cPE.cPC) {
                                    this.cPI.cPE.cPC = false;
                                    this.cPI.cPE.afJ();
                                }
                                this.cPI.cPE.cPB = false;
                                this.cBN.onNext(Boolean.valueOf(true));
                                this.cBN.onComplete();
                                return;
                            }
                            this.cPI.cPE.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.cBN, dJIError0);
                            LogUtil.e(("stopActiveTrackMission " + dJIError0.getDescription()), new Object[0]);
                        }
                    }
                }

            }
        }

    }

    @Override  // com.dji.industry.pilot.domain.repository.MissionRepository
    public boolean Zo() {
    }

    protected void afJ() {
        for(int v = this.cPD.size() - 1; v >= 0; --v) {
            ((HotSpotTrackingChangedListener)this.cPD.get(v)).bv(this.cPC);
        }
    }

    @Override  // com.dji.industry.pilot.domain.repository.MissionRepository
    public Flowable afK() {

        class com.dji.industry.pilot.data.repository.MissionDataRepository.5 implements FlowableOnSubscribe {
            final MissionDataRepository cPE;

            com.dji.industry.pilot.data.repository.MissionDataRepository.5() {
                MissionDataRepository.this = missionDataRepository0;
                super();
            }

            @Override  // io.reactivex.FlowableOnSubscribe
            public void subscribe(FlowableEmitter flowableEmitter0) throws Exception {

                class com.dji.industry.pilot.data.repository.MissionDataRepository.5.1 implements ActiveTrackMissionOperatorListener {
                    final FlowableEmitter cPJ;
                    final ActiveTrackOperator cPK;
                    final com.dji.industry.pilot.data.repository.MissionDataRepository.5 cPL;

                    com.dji.industry.pilot.data.repository.MissionDataRepository.5.1(com.dji.industry.pilot.data.repository.MissionDataRepository.5 missionDataRepository$50, FlowableEmitter flowableEmitter0, ActiveTrackOperator activeTrackOperator0) {
                    }

                    @Override  // dji.sdk.mission.activetrack.ActiveTrackMissionOperatorListener
                    public void onUpdate(ActiveTrackMissionEvent activeTrackMissionEvent0) {
                    }
                }

            }
        }

    }

    @Override  // com.dji.industry.pilot.domain.repository.MissionRepository
    public Observable afL() {
    }

    public static void lambda$GlFSsaDSM5NH9v1cFs7vKFy6-us(MissionDataRepository missionDataRepository0, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$Um6j_VrbC4YFnkTSZeK7EZwCO2s(MissionDataRepository missionDataRepository0, RectF rectF0, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$umzKMoGsTiB5g-MT6At3knM6LH8(MissionDataRepository missionDataRepository0, ObservableEmitter observableEmitter0, DJIError dJIError0) {
        missionDataRepository0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(observableEmitter0, dJIError0);
    }
}


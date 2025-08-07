package com.dji.industry.pilot.missionflight.waypoint;

import androidx.lifecycle.DefaultLifecycleObserver;
import com.dji.industry.pilot.missionflight.common.MissionWorkMode;
import com.dji.industry.pilot.missionflight.common.operator.PilotWaypointMissionControl;
import com.dji.industry.pilot.missionflight.mapping.checklist.ExecuteState;
import com.dji.industry.pilot.missionflight.mapping.checklist.MappingCheckListModel;
import com.dji.industry.pilot.missionflight.mapping.checklist.PrepareState;
import com.dji.industry.pilot.missionflight.waypoint.goaround.GoAroundStep;
import com.dji.industry.pilot.missionflight.waypoint.setting.model.Overview;
import com.dji.industry.pilot.missionflight.waypoint.widget.MissionDroneCheckDialog.Model;
import dji.common.mission.waypoint.WaypointMissionFinishedAction;
import io.reactivex.Completable;
import io.reactivex.Single;
import java.util.List;

public interface WaypointContract {
    public interface Presenter extends DefaultLifecycleObserver, PilotWaypointMissionControl {
        Completable Wwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionFinishedAction arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionWorkMode arg1);

        void aP(List arg1);

        Completable boc();

        Completable bod();

        boolean boe();

        Completable bof();

        List bsL();

        void bsM();

        void bsN();

        void bsO();

        void bsP();

        Completable iU(boolean arg1);

        Completable x(float arg1);
    }

    public interface View {
        void Wwwwwwwwww(String arg1, boolean arg2);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwww(List arg1, int arg2);

        Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Model arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ExecuteState arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingCheckListModel arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PrepareState arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GoAroundStep arg1, int arg2, int arg3);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Overview arg1);

        void bnE();

        Single bnH();

        Single bnI();

        void bnK();

        Single bsA();

        void bsB();

        void bsC();

        void bsD();

        void bsp();

        Completable bsr();

        Completable bsz();

        void setWorkMode(MissionWorkMode arg1);

        void sq(int arg1);

        void tB(int arg1);

        void tC(int arg1);
    }

}


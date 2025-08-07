package com.dji.industry.pilot.missionflight.mapping;

import androidx.lifecycle.DefaultLifecycleObserver;
import com.dji.industry.pilot.missionflight.common.MissionWorkMode;
import com.dji.industry.pilot.missionflight.common.operator.PilotWaypointMissionControl;
import com.dji.industry.pilot.missionflight.mapping.checklist.ExecuteState;
import com.dji.industry.pilot.missionflight.mapping.checklist.MappingCheckListModel;
import com.dji.industry.pilot.missionflight.mapping.checklist.PrepareState;
import com.dji.industry.pilot.missionflight.mapping.setting.model.Overview;
import com.dji.industry.pilot.missionflight.waypoint.widget.MissionDialogUtil.DialogCompletionCallback;
import dji.common.mission.waypoint.WaypointMissionFinishedAction;
import io.reactivex.Completable;
import io.reactivex.Single;

public interface MappingContract {
    public interface Presenter extends DefaultLifecycleObserver, PilotWaypointMissionControl {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionFinishedAction arg1);

        Completable boc();

        Completable bod();

        boolean boe();

        Completable bof();

        Completable iU(boolean arg1);
    }

    public interface View {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogCompletionCallback arg1, DialogCompletionCallback arg2);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ExecuteState arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingCheckListModel arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PrepareState arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Overview arg1);

        Single bnD();

        void bnE();

        void bnF();

        void bnG();

        Single bnH();

        Single bnI();

        void bnJ();

        void bnK();

        void iQ(boolean arg1);

        void jI(String arg1);

        void setWorkMode(MissionWorkMode arg1);

        void sq(int arg1);

        void sr(int arg1);

        void ss(int arg1);
    }

}


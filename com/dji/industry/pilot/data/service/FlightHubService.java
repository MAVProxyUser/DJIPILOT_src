package com.dji.industry.pilot.data.service;

import com.dji.industry.pilot.data.entity.FlyOrderModel;
import io.reactivex.Single;

public interface FlightHubService {
    Single bindDeviceToTeam(Integer arg1, String arg2, String arg3, String arg4, String arg5);

    Single checkFhDrone(String arg1, String arg2);

    Single checkLiveDrone(String arg1, String arg2);

    Single dropFromTeam(String arg1, Integer arg2);

    Single getCognitoInfo(String arg1);

    Single getLevelInfo(String arg1);

    Single getLiveAddress(String arg1, String arg2);

    Single getMyTeamInfo(String arg1);

    Single uploadRecords(FlyOrderModel arg1);
}


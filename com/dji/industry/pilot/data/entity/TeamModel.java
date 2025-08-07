package com.dji.industry.pilot.data.entity;

import com.dji.industry.pilot.domain.model.DJIDevice;
import com.dji.industry.pilot.domain.model.Team;
import com.dji.industry.pilot.domain.model.User;
import java.util.ArrayList;
import java.util.List;

public class TeamModel {
    private List devices;
    private String groupDir;
    private Integer groupId;
    private List members;
    private String teamDir;
    private Integer teamId;
    private String teamName;

    public Team fromModel() {
    }

    public List getDevices() {
    }

    public String getGroupDir() {
    }

    public Integer getGroupId() {
    }

    public List getMembers() {
    }

    public String getTeamDir() {
    }

    public Integer getTeamId() {
    }

    public String getTeamName() {
    }

    public void setDevices(List list0) {
        this.devices = list0;
    }

    public void setGroupDir(String s) {
        this.groupDir = s;
    }

    public void setGroupId(Integer integer0) {
        this.groupId = integer0;
    }

    public void setMembers(List list0) {
    }

    public void setTeamDir(String s) {
        this.teamDir = s;
    }

    public void setTeamId(Integer integer0) {
    }

    public void setTeamName(String s) {
    }

    public static TeamModel toModel(Team team0) {
        TeamModel teamModel0 = new TeamModel();
        teamModel0.setTeamId(Integer.valueOf(team0.aqX()));
        teamModel0.setGroupId(Integer.valueOf(team0.getGroupId()));
        teamModel0.setTeamName(team0.getTeamName());
        teamModel0.setTeamDir(team0.getTeamDir());
        teamModel0.setGroupDir(team0.getGroupDir());
        if(team0.getMembers() != null && !team0.getMembers().isEmpty()) {
            ArrayList arrayList0 = new ArrayList();
            for(Object object0: team0.getMembers()) {
                arrayList0.add(UserModel.fromDo(((User)object0)));
            }
            teamModel0.setMembers(arrayList0);
        }
        if(team0.getDevices() != null && !team0.getDevices().isEmpty()) {
            ArrayList arrayList1 = new ArrayList();
            for(Object object1: team0.getDevices()) {
                arrayList1.add(DJIDeviceModel.toModel(((DJIDevice)object1)));
            }
            teamModel0.setDevices(arrayList1);
        }
        return teamModel0;
    }
}


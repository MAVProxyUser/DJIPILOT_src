package dji.internal.flighthub.cache.model;

import dji.sdk.flighthub.model.Team;
import java.util.Iterator;
import java.util.List;

public final class CachedTeam {
    private int dpe;
    private int groupId;
    private List jxp;
    private List jxq;
    private String teamName;

    public int aqX() {
    }

    public Team cZE() {
    }

    public List getDevices() {
        return this.jxq;
    }

    public int getGroupId() {
    }

    public List getMembers() {
        return this.jxp;
    }

    public String getTeamName() {
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("Team{teamId=" + this.dpe + ", groupId=" + this.groupId + ", teamName=\'" + this.teamName + '\'' + ", members=");
        List list0 = this.jxp;
        if(list0 == null) {
            stringBuilder0.append("none");
        }
        else {
            Iterator iterator0 = list0.iterator();
            while(iterator0.hasNext()) {
                iterator0.next();
                stringBuilder0.append("\n");
                stringBuilder0.append("User{account=\'null\', role=0, nickname=\'null\'}");
            }
        }
        stringBuilder0.append("\n");
        stringBuilder0.append("devices=");
        List list1 = this.jxq;
        if(list1 == null) {
            stringBuilder0.append("none");
            stringBuilder0.append("\n");
        }
        else {
            Iterator iterator1 = list1.iterator();
            while(iterator1.hasNext()) {
                iterator1.next();
                stringBuilder0.append("\n");
                stringBuilder0.append("BoundDevice{name=\'null\', model=\'null\', sn=\'null\'}");
            }
        }
        stringBuilder0.append("\'}\'");
        return stringBuilder0.toString();
    }
}


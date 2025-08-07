package dji.sdk.flighthub.model;

import java.util.List;

public final class Team {
    public static final class Builder {
        private int dpe;
        private int groupId;
        private List jxp;
        private List jxq;
        private String teamName;

        public Builder An(String s) {
        }

        public Builder SG(int v) {
        }

        public Builder SH(int v) {
            this.groupId = v;
            return this;
        }

        static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder team$Builder0) {
        }

        static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder team$Builder0) {
        }

        static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder team$Builder0) {
        }

        static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder team$Builder0) {
        }

        static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder team$Builder0) {
        }

        public Team dOh() {
            return new Team(this, null);
        }

        public Builder gh(List list0) {
        }

        public Builder gi(List list0) {
            this.jxq = list0;
            return this;
        }
    }

    private final int dpe;
    private final int groupId;
    private final List jxp;
    private final List jxq;
    private final String teamName;

    private Team(Builder team$Builder0) {
    }

    Team(Builder team$Builder0, dji.sdk.flighthub.model.Team.1 team$10) {
    }

    public int aqX() {
    }

    public List getDevices() {
    }

    public int getGroupId() {
    }

    public List getMembers() {
    }

    public String getName() {
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("Team{teamId=" + this.dpe + ", groupId=" + this.groupId + ", teamName=\'" + this.teamName + '\'' + ", members=");
        List list0 = this.jxp;
        if(list0 == null) {
            stringBuilder0.append("none");
        }
        else {
            for(Object object0: list0) {
                stringBuilder0.append("\n");
                stringBuilder0.append(((User)object0).toString());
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
            for(Object object1: list1) {
                stringBuilder0.append("\n");
                stringBuilder0.append(((BoundDevice)object1).toString());
            }
        }
        stringBuilder0.append("\'}\'");
        return stringBuilder0.toString();
    }

    class dji.sdk.flighthub.model.Team.1 {
    }

}


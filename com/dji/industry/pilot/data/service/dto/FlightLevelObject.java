package com.dji.industry.pilot.data.service.dto;

import com.dji.industry.pilot.data.mock.UserLevelModel;

public class FlightLevelObject {
    public static class LevelInfo {
        private Long exp;
        private Long lastexp;
        private Integer level;
        private Long nextexp;

        public Long getExp() {
        }

        public Long getLastexp() {
        }

        public Integer getLevel() {
        }

        public Long getNextexp() {
            return this.nextexp;
        }

        public void setExp(Long long0) {
        }

        public void setLastexp(Long long0) {
        }

        public void setLevel(Integer integer0) {
        }

        public void setNextexp(Long long0) {
            this.nextexp = long0;
        }
    }

    public static class MedalInfo {
        private LevelInfo director;
        private LevelInfo level;
        private LevelInfo photographer;
        private LevelInfo share;

        public LevelInfo getDirector() {
        }

        public LevelInfo getLevel() {
        }

        public LevelInfo getPhotographer() {
        }

        public LevelInfo getShare() {
        }

        public void setDirector(LevelInfo flightLevelObject$LevelInfo0) {
        }

        public void setLevel(LevelInfo flightLevelObject$LevelInfo0) {
            this.level = flightLevelObject$LevelInfo0;
        }

        public void setPhotographer(LevelInfo flightLevelObject$LevelInfo0) {
        }

        public void setShare(LevelInfo flightLevelObject$LevelInfo0) {
        }
    }

    private LevelInfo level;
    private MedalInfo medal;
    private String msg;
    private Integer ret;

    public LevelInfo getLevel() {
        return this.level;
    }

    public MedalInfo getMedal() {
    }

    public String getMsg() {
    }

    public Integer getRet() {
    }

    public void setLevel(LevelInfo flightLevelObject$LevelInfo0) {
    }

    public void setMedal(MedalInfo flightLevelObject$MedalInfo0) {
    }

    public void setMsg(String s) {
        this.msg = s;
    }

    public void setRet(Integer integer0) {
    }

    public UserLevelModel toModel() {
    }
}


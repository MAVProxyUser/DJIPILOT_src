package com.dji.industry.pilot.data.cache.po;

import com.dji.industry.pilot.data.cache.converter.MissionType;
import com.dji.industry.pilot.data.model.MissionInfoExtModel;
import com.dji.industry.pilot.data.model.MissionInfoModel;
import com.dji.industry.pilot.data.model.Model;
import dji.common.flightcontroller.rtk.ReferenceStationSource;

public class MissionInfoEntity implements DBEntity {
    private Long bXd;
    private String cIK;
    private String cIL;
    private Float cIM;
    private Float cIN;
    private Boolean cIO;
    private ReferenceStationSource cIP;
    private MissionInfoExtModel cIQ;
    private Long cIg;
    private MissionType cIu;
    private Long id;
    private Double latitude;
    private Double longitude;
    private String name;
    private String uuid;

    public MissionInfoEntity() {
    }

    public MissionInfoEntity(Long long0, String s, String s1, Long long1, Long long2, MissionType missionType0, String s2, Double double0, Double double1, String s3, Float float0, Float float1, Boolean boolean0, ReferenceStationSource referenceStationSource0, MissionInfoExtModel missionInfoExtModel0) {
    }

    public Long NS() {
    }

    public Long Ny() {
    }

    @Override  // com.dji.industry.pilot.data.cache.po.DBEntity
    public Model VT() {
    }

    public MissionType WM() {
    }

    public Long Wu() {
    }

    public void Www(Long long0) {
    }

    public void Wwwwwwwwwwwwwwwwww(Boolean boolean0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwww(Float float0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwww(Float float0) {
        this.cIM = float0;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Long long0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Long long0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionType missionType0) {
        this.cIu = missionType0;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionInfoExtModel missionInfoExtModel0) {
        this.cIQ = missionInfoExtModel0;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ReferenceStationSource referenceStationSource0) {
    }

    public String Xe() {
    }

    public String Xf() {
    }

    public Float Xg() {
    }

    public Float Xh() {
    }

    public Boolean Xi() {
    }

    public ReferenceStationSource Xj() {
    }

    public MissionInfoExtModel Xk() {
    }

    public MissionInfoModel Xl() {
    }

    public short Xm() {
    }

    public void es(String s) {
    }

    public void et(String s) {
    }

    public void eu(String s) {
    }

    public Double getLatitude() {
        return this.latitude;
    }

    public Double getLongitude() {
    }

    public String getName() {
        return this.name;
    }

    public String getUuid() {
    }

    public void setLatitude(Double double0) {
    }

    public void setLongitude(Double double0) {
    }

    public void setName(String s) {
    }
}


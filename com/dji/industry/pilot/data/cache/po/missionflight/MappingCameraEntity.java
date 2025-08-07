package com.dji.industry.pilot.data.cache.po.missionflight;

import com.dji.industry.pilot.data.cache.po.DBEntity;
import com.dji.industry.pilot.data.model.Model;
import com.dji.industry.pilot.data.model.missionflight.MappingCameraModel;

public class MappingCameraEntity implements DBEntity {
    private Float cJJ;
    private Integer cJK;
    private Integer cJL;
    private Float cJM;
    private Float cJN;
    private Float cJO;
    private Long id;
    private Integer index;
    private String name;

    public MappingCameraEntity() {
    }

    public MappingCameraEntity(Long long0, String s, Float float0, Integer integer0, Integer integer1, Float float1, Float float2, Integer integer2, Float float3) {
        this.id = long0;
        this.name = s;
        this.cJJ = float0;
        this.cJK = integer0;
        this.cJL = integer1;
        this.cJM = float1;
        this.cJN = float2;
        this.index = integer2;
        this.cJO = float3;
    }

    public void Kkkkkkkkkkkkkkkkkkkk(Integer integer0) {
    }

    public void Kkkkkkkkkkkkkkkkkkkkk(Integer integer0) {
        this.cJK = integer0;
    }

    public Long Ny() {
    }

    @Override  // com.dji.industry.pilot.data.cache.po.DBEntity
    public Model VT() {
    }

    public Integer WA() {
    }

    public void Wwwwwwwwwww(Integer integer0) {
    }

    public void Wwwwwwwwwwwwwwww(Float float0) {
        this.cJO = float0;
    }

    public void Wwwwwwwwwwwwwwwww(Float float0) {
    }

    public void Wwwwwwwwwwwwwwwwww(Float float0) {
    }

    public void Wwwwwwwwwwwwwwwwwww(Float float0) {
        this.cJJ = float0;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Long long0) {
    }

    public MappingCameraModel Yl() {
    }

    public Float Ym() {
    }

    public Float Yn() {
    }

    public Float Yo() {
    }

    public Integer Yp() {
    }

    public Integer Yq() {
    }

    public Float Yr() {
        return this.cJO;
    }

    public String getName() {
    }

    public void setName(String s) {
    }
}


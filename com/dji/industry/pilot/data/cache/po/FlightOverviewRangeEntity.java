package com.dji.industry.pilot.data.cache.po;

import com.dji.industry.pandora.utils.ConvertUtil;
import com.dji.industry.pilot.data.model.FlightOverviewRangeModel;
import java.util.List;

public class FlightOverviewRangeEntity {
    private String boardNum;
    private Integer cHN;
    private Float cHO;
    private Long cHP;
    private Float cHQ;
    private Long cHR;
    private Long cHS;
    private Long cHT;
    private Float cHU;
    private Long cHV;
    private Float cHW;
    private Long cHX;
    private Float cHY;
    private Long cHZ;
    private Float cIa;
    private Long cIb;
    private Integer cIc;
    private Float cId;
    private Float cIe;
    private List countryList;
    private String email;
    private Long id;

    public FlightOverviewRangeEntity() {
    }

    public FlightOverviewRangeEntity(Long long0, String s, String s1, List list0, Integer integer0, Float float0, Long long1, Float float1, Long long2, Long long3, Long long4, Float float2, Long long5, Float float3, Long long6, Float float4, Long long7, Float float5, Long long8, Integer integer1, Float float6, Float float7) {
    }

    public Long Ny() {
    }

    public Integer VZ() {
    }

    public Float Wa() {
    }

    public Long Wb() {
    }

    public Float Wc() {
    }

    public Long Wd() {
        return this.cHR;
    }

    public Long We() {
    }

    public Long Wf() {
    }

    public Float Wg() {
    }

    public Long Wh() {
    }

    public Float Wi() {
    }

    public Long Wj() {
    }

    public Float Wk() {
    }

    public Long Wl() {
        return this.cHZ;
    }

    public Float Wm() {
    }

    public Long Wn() {
    }

    public Integer Wo() {
    }

    public Float Wp() {
    }

    public Float Wq() {
    }

    public FlightOverviewRangeModel Wr() {
        FlightOverviewRangeModel flightOverviewRangeModel0 = new FlightOverviewRangeModel();
        flightOverviewRangeModel0.setId(ConvertUtil.toLong(this.id));
        flightOverviewRangeModel0.setEmail(this.email);
        flightOverviewRangeModel0.setBoardNum(this.boardNum);
        flightOverviewRangeModel0.setCountryList(this.countryList);
        flightOverviewRangeModel0.setDroneType(ConvertUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(this.cHN));
        flightOverviewRangeModel0.setFlyHeight(ConvertUtil.toFloat(this.cHO));
        flightOverviewRangeModel0.setFlyHeightDate(ConvertUtil.toLong(this.cHP));
        flightOverviewRangeModel0.setMaxFlyDistance(ConvertUtil.toFloat(this.cHQ));
        flightOverviewRangeModel0.setMaxFlyDistanceDate(ConvertUtil.toLong(this.cHR));
        flightOverviewRangeModel0.setMaxFlyTime(ConvertUtil.toLong(this.cHS));
        flightOverviewRangeModel0.setMaxFlyTimeDate(ConvertUtil.toLong(this.cHT));
        flightOverviewRangeModel0.setMaxHeight(ConvertUtil.toFloat(this.cHU));
        flightOverviewRangeModel0.setMaxHeightDate(ConvertUtil.toLong(this.cHV));
        flightOverviewRangeModel0.setMaxHorizontalSpeed(ConvertUtil.toFloat(this.cHW));
        flightOverviewRangeModel0.setMaxHorizontalSpeedDate(ConvertUtil.toLong(this.cHX));
        flightOverviewRangeModel0.setMaxVerticalSpeed(ConvertUtil.toFloat(this.cHY));
        flightOverviewRangeModel0.setMaxVerticalSpeedDate(ConvertUtil.toLong(this.cHZ));
        flightOverviewRangeModel0.setTakeOffAltitude(ConvertUtil.toFloat(this.cIa));
        flightOverviewRangeModel0.setTakeOffAltitudeDate(ConvertUtil.toLong(this.cIb));
        flightOverviewRangeModel0.setTotalFlyCount(ConvertUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(this.cIc));
        flightOverviewRangeModel0.setTotalFlyDistance(ConvertUtil.toFloat(this.cId));
        flightOverviewRangeModel0.setTotalFlyTime(ConvertUtil.toFloat(this.cIe));
        return flightOverviewRangeModel0;
    }

    public void Wwww(Long long0) {
        this.cIb = long0;
    }

    public void Wwwww(Long long0) {
    }

    public void Wwwwww(Long long0) {
    }

    public void Wwwwwww(Long long0) {
    }

    public void Wwwwwwww(Long long0) {
    }

    public void Wwwwwwwww(Long long0) {
    }

    public void Wwwwwwwwww(Long long0) {
        this.cHR = long0;
    }

    public void Wwwwwwwwwww(Long long0) {
    }

    public void Wwwwwwwwwwww(Integer integer0) {
    }

    public void Wwwwwwwwwwwww(Integer integer0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwww(Float float0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Float float0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Float float0) {
        this.cIa = float0;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Long long0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Float float0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Float float0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Float float0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Float float0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Float float0) {
    }

    public String getBoardNum() {
    }

    public List getCountryList() {
    }

    public String getEmail() {
    }

    public void setBoardNum(String s) {
    }

    public void setCountryList(List list0) {
        this.countryList = list0;
    }

    public void setEmail(String s) {
    }

    public static List toModelList(List list0) {
    }
}


package com.dji.industry.pilot.data.model;

import com.dji.industry.pilot.data.cache.converter.MissionType;
import com.dji.industry.pilot.data.cache.po.DBEntity;
import com.dji.industry.pilot.data.cache.po.MissionExecutionRecordEntity;

public class MissionExecutionRecordModel implements Model {
    private int cIA;
    private boolean cIB;
    private int cIC;
    private int cID;
    private double cIE;
    private double cIF;
    private float cIG;
    private boolean cIH;
    private boolean cII;
    private String cIJ;
    private MissionType cIu;
    private long cIv;
    private long cIw;
    private int cIx;
    private int cIy;
    private long cIz;
    private int currentIndex;
    private float gimbalPitch;
    private float heading;
    private Long id;
    private String name;
    private long startTime;

    public MissionExecutionRecordModel() {
    }

    public MissionExecutionRecordModel(MissionExecutionRecordModel missionExecutionRecordModel0) {
    }

    public void Illllllllll(long v) {
    }

    public void Illlllllllll(long v) {
    }

    public void Illllllllllll(long v) {
        this.cIw = v;
    }

    public Long Ny() {
    }

    public void Sssssssss(float f) {
        this.cIG = f;
    }

    public MissionType WM() {
    }

    public long WN() {
    }

    public int WO() {
    }

    public int WP() {
    }

    public long WQ() {
    }

    public double WR() {
    }

    public double WS() {
    }

    public float WT() {
    }

    public long WU() {
        return this.cIz;
    }

    public int WV() {
    }

    public int WW() {
    }

    public int WX() {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwww(double f) {
        this.cIF = f;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwww(double f) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Long long0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionType missionType0) {
        this.cIu = missionType0;
    }

    public boolean Xa() {
        return this.cII;
    }

    public String Xb() {
    }

    @Override  // com.dji.industry.pilot.data.model.Model
    public DBEntity ZI() {
    }

    public void aF(boolean z) {
    }

    public void aG(boolean z) {
    }

    public void aH(boolean z) {
        this.cII = z;
    }

    public boolean aad() {
        return this.cIB;
    }

    public MissionExecutionRecordEntity aae() {
        MissionExecutionRecordEntity missionExecutionRecordEntity0 = new MissionExecutionRecordEntity();
        missionExecutionRecordEntity0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.id);
        missionExecutionRecordEntity0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.cIu);
        missionExecutionRecordEntity0.setName(this.name);
        missionExecutionRecordEntity0.Illlllllllll(this.cIv);
        missionExecutionRecordEntity0.Illllllllllll(this.cIw);
        missionExecutionRecordEntity0.jt(this.cIx);
        missionExecutionRecordEntity0.ju(this.cIy);
        missionExecutionRecordEntity0.setCurrentIndex(this.currentIndex);
        missionExecutionRecordEntity0.setStartTime(this.startTime);
        missionExecutionRecordEntity0.Illllllllll(this.cIz);
        missionExecutionRecordEntity0.jv(this.cIA);
        missionExecutionRecordEntity0.aF(this.cIB);
        missionExecutionRecordEntity0.jw(this.cIC);
        missionExecutionRecordEntity0.jx(this.cID);
        missionExecutionRecordEntity0.Wwwwwwwwwwwwwwwwwwwwwwwww(this.cIE);
        missionExecutionRecordEntity0.Wwwwwwwwwwwwwwwwwwwwwwww(this.cIF);
        missionExecutionRecordEntity0.Sssssssss(this.cIG);
        missionExecutionRecordEntity0.setHeading(this.heading);
        missionExecutionRecordEntity0.setGimbalPitch(this.gimbalPitch);
        missionExecutionRecordEntity0.aG(this.cIH);
        missionExecutionRecordEntity0.aH(this.cII);
        missionExecutionRecordEntity0.er(this.cIJ);
        return missionExecutionRecordEntity0;
    }

    public void er(String s) {
        this.cIJ = s;
    }

    public int getCurrentIndex() {
    }

    public float getGimbalPitch() {
    }

    public float getHeading() {
    }

    public String getName() {
    }

    public long getStartTime() {
    }

    public boolean isRecording() {
    }

    public void jN(int v) {
    }

    public void jt(int v) {
        this.cIx = v;
    }

    public void ju(int v) {
    }

    public void jv(int v) {
        this.cIA = v;
    }

    public void jw(int v) {
    }

    public void jx(int v) {
    }

    public void setCurrentIndex(int v) {
        this.currentIndex = v;
    }

    public void setGimbalPitch(float f) {
        this.gimbalPitch = f;
    }

    public void setHeading(float f) {
    }

    public void setName(String s) {
    }

    public void setStartTime(long v) {
        this.startTime = v;
    }

    @Override
    public String toString() {
    }
}


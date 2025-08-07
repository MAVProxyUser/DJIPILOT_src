package com.dji.industry.pilot.data.cache.po;

import com.dji.industry.pilot.data.cache.converter.MissionType;
import com.dji.industry.pilot.data.model.MissionExecutionRecordModel;
import com.dji.industry.pilot.data.model.Model;

public class MissionExecutionRecordEntity implements DBEntity {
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

    public MissionExecutionRecordEntity() {
    }

    public MissionExecutionRecordEntity(Long long0, MissionType missionType0, String s, long v, long v1, int v2, int v3, int v4, long v5, long v6, int v7, boolean z, int v8, int v9, double f, double f1, float f2, float f3, float f4, boolean z1, boolean z2, String s1) {
        this.id = long0;
        this.cIu = missionType0;
        this.name = s;
        this.cIv = v;
        this.cIw = v1;
        this.cIx = v2;
        this.cIy = v3;
        this.currentIndex = v4;
        this.startTime = v5;
        this.cIz = v6;
        this.cIA = v7;
        this.cIB = z;
        this.cIC = v8;
        this.cID = v9;
        this.cIE = f;
        this.cIF = f1;
        this.cIG = f2;
        this.heading = f3;
        this.gimbalPitch = f4;
        this.cIH = z1;
        this.cII = z2;
        this.cIJ = s1;
    }

    public void Illllllllll(long v) {
        this.cIz = v;
    }

    public void Illlllllllll(long v) {
    }

    public void Illllllllllll(long v) {
    }

    public Long Ny() {
        return this.id;
    }

    public void Sssssssss(float f) {
    }

    @Override  // com.dji.industry.pilot.data.cache.po.DBEntity
    public Model VT() {
        return this.Xc();
    }

    public MissionType WM() {
    }

    public long WN() {
    }

    public int WO() {
    }

    public int WP() {
        return this.cIy;
    }

    public long WQ() {
    }

    public double WR() {
        return this.cIE;
    }

    public double WS() {
    }

    public float WT() {
    }

    public long WU() {
    }

    public int WV() {
    }

    public int WW() {
    }

    public int WX() {
        return this.cID;
    }

    public boolean WY() {
    }

    public boolean WZ() {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwww(double f) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwww(double f) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Long long0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionType missionType0) {
        this.cIu = missionType0;
    }

    public boolean Xa() {
    }

    public String Xb() {
    }

    public MissionExecutionRecordModel Xc() {
    }

    public boolean Xd() {
    }

    public void aF(boolean z) {
    }

    public void aG(boolean z) {
    }

    public void aH(boolean z) {
    }

    public void aI(boolean z) {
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
        return this.name;
    }

    public long getStartTime() {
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
        this.cIC = v;
    }

    public void jx(int v) {
    }

    public void setCurrentIndex(int v) {
    }

    public void setGimbalPitch(float f) {
    }

    public void setHeading(float f) {
    }

    public void setName(String s) {
    }

    public void setStartTime(long v) {
    }
}


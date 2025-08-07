package com.dji.industry.pilot.missionflight.waypoint.setting.model;

import com.dji.industry.pilot.data.cache.converter.PilotWaypointActionType;

public class ActionConfig {
    private int accuracy;
    private boolean disable;
    private float fUA;
    private boolean fUB;
    private PilotWaypointActionType fUq;
    private float fUv;
    private float fUw;
    private float fUx;
    private String fUy;
    private float fUz;
    private float fjO;
    private int payloadIndex;
    private int payloadType;

    public ActionConfig(PilotWaypointActionType pilotWaypointActionType0) {
        this.fUq = pilotWaypointActionType0;
    }

    public void E(float f) {
    }

    public void F(float f) {
    }

    public void G(float f) {
    }

    public void H(float f) {
    }

    public void I(float f) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(PilotWaypointActionType pilotWaypointActionType0) {
    }

    public PilotWaypointActionType buR() {
    }

    public float buW() {
    }

    public boolean buX() {
    }

    public float buY() {
    }

    public String buZ() {
    }

    public float bva() {
        return this.fUz;
    }

    public float bvb() {
    }

    public boolean bvc() {
    }

    public boolean bvd() {
    }

    public int getAccuracy() {
        return this.accuracy;
    }

    public float getMaxValue() {
    }

    public float getMinValue() {
    }

    public int getPayloadIndex() {
        return this.payloadIndex;
    }

    public int getPayloadType() {
    }

    public void jA(boolean z) {
    }

    public void jB(boolean z) {
        this.fUB = z;
    }

    public void jS(int v) {
    }

    public void jT(int v) {
        this.payloadIndex = v;
    }

    public void ku(String s) {
    }

    public void setAccuracy(int v) {
    }

    public void setStep(float f) {
    }
}


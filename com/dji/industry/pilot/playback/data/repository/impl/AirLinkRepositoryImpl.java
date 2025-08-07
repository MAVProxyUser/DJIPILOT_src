package com.dji.industry.pilot.playback.data.repository.impl;

import com.dji.industry.pilot.playback.data.error.DJIErrorException;
import com.dji.industry.pilot.playback.data.repository.AirLinkRepository;
import dji.common.error.DJIError;
import dji.sdk.airlink.AirLink;
import io.reactivex.Completable;
import io.reactivex.CompletableEmitter;
import io.reactivex.CompletableSource;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleSource;

public class AirLinkRepositoryImpl extends ComponentRepository implements AirLinkRepository {
    private Scheduler gfD;

    @Override  // com.dji.industry.pilot.playback.data.repository.AirLinkRepository
    public Completable S(float f) {
    }

    @Override  // com.dji.industry.pilot.playback.data.repository.AirLinkRepository
    public Completable T(float f) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwww(CompletableEmitter completableEmitter0, DJIError dJIError0) {
        if(dJIError0 != null) {
            completableEmitter0.onError(new DJIErrorException(dJIError0));
            return;
        }
        completableEmitter0.onComplete();
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwww(CompletableEmitter completableEmitter0, DJIError dJIError0) {
        if(dJIError0 != null) {
            completableEmitter0.onError(new DJIErrorException(dJIError0));
            return;
        }
        completableEmitter0.onComplete();
    }

    private static CompletableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, AirLink airLink0) throws Exception {
    }

    private SingleSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AirLink airLink0) throws Exception {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AirLink airLink0, float f, CompletableEmitter completableEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AirLink airLink0, SingleEmitter singleEmitter0) throws Exception {
    }

    private CompletableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, AirLink airLink0) throws Exception {
    }

    private SingleSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AirLink airLink0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AirLink airLink0, float f, CompletableEmitter completableEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AirLink airLink0, SingleEmitter singleEmitter0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.playback.data.repository.AirLinkRepository
    public Single bAE() {
        return this.bAJ().Kkkkkkkkk(new -..Lambda.AirLinkRepositoryImpl.m0ibvR6j1Nisr3vFXNbmYxU3Blk(this)).Wwwwwwwwwwwwwwwwwww(this.gfD);
    }

    @Override  // com.dji.industry.pilot.playback.data.repository.AirLinkRepository
    public Single bAF() {
    }

    public static void lambda$EMIepxaNkUQ4_5juuTlfO5AawSY(CompletableEmitter completableEmitter0, DJIError dJIError0) {
    }

    public static void lambda$FFaGOLZhxBRzH6UA8k3lYaKNC_k(AirLink airLink0, float f, CompletableEmitter completableEmitter0) {
    }

    public static CompletableSource lambda$U4QbY-HcmaGLrQeFUSXT-RITGBQ(float f, AirLink airLink0) {
    }

    public static void lambda$ZQbqdH-ALSmWWBSy8v6bJBAWv_c(AirLinkRepositoryImpl airLinkRepositoryImpl0, AirLink airLink0, float f, CompletableEmitter completableEmitter0) {
    }

    public static void lambda$__g3itfs8tFpafMikKoHgktBZ6g(AirLinkRepositoryImpl airLinkRepositoryImpl0, AirLink airLink0, SingleEmitter singleEmitter0) {
    }

    public static void lambda$e1sDV28JWXKlJBzS7eKBzp20JHI(CompletableEmitter completableEmitter0, DJIError dJIError0) {
    }

    public static SingleSource lambda$m0ibvR6j1Nisr3vFXNbmYxU3Blk(AirLinkRepositoryImpl airLinkRepositoryImpl0, AirLink airLink0) {
    }

    public static SingleSource lambda$oNTcV48snRyFjwzKGcefFlnhaFc(AirLinkRepositoryImpl airLinkRepositoryImpl0, AirLink airLink0) {
    }

    public static CompletableSource lambda$pZ5Iqr99-Hfj6ir8-McLVb6Ttbw(AirLinkRepositoryImpl airLinkRepositoryImpl0, float f, AirLink airLink0) {
    }
}


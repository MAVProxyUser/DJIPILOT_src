package com.dji.industry.pilot.data.repository.impl;

import com.dji.industry.pilot.data.cache.dao.IOConfigOnBoardEntityDao;
import com.dji.industry.pilot.data.cache.dao.IOStatesOnBoardEntityDao;
import com.dji.industry.pilot.data.model.IOConfigOnBoard;
import com.dji.industry.pilot.data.repository.BaseDataRepository;
import com.dji.industry.pilot.data.repository.SettingRepository;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;

public class SettingDataRepository extends BaseDataRepository implements SettingRepository {
    static class SingleHolder {
        private static SettingDataRepository cSe;

        static {
        }

        static SettingDataRepository aij() {
            return SingleHolder.cSe;
        }
    }

    private IOConfigOnBoardEntityDao cSc;
    private IOStatesOnBoardEntityDao cSd;

    private SettingDataRepository() {
    }

    SettingDataRepository(com.dji.industry.pilot.data.repository.impl.SettingDataRepository.1 settingDataRepository$10) {
    }

    private void IIlll(ObservableEmitter observableEmitter0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.data.repository.SettingRepository
    public Observable OO00000000(long v) {
    }

    @Override  // com.dji.industry.pilot.data.repository.SettingRepository
    public Observable OO000000000(long v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, ObservableEmitter observableEmitter0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.data.repository.SettingRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IOConfigOnBoard iOConfigOnBoard0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, ObservableEmitter observableEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IOConfigOnBoard iOConfigOnBoard0, ObservableEmitter observableEmitter0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.data.repository.SettingRepository
    public Observable aht() {
    }

    public long aii() {
    }

    public static SettingDataRepository getInstance() {
    }

    public static void lambda$kjbOf-wO7P2kmvkAPoR3bQQX_d8(SettingDataRepository settingDataRepository0, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$tZ6LaxCZz_Ql3wQuoUuaksatd3U(SettingDataRepository settingDataRepository0, long v, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$uUiB4HYdzKQwdVdvX1YiAmu7lnk(SettingDataRepository settingDataRepository0, long v, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$zwNUWrctcMSqi10fd1CfYesbW5c(SettingDataRepository settingDataRepository0, IOConfigOnBoard iOConfigOnBoard0, ObservableEmitter observableEmitter0) {
        settingDataRepository0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(iOConfigOnBoard0, observableEmitter0);
    }

    class com.dji.industry.pilot.data.repository.impl.SettingDataRepository.1 {
    }

}


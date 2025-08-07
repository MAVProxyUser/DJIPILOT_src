package com.dji.industry.pilot.data.repository.impl;

import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;

public final class -..Lambda.ClearCacheDataRepository.D6sbvshiVJnTSEbcuOGLN51d9Ok implements SingleOnSubscribe {
    private final String f$0;

    public -..Lambda.ClearCacheDataRepository.D6sbvshiVJnTSEbcuOGLN51d9Ok(String s) {
        this.f$0 = s;
    }

    @Override  // io.reactivex.SingleOnSubscribe
    public final void subscribe(SingleEmitter singleEmitter0) {
        ClearCacheDataRepository.lambda$D6sbvshiVJnTSEbcuOGLN51d9Ok(this.f$0, singleEmitter0);
    }
}


package io.rx_cache2;

import io.reactivex.Observable;

public final class ConfigProvider {
    private final String nqA;
    private final String nqB;
    private final Observable nqC;
    private final EvictProvider nqD;
    private final String nqu;
    private final Boolean nqv;
    private final Long nqw;
    private final boolean nqx;
    private final boolean nqy;
    private final boolean nqz;

    public ConfigProvider(String s, Boolean boolean0, Long long0, boolean z, boolean z1, boolean z2, String s1, String s2, Observable observable0, EvictProvider evictProvider0) {
    }

    public String eli() {
    }

    public String elj() {
    }

    public String elk() {
    }

    public Long ell() {
    }

    public boolean elm() {
    }

    public Observable eln() {
    }

    public EvictProvider elo() {
    }

    public boolean elp() {
    }

    public Boolean elq() {
    }

    private void elr() {
        if(((this.elo() instanceof EvictDynamicKeyGroup)) && (this.elk().isEmpty())) {
            throw new IllegalArgumentException(this.nqu + " EvictDynamicKeyGroup was provided but not was provided any Group");
        }
        if(((this.elo() instanceof EvictDynamicKey)) && (this.elj().isEmpty())) {
            throw new IllegalArgumentException(this.nqu + " EvictDynamicKey was provided but not was provided any DynamicKey");
        }
    }

    public boolean isEncrypted() {
    }
}


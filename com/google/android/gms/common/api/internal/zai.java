package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.Api.ApiOptions;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.internal.Objects;

public final class zai {
    private final Api mApi;
    private final ApiOptions zabh;
    private final boolean zacu;
    private final int zacv;

    private zai(Api api0) {
    }

    private zai(Api api0, ApiOptions api$ApiOptions0) {
    }

    @Override
    public final boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        return !(object0 instanceof zai) ? false : !this.zacu && !((zai)object0).zacu && (Objects.equal(this.mApi, ((zai)object0).mApi)) && (Objects.equal(this.zabh, ((zai)object0).zabh));
    }

    @Override
    public final int hashCode() {
        return this.zacv;
    }

    public static zai zaa(Api api0) {
    }

    public static zai zaa(Api api0, ApiOptions api$ApiOptions0) {
    }

    public final String zan() {
    }
}


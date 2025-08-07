package com.bumptech.glide.load.engine.prefill;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

final class PreFillQueue {
    private final Map bxj;
    private final List bxk;
    private int bxl;
    private int keyIndex;

    public PreFillQueue(Map map0) {
        this.bxj = map0;
        this.bxk = new ArrayList(map0.keySet());
        for(Object object0: map0.values()) {
            this.bxl += (int)(((Integer)object0));
        }
    }

    public PreFillType Cj() {
    }

    public int getSize() {
        return this.bxl;
    }

    public boolean isEmpty() {
        return this.bxl == 0;
    }
}


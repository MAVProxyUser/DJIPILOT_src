package io.rx_cache2.internal.cache.memory.apache;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

public class ReferenceMap extends AbstractReferenceMap implements Serializable {
    private static final long serialVersionUID;

    public ReferenceMap() {
        super(ReferenceStrength.HARD, ReferenceStrength.SOFT, 16, 0.75f, false);
    }

    public ReferenceMap(ReferenceStrength abstractReferenceMap$ReferenceStrength0, ReferenceStrength abstractReferenceMap$ReferenceStrength1) {
    }

    public ReferenceMap(ReferenceStrength abstractReferenceMap$ReferenceStrength0, ReferenceStrength abstractReferenceMap$ReferenceStrength1, int v, float f) {
    }

    public ReferenceMap(ReferenceStrength abstractReferenceMap$ReferenceStrength0, ReferenceStrength abstractReferenceMap$ReferenceStrength1, int v, float f, boolean z) {
    }

    public ReferenceMap(ReferenceStrength abstractReferenceMap$ReferenceStrength0, ReferenceStrength abstractReferenceMap$ReferenceStrength1, boolean z) {
    }

    private void readObject(ObjectInputStream objectInputStream0) throws IOException, ClassNotFoundException {
    }

    private void writeObject(ObjectOutputStream objectOutputStream0) throws IOException {
    }
}


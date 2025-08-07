package dji.mop.core;

import dji.mop.common.Pipeline;
import dji.mop.common.TransmissionControlType;

public abstract class PipelineBase implements Pipeline {
    private int id;
    private static final int ltm;
    private TransmissionControlType ltn;
    private volatile PipeState lto;

    public PipelineBase(int v, TransmissionControlType transmissionControlType0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PipeState pipeState0) {
        return pipeState0 == PipeState.CONNECTED;
    }

    public int dKi() {
        int v = MOPCore.create(this.ltn.getValue(), this.getDeviceType().getValue(), this.id);
        if(v >= 0) {
            v = MOPCore.connect(this.getDeviceType().getValue(), this.id);
        }
        if(v < 0) {
            this.dKj();
            return v;
        }
        this.lto = PipeState.CONNECTED;
        return v;
    }

    public int dKj() {
        this.lto = PipeState.DESTROY;
        return MOPCore.close(this.getDeviceType().getValue(), this.id);
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override
    protected void finalize() throws Throwable {
    }

    @Override  // dji.mop.common.Pipeline
    public int getId() {
    }

    @Override  // dji.mop.common.Pipeline
    public TransmissionControlType getType() {
    }

    @Override
    public int hashCode() {
    }

    @Override  // dji.mop.common.Pipeline
    public int readData(byte[] arr_b, int v, int v1) {
        if(v1 <= arr_b.length && v1 >= 0 && v >= 0 && v1 >= v) {
            return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lto) ? MOPCore.read(this.getDeviceType().getValue(), this.id, arr_b, v, v1) : -10014;
        }
        throw new IllegalArgumentException(String.format("error param region[%d, %d], buff size[%d]", v, v1, ((int)arr_b.length)));
    }

    @Override
    public String toString() {
    }

    private void wE(String s) {
    }

    @Override  // dji.mop.common.Pipeline
    public int writeData(byte[] arr_b, int v, int v1) {
    }
}


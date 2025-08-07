package dji.midware.data.model.P3;

public class DataCameraSetCustomDirName extends DataCameraSetCustomFileName {
    public DataCameraSetCustomDirName JB(int v) {
    }

    public DataCameraSetCustomDirName JC(int v) {
    }

    @Override  // dji.midware.data.model.P3.DataCameraSetCustomFileName
    public DataCameraSetCustomFileName JD(int v) {
        return this.JC(v);
    }

    @Override  // dji.midware.data.model.P3.DataCameraSetCustomFileName
    public DataCameraSetCustomFileName JE(int v) {
    }

    public DataCameraSetCustomDirName xL(String s) {
        this.kka = s;
        return this;
    }

    @Override  // dji.midware.data.model.P3.DataCameraSetCustomFileName
    public DataCameraSetCustomFileName xM(String s) {
        return this.xL(s);
    }
}


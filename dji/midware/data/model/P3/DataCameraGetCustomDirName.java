package dji.midware.data.model.P3;

public class DataCameraGetCustomDirName extends DataCameraGetCustomFileName {
    public DataCameraGetCustomDirName setRelativePosition(int v) {
        this.relativePosition = v;
        return this;
    }

    @Override  // dji.midware.data.model.P3.DataCameraGetCustomFileName
    public DataCameraGetCustomFileName setRelativePosition(int v) {
    }
}


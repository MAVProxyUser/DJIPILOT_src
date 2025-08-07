package dji.midware.data.model.P3;

public class DataCameraSetLaserMeasureEnabled extends DataCameraSetExpansionParams {
    @Override  // dji.midware.data.model.P3.DataCameraSetExpansionParams
    public void doPack() {
    }

    public DataCameraSetLaserMeasureEnabled rq(boolean z) {
        this.kkx[0] = z;
        return this;
    }
}


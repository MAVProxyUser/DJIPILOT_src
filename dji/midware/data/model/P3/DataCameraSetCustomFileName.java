package dji.midware.data.model.P3;

public class DataCameraSetCustomFileName extends DataCameraSetCustomInformation {
    protected int kjZ;
    protected String kka;
    protected int relativePosition;

    public DataCameraSetCustomFileName() {
        this.dataId = DataId.FILE_NAME;
    }

    public byte[] Illllllllllllllllllllllll(String s, int v) {
    }

    public DataCameraSetCustomFileName JD(int v) {
    }

    public DataCameraSetCustomFileName JE(int v) {
        this.relativePosition = v;
        return this;
    }

    @Override  // dji.midware.data.model.P3.DataCameraSetCustomInformation
    public void doPack() {
    }

    public DataCameraSetCustomFileName xM(String s) {
    }
}


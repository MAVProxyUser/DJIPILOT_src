package dji.midware.data.model.P3;

public class DataCameraTauParamConstrast extends DataCameraTauParamer {
    public DataCameraTauParamConstrast() {
        this.kol = ParamCmd.SCENE_CONTRAST;
    }

    public DataCameraTauParamConstrast Lb(int v) {
    }

    public int getValue() {
        return (int)(((Integer)this.get(0, 2, Integer.class)));
    }
}


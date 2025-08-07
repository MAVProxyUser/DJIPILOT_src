package dji.midware.data.forbid.model;

import java.util.List;

public class PolygonTfrArea extends FlyForbidElement implements IFlyfrbTfrDbTable {
    private List mFlyfrbPolygonItems;
    public String polygon_shape;
    public int search_radius;

    private void convertItems(byte[] arr_b) {
    }

    @Override  // dji.midware.data.forbid.model.FlyForbidElement
    public List getFlyfrbPolygonItems() {
    }

    @Override  // dji.midware.data.forbid.model.FlyForbidElement
    public int getSearchRadius() {
    }

    @Override  // dji.midware.data.forbid.model.FlyForbidElement
    public void handleNullField() {
    }
}


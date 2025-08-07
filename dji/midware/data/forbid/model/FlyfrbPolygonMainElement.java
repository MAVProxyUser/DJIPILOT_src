package dji.midware.data.forbid.model;

import com.dji.mapkit.core.models.DJILatLng;
import dji.midware.util.BytesUtil;
import java.util.ArrayList;
import java.util.List;

public class FlyfrbPolygonMainElement extends FlyForbidElement implements IPreciseStaticDbTable {
    protected List mFlyfrbPolygonItems;
    public String phone;
    public byte[] polygon_shape;
    public int search_radius;
    public boolean tower;

    public FlyfrbPolygonMainElement() {
        this.tower = false;
        this.phone = "";
        this.mFlyfrbPolygonItems = new ArrayList();
    }

    private void convertItems() {
        byte[] arr_b = this.polygon_shape;
        if(arr_b != null && arr_b.length != 0) {
            int v = arr_b[0];
            int v1 = 0;
            for(int v2 = 1; v1 != v && v2 < this.polygon_shape.length; v2 = v3) {
                FlyfrbPolygonItem flyfrbPolygonItem0 = new FlyfrbPolygonItem();
                flyfrbPolygonItem0.type = SubAreaShape.find(this.polygon_shape[v2]);
                flyfrbPolygonItem0.length = BytesUtil.getShort(this.polygon_shape, v2 + 1);
                byte[] arr_b1 = this.polygon_shape;
                flyfrbPolygonItem0.sub_area_id = arr_b1[v2 + 3];
                flyfrbPolygonItem0.height = BytesUtil.getShort(arr_b1, v2 + 4);
                flyfrbPolygonItem0.radius = BytesUtil.getInt(this.polygon_shape, v2 + 6);
                int v3 = v2 + 11;
                flyfrbPolygonItem0.point_num = this.polygon_shape[v2 + 10];
                for(int v4 = 0; v4 != flyfrbPolygonItem0.point_num; ++v4) {
                    DJILatLng dJILatLng0 = new DJILatLng(((double)BytesUtil.getInt(this.polygon_shape, v3 + 4)) / 1000000.0, ((double)BytesUtil.getInt(this.polygon_shape, v3)) / 1000000.0);
                    flyfrbPolygonItem0.mConvertedPoints.add(dJILatLng0);
                    v3 += 8;
                }
                this.mFlyfrbPolygonItems.add(flyfrbPolygonItem0);
                ++v1;
            }
        }
    }

    @Override  // dji.midware.data.forbid.model.FlyForbidElement
    public List getFlyfrbPolygonItems() {
    }

    @Override  // dji.midware.data.forbid.model.FlyForbidElement
    public int getSearchRadius() {
    }
}


package com.dji.industry.pilot.data.entity;

import com.dji.industry.pandora.utils.ConvertUtil;
import com.dji.industry.pilot.domain.model.FlyLimitArea.LimitArea;
import com.dji.industry.pilot.domain.model.FlyLimitArea.Position;
import com.dji.industry.pilot.domain.model.FlyLimitArea;
import java.util.List;

public class FlyLimitAreaModel {
    public static class LimitAreaModel {
        private Integer areaId;
        private PositionModel pos;
        private Integer radius;

        public LimitArea fromModel() {
            int v = ConvertUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(this.areaId);
            int v1 = ConvertUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(this.radius);
            PositionModel flyLimitAreaModel$PositionModel0 = this.pos;
            return flyLimitAreaModel$PositionModel0 == null ? new LimitArea(v, v1, null) : new LimitArea(v, v1, flyLimitAreaModel$PositionModel0.fromModel());
        }

        public Integer getAreaId() {
        }

        public PositionModel getPos() {
        }

        public Integer getRadius() {
        }

        public void setAreaId(Integer integer0) {
        }

        public void setPos(PositionModel flyLimitAreaModel$PositionModel0) {
        }

        public void setRadius(Integer integer0) {
            this.radius = integer0;
        }
    }

    public static class PositionModel {
        private Double latitude;
        private Double longitude;

        public Position fromModel() {
        }

        public Double getLatitude() {
        }

        public Double getLongitude() {
        }

        public void setLatitude(Double double0) {
        }

        public void setLongitude(Double double0) {
        }
    }

    private List data;
    private String type;

    public FlyLimitArea fromModel() {
    }

    public List getData() {
    }

    public String getType() {
    }

    public void setData(List list0) {
    }

    public void setType(String s) {
    }
}


package dji.flysafe;

import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.List;
import okio.ByteString;

public final class LimitArea extends Message {
    public static final class Builder extends com.squareup.wire.Message.Builder {
        public Long area_id;
        public Long begin_time;
        public String city;
        public Integer country;
        public Long end_time;
        public Long internal_hash;
        public Boolean is_disable;
        public Boolean is_unlocked;
        public Boolean is_warning;
        public Double latitude;
        public LimitAreaLevel level;
        public Long limit_height;
        public Double longitude;
        public String name;
        public Integer outer_radius;
        public String phone_number;
        public String point_desc;
        public List polygon_points;
        public String polygon_shape;
        public Integer radius;
        public Float search_radius;
        public LimitAreaShape shape;
        public LimitAreaSource source;
        public Long sub_area_id;
        public List sub_shapes;
        public LimitAreaType type;
        public Long updated_time;

        public Builder OO00(Long long0) {
        }

        public Builder OO000(Long long0) {
        }

        public Builder OO0000(Long long0) {
            this.updated_time = long0;
            return this;
        }

        public Builder OO00000(Long long0) {
        }

        public Builder OO000000(Long long0) {
        }

        public Builder OO0000000(Long long0) {
        }

        public Builder OO00000000(Long long0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwww(Double double0) {
            this.longitude = double0;
            return this;
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwww(Double double0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LimitAreaLevel limitAreaLevel0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LimitAreaShape limitAreaShape0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LimitAreaSource limitAreaSource0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LimitAreaType limitAreaType0) {
        }

        public Builder Zz(Integer integer0) {
        }

        public Builder Zzz(Integer integer0) {
        }

        public Builder Zzzz(Integer integer0) {
        }

        public Builder Zzzzzzz(Float float0) {
        }

        @Override  // com.squareup.wire.Message$Builder
        public Message bZf() {
        }

        public LimitArea cSp() {
        }

        public Builder dW(Boolean boolean0) {
            this.is_unlocked = boolean0;
            return this;
        }

        public Builder dX(Boolean boolean0) {
        }

        public Builder dY(Boolean boolean0) {
        }

        public Builder eV(List list0) {
        }

        public Builder eW(List list0) {
        }

        public Builder uA(String s) {
            this.polygon_shape = s;
            return this;
        }

        public Builder uB(String s) {
        }

        public Builder uC(String s) {
        }

        public Builder uy(String s) {
        }

        public Builder uz(String s) {
        }
    }

    static final class ProtoAdapter_LimitArea extends ProtoAdapter {
        public LimitArea Kkkkkkkkkkkkkkkkkkkkkkkkk(ProtoReader protoReader0) throws IOException {
        }

        public LimitArea Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LimitArea limitArea0) {
            Builder limitArea$Builder0 = limitArea0.newBuilder();
            Internal.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(limitArea$Builder0.sub_shapes, LimitArea.ADAPTER);
            Internal.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(limitArea$Builder0.polygon_points, LocationCoordinate.ADAPTER);
            limitArea$Builder0.cFj();
            return limitArea$Builder0.cSp();
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
            return this.Kkkkkkkkkkkkkkkkkkkkkkkkk(protoReader0);
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LimitArea limitArea0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, LimitArea limitArea0) throws IOException {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, Object object0) throws IOException {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public int ed(Object object0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object ee(Object object0) {
            return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((LimitArea)object0));
        }
    }

    public static final ProtoAdapter ADAPTER;
    public static final Long DEFAULT_AREA_ID;
    public static final Long DEFAULT_BEGIN_TIME;
    public static final String DEFAULT_CITY;
    public static final Integer DEFAULT_COUNTRY;
    public static final Long DEFAULT_END_TIME;
    public static final Long DEFAULT_INTERNAL_HASH;
    public static final Boolean DEFAULT_IS_DISABLE;
    public static final Boolean DEFAULT_IS_UNLOCKED;
    public static final Boolean DEFAULT_IS_WARNING;
    public static final Double DEFAULT_LATITUDE;
    public static final LimitAreaLevel DEFAULT_LEVEL;
    public static final Long DEFAULT_LIMIT_HEIGHT;
    public static final Double DEFAULT_LONGITUDE;
    public static final String DEFAULT_NAME;
    public static final Integer DEFAULT_OUTER_RADIUS;
    public static final String DEFAULT_PHONE_NUMBER;
    public static final String DEFAULT_POINT_DESC;
    public static final String DEFAULT_POLYGON_SHAPE;
    public static final Integer DEFAULT_RADIUS;
    public static final Float DEFAULT_SEARCH_RADIUS;
    public static final LimitAreaShape DEFAULT_SHAPE;
    public static final LimitAreaSource DEFAULT_SOURCE;
    public static final Long DEFAULT_SUB_AREA_ID;
    public static final LimitAreaType DEFAULT_TYPE;
    public static final Long DEFAULT_UPDATED_TIME;
    public final Long area_id;
    public final Long begin_time;
    public final String city;
    public final Integer country;
    public final Long end_time;
    public final Long internal_hash;
    public final Boolean is_disable;
    public final Boolean is_unlocked;
    public final Boolean is_warning;
    public final Double latitude;
    public final LimitAreaLevel level;
    public final Long limit_height;
    public final Double longitude;
    public final String name;
    public final Integer outer_radius;
    public final String phone_number;
    public final String point_desc;
    public final List polygon_points;
    public final String polygon_shape;
    public final Integer radius;
    public final Float search_radius;
    private static final long serialVersionUID;
    public final LimitAreaShape shape;
    public final LimitAreaSource source;
    public final Long sub_area_id;
    public final List sub_shapes;
    public final LimitAreaType type;
    public final Long updated_time;

    static {
    }

    public LimitArea(Long long0, Float float0, String s, Boolean boolean0, LimitAreaSource limitAreaSource0, LimitAreaShape limitAreaShape0, LimitAreaType limitAreaType0, Double double0, Double double1, Integer integer0, Integer integer1, Boolean boolean1, LimitAreaLevel limitAreaLevel0, Integer integer2, String s1, Long long1, Long long2, List list0, List list1, Long long3, Long long4, Long long5, Long long6, String s2, Boolean boolean2, String s3, String s4) {
    }

    public LimitArea(Long long0, Float float0, String s, Boolean boolean0, LimitAreaSource limitAreaSource0, LimitAreaShape limitAreaShape0, LimitAreaType limitAreaType0, Double double0, Double double1, Integer integer0, Integer integer1, Boolean boolean1, LimitAreaLevel limitAreaLevel0, Integer integer2, String s1, Long long1, Long long2, List list0, List list1, Long long3, Long long4, Long long5, Long long6, String s2, Boolean boolean2, String s3, String s4, ByteString byteString0) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override
    public int hashCode() {
    }

    @Override  // com.squareup.wire.Message
    public com.squareup.wire.Message.Builder newBuilder() {
    }

    public Builder newBuilder() {
    }

    @Override  // com.squareup.wire.Message
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder();
        if(this.area_id != null) {
            stringBuilder0.append(", area_id=");
            stringBuilder0.append(this.area_id);
        }
        if(this.search_radius != null) {
            stringBuilder0.append(", search_radius=");
            stringBuilder0.append(this.search_radius);
        }
        if(this.phone_number != null) {
            stringBuilder0.append(", phone_number=");
            stringBuilder0.append(this.phone_number);
        }
        if(this.is_unlocked != null) {
            stringBuilder0.append(", is_unlocked=");
            stringBuilder0.append(this.is_unlocked);
        }
        if(this.source != null) {
            stringBuilder0.append(", source=");
            stringBuilder0.append(this.source);
        }
        if(this.shape != null) {
            stringBuilder0.append(", shape=");
            stringBuilder0.append(this.shape);
        }
        if(this.type != null) {
            stringBuilder0.append(", type=");
            stringBuilder0.append(this.type);
        }
        if(this.latitude != null) {
            stringBuilder0.append(", latitude=");
            stringBuilder0.append(this.latitude);
        }
        if(this.longitude != null) {
            stringBuilder0.append(", longitude=");
            stringBuilder0.append(this.longitude);
        }
        if(this.radius != null) {
            stringBuilder0.append(", radius=");
            stringBuilder0.append(this.radius);
        }
        if(this.outer_radius != null) {
            stringBuilder0.append(", outer_radius=");
            stringBuilder0.append(this.outer_radius);
        }
        if(this.is_warning != null) {
            stringBuilder0.append(", is_warning=");
            stringBuilder0.append(this.is_warning);
        }
        if(this.level != null) {
            stringBuilder0.append(", level=");
            stringBuilder0.append(this.level);
        }
        if(this.country != null) {
            stringBuilder0.append(", country=");
            stringBuilder0.append(this.country);
        }
        if(this.point_desc != null) {
            stringBuilder0.append(", point_desc=");
            stringBuilder0.append(this.point_desc);
        }
        if(this.sub_area_id != null) {
            stringBuilder0.append(", sub_area_id=");
            stringBuilder0.append(this.sub_area_id);
        }
        if(this.limit_height != null) {
            stringBuilder0.append(", limit_height=");
            stringBuilder0.append(this.limit_height);
        }
        if(!this.sub_shapes.isEmpty()) {
            stringBuilder0.append(", sub_shapes=");
            stringBuilder0.append(this.sub_shapes);
        }
        if(!this.polygon_points.isEmpty()) {
            stringBuilder0.append(", polygon_points=");
            stringBuilder0.append(this.polygon_points);
        }
        if(this.internal_hash != null) {
            stringBuilder0.append(", internal_hash=");
            stringBuilder0.append(this.internal_hash);
        }
        if(this.updated_time != null) {
            stringBuilder0.append(", updated_time=");
            stringBuilder0.append(this.updated_time);
        }
        if(this.begin_time != null) {
            stringBuilder0.append(", begin_time=");
            stringBuilder0.append(this.begin_time);
        }
        if(this.end_time != null) {
            stringBuilder0.append(", end_time=");
            stringBuilder0.append(this.end_time);
        }
        if(this.polygon_shape != null) {
            stringBuilder0.append(", polygon_shape=");
            stringBuilder0.append(this.polygon_shape);
        }
        if(this.is_disable != null) {
            stringBuilder0.append(", is_disable=");
            stringBuilder0.append(this.is_disable);
        }
        if(this.city != null) {
            stringBuilder0.append(", city=");
            stringBuilder0.append(this.city);
        }
        if(this.name != null) {
            stringBuilder0.append(", name=");
            stringBuilder0.append(this.name);
        }
        StringBuilder stringBuilder1 = stringBuilder0.replace(0, 2, "LimitArea{");
        stringBuilder1.append('}');
        return stringBuilder1.toString();
    }
}


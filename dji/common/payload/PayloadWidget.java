package dji.common.payload;

import android.text.TextUtils;
import java.util.List;

public class PayloadWidget {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class PayloadWidgetType extends Enum {
        private static final PayloadWidgetType[] $VALUES;
        public static final enum PayloadWidgetType BUTTON;
        public static final enum PayloadWidgetType INPUT;
        public static final enum PayloadWidgetType LIST;
        public static final enum PayloadWidgetType RANGE;
        public static final enum PayloadWidgetType SWITCH;
        public static final enum PayloadWidgetType UNKNOWN;
        private final int data;
        private final String dataStr;

        static {
        }

        private PayloadWidgetType(String s, int v, int v1, String s1) {
            super(s, v);
            this.data = v1;
            this.dataStr = s1;
        }

        private boolean equals(int v) {
        }

        public static PayloadWidgetType find(int v) {
        }

        public static PayloadWidgetType findByStr(String s) {
        }

        private boolean strEquals(String s) {
        }

        public int value() {
        }

        public static PayloadWidgetType valueOf(String s) {
        }

        public static PayloadWidgetType[] values() {
        }
    }

    private List detailSubItems;
    private String hintMsg;
    private IconFileSet iconFileSets;
    private int iconLocation;
    private String name;
    private List subItems;
    private int widgetIndex;
    private PayloadWidgetType widgetType;
    private int widgetValue;

    public PayloadWidget(PayloadWidgetType payloadWidget$PayloadWidgetType0, int v, int v1, String s) {
        this.hintMsg = "N/A";
        this.widgetType = payloadWidget$PayloadWidgetType0;
        this.widgetIndex = v;
        this.widgetValue = v1;
        this.name = s;
    }

    public PayloadWidget(PayloadWidgetType payloadWidget$PayloadWidgetType0, int v, int v1, String s, String s1) {
    }

    public PayloadWidget(PayloadWidgetType payloadWidget$PayloadWidgetType0, int v, int v1, String s, String s1, List list0) {
        this.hintMsg = "N/A";
        this.widgetType = payloadWidget$PayloadWidgetType0;
        this.widgetIndex = v;
        this.widgetValue = v1;
        this.name = s;
        if(!TextUtils.isEmpty(s1)) {
            this.hintMsg = s1;
        }
        this.subItems = list0;
    }

    public PayloadWidget(PayloadWidgetType payloadWidget$PayloadWidgetType0, int v, int v1, String s, String s1, List list0, List list1, int v2, IconFileSet payloadWidgetJson$IconFileSet0) {
    }

    public PayloadWidget(PayloadWidgetType payloadWidget$PayloadWidgetType0, int v, int v1, String s, List list0) {
    }

    public PayloadWidget(PayloadWidget payloadWidget0) {
        this.hintMsg = "N/A";
        this.widgetType = payloadWidget0.widgetType;
        this.widgetIndex = payloadWidget0.widgetIndex;
        this.widgetValue = payloadWidget0.widgetValue;
        this.name = payloadWidget0.name;
        this.hintMsg = payloadWidget0.hintMsg;
        this.subItems = payloadWidget0.subItems;
        this.detailSubItems = payloadWidget0.detailSubItems;
        this.iconLocation = payloadWidget0.iconLocation;
        this.iconFileSets = payloadWidget0.iconFileSets;
    }

    @Override
    public boolean equals(Object object0) {
    }

    public List getDetailSubItems() {
    }

    public String getHintMsg() {
    }

    public IconFileSet getIconFileSets() {
    }

    public int getIconLocation() {
        return this.iconLocation;
    }

    public String getName() {
        return this.name;
    }

    public List getSubItems() {
    }

    public int getWidgetIndex() {
    }

    public PayloadWidgetType getWidgetType() {
        return this.widgetType;
    }

    public int getWidgetValue() {
        return this.widgetValue;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = ((((((this.widgetType == null ? 0 : this.widgetType.hashCode()) * 0x1F + this.widgetIndex) * 0x1F + this.widgetValue) * 0x1F + (this.name == null ? 0 : this.name.hashCode())) * 0x1F + (this.hintMsg == null ? 0 : this.hintMsg.hashCode())) * 0x1F + this.iconLocation) * 0x1F;
        int v2 = this.iconFileSets == null ? 0 : this.iconFileSets.hashCode();
        int v3 = this.subItems == null ? 0 : this.subItems.hashCode();
        List list0 = this.detailSubItems;
        if(list0 != null) {
            v = list0.hashCode();
        }
        return ((v1 + v2) * 0x1F + v3) * 0x1F + v;
    }

    public PayloadWidget setWidgetValue(int v) {
    }

    @Override
    public String toString() {
    }
}


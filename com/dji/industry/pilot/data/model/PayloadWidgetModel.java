package com.dji.industry.pilot.data.model;

import com.dji.industry.pandora.utils.ConvertUtil;
import dji.common.payload.PayloadWidget;
import dji.common.payload.PayloadWidgetJson.IconFileSet;
import java.util.Arrays;
import java.util.List;

public class PayloadWidgetModel {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class TypeEnum extends Enum {
        public static final enum TypeEnum BUTTON;
        public static final enum TypeEnum INPUT_VIEW;
        public static final enum TypeEnum SEEK_BAR;
        public static final enum TypeEnum SPINNER;
        public static final enum TypeEnum SWITCH;
        public static final enum TypeEnum TEXT_VIEW;
        public static final enum TypeEnum UNKNOWN;
        private static final TypeEnum[] cMf;
        private int value;

        static {
        }

        private TypeEnum(String s, int v, int v1) {
        }

        public static TypeEnum find(int v) {
        }

        public int getValue() {
            return this.value;
        }

        public static TypeEnum valueOf(String s) {
        }

        public static TypeEnum[] values() {
        }
    }

    private static final String TAG;
    private TypeEnum cMd;
    private String[] cMe;
    private List detailSubItems;
    private String hintMsg;
    private IconFileSet iconFileSets;
    private int iconLocation;
    private int index;
    private int maxValue;
    private int minValue;
    private String name;
    private int value;

    private PayloadWidgetModel() {
    }

    public PayloadWidgetModel(int v, String s, TypeEnum payloadWidgetModel$TypeEnum0, int v1, String s1, int v2, int v3, String[] arr_s) {
    }

    public void Illllllllll(List list0) {
        this.detailSubItems = list0;
    }

    public void Wwwwwwwwwwwwwwwwwwwww(String[] arr_s) {
    }

    public static PayloadWidgetModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PayloadWidget payloadWidget0) {
        if(payloadWidget0 == null) {
            return null;
        }
        PayloadWidgetModel payloadWidgetModel0 = new PayloadWidgetModel();
        payloadWidgetModel0.setValue(payloadWidget0.getWidgetValue());
        payloadWidgetModel0.setIndex(ConvertUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Integer.valueOf(payloadWidget0.getWidgetIndex())));
        payloadWidgetModel0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TypeEnum.find(ConvertUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Integer.valueOf(payloadWidget0.getWidgetType().value()))));
        payloadWidgetModel0.eD(payloadWidget0.getHintMsg());
        if(payloadWidget0.getSubItems() != null && payloadWidget0.getSubItems().size() > 0) {
            String[] arr_s = new String[payloadWidget0.getSubItems().size()];
            for(int v = 0; v < payloadWidget0.getSubItems().size(); ++v) {
                arr_s[v] = (String)payloadWidget0.getSubItems().get(v);
            }
            payloadWidgetModel0.Wwwwwwwwwwwwwwwwwwwww(arr_s);
            payloadWidgetModel0.Illllllllll(payloadWidget0.getDetailSubItems());
        }
        payloadWidgetModel0.setName(payloadWidget0.getName());
        payloadWidgetModel0.jP(payloadWidget0.getIconLocation());
        payloadWidgetModel0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(payloadWidget0.getIconFileSets());
        return payloadWidgetModel0;
    }

    public static PayloadWidgetModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PayloadWidget payloadWidget0) {
        if(payloadWidget0 == null) {
            return null;
        }
        PayloadWidgetModel payloadWidgetModel0 = new PayloadWidgetModel();
        payloadWidgetModel0.setValue(payloadWidget0.getWidgetValue());
        payloadWidgetModel0.setIndex(ConvertUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Integer.valueOf(payloadWidget0.getWidgetIndex())));
        payloadWidgetModel0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TypeEnum.find(ConvertUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Integer.valueOf(payloadWidget0.getWidgetType().value()))));
        payloadWidgetModel0.eD(payloadWidget0.getHintMsg());
        if(payloadWidget0.getSubItems() != null && payloadWidget0.getSubItems().size() > 0) {
            String[] arr_s = new String[payloadWidget0.getSubItems().size()];
            for(int v = 0; v < payloadWidget0.getSubItems().size(); ++v) {
                arr_s[v] = (String)payloadWidget0.getSubItems().get(v);
            }
            payloadWidgetModel0.Wwwwwwwwwwwwwwwwwwwww(arr_s);
        }
        payloadWidgetModel0.setName(payloadWidget0.getName());
        return payloadWidgetModel0;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TypeEnum payloadWidgetModel$TypeEnum0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IconFileSet payloadWidgetJson$IconFileSet0) {
        this.iconFileSets = payloadWidgetJson$IconFileSet0;
    }

    public TypeEnum aak() {
    }

    public String[] aal() {
    }

    public void eD(String s) {
    }

    public List getDetailSubItems() {
        return this.detailSubItems;
    }

    public String getHintMsg() {
    }

    public IconFileSet getIconFileSets() {
    }

    public int getIconLocation() {
        return this.iconLocation;
    }

    public int getIndex() {
    }

    public int getMaxValue() {
    }

    public int getMinValue() {
    }

    public String getName() {
    }

    public int getValue() {
    }

    public void jP(int v) {
    }

    public void setIndex(int v) {
    }

    public void setMaxValue(int v) {
    }

    public void setMinValue(int v) {
    }

    public void setName(String s) {
    }

    public void setValue(int v) {
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append("PayloadWidgetModel{ index:\'");
        stringBuilder0.append(this.index);
        stringBuilder0.append("\',name:\'");
        stringBuilder0.append(this.name);
        stringBuilder0.append("\',typeEnum:\'");
        stringBuilder0.append(this.cMd.name());
        stringBuilder0.append("\',value:\'");
        stringBuilder0.append(this.value);
        stringBuilder0.append("\',hintMsg:\'");
        stringBuilder0.append(this.hintMsg);
        stringBuilder0.append("\',minValue:\'");
        stringBuilder0.append(this.minValue);
        stringBuilder0.append("\',maxValue:\'");
        stringBuilder0.append(this.maxValue);
        stringBuilder0.append("\',iconFileSets.unselect:\'");
        String s = "null";
        stringBuilder0.append((this.iconFileSets == null ? "null" : this.iconFileSets.icon_file_name_unselected));
        stringBuilder0.append("\',iconFileSets.select:\'");
        IconFileSet payloadWidgetJson$IconFileSet0 = this.iconFileSets;
        if(payloadWidgetJson$IconFileSet0 != null) {
            s = payloadWidgetJson$IconFileSet0.icon_file_name_selected;
        }
        stringBuilder0.append(s);
        stringBuilder0.append("\',iconLocation:\'");
        stringBuilder0.append(this.iconLocation);
        stringBuilder0.append("\',containsValue:\'");
        stringBuilder0.append((this.cMe == null || this.cMe.length <= 0 ? "is null" : Arrays.toString(this.cMe)));
        return stringBuilder0.toString();
    }
}


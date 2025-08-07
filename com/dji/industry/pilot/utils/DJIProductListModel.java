package com.dji.industry.pilot.utils;

import dji.fr.model.DJIProductVerModel;
import java.util.ArrayList;
import java.util.List;

public class DJIProductListModel {
    public static class DJIProductModel {
        public String activeName;
        public String activePlaneName;
        public String activeTip;
        public String activeTitle;
        public String collegeName;
        public String college_appid;
        public String compass_h;
        public String compass_h_desc;
        public String compass_v;
        public String compass_v_desc;
        public String icon_1;
        public String icon_3;
        public String moment_endding_sub_title;
        public String moment_endding_title;
        public String multi_language_series;
        public String multi_language_sub_type;
        public int multi_language_version;
        public String name;
        public String pic_connect;
        public String shareName;
        public String storeSlug;
        public List subTypeList;
        public String title_connect;
        public int value;
        public DJIProductVerModel verModel;
        public String verlist;

    }

    public static class DJIProductSubTypeModel {
        public String activeTip;
        public String name;
        public String pic_connect;
        public String storeSlug;
        public int value;

    }

    public ArrayList products;
    public String vertion;

}


package dji.common.payload;

import java.util.ArrayList;
import java.util.List;

public class PayloadWidgetJson {
    public static class ConfigInterface {
        public TextInputBox text_input_box;
        public ArrayList widget_list;

    }

    public static class FloatingWindow {
        public int height;
        public boolean is_enable;

    }

    public static class IconFileSet {
        public String icon_file_name_selected;
        public String icon_file_name_unselected;

    }

    public static class Item {
        public IconFileSet icon_file_set;
        public String item_name;

    }

    public static class MainInterface {
        public FloatingWindow floating_window;
        public ArrayList widget_list;

    }

    public static class TextInputBox {
        public boolean is_enable;
        public String placeholder_text;
        public String widget_name;

    }

    public static class Version {
        public int major;
        public int minor;

    }

    public static class Widget {
        public IconFileSet icon_file_set;
        public int icon_location;
        public String int_input_box_hint;
        public ArrayList list_item;
        public int widget_index;
        public String widget_name;
        public String widget_type;

    }

    public static class WidgetType {
        public static final String BUTTON;
        public static final String INPUT;
        public static final String LIST;
        public static final String RANGE;
        public static final String SWITCH;
        public static final String UNKNOWN;

    }

    public ConfigInterface config_interface;
    public MainInterface main_interface;
    public Version version;

    public static PayloadWidgetJson generateFromBytes(byte[] arr_b) {
    }

    public static List generateWidget(ArrayList arrayList0) {
    }
}


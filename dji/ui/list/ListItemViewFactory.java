package dji.ui.list;

import android.content.Context;
import dji.ui.base.BaseFrameLayout;
import dji.ui.model.ListItem.ItemType;

public class ListItemViewFactory {
    public static BaseFrameLayout Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, ItemType listItem$ItemType0) {
        if(listItem$ItemType0 == ItemType.GROUP_TYPE) {
            return new ListGroupItemView(context0);
        }
        if(listItem$ItemType0 == ItemType.BUTTON_TYPE) {
            return new ListButtonItemView(context0);
        }
        if(listItem$ItemType0 == ItemType.SWITCH_BUTTON_TYPE) {
            return new ListSwitchItemView(context0);
        }
        if(listItem$ItemType0 == ItemType.IMAGE_TITLE_TYPE) {
            return new ListImageItemView(context0);
        }
        if(listItem$ItemType0 == ItemType.PRE_CHECK_TYPE) {
            return new PreFlightListItemView(context0);
        }
        if(listItem$ItemType0 == ItemType.TEXT_TYPE) {
            return new ListTextItemView(context0);
        }
        if(listItem$ItemType0 == ItemType.SINGLE_EDIT_TEXT_TYPE) {
            return new ListEditTextItemView(context0);
        }
        if(listItem$ItemType0 == ItemType.SINGLE_EDIT_TEXT_BIG_TYPE) {
            return new ListEditTextBigItemView(context0);
        }
        if(listItem$ItemType0 == ItemType.SEGMENTED_TYPE) {
            return new ListSegmentedItemView(context0);
        }
        if(listItem$ItemType0 == ItemType.SEEK_BAR_TYPE) {
            return new ListSeekBarItemView(context0);
        }
        if(listItem$ItemType0 == ItemType.SECTION_TYPE) {
            return new ListSectionItemView(context0);
        }
        if(listItem$ItemType0 == ItemType.TIPS_TYPE) {
            return new ListTipsItemView(context0);
        }
        if(listItem$ItemType0 == ItemType.AUTO_TEXT_TYPE) {
            return new ListAutoTextItemView(context0);
        }
        if(listItem$ItemType0 == ItemType.CHECK_BOX_TYPE) {
            return new ListCheckBoxItemView(context0);
        }
        if(listItem$ItemType0 == ItemType.SWITCH_BUTTON_DESC_TYPE) {
            return new ListSwitchDescItemView(context0);
        }
        if(listItem$ItemType0 == ItemType.TEXT_CAPTION_TYPE) {
            return new ListTextCaptionItemView(context0);
        }
        if(listItem$ItemType0 == ItemType.EXPANDABLE_ITEM_TYPE) {
            return new ListExpandableTextItemView(context0);
        }
        return listItem$ItemType0 == ItemType.DESCRIPTION_WITH_IMAGE_TYPE ? new ListDescriptionWithImageItemView(context0) : new ListItemView(context0);
    }
}


package dji.ui.model;

public class ListItem {
    public static class ItemProperty {
        public int mLA;
        public int mLB;
        public ItemType mLC;

        public ItemProperty(int v, int v1, ItemType listItem$ItemType0) {
        }

        public ItemProperty(int v, ItemType listItem$ItemType0) {
        }

        public void UZ(int v) {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ItemType extends Enum {
        public static final enum ItemType AUTO_TEXT_TYPE;
        public static final enum ItemType BUTTON_TYPE;
        public static final enum ItemType CHECK_BOX_TYPE;
        public static final enum ItemType DESCRIPTION_WITH_IMAGE_TYPE;
        public static final enum ItemType EXPANDABLE_ITEM_TYPE;
        public static final enum ItemType GROUP_TYPE;
        public static final enum ItemType IMAGE_TITLE_TYPE;
        public static final enum ItemType PARENT_TYPE;
        public static final enum ItemType PRE_CHECK_TYPE;
        public static final enum ItemType SECTION_TYPE;
        public static final enum ItemType SEEK_BAR_TYPE;
        public static final enum ItemType SEGMENTED_TYPE;
        public static final enum ItemType SINGLE_EDIT_TEXT_BIG_TYPE;
        public static final enum ItemType SINGLE_EDIT_TEXT_TYPE;
        public static final enum ItemType SWITCH_BUTTON_DESC_TYPE;
        public static final enum ItemType SWITCH_BUTTON_TYPE;
        public static final enum ItemType TEXT_CAPTION_TYPE;
        public static final enum ItemType TEXT_TYPE;
        public static final enum ItemType TIPS_TYPE;
        private static final ItemType[] mLD;
        public final int value;

        static {
        }

        private ItemType(String s, int v, int v1) {
        }

        public static ItemType fromInteger(int v) {
            switch(v) {
                case 1: {
                    return ItemType.BUTTON_TYPE;
                }
                case 2: {
                    return ItemType.SWITCH_BUTTON_TYPE;
                }
                case 3: {
                    return ItemType.IMAGE_TITLE_TYPE;
                }
                case 4: {
                    return ItemType.GROUP_TYPE;
                }
                case 5: {
                    return ItemType.PRE_CHECK_TYPE;
                }
                case 6: {
                    return ItemType.TEXT_TYPE;
                }
                case 7: {
                    return ItemType.SINGLE_EDIT_TEXT_TYPE;
                }
                case 8: {
                    return ItemType.SINGLE_EDIT_TEXT_BIG_TYPE;
                }
                case 9: {
                    return ItemType.SEGMENTED_TYPE;
                }
                case 10: {
                    return ItemType.SEEK_BAR_TYPE;
                }
                case 11: {
                    return ItemType.SECTION_TYPE;
                }
                case 12: {
                    return ItemType.TIPS_TYPE;
                }
                case 13: {
                    return ItemType.AUTO_TEXT_TYPE;
                }
                case 14: {
                    return ItemType.CHECK_BOX_TYPE;
                }
                case 15: {
                    return ItemType.SWITCH_BUTTON_DESC_TYPE;
                }
                case 16: {
                    return ItemType.TEXT_CAPTION_TYPE;
                }
                case 17: {
                    return ItemType.EXPANDABLE_ITEM_TYPE;
                }
                case 18: {
                    return ItemType.DESCRIPTION_WITH_IMAGE_TYPE;
                }
                default: {
                    return ItemType.PARENT_TYPE;
                }
            }
        }

        public static ItemType getType(String s) {
        }

        public static ItemType valueOf(String s) {
        }

        public static ItemType[] values() {
        }
    }

    private int cjJ;
    private int eAE;
    private int inputType;
    private boolean isEnabled;
    private boolean isSelected;
    private boolean isVisible;
    private boolean iwy;
    private boolean mFj;
    public int mLe;
    public int mLi;
    private String mLj;
    private int mLk;
    public int mLl;
    private String mLm;
    private int mLn;
    public ItemType mLo;
    private String mLp;
    private String mLq;
    private String mLr;
    private String mLs;
    private String[] mLt;
    private boolean mLu;
    private boolean mLv;
    private String mLw;
    private int[] mLx;
    private int mLy;
    private boolean mLz;
    private int progress;

    public void BT(String s) {
        this.mLp = s;
    }

    public void BU(String s) {
    }

    public void BV(String s) {
    }

    public void BW(String s) {
        this.mLs = s;
    }

    public void BX(String s) {
    }

    public void Kkkkk(String[] arr_s) {
    }

    public void Kkkkkkk(int[] arr_v) {
    }

    public void OO0(boolean z) {
    }

    public int RZ() {
    }

    public void UW(int v) {
    }

    public void UX(int v) {
    }

    public void UY(int v) {
    }

    public static ListItem Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, String s, String s1, int v1) {
    }

    public int ebh() {
    }

    public String ebi() {
    }

    public String ebj() {
        return this.mLq;
    }

    public String ebk() {
    }

    public String ebl() {
    }

    public String[] ebm() {
        return this.mLt;
    }

    public boolean ebn() {
    }

    public boolean ebo() {
    }

    public int ebp() {
    }

    public int[] ebq() {
    }

    public int ebr() {
    }

    public boolean ebs() {
    }

    public boolean ebt() {
        return this.mLz;
    }

    @Override
    public boolean equals(Object object0) {
    }

    public int getInputType() {
    }

    // String Decryptor: 1 succeeded, 0 failed
    public String getItemDescription() {
    }

    public int getProgress() {
    }

    public boolean getSelected() {
    }

    public int getSelectedIndex() {
    }

    public String getTitle() {
    }

    public String getValue() {
    }

    public void il(int v) {
        this.eAE = v;
    }

    public boolean isChecked() {
    }

    public boolean isEnabled() {
        return this.isEnabled;
    }

    public boolean isVisible() {
    }

    public void setChecked(boolean z) {
    }

    public void setEnabled(boolean z) {
    }

    public void setInputType(int v) {
    }

    public void setProgress(int v) {
    }

    public void setSelected(boolean z) {
    }

    public void setSelectedIndex(int v) {
    }

    public void setTitle(String s) {
    }

    public void setValue(String s) {
    }

    public void setVisible(boolean z) {
    }

    @Override
    public String toString() {
    }

    public void wF(boolean z) {
    }

    public void wG(boolean z) {
    }

    public void wH(boolean z) {
        this.mLz = z;
    }
}


package dji.thirdparty.sanselan.common;

import java.util.ArrayList;

public class ImageMetadata implements IImageMetadata {
    public static class Item implements IImageMetadataItem {
        private final String keyword;
        private final String text;

        public Item(String s, String s1) {
        }

        public String getKeyword() {
        }

        public String getText() {
        }

        @Override  // dji.thirdparty.sanselan.common.IImageMetadata$IImageMetadataItem
        public String toString() {
        }

        @Override  // dji.thirdparty.sanselan.common.IImageMetadata$IImageMetadataItem
        public String toString(String s) {
        }
    }

    private final ArrayList items;
    protected static final String newline;

    static {
    }

    public void add(IImageMetadataItem iImageMetadata$IImageMetadataItem0) {
        this.items.add(iImageMetadata$IImageMetadataItem0);
    }

    public void add(String s, String s1) {
    }

    @Override  // dji.thirdparty.sanselan.common.IImageMetadata
    public ArrayList getItems() {
    }

    @Override
    public String toString() {
        return this.toString(null);
    }

    @Override  // dji.thirdparty.sanselan.common.IImageMetadata
    public String toString(String s) {
    }
}


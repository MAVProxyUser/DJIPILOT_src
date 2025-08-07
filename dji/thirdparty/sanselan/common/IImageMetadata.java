package dji.thirdparty.sanselan.common;

import java.util.ArrayList;

public interface IImageMetadata {
    public interface IImageMetadataItem {
        @Override
        String toString();

        String toString(String arg1);
    }

    ArrayList getItems();

    String toString(String arg1);
}


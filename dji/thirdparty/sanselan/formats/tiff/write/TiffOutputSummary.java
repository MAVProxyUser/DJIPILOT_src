package dji.thirdparty.sanselan.formats.tiff.write;

import dji.thirdparty.sanselan.ImageWriteException;
import dji.thirdparty.sanselan.formats.tiff.constants.TiffConstants;
import java.util.List;
import java.util.Map;

class TiffOutputSummary implements TiffConstants {
    static class OffsetItem {
        public final TiffOutputItem item;
        public final TiffOutputField itemOffsetField;

        public OffsetItem(TiffOutputItem tiffOutputItem0, TiffOutputField tiffOutputField0) {
        }
    }

    public final int byteOrder;
    public final Map directoryTypeMap;
    private List imageDataItems;
    private List offsetItems;
    public final TiffOutputDirectory rootDirectory;

    public TiffOutputSummary(int v, TiffOutputDirectory tiffOutputDirectory0, Map map0) {
    }

    public void add(TiffOutputItem tiffOutputItem0, TiffOutputField tiffOutputField0) {
    }

    public void addTiffImageData(ImageDataOffsets imageDataOffsets0) {
    }

    public void updateOffsets(int v) throws ImageWriteException {
    }
}


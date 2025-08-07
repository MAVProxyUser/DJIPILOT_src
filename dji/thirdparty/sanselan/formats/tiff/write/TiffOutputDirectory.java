package dji.thirdparty.sanselan.formats.tiff.write;

import dji.thirdparty.sanselan.ImageWriteException;
import dji.thirdparty.sanselan.common.BinaryOutputStream;
import dji.thirdparty.sanselan.formats.tiff.JpegImageData;
import dji.thirdparty.sanselan.formats.tiff.constants.TagConstantsUtils;
import dji.thirdparty.sanselan.formats.tiff.constants.TagInfo;
import dji.thirdparty.sanselan.formats.tiff.constants.TiffConstants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public final class TiffOutputDirectory extends TiffOutputItem implements TiffConstants {
    private final ArrayList fields;
    private JpegImageData jpegImageData;
    private TiffOutputDirectory nextDirectory;
    public final int type;

    public TiffOutputDirectory(int v) {
    }

    public void add(TiffOutputField tiffOutputField0) {
    }

    public String description() {
    }

    public TiffOutputField findField(int v) {
    }

    public TiffOutputField findField(TagInfo tagInfo0) {
    }

    public ArrayList getFields() {
        return new ArrayList(this.fields);
    }

    @Override  // dji.thirdparty.sanselan.formats.tiff.write.TiffOutputItem
    public String getItemDescription() {
        return "Directory: " + TagConstantsUtils.getExifDirectoryType(this.type).name + " (" + this.type + ")";
    }

    @Override  // dji.thirdparty.sanselan.formats.tiff.write.TiffOutputItem
    public int getItemLength() {
    }

    protected List getOutputItems(TiffOutputSummary tiffOutputSummary0) throws ImageWriteException {
    }

    public JpegImageData getRawJpegImageData() {
    }

    public void removeField(int v) {
    }

    public void removeField(TagInfo tagInfo0) {
        this.removeField(tagInfo0.tag);
    }

    private void removeFieldIfPresent(TagInfo tagInfo0) {
    }

    public void setJpegImageData(JpegImageData jpegImageData0) {
    }

    public void setNextDirectory(TiffOutputDirectory tiffOutputDirectory0) {
    }

    public void sortFields() {

        class dji.thirdparty.sanselan.formats.tiff.write.TiffOutputDirectory.1 implements Comparator {
            dji.thirdparty.sanselan.formats.tiff.write.TiffOutputDirectory.1(TiffOutputDirectory tiffOutputDirectory0) {
            }

            @Override
            public int compare(Object object0, Object object1) {
            }
        }

    }

    @Override  // dji.thirdparty.sanselan.formats.tiff.write.TiffOutputItem
    public void writeItem(BinaryOutputStream binaryOutputStream0) throws IOException, ImageWriteException {
    }
}


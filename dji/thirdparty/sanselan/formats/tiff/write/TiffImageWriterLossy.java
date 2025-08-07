package dji.thirdparty.sanselan.formats.tiff.write;

import dji.thirdparty.sanselan.ImageWriteException;
import dji.thirdparty.sanselan.common.BinaryOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.List;

public class TiffImageWriterLossy extends TiffImageWriterBase {
    public TiffImageWriterLossy() {
    }

    public TiffImageWriterLossy(int v) {
        super(v);
    }

    private void updateOffsetsStep(List list0) throws IOException, ImageWriteException {
        int v = 8;
        for(int v1 = 0; v1 < list0.size(); ++v1) {
            TiffOutputItem tiffOutputItem0 = (TiffOutputItem)list0.get(v1);
            tiffOutputItem0.setOffset(v);
            int v2 = tiffOutputItem0.getItemLength();
            v = v + v2 + TiffImageWriterLossy.imageDataPaddingLength(v2);
        }
    }

    @Override  // dji.thirdparty.sanselan.formats.tiff.write.TiffImageWriterBase
    public void write(OutputStream outputStream0, TiffOutputSet tiffOutputSet0) throws IOException, ImageWriteException {
        TiffOutputSummary tiffOutputSummary0 = this.validateDirectories(tiffOutputSet0);
        List list0 = tiffOutputSet0.getOutputItems(tiffOutputSummary0);
        this.updateOffsetsStep(list0);
        tiffOutputSummary0.updateOffsets(this.byteOrder);
        this.writeStep(new BinaryOutputStream(outputStream0, this.byteOrder), list0);
    }

    private void writeStep(BinaryOutputStream binaryOutputStream0, List list0) throws IOException, ImageWriteException {
    }
}


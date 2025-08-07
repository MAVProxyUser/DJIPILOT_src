package dji.thirdparty.sanselan.formats.tiff.write;

import dji.thirdparty.sanselan.ImageWriteException;
import dji.thirdparty.sanselan.formats.tiff.constants.TagInfo;
import dji.thirdparty.sanselan.formats.tiff.constants.TiffConstants;
import java.util.ArrayList;
import java.util.List;

public final class TiffOutputSet implements TiffConstants {
    public final int byteOrder;
    private final ArrayList directories;
    private static final String newline;

    static {
    }

    public TiffOutputSet() {
    }

    public TiffOutputSet(int v) {
    }

    public void addDirectory(TiffOutputDirectory tiffOutputDirectory0) throws ImageWriteException {
    }

    public TiffOutputDirectory addExifDirectory() throws ImageWriteException {
    }

    public TiffOutputDirectory addGPSDirectory() throws ImageWriteException {
    }

    public TiffOutputDirectory addInteroperabilityDirectory() throws ImageWriteException {
    }

    public TiffOutputDirectory addRootDirectory() throws ImageWriteException {
    }

    public void dump() {
    }

    public TiffOutputDirectory findDirectory(int v) {
    }

    public TiffOutputField findField(int v) {
    }

    public TiffOutputField findField(TagInfo tagInfo0) {
    }

    public List getDirectories() {
    }

    public TiffOutputDirectory getExifDirectory() {
        return this.findDirectory(-2);
    }

    public TiffOutputDirectory getGPSDirectory() {
    }

    public TiffOutputDirectory getInteroperabilityDirectory() {
    }

    public TiffOutputDirectory getOrCreateExifDirectory() throws ImageWriteException {
    }

    public TiffOutputDirectory getOrCreateGPSDirectory() throws ImageWriteException {
    }

    public TiffOutputDirectory getOrCreateRootDirectory() throws ImageWriteException {
    }

    protected List getOutputItems(TiffOutputSummary tiffOutputSummary0) throws ImageWriteException {
        List list0 = new ArrayList();
        for(int v = 0; v < this.directories.size(); ++v) {
            list0.addAll(((TiffOutputDirectory)this.directories.get(v)).getOutputItems(tiffOutputSummary0));
        }
        return list0;
    }

    public TiffOutputDirectory getRootDirectory() {
    }

    public void removeField(int v) {
    }

    public void removeField(TagInfo tagInfo0) {
    }

    public void setGPSInDegrees(double f, double f1) throws ImageWriteException {
    }

    @Override
    public String toString() {
    }

    public String toString(String s) {
    }
}


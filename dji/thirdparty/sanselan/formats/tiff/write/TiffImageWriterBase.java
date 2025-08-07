package dji.thirdparty.sanselan.formats.tiff.write;

import dji.thirdparty.sanselan.ImageWriteException;
import dji.thirdparty.sanselan.common.BinaryConstants;
import dji.thirdparty.sanselan.common.BinaryOutputStream;
import dji.thirdparty.sanselan.formats.tiff.constants.TiffConstants;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

public abstract class TiffImageWriterBase implements BinaryConstants, TiffConstants {
    protected final int byteOrder;

    public TiffImageWriterBase() {
    }

    public TiffImageWriterBase(int v) {
    }

    protected static final int imageDataPaddingLength(int v) {
    }

    protected TiffOutputSummary validateDirectories(TiffOutputSet tiffOutputSet0) throws ImageWriteException {
        List list0 = tiffOutputSet0.getDirectories();
        if(1 <= list0.size()) {
            ArrayList arrayList0 = new ArrayList();
            HashMap hashMap0 = new HashMap();
            int v = 0;
            TiffOutputDirectory tiffOutputDirectory0 = null;
            TiffOutputDirectory tiffOutputDirectory1 = null;
            TiffOutputDirectory tiffOutputDirectory2 = null;
            TiffOutputField tiffOutputField0 = null;
            TiffOutputField tiffOutputField1 = null;
            TiffOutputField tiffOutputField2 = null;
            while(v < list0.size()) {
                TiffOutputDirectory tiffOutputDirectory3 = (TiffOutputDirectory)list0.get(v);
                int v1 = tiffOutputDirectory3.type;
                Integer integer0 = new Integer(v1);
                hashMap0.put(integer0, tiffOutputDirectory3);
                if(v1 < 0) {
                    switch(v1) {
                        case -4: {
                            goto label_19;
                        }
                        case -3: {
                            goto label_23;
                        }
                        case -2: {
                            goto label_27;
                        }
                    }
                    throw new ImageWriteException("Unknown directory: " + v1);
                label_19:
                    if(tiffOutputDirectory0 == null) {
                        tiffOutputDirectory0 = tiffOutputDirectory3;
                        goto label_33;
                    }
                    throw new ImageWriteException("More than one Interoperability directory.");
                label_23:
                    if(tiffOutputDirectory1 == null) {
                        tiffOutputDirectory1 = tiffOutputDirectory3;
                        goto label_33;
                    }
                    throw new ImageWriteException("More than one GPS directory.");
                label_27:
                    if(tiffOutputDirectory2 == null) {
                        tiffOutputDirectory2 = tiffOutputDirectory3;
                        goto label_33;
                    }
                    throw new ImageWriteException("More than one EXIF directory.");
                }
                if(!arrayList0.contains(integer0)) {
                    arrayList0.add(new Integer(v1));
                label_33:
                    HashSet hashSet0 = new HashSet();
                    ArrayList arrayList1 = tiffOutputDirectory3.getFields();
                    TiffOutputField tiffOutputField3 = tiffOutputField2;
                    TiffOutputField tiffOutputField4 = tiffOutputField1;
                    TiffOutputField tiffOutputField5 = tiffOutputField0;
                    int v2 = 0;
                    while(v2 < arrayList1.size()) {
                        TiffOutputField tiffOutputField6 = (TiffOutputField)arrayList1.get(v2);
                        Integer integer1 = new Integer(tiffOutputField6.tag);
                        if(!hashSet0.contains(integer1)) {
                            hashSet0.add(integer1);
                            if(tiffOutputField6.tag == TiffImageWriterBase.EXIF_TAG_EXIF_OFFSET.tag) {
                                if(tiffOutputField4 == null) {
                                    tiffOutputField4 = tiffOutputField6;
                                    goto label_59;
                                }
                                throw new ImageWriteException("More than one Exif directory offset field.");
                            }
                            if(tiffOutputField6.tag == TiffImageWriterBase.EXIF_TAG_INTEROP_OFFSET.tag) {
                                if(tiffOutputField5 == null) {
                                    tiffOutputField5 = tiffOutputField6;
                                    goto label_59;
                                }
                                throw new ImageWriteException("More than one Interoperability directory offset field.");
                            }
                            if(tiffOutputField6.tag == TiffImageWriterBase.EXIF_TAG_GPSINFO.tag) {
                                if(tiffOutputField3 == null) {
                                    tiffOutputField3 = tiffOutputField6;
                                    goto label_59;
                                }
                                throw new ImageWriteException("More than one GPS directory offset field.");
                            }
                        }
                    label_59:
                        ++v2;
                        list0 = list0;
                    }
                    ++v;
                    tiffOutputField0 = tiffOutputField5;
                    tiffOutputField1 = tiffOutputField4;
                    tiffOutputField2 = tiffOutputField3;
                    continue;
                }
                throw new ImageWriteException("More than one directory with index: " + v1 + ".");
            }
            if(arrayList0.size() >= 1) {
                Collections.sort(arrayList0);
                int v3 = 0;
                TiffOutputDirectory tiffOutputDirectory4 = null;
                while(v3 < arrayList0.size()) {
                    Integer integer2 = (Integer)arrayList0.get(v3);
                    if(((int)integer2) == v3) {
                        TiffOutputDirectory tiffOutputDirectory5 = (TiffOutputDirectory)hashMap0.get(integer2);
                        if(tiffOutputDirectory4 != null) {
                            tiffOutputDirectory4.setNextDirectory(tiffOutputDirectory5);
                        }
                        ++v3;
                        tiffOutputDirectory4 = tiffOutputDirectory5;
                        continue;
                    }
                    throw new ImageWriteException("Missing directory: " + v3 + ".");
                }
                TiffOutputDirectory tiffOutputDirectory6 = (TiffOutputDirectory)hashMap0.get(new Integer(0));
                TiffOutputSummary tiffOutputSummary0 = new TiffOutputSummary(this.byteOrder, tiffOutputDirectory6, hashMap0);
                if(tiffOutputDirectory0 == null && tiffOutputField0 != null) {
                    throw new ImageWriteException("Output set has Interoperability Directory Offset field, but no Interoperability Directory");
                }
                if(tiffOutputDirectory0 != null) {
                    if(tiffOutputDirectory2 == null) {
                        tiffOutputDirectory2 = tiffOutputSet0.addExifDirectory();
                    }
                    if(tiffOutputField0 == null) {
                        tiffOutputField0 = TiffOutputField.createOffsetField(TiffImageWriterBase.EXIF_TAG_INTEROP_OFFSET, this.byteOrder);
                        tiffOutputDirectory2.add(tiffOutputField0);
                    }
                    tiffOutputSummary0.add(tiffOutputDirectory0, tiffOutputField0);
                }
                if(tiffOutputDirectory2 == null && tiffOutputField1 != null) {
                    throw new ImageWriteException("Output set has Exif Directory Offset field, but no Exif Directory");
                }
                if(tiffOutputDirectory2 != null) {
                    if(tiffOutputField1 == null) {
                        tiffOutputField1 = TiffOutputField.createOffsetField(TiffImageWriterBase.EXIF_TAG_EXIF_OFFSET, this.byteOrder);
                        tiffOutputDirectory6.add(tiffOutputField1);
                    }
                    tiffOutputSummary0.add(tiffOutputDirectory2, tiffOutputField1);
                }
                if(tiffOutputDirectory1 == null && tiffOutputField2 != null) {
                    throw new ImageWriteException("Output set has GPS Directory Offset field, but no GPS Directory");
                }
                if(tiffOutputDirectory1 != null) {
                    if(tiffOutputField2 == null) {
                        tiffOutputField2 = TiffOutputField.createOffsetField(TiffImageWriterBase.EXIF_TAG_GPSINFO, this.byteOrder);
                        tiffOutputDirectory6.add(tiffOutputField2);
                    }
                    tiffOutputSummary0.add(tiffOutputDirectory1, tiffOutputField2);
                }
                return tiffOutputSummary0;
            }
            throw new ImageWriteException("Missing root directory.");
        }
        throw new ImageWriteException("No directories.");
    }

    public abstract void write(OutputStream arg1, TiffOutputSet arg2) throws IOException, ImageWriteException;

    protected void writeImageFileHeader(BinaryOutputStream binaryOutputStream0) throws IOException, ImageWriteException {
    }

    protected void writeImageFileHeader(BinaryOutputStream binaryOutputStream0, int v) throws IOException, ImageWriteException {
    }
}


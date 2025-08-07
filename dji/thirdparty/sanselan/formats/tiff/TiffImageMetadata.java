package dji.thirdparty.sanselan.formats.tiff;

import dji.thirdparty.sanselan.ImageReadException;
import dji.thirdparty.sanselan.ImageWriteException;
import dji.thirdparty.sanselan.common.IImageMetadata.IImageMetadataItem;
import dji.thirdparty.sanselan.common.ImageMetadata;
import dji.thirdparty.sanselan.common.RationalNumber;
import dji.thirdparty.sanselan.formats.tiff.constants.TagInfo.Offset;
import dji.thirdparty.sanselan.formats.tiff.constants.TagInfo;
import dji.thirdparty.sanselan.formats.tiff.constants.TiffDirectoryConstants;
import dji.thirdparty.sanselan.formats.tiff.write.TiffOutputDirectory;
import dji.thirdparty.sanselan.formats.tiff.write.TiffOutputField;
import dji.thirdparty.sanselan.formats.tiff.write.TiffOutputSet;
import java.util.ArrayList;
import java.util.List;

public class TiffImageMetadata extends ImageMetadata implements TiffDirectoryConstants {
    public static class Directory extends ImageMetadata implements IImageMetadataItem {
        private final TiffDirectory directory;
        public final int type;

        public Directory(TiffDirectory tiffDirectory0) {
        }

        static TiffDirectory access$000(Directory tiffImageMetadata$Directory0) {
            return tiffImageMetadata$Directory0.directory;
        }

        public void add(TiffField tiffField0) {
        }

        public TiffField findField(TagInfo tagInfo0) throws ImageReadException {
        }

        public List getAllFields() throws ImageReadException {
        }

        public JpegImageData getJpegImageData() {
        }

        public TiffOutputDirectory getOutputDirectory(int v) throws ImageWriteException {
            try {
                TiffOutputDirectory tiffOutputDirectory0 = new TiffOutputDirectory(this.type);
                ArrayList arrayList0 = this.getItems();
                for(int v1 = 0; v1 < arrayList0.size(); ++v1) {
                    TiffField tiffField0 = ((Item)arrayList0.get(v1)).getTiffField();
                    if(tiffOutputDirectory0.findField(tiffField0.tag) == null && !(tiffField0.tagInfo instanceof Offset)) {
                        Object object0 = tiffField0.getValue();
                        byte[] arr_b = tiffField0.tagInfo.encodeValue(tiffField0.fieldType, object0, v);
                        TiffOutputField tiffOutputField0 = new TiffOutputField(tiffField0.tag, tiffField0.tagInfo, tiffField0.fieldType, tiffField0.length, arr_b);
                        tiffOutputField0.setSortHint(tiffField0.getSortHint());
                        tiffOutputDirectory0.add(tiffOutputField0);
                    }
                }
                tiffOutputDirectory0.setJpegImageData(this.getJpegImageData());
                return tiffOutputDirectory0;
            }
            catch(ImageReadException imageReadException0) {
                throw new ImageWriteException(imageReadException0.getMessage(), imageReadException0);
            }
        }

        @Override  // dji.thirdparty.sanselan.common.ImageMetadata, dji.thirdparty.sanselan.common.IImageMetadata$IImageMetadataItem
        public String toString(String s) {
            StringBuilder stringBuilder0 = new StringBuilder();
            String s1 = "";
            stringBuilder0.append((s == null ? "" : s));
            stringBuilder0.append(this.directory.description());
            stringBuilder0.append(": ");
            if(this.getJpegImageData() != null) {
                s1 = " (jpegImageData)";
            }
            stringBuilder0.append(s1);
            stringBuilder0.append("\n");
            stringBuilder0.append(super.toString(s));
            stringBuilder0.append("\n");
            return stringBuilder0.toString();
        }
    }

    public static class GPSInfo {
        public final RationalNumber latitudeDegrees;
        public final RationalNumber latitudeMinutes;
        public final String latitudeRef;
        public final RationalNumber latitudeSeconds;
        public final RationalNumber longitudeDegrees;
        public final RationalNumber longitudeMinutes;
        public final String longitudeRef;
        public final RationalNumber longitudeSeconds;

        public GPSInfo(String s, String s1, RationalNumber rationalNumber0, RationalNumber rationalNumber1, RationalNumber rationalNumber2, RationalNumber rationalNumber3, RationalNumber rationalNumber4, RationalNumber rationalNumber5) {
        }

        public double getLatitudeAsDegreesNorth() throws ImageReadException {
        }

        public double getLongitudeAsDegreesEast() throws ImageReadException {
        }

        @Override
        public String toString() {
        }
    }

    public static class Item extends dji.thirdparty.sanselan.common.ImageMetadata.Item {
        private final TiffField entry;

        public Item(TiffField tiffField0) {
        }

        public TiffField getTiffField() {
        }
    }

    public final TiffContents contents;

    public TiffImageMetadata(TiffContents tiffContents0) {
    }

    public TiffDirectory findDirectory(int v) {
    }

    public TiffField findField(TagInfo tagInfo0) throws ImageReadException {
    }

    public List getAllFields() throws ImageReadException {
    }

    public ArrayList getDirectories() {
    }

    public GPSInfo getGPS() throws ImageReadException {
    }

    @Override  // dji.thirdparty.sanselan.common.ImageMetadata
    public ArrayList getItems() {
    }

    public TiffOutputSet getOutputSet() throws ImageWriteException {
    }
}


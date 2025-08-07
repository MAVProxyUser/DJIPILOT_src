package dji.thirdparty.sanselan.formats.tiff;

import dji.thirdparty.sanselan.FormatCompliance;
import dji.thirdparty.sanselan.ImageReadException;
import dji.thirdparty.sanselan.common.BinaryFileParser;
import dji.thirdparty.sanselan.common.byteSources.ByteSource;
import dji.thirdparty.sanselan.formats.tiff.constants.TiffConstants;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class TiffReader extends BinaryFileParser implements TiffConstants {
    static class Collector implements Listener {
        private ArrayList directories;
        private ArrayList fields;
        private final boolean readThumbnails;
        private TiffHeader tiffHeader;

        public Collector() {
            this(null);
        }

        public Collector(Map map0) {
        }

        @Override  // dji.thirdparty.sanselan.formats.tiff.TiffReader$Listener
        public boolean addDirectory(TiffDirectory tiffDirectory0) {
        }

        @Override  // dji.thirdparty.sanselan.formats.tiff.TiffReader$Listener
        public boolean addField(TiffField tiffField0) {
        }

        public TiffContents getContents() {
        }

        @Override  // dji.thirdparty.sanselan.formats.tiff.TiffReader$Listener
        public boolean readImageData() {
        }

        @Override  // dji.thirdparty.sanselan.formats.tiff.TiffReader$Listener
        public boolean readOffsetDirectories() {
        }

        @Override  // dji.thirdparty.sanselan.formats.tiff.TiffReader$Listener
        public boolean setTiffHeader(TiffHeader tiffHeader0) {
        }
    }

    static class DirectoryCollector extends Collector {
        private final boolean readImageData;

        public DirectoryCollector(boolean z) {
        }

        @Override  // dji.thirdparty.sanselan.formats.tiff.TiffReader$Collector
        public boolean addDirectory(TiffDirectory tiffDirectory0) {
        }

        @Override  // dji.thirdparty.sanselan.formats.tiff.TiffReader$Collector
        public boolean readImageData() {
        }
    }

    static class FirstDirectoryCollector extends Collector {
        private final boolean readImageData;

        public FirstDirectoryCollector(boolean z) {
        }

        @Override  // dji.thirdparty.sanselan.formats.tiff.TiffReader$Collector
        public boolean addDirectory(TiffDirectory tiffDirectory0) {
        }

        @Override  // dji.thirdparty.sanselan.formats.tiff.TiffReader$Collector
        public boolean readImageData() {
        }
    }

    public interface Listener {
        boolean addDirectory(TiffDirectory arg1);

        boolean addField(TiffField arg1);

        boolean readImageData();

        boolean readOffsetDirectories();

        boolean setTiffHeader(TiffHeader arg1);
    }

    private final boolean strict;

    public TiffReader(boolean z) {
    }

    private JpegImageData getJpegRawImageData(ByteSource byteSource0, TiffDirectory tiffDirectory0) throws ImageReadException, IOException {
    }

    public void read(ByteSource byteSource0, Map map0, FormatCompliance formatCompliance0, Listener tiffReader$Listener0) throws ImageReadException, IOException {
    }

    public TiffContents readContents(ByteSource byteSource0, Map map0, FormatCompliance formatCompliance0) throws ImageReadException, IOException {
    }

    private void readDirectories(ByteSource byteSource0, FormatCompliance formatCompliance0, Listener tiffReader$Listener0) throws ImageReadException, IOException {
    }

    public TiffContents readDirectories(ByteSource byteSource0, boolean z, FormatCompliance formatCompliance0) throws ImageReadException, IOException {
    }

    private boolean readDirectory(ByteSource byteSource0, int v, int v1, FormatCompliance formatCompliance0, Listener tiffReader$Listener0, List list0) throws ImageReadException, IOException {
    }

    private boolean readDirectory(ByteSource byteSource0, int v, int v1, FormatCompliance formatCompliance0, Listener tiffReader$Listener0, boolean z, List list0) throws ImageReadException, IOException {
    }

    public TiffContents readFirstDirectory(ByteSource byteSource0, Map map0, boolean z, FormatCompliance formatCompliance0) throws ImageReadException, IOException {
    }

    private TiffHeader readTiffHeader(ByteSource byteSource0, FormatCompliance formatCompliance0) throws ImageReadException, IOException {
    }

    private TiffHeader readTiffHeader(InputStream inputStream0, FormatCompliance formatCompliance0) throws ImageReadException, IOException {
    }
}


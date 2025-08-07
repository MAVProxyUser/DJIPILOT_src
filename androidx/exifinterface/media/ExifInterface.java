package androidx.exifinterface.media;

import android.content.res.AssetManager.AssetInputStream;
import android.graphics.Bitmap;
import android.location.Location;
import android.util.Log;
import android.util.Pair;
import java.io.BufferedInputStream;
import java.io.Closeable;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map.Entry;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ExifInterface {
    static class ByteOrderedDataInputStream extends InputStream implements DataInput {
        private static final ByteOrder BIG_ENDIAN;
        private static final ByteOrder LITTLE_ENDIAN;
        private DataInputStream amj;
        private ByteOrder amk;
        final int mLength;
        int mPosition;

        static {
        }

        public ByteOrderedDataInputStream(InputStream inputStream0) throws IOException {
        }

        public ByteOrderedDataInputStream(byte[] arr_b) throws IOException {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ByteOrder byteOrder0) {
        }

        @Override
        public int available() throws IOException {
        }

        public int peek() {
        }

        @Override
        public int read() throws IOException {
        }

        @Override
        public int read(byte[] arr_b, int v, int v1) throws IOException {
        }

        @Override
        public boolean readBoolean() throws IOException {
            ++this.mPosition;
            return this.amj.readBoolean();
        }

        @Override
        public byte readByte() throws IOException {
        }

        @Override
        public char readChar() throws IOException {
        }

        @Override
        public double readDouble() throws IOException {
        }

        @Override
        public float readFloat() throws IOException {
        }

        @Override
        public void readFully(byte[] arr_b) throws IOException {
        }

        @Override
        public void readFully(byte[] arr_b, int v, int v1) throws IOException {
        }

        @Override
        public int readInt() throws IOException {
        }

        @Override
        public String readLine() throws IOException {
            Log.d("ExifInterface", "Currently unsupported");
            return null;
        }

        @Override
        public long readLong() throws IOException {
        }

        @Override
        public short readShort() throws IOException {
        }

        @Override
        public String readUTF() throws IOException {
        }

        @Override
        public int readUnsignedByte() throws IOException {
        }

        public long readUnsignedInt() throws IOException {
        }

        @Override
        public int readUnsignedShort() throws IOException {
        }

        public void seek(long v) throws IOException {
            int v1 = this.mPosition;
            if(((long)v1) > v) {
                this.mPosition = 0;
                this.amj.reset();
                this.amj.mark(this.mLength);
            }
            else {
                v -= (long)v1;
            }
            if(this.skipBytes(((int)v)) == ((int)v)) {
                return;
            }
            throw new IOException("Couldn\'t seek up to the byteCount");
        }

        @Override
        public int skipBytes(int v) throws IOException {
        }
    }

    static class ByteOrderedDataOutputStream extends FilterOutputStream {
        private ByteOrder amk;
        private final OutputStream mOutputStream;

        public ByteOrderedDataOutputStream(OutputStream outputStream0, ByteOrder byteOrder0) {
        }

        public void H(int v) throws IOException {
        }

        public void Wwwwwwwwwww(long v) throws IOException {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ByteOrder byteOrder0) {
        }

        @Override
        public void write(byte[] arr_b) throws IOException {
        }

        @Override
        public void write(byte[] arr_b, int v, int v1) throws IOException {
        }

        public void writeByte(int v) throws IOException {
        }

        public void writeInt(int v) throws IOException {
            if(this.amk == ByteOrder.LITTLE_ENDIAN) {
                this.mOutputStream.write(v & 0xFF);
                this.mOutputStream.write(v >>> 8 & 0xFF);
                this.mOutputStream.write(v >>> 16 & 0xFF);
                this.mOutputStream.write(v >>> 24 & 0xFF);
                return;
            }
            if(this.amk == ByteOrder.BIG_ENDIAN) {
                this.mOutputStream.write(v >>> 24 & 0xFF);
                this.mOutputStream.write(v >>> 16 & 0xFF);
                this.mOutputStream.write(v >>> 8 & 0xFF);
                this.mOutputStream.write(v & 0xFF);
            }
        }

        public void writeShort(short v) throws IOException {
            if(this.amk == ByteOrder.LITTLE_ENDIAN) {
                this.mOutputStream.write(v & 0xFF);
                this.mOutputStream.write(v >>> 8 & 0xFF);
                return;
            }
            if(this.amk == ByteOrder.BIG_ENDIAN) {
                this.mOutputStream.write(v >>> 8 & 0xFF);
                this.mOutputStream.write(v & 0xFF);
            }
        }
    }

    static class ExifAttribute {
        public final byte[] bytes;
        public final int format;
        public final int numberOfComponents;

        ExifAttribute(int v, int v1, byte[] arr_b) {
        }

        public static ExifAttribute Kkkk(String s) {
        }

        public static ExifAttribute Kkkkk(String s) {
        }

        public String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ByteOrder byteOrder0) {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ByteOrder byteOrder0) {
        }

        public double Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ByteOrder byteOrder0) {
        }

        public static ExifAttribute Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, ByteOrder byteOrder0) {
            return ExifAttribute.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new int[]{v}, byteOrder0);
        }

        public static ExifAttribute Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Rational exifInterface$Rational0, ByteOrder byteOrder0) {
            return ExifAttribute.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new Rational[]{exifInterface$Rational0}, byteOrder0);
        }

        public static ExifAttribute Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, ByteOrder byteOrder0) {
        }

        public static ExifAttribute Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Rational[] arr_exifInterface$Rational, ByteOrder byteOrder0) {
        }

        Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ByteOrder byteOrder0) {
        }

        public static ExifAttribute Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double f, ByteOrder byteOrder0) {
            return ExifAttribute.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new double[]{f}, byteOrder0);
        }

        public static ExifAttribute Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, ByteOrder byteOrder0) {
            return ExifAttribute.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new int[]{v}, byteOrder0);
        }

        public static ExifAttribute Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, ByteOrder byteOrder0) {
        }

        public static ExifAttribute Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Rational exifInterface$Rational0, ByteOrder byteOrder0) {
        }

        public static ExifAttribute Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double[] arr_f, ByteOrder byteOrder0) {
            ByteBuffer byteBuffer0 = ByteBuffer.wrap(new byte[ExifInterface.akE[12] * arr_f.length]);
            byteBuffer0.order(byteOrder0);
            for(int v = 0; v < arr_f.length; ++v) {
                byteBuffer0.putDouble(arr_f[v]);
            }
            byte[] arr_b = byteBuffer0.array();
            return new ExifAttribute(12, arr_f.length, arr_b);
        }

        public static ExifAttribute Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, ByteOrder byteOrder0) {
        }

        public static ExifAttribute Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long[] arr_v, ByteOrder byteOrder0) {
        }

        public static ExifAttribute Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Rational[] arr_exifInterface$Rational, ByteOrder byteOrder0) {
            ByteBuffer byteBuffer0 = ByteBuffer.wrap(new byte[ExifInterface.akE[5] * arr_exifInterface$Rational.length]);
            byteBuffer0.order(byteOrder0);
            for(int v = 0; v < arr_exifInterface$Rational.length; ++v) {
                Rational exifInterface$Rational0 = arr_exifInterface$Rational[v];
                byteBuffer0.putInt(((int)exifInterface$Rational0.amn));
                byteBuffer0.putInt(((int)exifInterface$Rational0.amo));
            }
            byte[] arr_b = byteBuffer0.array();
            return new ExifAttribute(5, arr_exifInterface$Rational.length, arr_b);
        }

        public int size() {
        }

        @Override
        public String toString() {
        }
    }

    static class ExifTag {
        public final int aml;
        public final int amm;
        public final String name;
        public final int number;

        ExifTag(String s, int v, int v1) {
        }

        ExifTag(String s, int v, int v1, int v2) {
        }

        boolean I(int v) {
        }
    }

    public @interface IfdType {
    }

    static class Rational {
        public final long amn;
        public final long amo;

        Rational(double f) {
            this(((long)(f * 10000.0)), 10000L);
        }

        Rational(long v, long v1) {
        }

        public double jJ() {
        }

        @Override
        public String toString() {
        }
    }

    private static final boolean DEBUG;
    public static final int ORIENTATION_FLIP_HORIZONTAL;
    public static final int ORIENTATION_FLIP_VERTICAL;
    public static final int ORIENTATION_NORMAL;
    public static final int ORIENTATION_ROTATE_180;
    public static final int ORIENTATION_ROTATE_270;
    public static final int ORIENTATION_ROTATE_90;
    public static final int ORIENTATION_TRANSPOSE;
    public static final int ORIENTATION_TRANSVERSE;
    public static final int ORIENTATION_UNDEFINED;
    private static final String TAG;
    public static final String TAG_APERTURE_VALUE;
    public static final String TAG_ARTIST;
    public static final String TAG_BITS_PER_SAMPLE;
    public static final String TAG_BRIGHTNESS_VALUE;
    public static final String TAG_CFA_PATTERN;
    public static final String TAG_COLOR_SPACE;
    public static final String TAG_COMPONENTS_CONFIGURATION;
    public static final String TAG_COMPRESSED_BITS_PER_PIXEL;
    public static final String TAG_COMPRESSION;
    public static final String TAG_CONTRAST;
    public static final String TAG_COPYRIGHT;
    public static final String TAG_CUSTOM_RENDERED;
    public static final String TAG_DATETIME;
    public static final String TAG_DATETIME_DIGITIZED;
    public static final String TAG_DATETIME_ORIGINAL;
    public static final String TAG_DEFAULT_CROP_SIZE;
    public static final String TAG_DEVICE_SETTING_DESCRIPTION;
    public static final String TAG_DIGITAL_ZOOM_RATIO;
    public static final String TAG_DNG_VERSION;
    public static final String TAG_EXIF_VERSION;
    public static final String TAG_EXPOSURE_BIAS_VALUE;
    public static final String TAG_EXPOSURE_INDEX;
    public static final String TAG_EXPOSURE_MODE;
    public static final String TAG_EXPOSURE_PROGRAM;
    public static final String TAG_EXPOSURE_TIME;
    public static final String TAG_FILE_SOURCE;
    public static final String TAG_FLASH;
    public static final String TAG_FLASHPIX_VERSION;
    public static final String TAG_FLASH_ENERGY;
    public static final String TAG_FOCAL_LENGTH;
    public static final String TAG_FOCAL_LENGTH_IN_35MM_FILM;
    public static final String TAG_FOCAL_PLANE_RESOLUTION_UNIT;
    public static final String TAG_FOCAL_PLANE_X_RESOLUTION;
    public static final String TAG_FOCAL_PLANE_Y_RESOLUTION;
    public static final String TAG_F_NUMBER;
    public static final String TAG_GAIN_CONTROL;
    public static final String TAG_GPS_ALTITUDE;
    public static final String TAG_GPS_ALTITUDE_REF;
    public static final String TAG_GPS_AREA_INFORMATION;
    public static final String TAG_GPS_DATESTAMP;
    public static final String TAG_GPS_DEST_BEARING;
    public static final String TAG_GPS_DEST_BEARING_REF;
    public static final String TAG_GPS_DEST_DISTANCE;
    public static final String TAG_GPS_DEST_DISTANCE_REF;
    public static final String TAG_GPS_DEST_LATITUDE;
    public static final String TAG_GPS_DEST_LATITUDE_REF;
    public static final String TAG_GPS_DEST_LONGITUDE;
    public static final String TAG_GPS_DEST_LONGITUDE_REF;
    public static final String TAG_GPS_DIFFERENTIAL;
    public static final String TAG_GPS_DOP;
    public static final String TAG_GPS_IMG_DIRECTION;
    public static final String TAG_GPS_IMG_DIRECTION_REF;
    public static final String TAG_GPS_LATITUDE;
    public static final String TAG_GPS_LATITUDE_REF;
    public static final String TAG_GPS_LONGITUDE;
    public static final String TAG_GPS_LONGITUDE_REF;
    public static final String TAG_GPS_MAP_DATUM;
    public static final String TAG_GPS_MEASURE_MODE;
    public static final String TAG_GPS_PROCESSING_METHOD;
    public static final String TAG_GPS_SATELLITES;
    public static final String TAG_GPS_SPEED;
    public static final String TAG_GPS_SPEED_REF;
    public static final String TAG_GPS_STATUS;
    public static final String TAG_GPS_TIMESTAMP;
    public static final String TAG_GPS_TRACK;
    public static final String TAG_GPS_TRACK_REF;
    public static final String TAG_GPS_VERSION_ID;
    public static final String TAG_IMAGE_DESCRIPTION;
    public static final String TAG_IMAGE_LENGTH;
    public static final String TAG_IMAGE_UNIQUE_ID;
    public static final String TAG_IMAGE_WIDTH;
    public static final String TAG_INTEROPERABILITY_INDEX;
    public static final String TAG_ISO_SPEED_RATINGS;
    public static final String TAG_JPEG_INTERCHANGE_FORMAT;
    public static final String TAG_JPEG_INTERCHANGE_FORMAT_LENGTH;
    public static final String TAG_LIGHT_SOURCE;
    public static final String TAG_MAKE;
    public static final String TAG_MAKER_NOTE;
    public static final String TAG_MAX_APERTURE_VALUE;
    public static final String TAG_METERING_MODE;
    public static final String TAG_MODEL;
    public static final String TAG_NEW_SUBFILE_TYPE;
    public static final String TAG_OECF;
    public static final String TAG_ORF_ASPECT_FRAME;
    public static final String TAG_ORF_PREVIEW_IMAGE_LENGTH;
    public static final String TAG_ORF_PREVIEW_IMAGE_START;
    public static final String TAG_ORF_THUMBNAIL_IMAGE;
    public static final String TAG_ORIENTATION;
    public static final String TAG_PHOTOMETRIC_INTERPRETATION;
    public static final String TAG_PIXEL_X_DIMENSION;
    public static final String TAG_PIXEL_Y_DIMENSION;
    public static final String TAG_PLANAR_CONFIGURATION;
    public static final String TAG_PRIMARY_CHROMATICITIES;
    public static final String TAG_REFERENCE_BLACK_WHITE;
    public static final String TAG_RELATED_SOUND_FILE;
    public static final String TAG_RESOLUTION_UNIT;
    public static final String TAG_ROWS_PER_STRIP;
    public static final String TAG_RW2_ISO;
    public static final String TAG_RW2_JPG_FROM_RAW;
    public static final String TAG_RW2_SENSOR_BOTTOM_BORDER;
    public static final String TAG_RW2_SENSOR_LEFT_BORDER;
    public static final String TAG_RW2_SENSOR_RIGHT_BORDER;
    public static final String TAG_RW2_SENSOR_TOP_BORDER;
    public static final String TAG_SAMPLES_PER_PIXEL;
    public static final String TAG_SATURATION;
    public static final String TAG_SCENE_CAPTURE_TYPE;
    public static final String TAG_SCENE_TYPE;
    public static final String TAG_SENSING_METHOD;
    public static final String TAG_SHARPNESS;
    public static final String TAG_SHUTTER_SPEED_VALUE;
    public static final String TAG_SOFTWARE;
    public static final String TAG_SPATIAL_FREQUENCY_RESPONSE;
    public static final String TAG_SPECTRAL_SENSITIVITY;
    public static final String TAG_STRIP_BYTE_COUNTS;
    public static final String TAG_STRIP_OFFSETS;
    public static final String TAG_SUBFILE_TYPE;
    public static final String TAG_SUBJECT_AREA;
    public static final String TAG_SUBJECT_DISTANCE;
    public static final String TAG_SUBJECT_DISTANCE_RANGE;
    public static final String TAG_SUBJECT_LOCATION;
    public static final String TAG_SUBSEC_TIME;
    public static final String TAG_SUBSEC_TIME_DIGITIZED;
    public static final String TAG_SUBSEC_TIME_ORIGINAL;
    public static final String TAG_THUMBNAIL_IMAGE_LENGTH;
    public static final String TAG_THUMBNAIL_IMAGE_WIDTH;
    public static final String TAG_TRANSFER_FUNCTION;
    public static final String TAG_USER_COMMENT;
    public static final String TAG_WHITE_BALANCE;
    public static final String TAG_WHITE_POINT;
    public static final String TAG_X_RESOLUTION;
    public static final String TAG_Y_CB_CR_COEFFICIENTS;
    public static final String TAG_Y_CB_CR_POSITIONING;
    public static final String TAG_Y_CB_CR_SUB_SAMPLING;
    public static final String TAG_Y_RESOLUTION;
    public static final int WHITEBALANCE_AUTO;
    public static final int WHITEBALANCE_MANUAL;
    public static final String agK;
    public static final String agL;
    public static final String agM;
    public static final String agN;
    public static final String agO;
    public static final String agP;
    public static final String agQ;
    public static final String agR;
    public static final String agS;
    public static final String agT;
    public static final String agU;
    public static final String agV;
    public static final String agW;
    public static final String agX;
    public static final String agY;
    private static final String agZ;
    public static final short ahA;
    public static final short ahB;
    public static final short ahC;
    public static final short ahD;
    public static final short ahE;
    public static final short ahF;
    public static final short ahG;
    public static final short ahH;
    public static final short ahI;
    public static final short ahJ;
    public static final short ahK;
    public static final short ahL;
    public static final short ahM;
    public static final short ahN;
    public static final short ahO;
    public static final short ahP;
    public static final short ahQ;
    public static final short ahR;
    public static final short ahS;
    public static final short ahT;
    public static final short ahU;
    public static final short ahV;
    public static final short ahW;
    public static final short ahX;
    public static final short ahY;
    public static final short ahZ;
    private static final String aha;
    private static final String ahb;
    private static final String ahc;
    private static final String ahd;
    private static final String ahe;
    private static final String ahf;
    private static final String ahg;
    private static final String ahh;
    private static final String ahi;
    private static final int ahj;
    private static final List ahk;
    private static final List ahl;
    public static final short ahm;
    public static final short ahn;
    public static final short aho;
    public static final short ahp;
    public static final short ahq;
    public static final short ahr;
    public static final int ahs;
    public static final int aht;
    public static final short ahu;
    public static final short ahv;
    public static final short ahw;
    public static final short ahx;
    public static final short ahy;
    public static final short ahz;
    public static final short aiA;
    public static final short aiB;
    public static final short aiC;
    public static final short aiD;
    public static final short aiE;
    public static final short aiF;
    public static final short aiG;
    public static final short aiH;
    public static final short aiI;
    public static final short aiJ;
    public static final short aiK;
    public static final short aiL;
    public static final short aiM;
    public static final short aiN;
    public static final short aiO;
    public static final short aiP;
    public static final short aiQ;
    public static final short aiR;
    public static final short aiS;
    public static final short aiT;
    public static final short aiU;
    public static final short aiV;
    public static final short aiW;
    public static final short aiX;
    public static final short aiY;
    public static final short aiZ;
    public static final short aia;
    public static final short aib;
    public static final short aic;
    public static final short aid;
    public static final short aie;
    public static final short aif;
    public static final short aig;
    public static final short aih;
    public static final short aii;
    public static final short aij;
    public static final short aik;
    public static final short ail;
    public static final short aim;
    public static final short ain;
    public static final short aio;
    public static final short aip;
    public static final short aiq;
    public static final short air;
    public static final short ais;
    public static final short ait;
    public static final short aiu;
    public static final short aiv;
    public static final short aiw;
    public static final short aix;
    public static final short aiy;
    public static final short aiz;
    public static final String ajA;
    public static final String ajB;
    public static final String ajC;
    public static final String ajD;
    public static final short ajE;
    public static final short ajF;
    public static final int ajG;
    public static final int ajH;
    public static final int ajI;
    public static final int ajJ;
    public static final int ajK;
    public static final int ajL;
    public static final int ajM;
    public static final int[] ajN;
    public static final int[] ajO;
    public static final int[] ajP;
    public static final int ajQ;
    public static final int ajR;
    public static final int ajS;
    public static final int ajT;
    public static final int ajU;
    public static final int ajV;
    private static final int ajW;
    static final byte[] ajX;
    private static final String ajY;
    private static final int ajZ;
    public static final short aja;
    public static final short ajb;
    public static final short ajc;
    public static final short ajd;
    public static final short aje;
    public static final short ajf;
    public static final short ajg;
    public static final short ajh;
    public static final short aji;
    public static final short ajj;
    public static final short ajk;
    public static final short ajl;
    public static final String ajm;
    public static final String ajn;
    public static final String ajo;
    public static final String ajp;
    public static final short ajq;
    public static final short ajr;
    public static final String ajs;
    public static final String ajt;
    public static final String aju;
    public static final String ajv;
    public static final String ajw;
    public static final String ajx;
    public static final String ajy;
    public static final String ajz;
    private static final int akA;
    private static final int akB;
    private static final int akC;
    static final String[] akD;
    static final int[] akE;
    static final byte[] akF;
    private static final ExifTag[] akG;
    private static final ExifTag[] akH;
    private static final ExifTag[] akI;
    private static final ExifTag[] akJ;
    private static final ExifTag[] akK;
    private static final ExifTag akL;
    private static final ExifTag[] akM;
    private static final ExifTag[] akN;
    private static final ExifTag[] akO;
    private static final ExifTag[] akP;
    static final int akQ;
    private static final int akR;
    private static final int akS;
    private static final int akT;
    static final int akU;
    static final int akV;
    private static final int akW;
    private static final int akX;
    private static final int akY;
    private static final int akZ;
    private static final int aka;
    private static final int akb;
    private static final short akc;
    private static final short akd;
    private static final byte[] ake;
    private static final byte[] akf;
    private static final int akg;
    private static final int akh;
    private static final short aki;
    private static final String akj;
    private static final int akk;
    private static SimpleDateFormat akl;
    static final short akm;
    static final short akn;
    static final byte ako;
    private static final int akp;
    private static final int akq;
    private static final int akr;
    private static final int aks;
    private static final int akt;
    private static final int aku;
    private static final int akv;
    private static final int akw;
    private static final int akx;
    private static final int aky;
    private static final int akz;
    private static final byte alA;
    private static final byte alB;
    static final byte alC;
    private static final byte alD;
    static final byte alE;
    private static final int alF;
    private static final int alG;
    private static final int alH;
    private static final int alI;
    private static final int alJ;
    private static final int alK;
    private static final int alL;
    private static final int alM;
    private static final int alN;
    private static final int alO;
    private static final int alP;
    private static final int alQ;
    private final AssetManager.AssetInputStream alR;
    private int alS;
    private final HashMap[] alT;
    private Set alU;
    private ByteOrder alV;
    private boolean alW;
    private int alX;
    private int alY;
    private byte[] alZ;
    static final ExifTag[][] ala;
    private static final ExifTag[] alb;
    private static final ExifTag alc;
    private static final ExifTag ald;
    private static final HashMap[] ale;
    private static final HashMap[] alf;
    private static final HashSet alg;
    private static final HashMap alh;
    static final Charset ali;
    static final byte[] alj;
    static final byte alk;
    private static final byte alm;
    private static final byte aln;
    private static final byte alo;
    private static final byte alp;
    private static final byte alq;
    private static final byte alr;
    private static final byte als;
    private static final byte alu;
    private static final byte alv;
    private static final byte alw;
    private static final byte alx;
    private static final byte aly;
    private static final byte alz;
    private int ama;
    private int amb;
    private int amc;
    private int amd;
    private int ame;
    private int amf;
    private boolean amg;
    private static final Pattern amh;
    private static final Pattern ami;
    private final String mFilename;

    static {
    }

    public ExifInterface(InputStream inputStream0) throws IOException {
    }

    public ExifInterface(String s) throws IOException {
    }

    public void E(int v) {
    }

    private void Illlllllllllllllllll(int v, int v1) throws IOException {
    }

    private static Pair Kkkkkk(String s) {
    }

    private ExifAttribute Kkkkkkk(String s) {
    }

    private static long[] Kkkkkkkkkkkkkkkkkkkkkkkkkk(Object object0) {
        if((object0 instanceof int[])) {
            long[] arr_v = new long[((int[])object0).length];
            for(int v = 0; v < ((int[])object0).length; ++v) {
                arr_v[v] = (long)((int[])object0)[v];
            }
            return arr_v;
        }
        return (object0 instanceof long[]) ? ((long[])object0) : null;
    }

    public void Wwwwwwwwwwww(long v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(ByteOrderedDataInputStream exifInterface$ByteOrderedDataInputStream0) throws IOException {
        HashMap hashMap0 = this.alT[4];
        ExifAttribute exifInterface$ExifAttribute0 = (ExifAttribute)hashMap0.get("Compression");
        if(exifInterface$ExifAttribute0 == null) {
            this.ama = 6;
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(exifInterface$ByteOrderedDataInputStream0, hashMap0);
        }
        else {
            this.ama = exifInterface$ExifAttribute0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.alV);
            int v = this.ama;
            switch(v) {
                case 1: {
                label_8:
                    if(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(hashMap0)) {
                        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(exifInterface$ByteOrderedDataInputStream0, hashMap0);
                        return;
                    }
                    return;
                }
                case 6: {
                    break;
                }
                default: {
                    if(v != 7) {
                        return;
                    }
                    goto label_8;
                }
            }
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(exifInterface$ByteOrderedDataInputStream0, hashMap0);
            return;
        }
    }

    private ByteOrder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ByteOrderedDataInputStream exifInterface$ByteOrderedDataInputStream0) throws IOException {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b) throws IOException {
        ByteOrderedDataInputStream exifInterface$ByteOrderedDataInputStream0 = new ByteOrderedDataInputStream(arr_b);
        this.alV = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(exifInterface$ByteOrderedDataInputStream0);
        exifInterface$ByteOrderedDataInputStream0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.alV);
        int v = exifInterface$ByteOrderedDataInputStream0.readShort();
        exifInterface$ByteOrderedDataInputStream0.close();
        return v == 85;
    }

    private static double Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1) {
    }

    private String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double f) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ByteOrderedDataInputStream exifInterface$ByteOrderedDataInputStream0) throws IOException {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ByteOrderedDataInputStream exifInterface$ByteOrderedDataInputStream0, int v) throws IOException {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b) throws IOException {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Location location0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ByteOrderedDataInputStream exifInterface$ByteOrderedDataInputStream0) throws IOException {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ByteOrderedDataInputStream exifInterface$ByteOrderedDataInputStream0, int v) throws IOException {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b) throws IOException {
    }

    private static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InputStream inputStream0, OutputStream outputStream0) throws IOException {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ByteOrderedDataInputStream exifInterface$ByteOrderedDataInputStream0) throws IOException {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ByteOrderedDataInputStream exifInterface$ByteOrderedDataInputStream0, int v) throws IOException {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ByteOrderedDataInputStream exifInterface$ByteOrderedDataInputStream0, HashMap hashMap0) throws IOException {
        ExifAttribute exifInterface$ExifAttribute0 = (ExifAttribute)hashMap0.get("StripOffsets");
        ExifAttribute exifInterface$ExifAttribute1 = (ExifAttribute)hashMap0.get("StripByteCounts");
        if(exifInterface$ExifAttribute0 != null && exifInterface$ExifAttribute1 != null) {
            long[] arr_v = ExifInterface.Kkkkkkkkkkkkkkkkkkkkkkkkkk(exifInterface$ExifAttribute0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.alV));
            long[] arr_v1 = ExifInterface.Kkkkkkkkkkkkkkkkkkkkkkkkkk(exifInterface$ExifAttribute1.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.alV));
            if(arr_v == null) {
                Log.w("ExifInterface", "stripOffsets should not be null.");
                return;
            }
            if(arr_v1 == null) {
                Log.w("ExifInterface", "stripByteCounts should not be null.");
                return;
            }
            long v = 0L;
            for(int v1 = 0; v1 < arr_v1.length; ++v1) {
                v += arr_v1[v1];
            }
            byte[] arr_b = new byte[((int)v)];
            int v3 = 0;
            int v4 = 0;
            for(int v2 = 0; v2 < arr_v.length; ++v2) {
                int v5 = (int)arr_v[v2];
                int v6 = (int)arr_v1[v2];
                int v7 = v5 - v3;
                if(v7 < 0) {
                    Log.d("ExifInterface", "Invalid strip offset value");
                }
                exifInterface$ByteOrderedDataInputStream0.seek(((long)v7));
                byte[] arr_b1 = new byte[v6];
                exifInterface$ByteOrderedDataInputStream0.read(arr_b1);
                v3 = v3 + v7 + v6;
                System.arraycopy(arr_b1, 0, arr_b, v4, arr_b1.length);
                v4 += arr_b1.length;
            }
            this.alW = true;
            this.alZ = arr_b;
            this.alY = arr_b.length;
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InputStream inputStream0) throws IOException {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HashMap hashMap0) throws IOException {
    }

    private static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b) throws IOException {
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ByteOrderedDataOutputStream exifInterface$ByteOrderedDataOutputStream0, int v) throws IOException {
        int[] arr_v = new int[ExifInterface.ala.length];
        int[] arr_v1 = new int[ExifInterface.ala.length];
        ExifTag[] arr_exifInterface$ExifTag = ExifInterface.alb;
        for(int v1 = 0; v1 < arr_exifInterface$ExifTag.length; ++v1) {
            this.removeAttribute(arr_exifInterface$ExifTag[v1].name);
        }
        this.removeAttribute("JPEGInterchangeFormat");
        this.removeAttribute("JPEGInterchangeFormatLength");
        for(int v2 = 0; v2 < ExifInterface.ala.length; ++v2) {
            Object[] arr_object = this.alT[v2].entrySet().toArray();
            for(int v3 = 0; v3 < arr_object.length; ++v3) {
                Map.Entry map$Entry0 = (Map.Entry)arr_object[v3];
                if(map$Entry0.getValue() == null) {
                    this.alT[v2].remove(map$Entry0.getKey());
                }
            }
        }
        if(!this.alT[1].isEmpty()) {
            this.alT[0].put("ExifIFDPointer", ExifAttribute.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(0L, this.alV));
        }
        if(!this.alT[2].isEmpty()) {
            this.alT[0].put("GPSInfoIFDPointer", ExifAttribute.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(0L, this.alV));
        }
        if(!this.alT[3].isEmpty()) {
            this.alT[1].put("InteroperabilityIFDPointer", ExifAttribute.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(0L, this.alV));
        }
        if(this.alW) {
            this.alT[4].put("JPEGInterchangeFormat", ExifAttribute.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(0L, this.alV));
            this.alT[4].put("JPEGInterchangeFormatLength", ExifAttribute.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.alY, this.alV));
        }
        int v4 = 0;
        while(v4 < ExifInterface.ala.length) {
            Iterator iterator0 = this.alT[v4].entrySet().iterator();
            int v5 = 0;
            while(iterator0.hasNext()) {
                Object object0 = iterator0.next();
                int v6 = ((ExifAttribute)((Map.Entry)object0).getValue()).size();
                if(v6 <= 4) {
                    continue;
                }
                v5 += v6;
            }
            arr_v1[v4] += v5;
            ++v4;
        }
        int v8 = 8;
        for(int v7 = 0; v7 < ExifInterface.ala.length; ++v7) {
            if(!this.alT[v7].isEmpty()) {
                arr_v[v7] = v8;
                v8 += this.alT[v7].size() * 12 + 6 + arr_v1[v7];
            }
        }
        if(this.alW) {
            this.alT[4].put("JPEGInterchangeFormat", ExifAttribute.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v8, this.alV));
            this.alX = v + v8;
            v8 += this.alY;
        }
        if(!this.alT[1].isEmpty()) {
            this.alT[0].put("ExifIFDPointer", ExifAttribute.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_v[1], this.alV));
        }
        if(!this.alT[2].isEmpty()) {
            this.alT[0].put("GPSInfoIFDPointer", ExifAttribute.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_v[2], this.alV));
        }
        if(!this.alT[3].isEmpty()) {
            this.alT[1].put("InteroperabilityIFDPointer", ExifAttribute.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_v[3], this.alV));
        }
        exifInterface$ByteOrderedDataOutputStream0.H(v8 + 8);
        exifInterface$ByteOrderedDataOutputStream0.write(ExifInterface.alj);
        exifInterface$ByteOrderedDataOutputStream0.writeShort(((short)(this.alV == ByteOrder.BIG_ENDIAN ? 0x4D4D : 0x4949)));
        exifInterface$ByteOrderedDataOutputStream0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.alV);
        exifInterface$ByteOrderedDataOutputStream0.H(42);
        exifInterface$ByteOrderedDataOutputStream0.Wwwwwwwwwww(8L);
        int v9 = 0;
        while(v9 < ExifInterface.ala.length) {
            if(!this.alT[v9].isEmpty()) {
                exifInterface$ByteOrderedDataOutputStream0.H(this.alT[v9].size());
                int v10 = arr_v[v9] + 2 + this.alT[v9].size() * 12 + 4;
                Iterator iterator1 = this.alT[v9].entrySet().iterator();
            label_74:
                while(iterator1.hasNext()) {
                    Object object1 = iterator1.next();
                    int v11 = ((ExifTag)ExifInterface.alf[v9].get(((Map.Entry)object1).getKey())).number;
                    ExifAttribute exifInterface$ExifAttribute0 = (ExifAttribute)((Map.Entry)object1).getValue();
                    int v12 = exifInterface$ExifAttribute0.size();
                    exifInterface$ByteOrderedDataOutputStream0.H(v11);
                    exifInterface$ByteOrderedDataOutputStream0.H(exifInterface$ExifAttribute0.format);
                    exifInterface$ByteOrderedDataOutputStream0.writeInt(exifInterface$ExifAttribute0.numberOfComponents);
                    if(v12 > 4) {
                        exifInterface$ByteOrderedDataOutputStream0.Wwwwwwwwwww(((long)v10));
                        v10 += v12;
                        continue;
                    }
                    exifInterface$ByteOrderedDataOutputStream0.write(exifInterface$ExifAttribute0.bytes);
                    if(v12 >= 4) {
                        continue;
                    }
                    while(true) {
                        if(v12 >= 4) {
                            continue label_74;
                        }
                        exifInterface$ByteOrderedDataOutputStream0.writeByte(0);
                        ++v12;
                    }
                }
                if(v9 == 0 && !this.alT[4].isEmpty()) {
                    exifInterface$ByteOrderedDataOutputStream0.Wwwwwwwwwww(((long)arr_v[4]));
                }
                else {
                    exifInterface$ByteOrderedDataOutputStream0.Wwwwwwwwwww(0L);
                }
                for(Object object2: this.alT[v9].entrySet()) {
                    ExifAttribute exifInterface$ExifAttribute1 = (ExifAttribute)((Map.Entry)object2).getValue();
                    if(exifInterface$ExifAttribute1.bytes.length <= 4) {
                        continue;
                    }
                    exifInterface$ByteOrderedDataOutputStream0.write(exifInterface$ExifAttribute1.bytes, 0, exifInterface$ExifAttribute1.bytes.length);
                }
            }
            ++v9;
        }
        if(this.alW) {
            exifInterface$ByteOrderedDataOutputStream0.write(this.getThumbnailBytes());
        }
        exifInterface$ByteOrderedDataOutputStream0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ByteOrder.BIG_ENDIAN);
        return v8 + 8;
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BufferedInputStream bufferedInputStream0) throws IOException {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ByteOrderedDataInputStream exifInterface$ByteOrderedDataInputStream0) throws IOException {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ByteOrderedDataInputStream exifInterface$ByteOrderedDataInputStream0, int v) throws IOException {
        this.alV = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(exifInterface$ByteOrderedDataInputStream0);
        exifInterface$ByteOrderedDataInputStream0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.alV);
        int v1 = exifInterface$ByteOrderedDataInputStream0.readUnsignedShort();
        switch(this.alS) {
            case 7: 
            case 10: {
                break;
            }
            default: {
                if(v1 != 42) {
                    throw new IOException("Invalid start code: " + Integer.toHexString(v1));
                }
            }
        }
        int v2 = exifInterface$ByteOrderedDataInputStream0.readInt();
        if(v2 >= 8 && v2 < v) {
            if(v2 - 8 > 0 && exifInterface$ByteOrderedDataInputStream0.skipBytes(v2 - 8) != v2 - 8) {
                throw new IOException("Couldn\'t jump to first Ifd: " + (v2 - 8));
            }
            return;
        }
        throw new IOException("Invalid first Ifd offset: " + v2);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ByteOrderedDataInputStream exifInterface$ByteOrderedDataInputStream0, int v, int v1) throws IOException {
        int v4;
        exifInterface$ByteOrderedDataInputStream0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ByteOrder.BIG_ENDIAN);
        exifInterface$ByteOrderedDataInputStream0.seek(((long)v));
        int v2 = exifInterface$ByteOrderedDataInputStream0.readByte();
        if(v2 == -1) {
            if(exifInterface$ByteOrderedDataInputStream0.readByte() == -40) {
                int v3 = v + 2;
                while(true) {
                label_6:
                    v4 = exifInterface$ByteOrderedDataInputStream0.readByte();
                    if(v4 != -1) {
                        throw new IOException("Invalid marker:" + Integer.toHexString(v4 & 0xFF));
                    }
                    int v5 = exifInterface$ByteOrderedDataInputStream0.readByte();
                    switch(v5) {
                        case -39: 
                        case -38: {
                            break;
                        }
                        default: {
                            int v6 = exifInterface$ByteOrderedDataInputStream0.readUnsignedShort() - 2;
                            int v7 = v3 + 4;
                            if(v6 >= 0) {
                                switch(v5) {
                                    case 0xFFFFFFC0: 
                                    case 0xFFFFFFC1: 
                                    case -62: 
                                    case -61: 
                                    case -59: 
                                    case -58: 
                                    case -57: 
                                    case -55: 
                                    case -54: 
                                    case -53: 
                                    case -51: 
                                    case -50: 
                                    case -49: {
                                        goto label_15;
                                    }
                                    case 0xFFFFFFE1: {
                                        goto label_21;
                                    }
                                    case -2: {
                                        goto label_37;
                                    }
                                }
                                goto label_43;
                            label_15:
                                if(exifInterface$ByteOrderedDataInputStream0.skipBytes(1) == 1) {
                                    this.alT[v1].put("ImageLength", ExifAttribute.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(exifInterface$ByteOrderedDataInputStream0.readUnsignedShort(), this.alV));
                                    this.alT[v1].put("ImageWidth", ExifAttribute.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(exifInterface$ByteOrderedDataInputStream0.readUnsignedShort(), this.alV));
                                    v6 += -5;
                                    goto label_43;
                                }
                                throw new IOException("Invalid SOFx");
                            label_21:
                                if(v6 < 6) {
                                    goto label_43;
                                }
                                byte[] arr_b = new byte[6];
                                if(exifInterface$ByteOrderedDataInputStream0.read(arr_b) == 6) {
                                    v7 += 6;
                                    v6 += -6;
                                    if(!Arrays.equals(arr_b, ExifInterface.alj)) {
                                        goto label_43;
                                    }
                                    if(v6 > 0) {
                                        this.amb = v7;
                                        byte[] arr_b1 = new byte[v6];
                                        if(exifInterface$ByteOrderedDataInputStream0.read(arr_b1) == v6) {
                                            v7 += v6;
                                            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_b1, v1);
                                            goto label_41;
                                        }
                                        throw new IOException("Invalid exif");
                                    }
                                    throw new IOException("Invalid exif");
                                }
                                throw new IOException("Invalid exif");
                            label_37:
                                byte[] arr_b2 = new byte[v6];
                                if(exifInterface$ByteOrderedDataInputStream0.read(arr_b2) == v6) {
                                    if(this.getAttribute("UserComment") == null) {
                                        this.alT[1].put("UserComment", ExifAttribute.Kkkk(new String(arr_b2, ExifInterface.ali)));
                                    }
                                label_41:
                                    v6 = 0;
                                label_43:
                                    if(v6 >= 0) {
                                        if(exifInterface$ByteOrderedDataInputStream0.skipBytes(v6) == v6) {
                                            v3 = v7 + v6;
                                            goto label_6;
                                        }
                                        throw new IOException("Invalid JPEG segment");
                                    }
                                    throw new IOException("Invalid length");
                                }
                                throw new IOException("Invalid exif");
                            }
                            throw new IOException("Invalid length");
                        }
                    }
                    exifInterface$ByteOrderedDataInputStream0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.alV);
                    return;
                }
                throw new IOException("Invalid marker:" + Integer.toHexString(v4 & 0xFF));
            }
            throw new IOException("Invalid marker: ff");
        }
        throw new IOException("Invalid marker: " + Integer.toHexString(v2 & 0xFF));
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ByteOrderedDataInputStream exifInterface$ByteOrderedDataInputStream0, HashMap hashMap0) throws IOException {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InputStream inputStream0) throws IOException {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InputStream inputStream0, OutputStream outputStream0) throws IOException {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, int v) throws IOException {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, ExifAttribute exifInterface$ExifAttribute0) {
        boolean z = false;
        for(int v = 0; v < ExifInterface.ala.length; ++v) {
            if(this.alT[v].containsKey(s)) {
                this.alT[v].put(s, exifInterface$ExifAttribute0);
                z = true;
            }
        }
        return z;
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HashMap hashMap0) throws IOException {
        ExifAttribute exifInterface$ExifAttribute0 = (ExifAttribute)hashMap0.get("BitsPerSample");
        if(exifInterface$ExifAttribute0 != null) {
            int[] arr_v = (int[])exifInterface$ExifAttribute0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.alV);
            if(Arrays.equals(ExifInterface.ajN, arr_v)) {
                return true;
            }
            if(this.alS == 3) {
                ExifAttribute exifInterface$ExifAttribute1 = (ExifAttribute)hashMap0.get("PhotometricInterpretation");
                if(exifInterface$ExifAttribute1 != null) {
                    int v = exifInterface$ExifAttribute1.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.alV);
                    return v == 1 && (Arrays.equals(arr_v, ExifInterface.ajP)) || v == 6 && (Arrays.equals(arr_v, ExifInterface.ajN));
                }
            }
        }
        return false;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double f, double f1) {
    }

    private static void closeQuietly(Closeable closeable0) {
        if(closeable0 != null) {
            try {
                closeable0.close();
                return;
            }
            catch(RuntimeException runtimeException0) {
                throw runtimeException0;
            }
            catch(Exception unused_ex) {
                return;
            }
        }
    }

    public double getAltitude(double f) {
    }

    public String getAttribute(String s) {
    }

    public double getAttributeDouble(String s, double f) {
    }

    public int getAttributeInt(String s, int v) {
    }

    @Deprecated
    public boolean getLatLong(float[] arr_f) {
        double[] arr_f1 = this.jF();
        if(arr_f1 == null) {
            return false;
        }
        arr_f[0] = (float)arr_f1[0];
        arr_f[1] = (float)arr_f1[1];
        return true;
    }

    public byte[] getThumbnail() {
    }

    public Bitmap getThumbnailBitmap() {
    }

    public byte[] getThumbnailBytes() {
    }

    public long[] getThumbnailRange() {
    }

    public boolean hasThumbnail() {
    }

    public boolean isThumbnailCompressed() {
        switch(this.ama) {
            case 6: 
            case 7: {
                return true;
            }
            default: {
                return false;
            }
        }
    }

    public void jA() {
    }

    public void jB() {
    }

    public boolean jC() {
    }

    public int jD() {
    }

    private void jE() {
    }

    public double[] jF() {
    }

    public long jG() {
    }

    public long jH() {
    }

    private void jI() {
        String s = this.getAttribute("DateTimeOriginal");
        if(s != null && this.getAttribute("DateTime") == null) {
            this.alT[0].put("DateTime", ExifAttribute.Kkkk(s));
        }
        if(this.getAttribute("ImageWidth") == null) {
            this.alT[0].put("ImageWidth", ExifAttribute.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(0L, this.alV));
        }
        if(this.getAttribute("ImageLength") == null) {
            this.alT[0].put("ImageLength", ExifAttribute.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(0L, this.alV));
        }
        if(this.getAttribute("Orientation") == null) {
            this.alT[0].put("Orientation", ExifAttribute.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(0L, this.alV));
        }
        if(this.getAttribute("LightSource") == null) {
            this.alT[1].put("LightSource", ExifAttribute.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(0L, this.alV));
        }
    }

    public void jz() {
    }

    private void removeAttribute(String s) {
    }

    public void saveAttributes() throws IOException {
    }

    public void setAltitude(double f) {
    }

    public void setAttribute(String s, String s1) {
        int v1;
        String s2 = s1;
        String s3 = "ISOSpeedRatings".equals(s) ? "PhotographicSensitivity" : s;
        if(s2 != null && (ExifInterface.alg.contains(s3))) {
            if(s3.equals("GPSTimeStamp")) {
                Matcher matcher0 = ExifInterface.ami.matcher(s2);
                if(!matcher0.find()) {
                    Log.w("ExifInterface", "Invalid value for " + s3 + " : " + s2);
                    return;
                }
                s2 = Integer.parseInt(matcher0.group(1)) + "/1," + Integer.parseInt(matcher0.group(2)) + "/1," + Integer.parseInt(matcher0.group(3)) + "/1";
            }
            else {
                try {
                    s2 = new Rational(Double.parseDouble(s1)).toString();
                }
                catch(NumberFormatException unused_ex) {
                    Log.w("ExifInterface", "Invalid value for " + s3 + " : " + s2);
                    return;
                }
            }
        }
        int v = 0;
        while(v < ExifInterface.ala.length) {
            if(v != 4 || (this.alW)) {
                ExifTag exifInterface$ExifTag0 = (ExifTag)ExifInterface.alf[v].get(s3);
                if(exifInterface$ExifTag0 != null) {
                    if(s2 == null) {
                        this.alT[v].remove(s3);
                    }
                    else {
                        Pair pair0 = ExifInterface.Kkkkkk(s2);
                        if(exifInterface$ExifTag0.aml != ((int)(((Integer)pair0.first))) && exifInterface$ExifTag0.aml != ((int)(((Integer)pair0.second)))) {
                            if(exifInterface$ExifTag0.amm != -1 && (exifInterface$ExifTag0.amm == ((int)(((Integer)pair0.first))) || exifInterface$ExifTag0.amm == ((int)(((Integer)pair0.second))))) {
                                v1 = exifInterface$ExifTag0.amm;
                                goto label_49;
                            }
                            if(exifInterface$ExifTag0.aml != 1) {
                                switch(exifInterface$ExifTag0.aml) {
                                    case 2: 
                                    case 7: {
                                        v1 = exifInterface$ExifTag0.aml;
                                        goto label_49;
                                    }
                                }
                                StringBuilder stringBuilder0 = new StringBuilder();
                                stringBuilder0.append("Given tag (");
                                stringBuilder0.append(s3);
                                stringBuilder0.append(") value didn\'t match with one of expected ");
                                stringBuilder0.append("formats: ");
                                stringBuilder0.append(ExifInterface.akD[exifInterface$ExifTag0.aml]);
                                String s4 = "";
                                stringBuilder0.append((exifInterface$ExifTag0.amm == -1 ? "" : ", " + ExifInterface.akD[exifInterface$ExifTag0.amm]));
                                stringBuilder0.append(" (guess: ");
                                stringBuilder0.append(ExifInterface.akD[((int)(((Integer)pair0.first)))]);
                                if(((int)(((Integer)pair0.second))) != -1) {
                                    s4 = ", " + ExifInterface.akD[((int)(((Integer)pair0.second)))];
                                }
                                stringBuilder0.append(s4);
                                stringBuilder0.append(")");
                                Log.w("ExifInterface", stringBuilder0.toString());
                                goto label_112;
                            }
                            v1 = exifInterface$ExifTag0.aml;
                            goto label_49;
                        }
                        else {
                            v1 = exifInterface$ExifTag0.aml;
                        label_49:
                            switch(v1) {
                                case 1: {
                                    this.alT[v].put(s3, ExifAttribute.Kkkkk(s2));
                                    break;
                                }
                                case 3: {
                                    String[] arr_s = s2.split(",", -1);
                                    int[] arr_v = new int[arr_s.length];
                                    for(int v2 = 0; v2 < arr_s.length; ++v2) {
                                        arr_v[v2] = Integer.parseInt(arr_s[v2]);
                                    }
                                    this.alT[v].put(s3, ExifAttribute.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_v, this.alV));
                                    break;
                                }
                                case 4: {
                                    String[] arr_s1 = s2.split(",", -1);
                                    long[] arr_v1 = new long[arr_s1.length];
                                    for(int v3 = 0; v3 < arr_s1.length; ++v3) {
                                        arr_v1[v3] = Long.parseLong(arr_s1[v3]);
                                    }
                                    this.alT[v].put(s3, ExifAttribute.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_v1, this.alV));
                                    break;
                                }
                                case 5: {
                                    String[] arr_s2 = s2.split(",", -1);
                                    Rational[] arr_exifInterface$Rational = new Rational[arr_s2.length];
                                    for(int v4 = 0; v4 < arr_s2.length; ++v4) {
                                        String[] arr_s3 = arr_s2[v4].split("/", -1);
                                        arr_exifInterface$Rational[v4] = new Rational(((long)Double.parseDouble(arr_s3[0])), ((long)Double.parseDouble(arr_s3[1])));
                                    }
                                    this.alT[v].put(s3, ExifAttribute.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_exifInterface$Rational, this.alV));
                                    break;
                                }
                                case 2: 
                                case 7: {
                                    this.alT[v].put(s3, ExifAttribute.Kkkk(s2));
                                    break;
                                }
                                case 9: {
                                    String[] arr_s4 = s2.split(",", -1);
                                    int[] arr_v2 = new int[arr_s4.length];
                                    for(int v5 = 0; v5 < arr_s4.length; ++v5) {
                                        arr_v2[v5] = Integer.parseInt(arr_s4[v5]);
                                    }
                                    this.alT[v].put(s3, ExifAttribute.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_v2, this.alV));
                                    break;
                                }
                                case 10: {
                                    String[] arr_s5 = s2.split(",", -1);
                                    Rational[] arr_exifInterface$Rational1 = new Rational[arr_s5.length];
                                    for(int v6 = 0; v6 < arr_s5.length; ++v6) {
                                        String[] arr_s6 = arr_s5[v6].split("/", -1);
                                        arr_exifInterface$Rational1[v6] = new Rational(((long)Double.parseDouble(arr_s6[0])), ((long)Double.parseDouble(arr_s6[1])));
                                    }
                                    this.alT[v].put(s3, ExifAttribute.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_exifInterface$Rational1, this.alV));
                                    break;
                                }
                                case 12: {
                                    String[] arr_s7 = s2.split(",", -1);
                                    double[] arr_f = new double[arr_s7.length];
                                    for(int v7 = 0; v7 < arr_s7.length; ++v7) {
                                        arr_f[v7] = Double.parseDouble(arr_s7[v7]);
                                    }
                                    this.alT[v].put(s3, ExifAttribute.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_f, this.alV));
                                    break;
                                }
                                default: {
                                    Log.w("ExifInterface", "Data format isn\'t one of expected formats: " + v1);
                                }
                            }
                        }
                    }
                }
            }
        label_112:
            ++v;
        }
    }
}


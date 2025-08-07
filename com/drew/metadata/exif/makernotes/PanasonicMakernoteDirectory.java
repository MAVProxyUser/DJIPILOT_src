package com.drew.metadata.exif.makernotes;

import com.drew.metadata.Age;
import com.drew.metadata.Directory;
import com.drew.metadata.Face;
import java.util.HashMap;

public class PanasonicMakernoteDirectory extends Directory {
    public static final int hAD;
    public static final int hAJ;
    public static final int hAN;
    public static final int hAT;
    public static final int hAU;
    public static final int hAV;
    public static final int hAb;
    public static final int hAo;
    public static final int hAw;
    public static final int hBl;
    public static final int hCo;
    public static final int hEA;
    public static final int hED;
    public static final int hEJ;
    public static final int hJF;
    public static final int hJG;
    public static final int hJH;
    public static final int hJI;
    public static final int hJJ;
    public static final int hJK;
    public static final int hJL;
    public static final int hJM;
    public static final int hJN;
    public static final int hJO;
    public static final int hJP;
    public static final int hJQ;
    public static final int hJR;
    public static final int hJS;
    public static final int hJT;
    public static final int hJU;
    public static final int hJV;
    public static final int hJW;
    public static final int hJX;
    public static final int hJY;
    public static final int hJZ;
    public static final int hKA;
    public static final int hKB;
    public static final int hKC;
    public static final int hKD;
    public static final int hKE;
    public static final int hKF;
    public static final int hKG;
    public static final int hKH;
    public static final int hKI;
    public static final int hKJ;
    public static final int hKK;
    public static final int hKL;
    public static final int hKM;
    public static final int hKN;
    public static final int hKO;
    public static final int hKP;
    public static final int hKQ;
    public static final int hKR;
    public static final int hKS;
    public static final int hKT;
    public static final int hKa;
    public static final int hKb;
    public static final int hKc;
    public static final int hKd;
    public static final int hKe;
    public static final int hKf;
    public static final int hKg;
    public static final int hKh;
    public static final int hKi;
    public static final int hKj;
    public static final int hKk;
    public static final int hKl;
    public static final int hKm;
    public static final int hKn;
    public static final int hKo;
    public static final int hKp;
    public static final int hKq;
    public static final int hKr;
    public static final int hKs;
    public static final int hKt;
    public static final int hKu;
    public static final int hKv;
    public static final int hKw;
    public static final int hKx;
    public static final int hKy;
    public static final int hKz;
    protected static final HashMap hrp;
    public static final int htb;
    public static final int hto;
    public static final int huj;
    public static final int huk;
    public static final int hul;
    public static final int huu;
    public static final int huw;
    public static final int hyP;
    public static final int hyR;
    public static final int hyh;
    public static final int hyp;
    public static final int hyx;
    public static final int hzE;
    public static final int hzI;
    public static final int hzL;
    public static final int hzS;
    public static final int hzX;

    static {
        PanasonicMakernoteDirectory.hrp = new HashMap();
        PanasonicMakernoteDirectory.hrp.put(Integer.valueOf(1), "Quality Mode");
        PanasonicMakernoteDirectory.hrp.put(Integer.valueOf(2), "Version");
        PanasonicMakernoteDirectory.hrp.put(Integer.valueOf(3), "White Balance");
        PanasonicMakernoteDirectory.hrp.put(Integer.valueOf(7), "Focus Mode");
        PanasonicMakernoteDirectory.hrp.put(Integer.valueOf(15), "AF Area Mode");
        PanasonicMakernoteDirectory.hrp.put(Integer.valueOf(26), "Image Stabilization");
        PanasonicMakernoteDirectory.hrp.put(Integer.valueOf(28), "Macro Mode");
        PanasonicMakernoteDirectory.hrp.put(Integer.valueOf(0x1F), "Record Mode");
        PanasonicMakernoteDirectory.hrp.put(Integer.valueOf(0x20), "Audio");
        PanasonicMakernoteDirectory.hrp.put(Integer.valueOf(37), "Internal Serial Number");
        PanasonicMakernoteDirectory.hrp.put(Integer.valueOf(33), "Unknown Data Dump");
        PanasonicMakernoteDirectory.hrp.put(Integer.valueOf(34), "Easy Mode");
        PanasonicMakernoteDirectory.hrp.put(Integer.valueOf(35), "White Balance Bias");
        PanasonicMakernoteDirectory.hrp.put(Integer.valueOf(36), "Flash Bias");
        PanasonicMakernoteDirectory.hrp.put(Integer.valueOf(38), "Exif Version");
        PanasonicMakernoteDirectory.hrp.put(Integer.valueOf(40), "Color Effect");
        PanasonicMakernoteDirectory.hrp.put(Integer.valueOf(41), "Camera Uptime");
        PanasonicMakernoteDirectory.hrp.put(Integer.valueOf(42), "Burst Mode");
        PanasonicMakernoteDirectory.hrp.put(Integer.valueOf(43), "Sequence Number");
        PanasonicMakernoteDirectory.hrp.put(Integer.valueOf(44), "Contrast Mode");
        PanasonicMakernoteDirectory.hrp.put(Integer.valueOf(45), "Noise Reduction");
        PanasonicMakernoteDirectory.hrp.put(Integer.valueOf(46), "Self Timer");
        PanasonicMakernoteDirectory.hrp.put(Integer.valueOf(0x30), "Rotation");
        PanasonicMakernoteDirectory.hrp.put(Integer.valueOf(49), "AF Assist Lamp");
        PanasonicMakernoteDirectory.hrp.put(Integer.valueOf(50), "Color Mode");
        PanasonicMakernoteDirectory.hrp.put(Integer.valueOf(51), "Baby Age");
        PanasonicMakernoteDirectory.hrp.put(Integer.valueOf(52), "Optical Zoom Mode");
        PanasonicMakernoteDirectory.hrp.put(Integer.valueOf(53), "Conversion Lens");
        PanasonicMakernoteDirectory.hrp.put(Integer.valueOf(54), "Travel Day");
        PanasonicMakernoteDirectory.hrp.put(Integer.valueOf(57), "Contrast");
        PanasonicMakernoteDirectory.hrp.put(Integer.valueOf(58), "World Time Location");
        PanasonicMakernoteDirectory.hrp.put(Integer.valueOf(59), "Text Stamp");
        PanasonicMakernoteDirectory.hrp.put(Integer.valueOf(60), "Program ISO");
        PanasonicMakernoteDirectory.hrp.put(Integer.valueOf(61), "Advanced Scene Mode");
        PanasonicMakernoteDirectory.hrp.put(Integer.valueOf(0xE00), "Print Image Matching (PIM) Info");
        PanasonicMakernoteDirectory.hrp.put(Integer.valueOf(0x3F), "Number of Detected Faces");
        PanasonicMakernoteDirectory.hrp.put(Integer.valueOf(0x40), "Saturation");
        PanasonicMakernoteDirectory.hrp.put(Integer.valueOf(65), "Sharpness");
        PanasonicMakernoteDirectory.hrp.put(Integer.valueOf(66), "Film Mode");
        PanasonicMakernoteDirectory.hrp.put(Integer.valueOf(68), "Color Temp Kelvin");
        PanasonicMakernoteDirectory.hrp.put(Integer.valueOf(69), "Bracket Settings");
        PanasonicMakernoteDirectory.hrp.put(Integer.valueOf(70), "White Balance Adjust (AB)");
        PanasonicMakernoteDirectory.hrp.put(Integer.valueOf(71), "White Balance Adjust (GM)");
        PanasonicMakernoteDirectory.hrp.put(Integer.valueOf(72), "Flash Curtain");
        PanasonicMakernoteDirectory.hrp.put(Integer.valueOf(73), "Long Exposure Noise Reduction");
        PanasonicMakernoteDirectory.hrp.put(Integer.valueOf(75), "Panasonic Image Width");
        PanasonicMakernoteDirectory.hrp.put(Integer.valueOf(76), "Panasonic Image Height");
        PanasonicMakernoteDirectory.hrp.put(Integer.valueOf(77), "Af Point Position");
        PanasonicMakernoteDirectory.hrp.put(Integer.valueOf(78), "Face Detection Info");
        PanasonicMakernoteDirectory.hrp.put(Integer.valueOf(81), "Lens Type");
        PanasonicMakernoteDirectory.hrp.put(Integer.valueOf(82), "Lens Serial Number");
        PanasonicMakernoteDirectory.hrp.put(Integer.valueOf(83), "Accessory Type");
        PanasonicMakernoteDirectory.hrp.put(Integer.valueOf(84), "Accessory Serial Number");
        PanasonicMakernoteDirectory.hrp.put(Integer.valueOf(89), "Transform");
        PanasonicMakernoteDirectory.hrp.put(Integer.valueOf(93), "Intelligent Exposure");
        PanasonicMakernoteDirectory.hrp.put(Integer.valueOf(0x60), "Lens Firmware Version");
        PanasonicMakernoteDirectory.hrp.put(Integer.valueOf(97), "Face Recognition Info");
        PanasonicMakernoteDirectory.hrp.put(Integer.valueOf(98), "Flash Warning");
        PanasonicMakernoteDirectory.hrp.put(Integer.valueOf(99), "Recognized Face Flags");
        PanasonicMakernoteDirectory.hrp.put(Integer.valueOf(101), "Title");
        PanasonicMakernoteDirectory.hrp.put(Integer.valueOf(102), "Baby Name");
        PanasonicMakernoteDirectory.hrp.put(Integer.valueOf(103), "Location");
        PanasonicMakernoteDirectory.hrp.put(Integer.valueOf(105), "Country");
        PanasonicMakernoteDirectory.hrp.put(Integer.valueOf(107), "State");
        PanasonicMakernoteDirectory.hrp.put(Integer.valueOf(109), "City");
        PanasonicMakernoteDirectory.hrp.put(Integer.valueOf(0x6F), "Landmark");
        PanasonicMakernoteDirectory.hrp.put(Integer.valueOf(0x70), "Intelligent Resolution");
        PanasonicMakernoteDirectory.hrp.put(Integer.valueOf(0x77), "Burst Speed");
        PanasonicMakernoteDirectory.hrp.put(Integer.valueOf(0x79), "Intelligent D-Range");
        PanasonicMakernoteDirectory.hrp.put(Integer.valueOf(0x7C), "Clear Retouch");
        PanasonicMakernoteDirectory.hrp.put(Integer.valueOf(0x80), "City 2");
        PanasonicMakernoteDirectory.hrp.put(Integer.valueOf(0x89), "Photo Style");
        PanasonicMakernoteDirectory.hrp.put(Integer.valueOf(0x8A), "Shading Compensation");
        PanasonicMakernoteDirectory.hrp.put(Integer.valueOf(140), "Accelerometer Z");
        PanasonicMakernoteDirectory.hrp.put(Integer.valueOf(0x8D), "Accelerometer X");
        PanasonicMakernoteDirectory.hrp.put(Integer.valueOf(0x8E), "Accelerometer Y");
        PanasonicMakernoteDirectory.hrp.put(Integer.valueOf(0x8F), "Camera Orientation");
        PanasonicMakernoteDirectory.hrp.put(Integer.valueOf(0x90), "Roll Angle");
        PanasonicMakernoteDirectory.hrp.put(Integer.valueOf(0x91), "Pitch Angle");
        PanasonicMakernoteDirectory.hrp.put(Integer.valueOf(0x93), "Sweep Panorama Direction");
        PanasonicMakernoteDirectory.hrp.put(Integer.valueOf(0x94), "Sweep Panorama Field Of View");
        PanasonicMakernoteDirectory.hrp.put(Integer.valueOf(150), "Timer Recording");
        PanasonicMakernoteDirectory.hrp.put(Integer.valueOf(0x9D), "Internal ND Filter");
        PanasonicMakernoteDirectory.hrp.put(Integer.valueOf(0x9E), "HDR");
        PanasonicMakernoteDirectory.hrp.put(Integer.valueOf(0x9F), "Shutter Type");
        PanasonicMakernoteDirectory.hrp.put(Integer.valueOf(0xA3), "Clear Retouch Value");
        PanasonicMakernoteDirectory.hrp.put(Integer.valueOf(0xAB), "Touch AE");
        PanasonicMakernoteDirectory.hrp.put(Integer.valueOf(0x8000), "Makernote Version");
        PanasonicMakernoteDirectory.hrp.put(Integer.valueOf(0x8001), "Scene Mode");
        PanasonicMakernoteDirectory.hrp.put(Integer.valueOf(0x8004), "White Balance (Red)");
        PanasonicMakernoteDirectory.hrp.put(Integer.valueOf(0x8005), "White Balance (Green)");
        PanasonicMakernoteDirectory.hrp.put(Integer.valueOf(0x8006), "White Balance (Blue)");
        PanasonicMakernoteDirectory.hrp.put(Integer.valueOf(0x8007), "Flash Fired");
        PanasonicMakernoteDirectory.hrp.put(Integer.valueOf(62), "Text Stamp 1");
        PanasonicMakernoteDirectory.hrp.put(Integer.valueOf(0x8008), "Text Stamp 2");
        PanasonicMakernoteDirectory.hrp.put(Integer.valueOf(0x8009), "Text Stamp 3");
        PanasonicMakernoteDirectory.hrp.put(Integer.valueOf(0x8010), "Baby Age 1");
        PanasonicMakernoteDirectory.hrp.put(Integer.valueOf(0x8012), "Transform 1");
    }

    public Age Ag(int v) {
    }

    @Override  // com.drew.metadata.Directory
    public HashMap cdd() {
    }

    public Face[] ckP() {
    }

    public Face[] ckQ() {
    }

    @Override  // com.drew.metadata.Directory
    public String getName() {
    }
}


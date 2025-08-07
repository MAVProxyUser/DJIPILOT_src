package com.google.android.exoplayer.extractor.mp4;

import android.util.Pair;
import com.google.android.exoplayer.MediaFormat;
import com.google.android.exoplayer.ParserException;
import com.google.android.exoplayer.extractor.GaplessInfo;
import com.google.android.exoplayer.util.NalUnitUtil;
import com.google.android.exoplayer.util.ParsableByteArray;
import com.google.android.exoplayer.util.Util;
import java.util.Collections;
import java.util.List;

final class AtomParsers {
    static final class AvcCData {
        public final List initializationData;
        public final int nalUnitLengthFieldLength;
        public final float pixelWidthAspectRatio;

        public AvcCData(List list0, int v, float f) {
        }
    }

    static final class StsdData {
        public MediaFormat mediaFormat;
        public int nalUnitLengthFieldLength;
        public final TrackEncryptionBox[] trackEncryptionBoxes;

        public StsdData(int v) {
            this.trackEncryptionBoxes = new TrackEncryptionBox[v];
            this.nalUnitLengthFieldLength = -1;
        }
    }

    static final class TkhdData {
        private final long duration;
        private final int id;
        private final int rotationDegrees;

        public TkhdData(int v, long v1, int v2) {
        }
    }

    private static int findEsdsPosition(ParsableByteArray parsableByteArray0, int v, int v1) {
    }

    private static void parseAudioSampleEntry(ParsableByteArray parsableByteArray0, int v, int v1, int v2, int v3, long v4, String s, boolean z, StsdData atomParsers$StsdData0, int v5) {
    }

    private static AvcCData parseAvcCFromParent(ParsableByteArray parsableByteArray0, int v) {
    }

    private static Pair parseEdts(ContainerAtom atom$ContainerAtom0) {
    }

    private static Pair parseEsdsFromParent(ParsableByteArray parsableByteArray0, int v) {
    }

    private static int parseExpandableClassSize(ParsableByteArray parsableByteArray0) {
    }

    private static int parseHdlr(ParsableByteArray parsableByteArray0) {
    }

    private static Pair parseHvcCFromParent(ParsableByteArray parsableByteArray0, int v) {
        parsableByteArray0.setPosition(v + 29);
        int v1 = parsableByteArray0.readUnsignedByte() & 3;
        int v2 = parsableByteArray0.readUnsignedByte();
        int v3 = parsableByteArray0.getPosition();
        int v4 = 0;
        int v5;
        for(v5 = 0; v4 < v2; v5 = v7) {
            parsableByteArray0.skipBytes(1);
            int v6 = parsableByteArray0.readUnsignedShort();
            int v7 = v5;
            for(int v8 = 0; v8 < v6; ++v8) {
                int v9 = parsableByteArray0.readUnsignedShort();
                v7 += v9 + 4;
                parsableByteArray0.skipBytes(v9);
            }
            ++v4;
        }
        parsableByteArray0.setPosition(v3);
        byte[] arr_b = new byte[v5];
        int v10 = 0;
        for(int v11 = 0; v10 < v2; v11 = v13) {
            parsableByteArray0.skipBytes(1);
            int v12 = parsableByteArray0.readUnsignedShort();
            int v13 = v11;
            for(int v14 = 0; v14 < v12; ++v14) {
                int v15 = parsableByteArray0.readUnsignedShort();
                System.arraycopy(NalUnitUtil.NAL_START_CODE, 0, arr_b, v13, NalUnitUtil.NAL_START_CODE.length);
                System.arraycopy(parsableByteArray0.data, parsableByteArray0.getPosition(), arr_b, v13 + NalUnitUtil.NAL_START_CODE.length, v15);
                v13 = v13 + NalUnitUtil.NAL_START_CODE.length + v15;
                parsableByteArray0.skipBytes(v15);
            }
            ++v10;
        }
        return v5 == 0 ? Pair.create(null, Integer.valueOf(v1 + 1)) : Pair.create(Collections.singletonList(arr_b), Integer.valueOf(v1 + 1));
    }

    private static GaplessInfo parseIlst(ParsableByteArray parsableByteArray0) {
    }

    private static Pair parseMdhd(ParsableByteArray parsableByteArray0) {
    }

    private static GaplessInfo parseMetaAtom(ParsableByteArray parsableByteArray0) {
    }

    private static long parseMvhd(ParsableByteArray parsableByteArray0) {
    }

    private static float parsePaspFromParent(ParsableByteArray parsableByteArray0, int v) {
    }

    private static TrackEncryptionBox parseSchiFromParent(ParsableByteArray parsableByteArray0, int v, int v1) {
        for(int v2 = v + 8; v2 - v < v1; v2 += v3) {
            parsableByteArray0.setPosition(v2);
            int v3 = parsableByteArray0.readInt();
            if(parsableByteArray0.readInt() == Atom.TYPE_tenc) {
                parsableByteArray0.skipBytes(4);
                int v4 = parsableByteArray0.readInt();
                byte[] arr_b = new byte[16];
                parsableByteArray0.readBytes(arr_b, 0, 16);
                return new TrackEncryptionBox(v4 >> 8 == 1, v4 & 0xFF, arr_b);
            }
        }
        return null;
    }

    private static TrackEncryptionBox parseSinfFromParent(ParsableByteArray parsableByteArray0, int v, int v1) {
    }

    public static TrackSampleTable parseStbl(Track track0, ContainerAtom atom$ContainerAtom0) throws ParserException {
    }

    private static StsdData parseStsd(ParsableByteArray parsableByteArray0, int v, long v1, int v2, String s, boolean z) {
    }

    private static TkhdData parseTkhd(ParsableByteArray parsableByteArray0) {
    }

    public static Track parseTrak(ContainerAtom atom$ContainerAtom0, LeafAtom atom$LeafAtom0, boolean z) {
        ContainerAtom atom$ContainerAtom1 = atom$ContainerAtom0.getContainerAtomOfType(Atom.TYPE_mdia);
        int v = AtomParsers.parseHdlr(atom$ContainerAtom1.getLeafAtomOfType(Atom.TYPE_hdlr).data);
        if(v != Track.TYPE_soun && v != Track.TYPE_vide && v != Track.TYPE_text && v != Track.TYPE_sbtl && v != Track.TYPE_subt) {
            return null;
        }
        TkhdData atomParsers$TkhdData0 = AtomParsers.parseTkhd(atom$ContainerAtom0.getLeafAtomOfType(Atom.TYPE_tkhd).data);
        long v1 = atomParsers$TkhdData0.duration;
        long v2 = AtomParsers.parseMvhd(atom$LeafAtom0.data);
        long v3 = v1 == -1L ? -1L : Util.scaleLargeTimestamp(v1, 1000000L, v2);
        ContainerAtom atom$ContainerAtom2 = atom$ContainerAtom1.getContainerAtomOfType(Atom.TYPE_minf).getContainerAtomOfType(Atom.TYPE_stbl);
        Pair pair0 = AtomParsers.parseMdhd(atom$ContainerAtom1.getLeafAtomOfType(Atom.TYPE_mdhd).data);
        StsdData atomParsers$StsdData0 = AtomParsers.parseStsd(atom$ContainerAtom2.getLeafAtomOfType(Atom.TYPE_stsd).data, atomParsers$TkhdData0.id, v3, atomParsers$TkhdData0.rotationDegrees, ((String)pair0.second), z);
        Pair pair1 = AtomParsers.parseEdts(atom$ContainerAtom0.getContainerAtomOfType(Atom.TYPE_edts));
        return atomParsers$StsdData0.mediaFormat == null ? null : new Track(atomParsers$TkhdData0.id, v, ((long)(((Long)pair0.first))), v2, v3, atomParsers$StsdData0.mediaFormat, atomParsers$StsdData0.trackEncryptionBoxes, atomParsers$StsdData0.nalUnitLengthFieldLength, ((long[])pair1.first), ((long[])pair1.second));
    }

    public static GaplessInfo parseUdta(LeafAtom atom$LeafAtom0, boolean z) {
        if(z) {
            return null;
        }
        ParsableByteArray parsableByteArray0 = atom$LeafAtom0.data;
        parsableByteArray0.setPosition(8);
        while(parsableByteArray0.bytesLeft() >= 8) {
            int v = parsableByteArray0.readInt();
            if(parsableByteArray0.readInt() == Atom.TYPE_meta) {
                parsableByteArray0.setPosition(parsableByteArray0.getPosition() - 8);
                parsableByteArray0.setLimit(parsableByteArray0.getPosition() + v);
                return AtomParsers.parseMetaAtom(parsableByteArray0);
            }
            parsableByteArray0.skipBytes(v - 8);
        }
        return null;
    }

    private static void parseVideoSampleEntry(ParsableByteArray parsableByteArray0, int v, int v1, int v2, long v3, int v4, StsdData atomParsers$StsdData0, int v5) {
    }
}


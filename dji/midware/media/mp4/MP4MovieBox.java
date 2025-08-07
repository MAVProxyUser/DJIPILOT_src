package dji.midware.media.mp4;

import android.util.Log;

public class MP4MovieBox extends MP4Box {
    public class Movie_Header_Box extends MP4Box {
        public int duration;
        public byte[] flags;
        public byte[] jeR;
        public int kVB;
        public int kVC;
        public double kVJ;
        public short kVK;
        public byte[] kVL;
        public byte[] kVM;
        public int kVN;
        final MP4MovieBox kVO;
        public final MP4BoxType kVo;
        public int kVw;
        public final int length;
        public byte version;

        public Movie_Header_Box() {
            this.kVo = MP4BoxType.mvhd;
            this.length = 108;
            this.flags = new byte[3];
            this.jeR = new byte[10];
            this.kVL = new byte[36];
            this.kVM = new byte[24];
        }

        @Override  // dji.midware.media.mp4.MP4Box
        public boolean Wwwwwwwwww(byte[] arr_b, int v) {
        }
    }

    public class Track_Box extends MP4Box {
        public class Media_Box extends MP4Box {
            public class Media_Information_Box extends MP4Box {
                public class Sample_Table_Box extends MP4Box {
                    public class Chunk_Offset_Box extends MP4Box {
                        public byte[] flags;
                        public final MP4BoxType kVo;
                        public int kWi;
                        public int[] kWj;
                        final Sample_Table_Box kWk;
                        public byte version;

                        public Chunk_Offset_Box(Sample_Table_Box mP4MovieBox$Track_Box$Media_Box$Media_Information_Box$Sample_Table_Box0) {
                        }

                        @Override  // dji.midware.media.mp4.MP4Box
                        public boolean Wwwwwwwwww(byte[] arr_b, int v) {
                        }
                    }

                    public class Sample_Description_Box extends MP4Box {
                        public class AVC_Sample_Entrty extends MP4Box {
                            public class AVC_Decoder_Configuration_Record extends MP4Box {
                                public byte[] kPh;
                                public byte[] kPi;
                                public final MP4BoxType kVo;
                                final AVC_Sample_Entrty kWq;

                                public AVC_Decoder_Configuration_Record(AVC_Sample_Entrty mP4MovieBox$Track_Box$Media_Box$Media_Information_Box$Sample_Table_Box$Sample_Description_Box$AVC_Sample_Entrty0) {
                                }

                                @Override  // dji.midware.media.mp4.MP4Box
                                public boolean Wwwwwwwwww(byte[] arr_b, int v) {
                                }
                            }

                            public int height;
                            public final MP4BoxType kVo;
                            public int kWm;
                            public int kWn;
                            public AVC_Decoder_Configuration_Record kWo;
                            final Sample_Description_Box kWp;
                            public int width;

                            public AVC_Sample_Entrty(Sample_Description_Box mP4MovieBox$Track_Box$Media_Box$Media_Information_Box$Sample_Table_Box$Sample_Description_Box0) {
                            }

                            @Override  // dji.midware.media.mp4.MP4Box
                            public boolean Wwwwwwwwww(byte[] arr_b, int v) {
                            }
                        }

                        public byte[] flags;
                        public final MP4BoxType kVo;
                        final Sample_Table_Box kWk;
                        public AVC_Sample_Entrty kWl;
                        public int reserved;
                        public byte version;

                        public Sample_Description_Box(Sample_Table_Box mP4MovieBox$Track_Box$Media_Box$Media_Information_Box$Sample_Table_Box0) {
                        }

                        @Override  // dji.midware.media.mp4.MP4Box
                        public boolean Wwwwwwwwww(byte[] arr_b, int v) {
                        }
                    }

                    public class Sample_Size_Box extends MP4Box {
                        public byte[] flags;
                        public final MP4BoxType kVo;
                        final Sample_Table_Box kWk;
                        public int kWr;
                        public int kWs;
                        public int[] kWt;
                        public byte version;

                        public Sample_Size_Box() {
                            this.kVo = MP4BoxType.stsz;
                            this.flags = new byte[3];
                        }

                        @Override  // dji.midware.media.mp4.MP4Box
                        public boolean Wwwwwwwwww(byte[] arr_b, int v) {
                        }
                    }

                    public class Sample_To_Chunk_Box extends MP4Box {
                        public byte[] flags;
                        public final MP4BoxType kVo;
                        public int kWi;
                        final Sample_Table_Box kWk;
                        public int[] kWu;
                        public int[] kWv;
                        public int[] kWw;
                        public byte version;

                        public Sample_To_Chunk_Box(Sample_Table_Box mP4MovieBox$Track_Box$Media_Box$Media_Information_Box$Sample_Table_Box0) {
                        }

                        @Override  // dji.midware.media.mp4.MP4Box
                        public boolean Wwwwwwwwww(byte[] arr_b, int v) {
                        }
                    }

                    public class Sync_Sample_Box extends MP4Box {
                        public byte[] flags;
                        public final MP4BoxType kVo;
                        public int kWi;
                        final Sample_Table_Box kWk;
                        public int[] kWx;
                        public byte version;

                        public Sync_Sample_Box(Sample_Table_Box mP4MovieBox$Track_Box$Media_Box$Media_Information_Box$Sample_Table_Box0) {
                        }

                        @Override  // dji.midware.media.mp4.MP4Box
                        public boolean Wwwwwwwwww(byte[] arr_b, int v) {
                        }
                    }

                    public final MP4BoxType kVo;
                    public Sample_Description_Box kWa;
                    public MP4Box kWb;
                    public MP4Box kWc;
                    public Sample_To_Chunk_Box kWd;
                    public Sample_Size_Box kWe;
                    public Chunk_Offset_Box kWf;
                    public Sync_Sample_Box kWg;
                    final Media_Information_Box kWh;

                    public Sample_Table_Box() {
                        this.kVo = MP4BoxType.stbl;
                        this.kWa = new Sample_Description_Box(this);
                        this.kWb = new MP4Box();
                        this.kWc = new MP4Box();
                        this.kWd = new Sample_To_Chunk_Box(this);
                        this.kWe = new Sample_Size_Box(this);
                        this.kWf = new Chunk_Offset_Box(this);
                        this.kWg = new Sync_Sample_Box(this);
                    }

                    @Override  // dji.midware.media.mp4.MP4Box
                    public boolean Wwwwwwwwww(byte[] arr_b, int v) {
                    }
                }

                public MP4Box kVW;
                public MP4Box kVX;
                public Sample_Table_Box kVY;
                final Media_Box kVZ;
                public final MP4BoxType kVo;

                public Media_Information_Box(Media_Box mP4MovieBox$Track_Box$Media_Box0) {
                }

                @Override  // dji.midware.media.mp4.MP4Box
                public boolean Wwwwwwwwww(byte[] arr_b, int v) {
                }
            }

            public MP4Box kVS;
            public MP4Box kVT;
            public Media_Information_Box kVU;
            final Track_Box kVV;
            public final MP4BoxType kVo;

            public Media_Box(Track_Box mP4MovieBox$Track_Box0) {
            }

            @Override  // dji.midware.media.mp4.MP4Box
            public boolean Wwwwwwwwww(byte[] arr_b, int v) {
            }
        }

        public class Track_Header_Box extends MP4Box {
            public int duration;
            public byte[] flags;
            public int height;
            public int kVB;
            public int kVC;
            public short kVK;
            public byte[] kVL;
            final Track_Box kVV;
            public final MP4BoxType kVo;
            public short kWA;
            public short kWB;
            public short kWC;
            public int kWy;
            public byte[] kWz;
            public final int length;
            public int reserved;
            public byte version;
            public int width;

            public Track_Header_Box(Track_Box mP4MovieBox$Track_Box0) {
            }

            @Override  // dji.midware.media.mp4.MP4Box
            public boolean Wwwwwwwwww(byte[] arr_b, int v) {
                this.kVq = v;
                this.kVr = MP4BytesUtil.getInt(arr_b, 0);
                this.kVs = MP4BytesUtil.Wwwwwwwwwwwwwwwwwww(arr_b, 4, 4);
                if(this.kVr == 92 && (this.kVo._equals(this.kVs))) {
                    this.version = arr_b[8];
                    System.arraycopy(arr_b, 9, this.flags, 0, 3);
                    this.kVB = MP4BytesUtil.getInt(arr_b, 12);
                    this.kVC = MP4BytesUtil.getInt(arr_b, 16);
                    this.kWy = MP4BytesUtil.getInt(arr_b, 20);
                    this.reserved = MP4BytesUtil.getInt(arr_b, 24);
                    this.duration = MP4BytesUtil.getInt(arr_b, 28);
                    System.arraycopy(arr_b, 0x20, this.kWz, 0, 8);
                    this.kWA = MP4BytesUtil.getShort(arr_b, 40);
                    this.kWB = MP4BytesUtil.getShort(arr_b, 42);
                    this.kVK = MP4BytesUtil.getShort(arr_b, 44);
                    this.kWC = MP4BytesUtil.getShort(arr_b, 46);
                    System.arraycopy(arr_b, 0x30, this.kVL, 0, 36);
                    this.width = MP4BytesUtil.getInt(arr_b, 84) >> 16;
                    this.height = MP4BytesUtil.getInt(arr_b, 88) >> 16;
                    return true;
                }
                Log.e(Track_Header_Box.TAG, "tkhd parse error");
                return false;
            }
        }

        final MP4MovieBox kVO;
        public Track_Header_Box kVP;
        public MP4Box kVQ;
        public Media_Box kVR;
        public final MP4BoxType kVo;

        public Track_Box(MP4MovieBox mP4MovieBox0) {
        }

        @Override  // dji.midware.media.mp4.MP4Box
        public boolean Wwwwwwwwww(byte[] arr_b, int v) {
            this.kVp = arr_b;
            this.kVq = v;
            this.kVr = MP4BytesUtil.getInt(arr_b, 0);
            this.kVs = MP4BytesUtil.Wwwwwwwwwwwwwwwwwww(arr_b, 4, 4);
            boolean z = false;
            boolean z1 = false;
            boolean z2 = false;
            for(int v1 = 8; v1 < arr_b.length; v1 += v2) {
                int v2 = MP4BytesUtil.getInt(arr_b, v1);
                String s = MP4BytesUtil.Wwwwwwwwwwwwwwwwwww(arr_b, v1 + 4, 4);
                byte[] arr_b1 = new byte[v2];
                System.arraycopy(arr_b, v1, arr_b1, 0, v2);
                if(MP4BoxType.tkhd._equals(s)) {
                    z = this.kVP.Wwwwwwwwww(arr_b1, v1);
                }
                else if(MP4BoxType.edts._equals(s)) {
                    z2 = this.kVQ.Wwwwwwwwww(arr_b1, v1);
                }
                else if(MP4BoxType.mdia._equals(s)) {
                    z1 = this.kVR.Wwwwwwwwww(arr_b1, v1);
                }
            }
            if((z) && (z1)) {
                return true;
            }
            Log.e(Track_Box.TAG, "trak parse error" + z + z2 + z1);
            return false;
        }
    }

    public class User_Data_Box extends MP4Box {
        final MP4MovieBox kVO;
        public final MP4BoxType kVo;
        public final int length;

        public User_Data_Box() {
            this.length = 0x800;
            this.kVo = MP4BoxType.udta;
        }

        @Override  // dji.midware.media.mp4.MP4Box
        public boolean Wwwwwwwwww(byte[] arr_b, int v) {
        }
    }

    public Movie_Header_Box kVG;
    public User_Data_Box kVH;
    public Track_Box kVI;

    @Override  // dji.midware.media.mp4.MP4Box
    public boolean Wwwwwwwwww(byte[] arr_b, int v) {
    }
}


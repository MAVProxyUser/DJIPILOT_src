package dji.midware.util.save;

import com.dji.frame.util.V_DiskUtil;
import dji.midware.util.ContextUtil;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class StreamDelaySaver {
    private static StreamDelaySaver lrA;
    public BufferedWriter lrB;
    public BufferedWriter lrC;
    public static boolean lrz;

    static {
    }

    private StreamDelaySaver() {
        this.lrB = null;
        this.lrC = null;
        if(this.lrB == null) {
            try {
                this.lrB = new BufferedWriter(new FileWriter(V_DiskUtil.IIl(ContextUtil.getContext()) + "/dji_streamdelay_frame.txt"));
            }
            catch(IOException iOException0) {
                iOException0.printStackTrace();
            }
        }
        if(this.lrC == null) {
            try {
                this.lrC = new BufferedWriter(new FileWriter(V_DiskUtil.IIl(ContextUtil.getContext()) + "/dji_streamdelay_packet.txt"));
            }
            catch(IOException iOException1) {
                iOException1.printStackTrace();
            }
            return;
        }
    }

    public static StreamDelaySaver getInstance() {
    }
}


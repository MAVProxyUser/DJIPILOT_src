package it.sauronsoftware.ftp4j.extrecognizers;

import it.sauronsoftware.ftp4j.FTPTextualExtensionRecognizer;
import java.util.ArrayList;

public class ParametricTextualExtensionRecognizer implements FTPTextualExtensionRecognizer {
    private ArrayList nvh;

    public ParametricTextualExtensionRecognizer() {
        this.nvh = new ArrayList();
    }

    public ParametricTextualExtensionRecognizer(ArrayList arrayList0) {
        this.nvh = new ArrayList();
        int v = arrayList0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            Object object0 = arrayList0.get(v1);
            if((object0 instanceof String)) {
                this.Dd(((String)object0));
            }
        }
    }

    public ParametricTextualExtensionRecognizer(String[] arr_s) {
    }

    @Override  // it.sauronsoftware.ftp4j.FTPTextualExtensionRecognizer
    public boolean Dc(String s) {
        ArrayList arrayList0 = this.nvh;
        synchronized(arrayList0) {
            return this.nvh.contains(s);
        }
    }

    public void Dd(String s) {
        ArrayList arrayList0 = this.nvh;
        synchronized(arrayList0) {
            this.nvh.add(s.toLowerCase());
            return;
        }
    }

    public void De(String s) {
        ArrayList arrayList0 = this.nvh;
        synchronized(arrayList0) {
            this.nvh.remove(s.toLowerCase());
            return;
        }
    }

    public String[] enJ() {
    }
}


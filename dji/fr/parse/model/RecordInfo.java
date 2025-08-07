package dji.fr.parse.model;

public class RecordInfo {
    private static final String gtk;
    public String jij;
    public int jik;
    public String mFileName;

    public RecordInfo() {
        this.mFileName = "";
        this.jij = "";
        this.jik = 2;
    }

    @Override
    public boolean equals(Object object0) {
        boolean z = super.equals(object0);
        if(!z && ((object0 instanceof RecordInfo))) {
            String s = ((RecordInfo)object0).mFileName;
            return s == null || !s.equals(this.mFileName) ? z : true;
        }
        return z;
    }

    @Override
    public int hashCode() {
    }

    @Override
    public String toString() {
    }
}


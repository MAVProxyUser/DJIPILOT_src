package dji.thirdparty.sanselan;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;

public class FormatCompliance {
    private final ArrayList comments;
    private final String description;
    private final boolean failOnError;

    public FormatCompliance(String s) {
        this.comments = new ArrayList();
        this.description = s;
        this.failOnError = false;
    }

    public FormatCompliance(String s, boolean z) {
    }

    public void addComment(String s) throws ImageReadException {
        this.comments.add(s);
        if(!this.failOnError) {
            return;
        }
        throw new ImageReadException(s);
    }

    public void addComment(String s, int v) throws ImageReadException {
    }

    public boolean checkBounds(String s, int v, int v1, int v2) throws ImageReadException {
    }

    public boolean compare(String s, int v, int v1) throws ImageReadException {
    }

    public boolean compare(String s, int[] arr_v, int v) throws ImageReadException {
    }

    public boolean compare_bytes(String s, byte[] arr_b, byte[] arr_b1) throws ImageReadException {
    }

    public void dump() {
    }

    public void dump(PrintWriter printWriter0) {
        printWriter0.println("Format Compliance: " + this.description);
        if(this.comments.size() == 0) {
            printWriter0.println("\tNo comments.");
        }
        else {
            for(int v = 0; v < this.comments.size(); ++v) {
                printWriter0.println("\t" + (v + 1) + ": " + this.comments.get(v));
            }
        }
        printWriter0.println("");
        printWriter0.flush();
    }

    public static final FormatCompliance getDefault() {
    }

    private String getValueDescription(int v) {
    }

    @Override
    public String toString() {
        StringWriter stringWriter0 = new StringWriter();
        this.dump(new PrintWriter(stringWriter0));
        return stringWriter0.getBuffer().toString();
    }
}


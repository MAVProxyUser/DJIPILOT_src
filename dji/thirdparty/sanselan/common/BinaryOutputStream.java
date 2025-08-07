package dji.thirdparty.sanselan.common;

import dji.thirdparty.sanselan.ImageWriteException;
import java.io.IOException;
import java.io.OutputStream;

public class BinaryOutputStream extends OutputStream implements BinaryConstants {
    private int byteOrder;
    private int count;
    protected boolean debug;
    private final OutputStream os;

    public BinaryOutputStream(OutputStream outputStream0) {
    }

    public BinaryOutputStream(OutputStream outputStream0, int v) {
    }

    private byte[] convertValueToByteArray(int v, int v1) {
    }

    public int getByteCount() {
    }

    public int getByteOrder() {
        return this.byteOrder;
    }

    public final boolean getDebug() {
    }

    protected void setByteOrder(int v) {
    }

    protected void setByteOrder(int v, int v1) throws ImageWriteException, IOException {
    }

    public final void setDebug(boolean z) {
    }

    @Override
    public void write(int v) throws IOException {
    }

    public final void write2ByteInteger(int v) throws ImageWriteException, IOException {
    }

    public final void write2Bytes(int v) throws ImageWriteException, IOException {
    }

    public final void write3Bytes(int v) throws ImageWriteException, IOException {
    }

    public final void write4ByteInteger(int v) throws ImageWriteException, IOException {
    }

    public final void write4Bytes(int v) throws ImageWriteException, IOException {
    }

    public final void writeByteArray(byte[] arr_b) throws IOException {
    }

    private final void writeNBytes(int v, int v1) throws ImageWriteException, IOException {
    }
}


package org.xeustechnologies.jtar;

import java.io.File;
import java.util.Date;

public class TarEntry {
    protected File file;
    protected TarHeader header;

    private TarEntry() {
    }

    public TarEntry(File file0, String s) {
        this.file = file0;
        this.extractTarHeader(s);
    }

    public TarEntry(byte[] arr_b) {
    }

    public long computeCheckSum(byte[] arr_b) {
    }

    public boolean equals(TarEntry tarEntry0) {
        return this.header.name.toString().equals(tarEntry0.header.name.toString());
    }

    public void extractTarHeader(String s) {
    }

    public File getFile() {
    }

    public int getGroupId() {
    }

    public String getGroupName() {
    }

    public TarHeader getHeader() {
    }

    public Date getModTime() {
    }

    public String getName() {
    }

    public long getSize() {
    }

    public int getUserId() {
        return this.header.userId;
    }

    public String getUserName() {
    }

    public boolean isDescendent(TarEntry tarEntry0) {
    }

    public boolean isDirectory() {
    }

    public void parseTarHeader(byte[] arr_b) {
    }

    public void setGroupId(int v) {
    }

    public void setGroupName(String s) {
        TarHeader tarHeader0 = this.header;
        tarHeader0.groupName = new StringBuffer(s);
    }

    public void setIds(int v, int v1) {
    }

    public void setModTime(long v) {
        this.header.modTime = v / 1000L;
    }

    public void setModTime(Date date0) {
        TarHeader tarHeader0 = this.header;
        tarHeader0.modTime = date0.getTime() / 1000L;
    }

    public void setName(String s) {
    }

    public void setSize(long v) {
    }

    public void setUserId(int v) {
    }

    public void setUserName(String s) {
    }

    public void writeEntryHeader(byte[] arr_b) {
    }
}


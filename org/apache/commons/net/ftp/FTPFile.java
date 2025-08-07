package org.apache.commons.net.ftp;

import java.io.Serializable;
import java.util.Calendar;

public class FTPFile implements Serializable {
    public static final int DIRECTORY_TYPE;
    public static final int EXECUTE_PERMISSION;
    public static final int FILE_TYPE;
    public static final int GROUP_ACCESS;
    public static final int READ_PERMISSION;
    public static final int SYMBOLIC_LINK_TYPE;
    public static final int UNKNOWN_TYPE;
    public static final int USER_ACCESS;
    public static final int WORLD_ACCESS;
    public static final int WRITE_PERMISSION;
    private Calendar _date;
    private String _group;
    private int _hardLinkCount;
    private String _link;
    private String _name;
    private final boolean[][] _permissions;
    private String _rawListing;
    private long _size;
    private int _type;
    private String _user;
    private static final long serialVersionUID;

    public FTPFile() {
    }

    FTPFile(String s) {
        this._permissions = (boolean[][])0;
        this._rawListing = s;
        this._type = 3;
        this._hardLinkCount = 0;
        this._size = -1L;
        this._user = "";
        this._group = "";
        this._date = null;
        this._name = null;
    }

    private char formatType() {
    }

    public String getGroup() {
    }

    public int getHardLinkCount() {
        return this._hardLinkCount;
    }

    public String getLink() {
    }

    public String getName() {
    }

    public String getRawListing() {
    }

    public long getSize() {
    }

    public Calendar getTimestamp() {
    }

    public int getType() {
        return this._type;
    }

    public String getUser() {
    }

    public boolean hasPermission(int v, int v1) {
    }

    public boolean isDirectory() {
    }

    public boolean isFile() {
    }

    public boolean isSymbolicLink() {
    }

    public boolean isUnknown() {
        return this._type == 3;
    }

    public boolean isValid() {
    }

    private String permissionToString(int v) {
    }

    public void setGroup(String s) {
    }

    public void setHardLinkCount(int v) {
    }

    public void setLink(String s) {
    }

    public void setName(String s) {
    }

    public void setPermission(int v, int v1, boolean z) {
    }

    public void setRawListing(String s) {
    }

    public void setSize(long v) {
    }

    public void setTimestamp(Calendar calendar0) {
    }

    public void setType(int v) {
    }

    public void setUser(String s) {
        this._user = s;
    }

    public String toFormattedString() {
    }

    public String toFormattedString(String s) {
    }

    @Override
    public String toString() {
    }
}


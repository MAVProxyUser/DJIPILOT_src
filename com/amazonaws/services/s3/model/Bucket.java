package com.amazonaws.services.s3.model;

import java.io.Serializable;
import java.util.Date;

public class Bucket implements Serializable {
    private Date creationDate;
    private String name;
    private Owner owner;
    private static final long serialVersionUID;

    public Bucket() {
        this.name = null;
        this.owner = null;
        this.creationDate = null;
    }

    public Bucket(String s) {
    }

    public Date getCreationDate() {
    }

    public String getName() {
    }

    public Owner getOwner() {
    }

    public void setCreationDate(Date date0) {
    }

    public void setName(String s) {
    }

    public void setOwner(Owner owner0) {
    }

    @Override
    public String toString() {
    }
}


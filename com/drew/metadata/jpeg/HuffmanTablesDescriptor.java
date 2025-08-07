package com.drew.metadata.jpeg;

import com.drew.metadata.TagDescriptor;

public class HuffmanTablesDescriptor extends TagDescriptor {
    public HuffmanTablesDescriptor(HuffmanTablesDirectory huffmanTablesDirectory0) {
    }

    public String cmI() {
        Integer integer0 = ((HuffmanTablesDirectory)this.hrk).zA(1);
        return integer0 == null ? null : integer0 + (((int)integer0) == 1 ? " Huffman table" : " Huffman tables");
    }

    @Override  // com.drew.metadata.TagDescriptor
    public String zL(int v) {
    }
}


package com.dxc.ant2maven.ant.xml;

import lombok.Getter;
import org.w3c.dom.Document;

import java.io.File;

@Getter
public class AntXml {

    private final File file;

    private final Document document;

    public AntXml(File file, Document document) {
        this.file = file;
        this.document = document;
    }
}
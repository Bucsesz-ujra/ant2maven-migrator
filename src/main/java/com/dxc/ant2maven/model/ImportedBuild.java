package com.dxc.ant2maven.model;

import java.io.File;

public class ImportedBuild {

    private final File file;

    public ImportedBuild(File file) {
        this.file = file;
    }

    public File getFile() {
        return file;
    }

    @Override
    public String toString() {
        return file.getAbsolutePath();
    }
}
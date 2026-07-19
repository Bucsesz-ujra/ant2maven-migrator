package com.dxc.ant2maven.model;

import java.util.ArrayList;
import java.util.List;

public final class FileSetEntry implements ClasspathEntry {

    private String directory;

    private List<String> includes = new ArrayList<>();

    private List<String> excludes = new ArrayList<>();

}

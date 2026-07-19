package com.dxc.ant2maven.model;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
public final class AntFileSet
        implements AntPathEntry {

    private String dir;

    private File sourceFile;

    private List<String> includes = new ArrayList<>();

    private List<String> excludes = new ArrayList<>();

}

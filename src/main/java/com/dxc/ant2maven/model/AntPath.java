package com.dxc.ant2maven.model;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
public class AntPath {

    private String id;

    private List<AntPathEntry> entries = new ArrayList<>();

    private List<AntFileSet> fileSets = new ArrayList<>();

}

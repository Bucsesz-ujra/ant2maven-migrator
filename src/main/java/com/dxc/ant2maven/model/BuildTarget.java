package com.dxc.ant2maven.model;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
public class BuildTarget {

    private String name;

    private String description;

    private List<String> dependencies = new ArrayList<>();

    private List<BuildTask> tasks = new ArrayList<>();
}
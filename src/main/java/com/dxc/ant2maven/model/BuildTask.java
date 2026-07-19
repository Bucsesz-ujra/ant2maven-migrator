package com.dxc.ant2maven.model;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Getter
@Setter
@NoArgsConstructor
public class BuildTask {

    /** Task name (javac, copy, jar, ear, fileset, path, etc.) */
    private String name;

    /** Task type (javac, copy, jar, ear, fileset, path, etc.) */
    private AntTaskType type = AntTaskType.UNKNOWN;

    /** XML attributes */
    private Map<String, String> attributes = new LinkedHashMap<>();

    /** Nested XML elements */
    private List<BuildTask> children = new ArrayList<>();
}
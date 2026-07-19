package com.dxc.ant2maven.model;

import com.dxc.ant2maven.ant.xml.AntXml;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.io.File;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;


@Getter
@Setter
@ToString
@NoArgsConstructor
public class AntProject {

    private File buildFile;

    private AntXml xml;

    private org.apache.tools.ant.Project antProject;

    private Map<String, AntProperty> properties = new LinkedHashMap<>();

    private Map<String, BuildTarget> targets = new LinkedHashMap<>();

    private String defaultTarget;

    /*private final Map<String, AntProperty> properties = new LinkedHashMap<>();

    private final Map<String, BuildTarget> targets = new LinkedHashMap<>();*/

    private final List<ImportedBuild> imports = new ArrayList<>();

    private final List<AntFileSet> fileSets = new ArrayList<>();

    private final List<JarReference> jars = new ArrayList<>();

    private final List<GeneratedArtifact> generatedArtifacts = new ArrayList<>();

    public void addProperty(String name, AntProperty value) {
        properties.put(name, value);
    }

    public void addTarget(String name, BuildTarget buildTarget){
        targets.put(name, buildTarget);
    }

    private List<AntXml> xmlFiles = new ArrayList<>();

    private List<AntPath> paths = new ArrayList<>();

}
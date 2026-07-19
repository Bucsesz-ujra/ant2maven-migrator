package com.dxc.ant2maven.maven;

import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class MavenProject {

    private String groupId;

    private String artifactId;

    private String version = "1.0.0";

    private String packaging = "jar";

    private final List<MavenPlugin> plugins = new ArrayList<>();

    private final List<MavenDependency> dependencies = new ArrayList<>();
}
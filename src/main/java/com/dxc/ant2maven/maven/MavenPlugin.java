package com.dxc.ant2maven.maven;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class MavenPlugin {

    private String groupId;

    private String artifactId;

    private String version;

    private String goal;
}
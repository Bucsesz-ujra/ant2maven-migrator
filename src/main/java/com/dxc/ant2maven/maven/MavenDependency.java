package com.dxc.ant2maven.maven;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MavenDependency {

    private String groupId;

    private String artifactId;

    private String version;

    private String scope;

    private boolean optional;
}
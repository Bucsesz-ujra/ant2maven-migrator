package com.dxc.ant2maven.migration;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class DependencyCandidate {

    private String groupId;
    private String artifactId;
    private String version;
    private String scope;

    // getters/setters
}
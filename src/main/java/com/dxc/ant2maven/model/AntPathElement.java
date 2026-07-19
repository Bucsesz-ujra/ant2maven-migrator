package com.dxc.ant2maven.model;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public final class AntPathElement
        implements AntPathEntry {

    private String location;

}

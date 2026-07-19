package com.dxc.ant2maven.model;

public sealed interface AntPathEntry
        permits AntFileSet,
        AntPathRef,
        AntPathElement {
}

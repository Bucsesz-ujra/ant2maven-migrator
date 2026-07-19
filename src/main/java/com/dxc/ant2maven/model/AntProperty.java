package com.dxc.ant2maven.model;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class AntProperty {

    private String name;

    private String value;

    private Object originalValue;

    private String sourceFile;

    private String source;
}
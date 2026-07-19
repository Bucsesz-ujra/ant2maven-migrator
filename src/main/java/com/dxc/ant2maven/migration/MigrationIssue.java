package com.dxc.ant2maven.migration;

import com.dxc.ant2maven.model.Severity;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class MigrationIssue {

    private Severity severity;
    private String message;

}
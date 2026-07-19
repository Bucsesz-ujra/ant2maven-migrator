package com.dxc.ant2maven.analyzer;

import com.dxc.ant2maven.model.AntProject;
import com.dxc.ant2maven.migration.MigrationModel;

public interface Analyzer {

    void analyze(AntProject antProject, MigrationModel model);

}
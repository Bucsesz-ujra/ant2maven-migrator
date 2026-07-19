package com.dxc.ant2maven.report;

import com.dxc.ant2maven.model.AntProject;

public class ReportPrinter {

    public void print(AntProject project) {

        System.out.println();
        System.out.println("====================================================");
        System.out.println("PROJECT");
        System.out.println("====================================================");
        System.out.println();

        System.out.println("Build file:");
        System.out.println("    " + project.getBuildFile());

        System.out.println();

        System.out.println("Default target:");
        System.out.println("    " + project.getDefaultTarget());

        System.out.println();

        System.out.println("Properties:");
        System.out.println("    " + project.getProperties().size());

        System.out.println();

        System.out.println("Targets:");
        System.out.println("    " + project.getTargets().size());
    }
}
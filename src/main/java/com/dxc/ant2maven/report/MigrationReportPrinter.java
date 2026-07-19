package com.dxc.ant2maven.migration.report;

import com.dxc.ant2maven.migration.model.MigrationReport;

public class MigrationReportPrinter {

    public void print(MigrationReport report) {

        System.out.println();
        System.out.println("=================================");
        System.out.println("MIGRATION REPORT");
        System.out.println("=================================");

        System.out.println();
        System.out.println("Supported tasks");

        report.getSupportedTasks()
                .forEach(t -> System.out.println("  " + t));

        System.out.println();
        System.out.println("Unsupported tasks");

        report.getUnsupportedTasks()
                .forEach(t -> System.out.println("  " + t));

        System.out.println();
        System.out.println("Required Maven plugins");

        report.getRequiredPlugins()
                .forEach(p -> System.out.println("  " + p));

        System.out.println();
        System.out.println("Task statistics");

        report.getTaskStatistics()
                .forEach((k,v) ->
                        System.out.printf("  %-20s %4d%n", k, v));

        System.out.printf("Migration readiness%n%n");

        System.out.printf("Supported task types   : %d%n", report.getSupportedCount());
        System.out.printf("Unsupported task types : %d%n%n", report.getUnsupportedCount());

        System.out.printf("Readiness              : %d%%%n",report.getReadiness());
    }
}
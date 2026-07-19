package com.dxc.ant2maven.migration.model;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

@Getter
@Setter
@NoArgsConstructor
public class MigrationReport {

    private final Map<String,Integer> taskStatistics = new TreeMap<>();

    private final Set<String> requiredPlugins = new TreeSet<>();

    private final Set<String> unsupportedTasks = new TreeSet<>();

    private final Set<String> supportedTasks = new TreeSet<>();

    public int getSupportedCount() {
        return supportedTasks.size();
    }

    public int getUnsupportedCount() {
        return unsupportedTasks.size();
    }

    public int getReadiness() {

        int total = supportedTasks.size() + unsupportedTasks.size();

        if (total == 0) {
            return 100;
        }

        return supportedTasks.size() * 100 / total;
    }

}
